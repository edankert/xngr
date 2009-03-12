/*
 * $Id: DocumentsPanel.java,v 1.5 2007/06/28 13:14:23 edankert Exp $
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
package org.xngr.registry;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.xml.namespace.QName;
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
import org.xngr.Service;

/**
 * The context for a node object, containing all the services.
 * 
 * @author Edwin
 */
public class DocumentContext {
	private QName name = null;
	private URI uri = null;
	private Document document = null;

	private List<Service> services = null;
	private List<NodeContext> contexts = null;
	
	/**
	 * Create a node-context object with a node.
	 * 
	 * @param node the associated node.
	 */
	public DocumentContext(URI uri, QName name) {
		this.name = name;
		this.uri = uri;
		
		services = new ArrayList<Service>();
	}
	
	/**
	 * @return the name of the root node.
	 */
	public QName getName() {
		return name;
	}

	/**
	 * @return the uri of the document.
	 */
	public URI getURI() {
		return uri;
	}

	/**
	 * @return the DOM document, subsequent calls to this method 
	 *         will return the same document.
	 *         Note: This document should never be modified, to get 
	 *         a modifiable document, please use the newDocument method.
	 */
	public Document getDocument() {
		if (document == null) {
			document = newDocument();
		}
        
		return document;
	}

	/**
	 * @return the DOM document, subsequent calls to this method will return a new document.
	 *         Note: This document is allowed to be modified.
	 */
	public Document newDocument() {
		Document document = null;
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
	    factory.setValidating(false);
	    factory.setNamespaceAware(true);

		try {
			DocumentBuilder builder = factory.newDocumentBuilder();
	        document = builder.parse(new InputSource(uri.toString()));
		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		} catch (SAXException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
        
		return document;
	}

	/**
	 * @return a live-list of services, modifications to the list will 
	 *         modify the list of services.
	 */
	public List<Service> getServices() {
		return services;
	}

	/**
	 * @return the default service.
	 */
	public Service getDefaultService() {
		// TODO get the first service without an XPathExpression.
		// TODO implement a completer default-service mechanism.
		return services.get(0);
	}

	/**
	 * @return an unmodifiable list of node contexts which have been selected using 
	 *         the XPathExpressions for the different services. 
	 *         Note: Nodes for these node contexts are not editable. 
	 */
	public List<NodeContext> getNodeContexts() {
		if (contexts == null) {
			contexts = new ArrayList<NodeContext>();		
			for (Service service : services) {
				try {
					generateContexts(document, contexts, service);
				} catch (XPathExpressionException e) {
					e.printStackTrace();
				}
			}
			
			contexts = Collections.unmodifiableList(contexts);
		}
		
		return contexts;
	}
	
	private void generateContexts(Document document, List<NodeContext> contexts, Service service) throws XPathExpressionException {
		if (service.getXPathExpression() != null) {
			NodeList list = (NodeList)service.getXPathExpression().evaluate(document.getDocumentElement(), XPathConstants.NODESET);
			
			for (int i = 0; i < list.getLength(); i++) {
				NodeContext context = getContext(contexts, list.item(i));
				
				if (context == null) {
					context = new NodeContext(this, list.item(i));
					System.out.println("creating context");
					contexts.add(context);
				}
				
				context.getServices().add(service);
			}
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
}
