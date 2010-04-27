package org.xngr.context;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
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

import junit.framework.TestCase;

import org.bounce.xml.NamespaceContextMap;
import org.w3c.dom.Node;
import org.xngr.Action;
import org.xngr.DocumentMarker;
import org.xngr.DocumentService;
import org.xngr.FileMarker;
import org.xngr.FileService;
import org.xngr.NodeMarker;
import org.xngr.Service;

public class DocumentContextTest extends TestCase {	
	public void testNodeMarkers() throws IOException, URISyntaxException {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		DocumentContext context = (DocumentContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());

		BaseDocumentContextListener listener = new BaseDocumentContextListener();
		context.addDocumentContextListener(listener);

		SchemaAttributeMarker schemaAttributeMarker = new SchemaAttributeMarker();
		manager.add(schemaAttributeMarker);

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Marker", schemaAttributeMarker, listener.markerEvent.getMarker());
		assertEquals("Marker", context, listener.markerEvent.getContext());
		assertEquals("Marker", ServicesChangedEvent.Type.ADDED, listener.markerEvent.getType());

		assertEquals("#Markers added to manager", 1, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 1, context.getNodeMarkers().size());
		assertEquals("#Node contexts", 5, context.getNodeContexts().size());
		assertEquals("#Markers added to node-context", 1, context.getNodeContexts().get(4).getNodeMarkers().size());

		SchemaElementMarker schemaElementMarker = new SchemaElementMarker();
		manager.add(schemaElementMarker);
		
		listener.markerEvent = null;

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertNotNull("NodeContext", listener.nodeContextEvent.getNodeContext());
		assertEquals("NodeContext", context, listener.nodeContextEvent.getContext());
		assertEquals("NodeContext", ServicesChangedEvent.Type.ADDED, listener.nodeContextEvent.getType());
		assertNull("Marker", listener.markerEvent);

		assertEquals("#Markers added to manager", 2, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 2, context.getNodeMarkers().size());
		assertEquals("#Node contexts", 38, context.getNodeContexts().size());
		assertEquals("#Node-Context Markers", 1, context.getNodeContexts().get(4).getNodeMarkers().size());

		listener.markerEvent = null;

		manager.remove(schemaElementMarker);
		
		listener.markerEvent = null;

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertNotNull("NodeContext", listener.nodeContextEvent.getNodeContext());
		assertEquals("NodeContext", context, listener.nodeContextEvent.getContext());
		assertEquals("NodeContext", ServicesChangedEvent.Type.REMOVED, listener.nodeContextEvent.getType());
		assertNull("Marker", listener.markerEvent);

		assertEquals("#Markers added to manager", 1, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 1, context.getNodeMarkers().size());
		assertEquals("#Node contexts", 5, context.getNodeContexts().size());
		assertEquals("#Node-Context Markers", 1, context.getNodeContexts().get(4).getNodeMarkers().size());
		
		context.dispose();

		assertEquals("#Document Markers added to document-context", 0, context.getDocumentMarkers().size());
		assertEquals("#Services added to document-context", 0, context.getServices().size());
		assertEquals("#Services added to document-context", 0, context.getDocumentServices().size());
	}

