/*
 * $Id$
 *
 * The contents of this file are subject to the Mozilla Public License 
 * Version 1.1 (the "License"); you may not use this file except in 
 * compliance with the License. You may obtain a copy of the License at 
 * http://www.mozilla.org/MPL/ 
 *
 * Software distributed under the License is distributed on an "AS IS" basis, 
 * WITHOUT WARRANTY OF ANY KIND, either express or implied. See the License 
 * for the specific language governing rights and limitations under the License.
 *
 * The Original Code is eXchaNGeR Skeleton code. (org.xngr.skeleton.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.context;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xngr.DocumentService;
import org.xngr.FileService;
import org.xngr.NodeService;
import org.xngr.Service;

/**
 * The context for a node object, containing all the services.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentContext extends FileContext {
	private Document document = null;
	
	private List<DocumentService> services = null;
	private List<NodeService> nodeServices = null;
	private List<NodeContext> contexts = null;

	/**
	 * Create a node-context object with a node.
	 * 
	 * @param node
	 *            the associated node.
	 */
	DocumentContext(ServiceContextManager manager, URI uri) {
		super(manager, uri);
		
		services = new ArrayList<DocumentService>();
		nodeServices = new ArrayList<NodeService>();
	}

	/**
	 * @return a live-list of services, modifications to the list will modify
	 *         the list of services.
	 */
	public List<DocumentService> getDocumentServices() {
		return services;
	}

	/**
	 * @return a list of services.
	 */
	public List<Service> getServices() {
		List<Service> services = new ArrayList<Service>();

		for (DocumentService service : getDocumentServices()) {
			services.add(service);
		}

		for (FileService service : getFileServices()) {
			services.add(service);
		}

		return services;
	}

	/**
	 * @return a live-list of services, modifications to the list will modify
	 *         the list of services.
	 */
	public List<NodeService> getNodeServices() {
		return nodeServices;
	}

	public void open(DocumentService service) {
		service.open(getURI(), new HashMap<String, String>());
	}

	/**
	 * @return an unmodifiable List of node contexts which have been selected
	 *         using the XPathExpressions for the different services. Note:
	 *         Nodes for these node contexts are not editable.
	 */
	public List<NodeContext> getNodeContexts() {
		if (contexts == null) {
			contexts = new ArrayList<NodeContext>();
			
			for (NodeService service : nodeServices) {
				if (service.getXPathExpression() != null) {
					try {
						generateContexts(contexts, service);
					} catch (XPathExpressionException e) {
						e.printStackTrace();
					}
				}
			}
			
			for (NodeContext context: contexts) {
				for (NodeService service : nodeServices) {
					// add all the generic services
					if (service.getXPathExpression() == null) {
						context.getNodeServices().add(service);
					}
				}
			}

			contexts = Collections.unmodifiableList(contexts);
		}

		return contexts;
	}

	private void generateContexts(List<NodeContext> contexts, NodeService service) throws XPathExpressionException {
		NodeList list = (NodeList) service.getXPathExpression().evaluate(getDocument(), XPathConstants.NODESET);

		for (int i = 0; i < list.getLength(); i++) {
			NodeContext context = getContext(contexts, list.item(i));

			if (context == null) {
				context = new NodeContext(getServiceContextManager(), this, list.item(i));
				contexts.add(context);
			}

			context.getNodeServices().add(service);
		}
	}

	private static NodeContext getContext(List<NodeContext> contexts, Node node) {
		for (NodeContext context : contexts) {
			if (node == context.getNode()) {
				return context;
			}
		}

		return null;
	}

	private Document getDocument() {
		if (document == null) {
			document = newDocument();
		}

		return document;
	}

	/**
	 * @return a newly created document.
	 */
	Document newDocument() {
		Document document = null;
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setValidating(false);
		factory.setNamespaceAware(true);

		try {
			DocumentBuilder builder = factory.newDocumentBuilder();
			document = builder.parse(new InputSource(getURI().toString()));
		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		} catch (SAXException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return document;
	}
}
