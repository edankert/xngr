/*
 * $Id: TestMain.java 76 2009-04-07 22:24:20Z edankert $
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
 * The Original Code is eXchaNGeR browser code. (org.xngr.browser.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */

package org.xngr.test;

import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.bounce.xml.NamespaceContextMap;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xngr.Action;
import org.xngr.DocumentMarker;
import org.xngr.DocumentService;
import org.xngr.Marker;
import org.xngr.NodeMarker;
import org.xngr.NodeService;
import org.xngr.Service;
import org.xngr.context.ServiceContextManager;
import org.xngr.explorer.Properties;
import org.xngr.service.editor.EditorDocumentService;
import org.xngr.service.example.address.viewer.AddressService;
import org.xngr.service.example.email.EmailAction;
import org.xngr.service.example.email.EmailService;
import org.xngr.service.example.simple.SimpleService;
import org.xngr.service.soap.SOAPService;
import org.xngr.service.svg.SVGService;
import org.xngr.service.system.SystemService;
import org.xngr.service.viewer.ViewerDocumentService;
import org.xngr.service.viewer.ViewerNodeService;

/**
 * The main class, used to start the browser application.
 *
 * @version	$Revision: 76 $, $Date: 2009-04-07 23:24:20 +0100 (Tue, 07 Apr 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Main {
	
	public static void main( String[] args) throws Exception {
		DummyServiceContextManager manager = new DummyServiceContextManager();
		
		org.xngr.explorer.Main main = new org.xngr.explorer.Main();
		main.init(manager, new Properties(null));
		DocumentServiceImpl documentService = new DocumentServiceImpl();
		Action documentCutAction = new GenericAction(documentService, "Cut");
		documentCutAction.getProperties().put("org.xngr.explorer.action.category", "org.xngr.explorer.action.category.edit.cut");

		Action documentGenericAction = new GenericAction(documentService, "Generic");
		Action documentGenericAction2 = new GenericAction(documentService, "Generic-2");
		documentGenericAction2.getProperties().put("org.xngr.explorer.action.category", "org.xngr.explorer.action.category.generic");
		Action documentGenericAction3 = new GenericAction(documentService, "Generic-3");
		documentGenericAction3.getProperties().put("org.xngr.explorer.action.category", "org.xngr.explorer.action.category.generic");
		
		Service editorService = new EditorDocumentService(null);
		Action editAction = new GenericAction(editorService, "Edit");

		Service viewerDocumentService = new ViewerDocumentService(null);
		Action viewDocumentAction = new GenericAction(viewerDocumentService, "View");

		Service viewerNodeService = new ViewerNodeService(null);
		Action viewNodeAction = new GenericAction(viewerNodeService, "View");

		manager.add(documentService);
		manager.add(documentGenericAction3);
		manager.add(documentCutAction);
		manager.add(documentGenericAction);
		manager.add(documentGenericAction2);
		manager.add(editorService);
		manager.add(editAction);
		manager.add(viewerNodeService);
		manager.add(viewNodeAction);
		manager.add(viewerDocumentService);
		manager.add(viewDocumentAction);
		
		SchemaDocumentServiceImpl schemaDocumentService = new SchemaDocumentServiceImpl();
		SchemaDocumentMarker schemaDocumentMarker = new SchemaDocumentMarker();
		schemaDocumentService.getMarkers().add(schemaDocumentMarker);
		
		manager.add(schemaDocumentMarker);
		manager.add(schemaDocumentService);

		SchemaElementServiceImpl schemaElementService = new SchemaElementServiceImpl();
		SchemaElementMarker schemaElementMarker = new SchemaElementMarker();
		schemaElementService.getMarkers().add(schemaElementMarker);
		
		manager.add(schemaElementMarker);
		manager.add(schemaElementService);
		
		SchemaAttributeServiceImpl schemaAttributeService = new SchemaAttributeServiceImpl();
		SchemaAttributeMarker schemaAttributeMarker = new SchemaAttributeMarker();
		schemaAttributeService.getMarkers().add(schemaAttributeMarker);

		manager.add(schemaAttributeMarker);
		manager.add(schemaAttributeService);
		manager.add(new SimpleService());
		
		EmailService emailService = new EmailService();
		manager.add(emailService.getMarkers().get(0));
		manager.add(emailService);
		manager.add(new EmailAction(emailService));
		
		AddressService addressViewerService = new AddressService();
		manager.add(addressViewerService.getMarkers().get(0));
		manager.add(addressViewerService);

		org.xngr.service.example.address.editor.AddressService addressEditorService = new org.xngr.service.example.address.editor.AddressService();
		manager.add(addressEditorService.getMarkers().get(0));
		manager.add(addressEditorService);

		org.xngr.service.example.address.editor.AddressesService addressesEditorService = new org.xngr.service.example.address.editor.AddressesService();
		manager.add(addressesEditorService.getMarkers().get(0));
		manager.add(addressesEditorService);

		manager.add(new SVGService());
		manager.add(new SOAPService());
		manager.add(new SystemService());
		
		manager.add(new DocBookTitleMarker());
	}

	private static class DocumentServiceImpl implements DocumentService {

		public boolean close() {
			// TODO Auto-generated method stub
			return false;
		}

		public String getIdentifier() {
			return "org.xngr.service.editor.Editor";
		}

		public String getDescription() {
			return "XML Document Editor";
		}

		public ImageIcon getIcon() {
			// TODO Auto-generated method stub
			return null;
		}

		public String getName() {
			return "Editor";
		}

		public void open(URI uri, Map<String, String> arguments) {
			System.out.println("DocumentServiceImpl.open("+uri+")");
		}

		@Override
		public List<DocumentMarker> getMarkers() {
			// TODO Auto-generated method stub
			return null;
		}
	}

	private static class SchemaDocumentServiceImpl implements DocumentService {
		private List<DocumentMarker> markers = null;

		public SchemaDocumentServiceImpl() {
			markers = new ArrayList<DocumentMarker>();
		}
		
		@Override
		public List<DocumentMarker> getMarkers() {
			return markers;
		}

		public boolean close() {
			// TODO Auto-generated method stub
			return false;
		}

		public String getDescription() {
			return "Schema Document Viewer";
		}

		public ImageIcon getIcon() {
			// TODO Auto-generated method stub
			return null;
		}

		public String getIdentifier() {
			return "org.xngr.service.SchemaDocumentViewer";
		}

		public String getName() {
			return "Schema Document Viewer";
		}

		public void open(URI object, Map<String, String> arguments) {
			System.out.println("SchemaDocumentServiceImpl.open("+object+")");
		}
	}

	private static class SchemaDocumentMarker implements DocumentMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.SchemaDocumentMarker";
		}
		
		@Override
		public QName getRootElementName() {
			return new QName("http://www.w3.org/2001/XMLSchema", "schema");
		}

		@Override
		public String getDescription(URI uri) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Icon getIcon(URI uri) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public String getName(URI uri) {
			// TODO Auto-generated method stub
			return null;
		}
	}

	private static class SchemaElementServiceImpl implements NodeService {

		private List<NodeMarker> markers = null;

		public SchemaElementServiceImpl() {
			markers = new ArrayList<NodeMarker>();
		}
		
		@Override
		public List<NodeMarker> getMarkers() {
			return markers;
		}

		public boolean close() {
			// TODO Auto-generated method stub
			return false;
		}

		public String getIdentifier() {
			return "org.xngr.service.SchemaElementViewer";
		}

		public String getDescription() {
			// TODO Auto-generated method stub
			return null;
		}

		public ImageIcon getIcon() {
			// TODO Auto-generated method stub
			return null;
		}

		public String getName() {
			// TODO Auto-generated method stub
			return "Schema Element Viewer";
		}

		public void open(Node node, Map<String, String> arguments) {
			if (node instanceof Element) {
				System.out.println("SchemaElementServiceImpl.open("+getName(node)+")");
			}
		}

		public String getName(Node node) {
			Node attribute = node.getAttributes().getNamedItem("name");

			if (attribute != null) {
				return "Element: name = "+attribute.getTextContent();
			}

			attribute = node.getAttributes().getNamedItem("ref");
 			
			return "Element: ref = "+attribute.getTextContent();
		}
	}

	private static class SchemaElementMarker implements NodeMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.SchemaElementMarker";
		}
		
		public XPathExpression getXPathExpression() {
			XPathExpression expression = null;

			XPath path = XPathFactory.newInstance().newXPath();
			
			NamespaceContextMap context = new NamespaceContextMap();
			context.put("xs", "http://www.w3.org/2001/XMLSchema");
			path.setNamespaceContext(context);

			try {
				expression = path.compile("//xs:element");
			} catch (XPathExpressionException e) {
				e.printStackTrace();
			}
			
			return expression;
		}

		public List<QName> getRootElementNames() {
			return Arrays.asList(new QName[]{new QName("http://www.w3.org/2001/XMLSchema", "schema")});
		}

		public String getDescription(Node node) {
			return "Schema Element Viewer";
		}

		public String getName(Node node) {
			Node attribute = node.getAttributes().getNamedItem("name");

			if (attribute != null) {
				return "Element: name = "+attribute.getTextContent();
			}

			attribute = node.getAttributes().getNamedItem("ref");
 			
			return "Element: ref = "+attribute.getTextContent();
		}

		public ImageIcon getIcon(Node node) {
			// TODO Auto-generated method stub
			return null;
		}
	}

	private static class SchemaAttributeServiceImpl implements NodeService {

		private List<NodeMarker> markers = null;

		public SchemaAttributeServiceImpl() {
			markers = new ArrayList<NodeMarker>();
		}
		
		@Override
		public List<NodeMarker> getMarkers() {
			return markers;
		}

		public boolean close() {
			// TODO Auto-generated method stub
			return false;
		}

		public String getIdentifier() {
			return "org.xngr.service.SchemaAttributeViewer";
		}

		public String getDescription() {
			// TODO Auto-generated method stub
			return null;
		}

		public ImageIcon getIcon() {
			// TODO Auto-generated method stub
			return null;
		}

		public String getName() {
			// TODO Auto-generated method stub
			return "Schema Attribute Viewer";
		}

		public void open(Node object, Map<String, String> arguments) {
			System.out.println("SchemaAttributeServiceImpl.open("+object+")");
		}
		
	}
	
	private static class SchemaAttributeMarker implements NodeMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.SchemaAttributeMarker";
		}
		
		public XPathExpression getXPathExpression() {
			XPathExpression expression = null;

			XPath path = XPathFactory.newInstance().newXPath();
			
			NamespaceContextMap context = new NamespaceContextMap();
			context.put("xs", "http://www.w3.org/2001/XMLSchema");
			path.setNamespaceContext(context);

			try {
				expression = path.compile("//xs:attribute");
			} catch (XPathExpressionException e) {
				e.printStackTrace();
			}
			
			return expression;
		}

		public List<QName> getRootElementNames() {
			return Arrays.asList(new QName[]{new QName("http://www.w3.org/2001/XMLSchema", "schema")});
		}

		public String getDescription(Node node) {
			return "Schema Attribute Viewer";
		}

		public String getName(Node node) {
			Node attribute = node.getAttributes().getNamedItem("name");

			if (attribute != null) {
				return "Attribute: name = "+attribute.getTextContent();
			}

			attribute = node.getAttributes().getNamedItem("ref");
 			
			return "Attribute: ref = "+attribute.getTextContent();
		}

		public ImageIcon getIcon(Node node) {
			// TODO Auto-generated method stub
			return null;
		}

	}

	public static class DummyServiceContextManager extends ServiceContextManager {
		public void add(Marker marker) {
			super.add(marker);
		}

		public void add(Service service) {
			super.add(service);
		}
		public void add(Action action) {
			super.add(action);
		}
	}

	private static class GenericAction implements Action {
		private Service service = null;
		private String name = null;
		private Map<String, String> arguments = null;
		private Map<String, Object> properties = null;

		public GenericAction(Service service, String name) {
			this.service = service;
			this.name = name;
			
			arguments = new HashMap<String, String>();
			properties = new HashMap<String, Object>();
		}

		public Map<String, String> getArguments() {
			// TODO Auto-generated method stub
			return arguments;
		}

		public String getDescription() {
			// TODO Auto-generated method stub
			return null;
		}

		public Icon getIcon() {
			// TODO Auto-generated method stub
			return null;
		}

		public String getIdentifier() {
			// TODO Auto-generated method stub
			return "org.xngr.service."+getName();
		}

		public String getName() {
			// TODO Auto-generated method stub
			return name;
		}

		public Map<String, Object> getProperties() {
			// TODO Auto-generated method stub
			return properties;
		}

		public Service getService() {
			// TODO Auto-generated method stub
			return service;
		}
	}

	private static class DocBookTitleMarker implements NodeMarker {
		ImageIcon icon = new ImageIcon(getClass().getResource("/org/xngr/test/icons/stackframe.gif"));
				
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.DocBookTitleMarker";
		}
		
		public XPathExpression getXPathExpression() {
			XPathExpression expression = null;

			XPath path = XPathFactory.newInstance().newXPath();
			
			try {
				expression = path.compile("//*[title]");
			} catch (XPathExpressionException e) {
				e.printStackTrace();
			}
			
			return expression;
		}

		public List<QName> getRootElementNames() {
			return Arrays.asList(new QName[]{new QName("chapter")});
		}

		public String getDescription(Node node) {
			return "Title viewer";
		}

		public String getName(Node node) {
			if (node instanceof Element) {
				NodeList list = ((Element)node).getElementsByTagName("title");
				if (list.getLength() > 0) {
					return ((Element)list.item(0)).getTextContent();
				}
			}
			
			return null;
		}

		public ImageIcon getIcon(Node node) {
			return icon;
		}

	}
} 