    public void testDocumentMarkers() throws IOException, URISyntaxException {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		DocumentContext context = (DocumentContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());
		DocumentContext context2 = (DocumentContext)manager.getContext(getClass().getResource("/test.xml").toURI());

		// add a node-marker
		SchemaDocumentMarker schemaDocumentMarker = new SchemaDocumentMarker();
		SchemaDocumentMarker2 schemaDocumentMarker2 = new SchemaDocumentMarker2();
		
		BaseDocumentContextListener listener = new BaseDocumentContextListener();
		context.addDocumentContextListener(listener);

		manager.add(schemaDocumentMarker);
		
		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Marker", schemaDocumentMarker, listener.markerEvent.getMarker());
		assertEquals("Marker", context, listener.markerEvent.getContext());
		assertEquals("Marker", ServicesChangedEvent.Type.ADDED, listener.markerEvent.getType());

		assertEquals("#Markers added to manager", 1, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 1, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context.getNodeMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getNodeMarkers().size());

		manager.add(schemaDocumentMarker2);

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Marker", schemaDocumentMarker2, listener.markerEvent.getMarker());
		assertEquals("Marker", context, listener.markerEvent.getContext());
		assertEquals("Marker", ServicesChangedEvent.Type.ADDED, listener.markerEvent.getType());

		assertEquals("#Markers added to manager", 2, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 2, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context.getNodeMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getNodeMarkers().size());

		assertEquals("#Node Markers added to document-context", "Schema document marker name", context.getName());
		assertEquals("#Node Markers added to document-context", null, context.getIcon());
		assertEquals("#Node Markers added to document-context", "Schema document marker desription", context.getDescription());

		manager.remove(schemaDocumentMarker);

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Marker", schemaDocumentMarker, listener.markerEvent.getMarker());
		assertEquals("Marker", schemaDocumentMarker, listener.markerEvent.getSource());
		assertEquals("Marker", context, listener.markerEvent.getContext());
		assertEquals("Marker", ServicesChangedEvent.Type.REMOVED, listener.markerEvent.getType());

		assertEquals("#Markers added to manager", 1, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 1, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context.getNodeMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getNodeMarkers().size());
		
		assertEquals("#Node Markers added to document-context", "Schema document marker name", context.getName());
		assertEquals("#Node Markers added to document-context", null, context.getIcon());
		assertEquals("#Node Markers added to document-context", "Schema document marker desription", context.getDescription());

		context.removeDocumentContextListener(listener);
		
		listener.markerEvent = null;

		manager.add(schemaDocumentMarker);

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertNull("Marker", listener.markerEvent);

		assertEquals("#Markers added to manager", 2, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 2, context.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context.getNodeMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getDocumentMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getNodeMarkers().size());

		assertEquals("#Node Markers added to document-context", "Schema document marker name", context.getName());
		assertEquals("#Node Markers added to document-context", null, context.getIcon());
		assertEquals("#Node Markers added to document-context", "Schema document marker desription", context.getDescription());

		manager.remove(schemaDocumentMarker);
    }

    public void testDocumentServices() throws Exception {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		DocumentContext context = (DocumentContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());
		DocumentContext context2 = (DocumentContext)manager.getContext(getClass().getResource("/test.xml").toURI());

		SchemaDocumentServiceImpl schemaDocumentService = new SchemaDocumentServiceImpl();
		SchemaDocumentMarker schemaDocumentMarker = new SchemaDocumentMarker();
		schemaDocumentService.getMarkers().add(schemaDocumentMarker);
		
		manager.add(schemaDocumentMarker);

		BaseDocumentContextListener listener = new BaseDocumentContextListener();
		context.addDocumentContextListener(listener);
		
		manager.add(schemaDocumentService);

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Service", schemaDocumentService, listener.serviceEvent.getService());
		assertEquals("Service", schemaDocumentService, listener.serviceEvent.getSource());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.ADDED, listener.serviceEvent.getType());
		
		assertEquals("Service not added", 1, context.getDocumentServices().size());
		assertEquals("Service added", 0, context2.getDocumentServices().size());

		listener.serviceEvent = null;
		
		SchemaDocumentServiceImpl2 schemaDocumentService2 = new SchemaDocumentServiceImpl2();
		schemaDocumentService2.getMarkers().add(schemaDocumentMarker);

		manager.add(schemaDocumentService2);
		
		context.open(schemaDocumentService);
		
		assertEquals("executed", "schema.xsd, {})", schemaDocumentService.executed.substring(schemaDocumentService.executed.length() - 15));
		
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Test", "Test");

		context.open(schemaDocumentService, map);

		assertEquals("executed", "schema.xsd, {Test=Test})", schemaDocumentService.executed.substring(schemaDocumentService.executed.length() - 24));

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Service", schemaDocumentService2, listener.serviceEvent.getService());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.ADDED, listener.serviceEvent.getType());

		assertEquals("Service not added", 2, context.getDocumentServices().size());
		assertEquals("Service added", 0, context2.getDocumentServices().size());

		manager.remove(schemaDocumentService);

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Service", schemaDocumentService, listener.serviceEvent.getService());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.REMOVED, listener.serviceEvent.getType());

