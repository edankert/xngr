package org.xngr.context;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import junit.framework.TestCase;

import org.bounce.xml.NamespaceContextMap;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xngr.DocumentMarker;
import org.xngr.DocumentService;
import org.xngr.NodeMarker;
import org.xngr.NodeService;

public class DocumentContextTest extends TestCase {
	public void testAddNodeMarker() throws IOException, URISyntaxException {
		// TODO Make sure listeners work.
		ServiceContextManager manager = new ServiceContextManager();
		DocumentContext context = (DocumentContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());

		SchemaElementMarker schemaElementMarker = new SchemaElementMarker();
		
		manager.add(schemaElementMarker);
		assertEquals("#Markers added to manager", 1, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 1, context.getNodeMarkers().size());
		assertEquals("#Node contexts", 33, context.getNodeContexts().size());
		
		assertEquals("#Node-Context Markers", 1, context.getNodeContexts().get(0).getNodeMarkers().size());

		context = (DocumentContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());

		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 1, context.getNodeMarkers().size());
		assertEquals("#Node contexts", 33, context.getNodeContexts().size());
		assertEquals("#Node-Context Markers", 1, context.getNodeContexts().get(0).getNodeMarkers().size());

		SchemaElementMarker2 schemaElementMarker2 = new SchemaElementMarker2();
		
		manager.add(schemaElementMarker2);

		assertEquals("#Markers added to manager", 2, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 2, context.getNodeMarkers().size());
		assertEquals("#Node contexts", 33, context.getNodeContexts().size());
		
		assertEquals("#Node-Context Markers", 2, context.getNodeContexts().get(0).getNodeMarkers().size());

		context = (DocumentContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());

		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 2, context.getNodeMarkers().size());
		assertEquals("#Node contexts", 33, context.getNodeContexts().size());
		assertEquals("#Node-Context Markers", 2, context.getNodeContexts().get(0).getNodeMarkers().size());

		SchemaAttributeMarker schemaAttributeMarker = new SchemaAttributeMarker();
		manager.add(schemaAttributeMarker);

		assertEquals("#Markers added to manager", 3, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 3, context.getNodeMarkers().size());
		assertEquals("#Node contexts", 38, context.getNodeContexts().size());
		assertEquals("#Markers added to node-context", 1, context.getNodeContexts().get(36).getNodeMarkers().size());

		schemaAttributeMarker = new SchemaAttributeMarker();
		manager.add(schemaAttributeMarker);

		assertEquals("#Markers added to manager", 3, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 3, context.getNodeMarkers().size());
		assertEquals("#Node contexts", 38, context.getNodeContexts().size());
		assertEquals("#Node-Context Markers", 1, context.getNodeContexts().get(36).getNodeMarkers().size());

		context = (DocumentContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());

		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 3, context.getNodeMarkers().size());
		assertEquals("#Node contexts", 38, context.getNodeContexts().size());

//		SchemaDocumentServiceImpl schemaDocumentService = new SchemaDocumentServiceImpl();
//		SchemaDocumentMarker schemaDocumentMarker = new SchemaDocumentMarker();
//		schemaDocumentService.getMarkers().add(schemaDocumentMarker);
//		
//		manager.add(schemaDocumentMarker);
//
//		context = (DocumentContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());
//		
//		assertFalse("Marker not added", context.getNodeMarkers().size() == 0);
//		assertTrue("No node contexts found", context.getNodeContexts().size() > 0);
//
//		manager.add(schemaDocumentService);
//
//		SchemaElementServiceImpl schemaElementService = new SchemaElementServiceImpl();
//		schemaElementService.getMarkers().add(schemaElementMarker);
//
//		manager.add(schemaElementService);
//		
//		SchemaAttributeServiceImpl schemaAttributeService = new SchemaAttributeServiceImpl();
//		schemaAttributeService.getMarkers().add(schemaAttributeMarker);
//
//		manager.add(schemaAttributeService);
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

	private static class SchemaElementMarker2 implements NodeMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.SchemaElementMarker2";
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
}