		assertEquals("Service not added", 1, context.getDocumentServices().size());
    }

    public void testFileServices() throws Exception {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		DocumentContext context = (DocumentContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());
		DocumentContext context2 = (DocumentContext)manager.getContext(getClass().getResource("/test.xml").toURI());

		SchemaDocumentServiceImpl schemaDocumentService = new SchemaDocumentServiceImpl();
		SchemaDocumentMarker schemaDocumentMarker = new SchemaDocumentMarker();
		schemaDocumentService.getMarkers().add(schemaDocumentMarker);
		
		manager.add(schemaDocumentService);

		SchemaFileServiceImpl schemaFileService = new SchemaFileServiceImpl();
		SchemaFileMarker schemaFileMarker = new SchemaFileMarker();
		schemaFileService.getMarkers().add(schemaFileMarker);

		BaseDocumentContextListener listener = new BaseDocumentContextListener();
		context.addDocumentContextListener(listener);
		
		manager.add(schemaFileService);

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Service", schemaFileService, listener.serviceEvent.getService());
		assertEquals("Service", schemaFileService, listener.serviceEvent.getSource());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.ADDED, listener.serviceEvent.getType());
		
		assertEquals("Service not added", 1, context.getDocumentServices().size());
		assertEquals("Service not added", 2, context.getServices().size());
		assertEquals("Service added", 0, context2.getDocumentServices().size());

		listener.serviceEvent = null;
		
		manager.remove(schemaFileService);
		
		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Service", schemaFileService, listener.serviceEvent.getService());
		assertEquals("Service", schemaFileService, listener.serviceEvent.getSource());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.REMOVED, listener.serviceEvent.getType());

		assertEquals("Service not added", 1, context.getDocumentServices().size());
		assertEquals("Service not added", 1, context.getServices().size());
		assertEquals("Service added", 0, context2.getDocumentServices().size());
    }

    public void testDocumentActions() throws Exception {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		DocumentContext context = (DocumentContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());

		SchemaDocumentServiceImpl schemaDocumentService = new SchemaDocumentServiceImpl();
		SchemaDocumentMarker schemaDocumentMarker = new SchemaDocumentMarker();
		schemaDocumentService.getMarkers().add(schemaDocumentMarker);
		
		manager.add(schemaDocumentService);

		BaseDocumentContextListener listener = new BaseDocumentContextListener();
		context.addDocumentContextListener(listener);

		SchemaAction action = new SchemaAction(schemaDocumentService);

		manager.add(action);

		assertNull("Marker", listener.markerEvent);
		assertNull("Service", listener.serviceEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Action", action, listener.actionEvent.getAction());
		assertEquals("Action", action, listener.actionEvent.getSource());
		assertEquals("Action", context, listener.actionEvent.getContext());
		assertEquals("Action", ServicesChangedEvent.Type.ADDED, listener.actionEvent.getType());
		
		assertEquals("Service not added", 1, context.getDocumentServices().size());

		context.open(action);
		
		assertEquals("Executed", "schema.xsd, {})", schemaDocumentService.executed.substring(schemaDocumentService.executed.length() - 15));
		
		listener.actionEvent = null;

		manager.remove(action);

		assertNull("Marker", listener.markerEvent);
		assertNull("Service", listener.serviceEvent);
		assertNull("NodeContext", listener.nodeContextEvent);
		assertEquals("Action", action, listener.actionEvent.getAction());
		assertEquals("Action", action, listener.actionEvent.getSource());
		assertEquals("Action", context, listener.actionEvent.getContext());
		assertEquals("Action", ServicesChangedEvent.Type.REMOVED, listener.actionEvent.getType());

		assertEquals("Service not added", 1, context.getDocumentServices().size());
    }

	private static class SchemaDocumentServiceImpl implements DocumentService {
		private List<DocumentMarker> markers = null;
		public String executed = null;

		public SchemaDocumentServiceImpl() {
			markers = new ArrayList<DocumentMarker>();
		}
		
		@Override
		public List<DocumentMarker> getMarkers() {
			return markers;
		}

		public boolean close() {
			return false;
		}

		public String getDescription() {
			return "Schema Document Viewer";
		}

		public ImageIcon getIcon() {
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
			executed = "SchemaDocumentServiceImpl.open("+object+", "+arguments+")";
		}

		@Override
		public Map<String, Object> getProperties() {
			// TODO Auto-generated method stub
			return null;
		}
	}

	private static class SchemaDocumentServiceImpl2 extends SchemaDocumentServiceImpl {
		public String getDescription() {
			return "Schema Document Viewer 2";
		}

		public String getIdentifier() {
			return "org.xngr.service.SchemaDocumentViewer2";
		}

		public String getName() {
			return "Schema Document Viewer 2";
		}

		public void open(URI object, Map<String, String> arguments) {
			System.out.println("SchemaDocumentServiceImpl2.open("+object+")");
		}
	}

	private static class SchemaFileServiceImpl implements FileService {
		private List<FileMarker> markers = null;
		public String executed = null;

		public SchemaFileServiceImpl() {
			markers = new ArrayList<FileMarker>();
		}
		
		public boolean close() {
			return false;
		}

		public String getDescription() {
			return "Schema File Viewer";
		}

		public ImageIcon getIcon() {
			return null;
		}

		public String getIdentifier() {
			return "org.xngr.service.SchemaFileViewer";
		}

		public String getName() {
			return "Schema File Viewer";
		}

		public void open(URI object, Map<String, String> arguments) {
			System.out.println("SchemaFileServiceImpl.open("+object+")");
			executed = "SchemaFileServiceImpl.open("+object+", "+arguments+")";
		}

		@Override
		public List<FileMarker> getMarkers() {
			return markers;
		}

		@Override
		public Map<String, Object> getProperties() {
			// TODO Auto-generated method stub
			return null;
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
			return "Schema document marker desription";
		}

		@Override
		public Icon getIcon(URI uri) {
			return null;
		}

		@Override
		public String getName(URI uri) {
			return "Schema document marker name";
		}

		@Override
		public Map<String, Object> getProperties(URI uri) {
			// TODO Auto-generated method stub
			return null;
		}
	}

	private static class SchemaFileMarker implements FileMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.SchemaFileMarker";
		}
		
		@Override
		public String getDescription(URI uri) {
			return "Schema file marker desription";
		}

		@Override
		public Icon getIcon(URI uri) {
			return null;
		}

		@Override
		public String getName(URI uri) {
			return "Schema file marker name";
		}

		@Override
		public String getFileExtension() {
			return "xsd";
		}

		@Override
		public Map<String, Object> getProperties(URI uri) {
			// TODO Auto-generated method stub
			return null;
		}
	}

	private static class SchemaDocumentMarker2 extends SchemaDocumentMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.SchemaDocumentMarker2";
		}
		
		@Override
		public String getDescription(URI uri) {
			// TODO Auto-generated method stub
			return "Schema document marker desription";
		}

		@Override
		public String getName(URI uri) {
			// TODO Auto-generated method stub
			return "Schema document marker name";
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

		@Override
		public Map<String, Object> getProperties(Node node) {
			// TODO Auto-generated method stub
			return null;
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

		@Override
		public Map<String, Object> getProperties(Node node) {
			// TODO Auto-generated method stub
			return null;
		}

	}
	
	private static class SchemaAction implements Action {
		Service service = null;
		
		public SchemaAction(Service service) {
			this.service = service;
		}
		
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.SchemaAction";
		}
		
		@Override
		public Map<String, String> getArguments() {
			return new HashMap<String, String>();
		}

		@Override
		public String getDescription() {
			return "Schema Action";
		}

		@Override
		public Icon getIcon() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public String getName() {
			return "Schema Action";
		}

		@Override
		public Map<String, Object> getProperties() {
			return new HashMap<String, Object>();
		}

		@Override
		public Service getService() {
			// TODO Auto-generated method stub
			return service;
		}
	}

	private class BaseDocumentContextListener implements DocumentContextListener {
		public ServicesChangedEvent serviceEvent = null;
		public MarkersChangedEvent markerEvent = null;
		public ActionsChangedEvent actionEvent = null;
		public NodeContextsChangedEvent nodeContextEvent = null;

		@Override
		public void nodeContextsChanged(NodeContextsChangedEvent event) {
			System.out.println("nodeContextsChanged("+event+")");
			nodeContextEvent = event;
			
		}

		@Override
		public void servicesChanged(ServicesChangedEvent event) {
			System.out.println("servicesChanged("+event+")");
			serviceEvent = event;
		}
		
		@Override
		public void markersChanged(MarkersChangedEvent event) {
			System.out.println("markersChanged("+event+")");
			markerEvent = event;
		}
		
		@Override
		public void actionsChanged(ActionsChangedEvent event) {
			System.out.println("actionsChanged("+event+")");
			actionEvent = event;
		}
	}
}
