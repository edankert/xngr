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
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xngr.Action;
import org.xngr.DocumentMarker;
import org.xngr.DocumentService;
import org.xngr.FileMarker;
import org.xngr.FileService;
import org.xngr.NodeMarker;
import org.xngr.NodeService;
import org.xngr.Service;

public class FileContextTest extends TestCase {	
    public void testFileMarkers() throws IOException, URISyntaxException {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		FileContext context = (FileContext)manager.getContext(getClass().getResource("/test.txt").toURI());
		FileContext context2 = (FileContext)manager.getContext(getClass().getResource("/schema.xsd").toURI());

		// add a node-marker
		TextFileMarker textFileMarker = new TextFileMarker();
		TextFileMarker2 textFileMarker2 = new TextFileMarker2();
		
		BaseFileContextListener listener = new BaseFileContextListener();
		context.addServiceContextListener(listener);

		manager.add(textFileMarker);
		
		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Marker", textFileMarker, listener.markerEvent.getMarker());
		assertEquals("Marker", context, listener.markerEvent.getContext());
		assertEquals("Marker", ServicesChangedEvent.Type.ADDED, listener.markerEvent.getType());

		assertEquals("#Markers added to manager", 1, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 1, context.getFileMarkers().size());
		assertEquals("#Node Markers added to document-context", 1, context.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getFileMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getMarkers().size());

		manager.add(textFileMarker2);

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Marker", textFileMarker2, listener.markerEvent.getMarker());
		assertEquals("Marker", context, listener.markerEvent.getContext());
		assertEquals("Marker", ServicesChangedEvent.Type.ADDED, listener.markerEvent.getType());

		assertEquals("#Markers added to manager", 2, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 2, context.getFileMarkers().size());
		assertEquals("#Node Markers added to document-context", 2, context.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getFileMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getMarkers().size());

		assertEquals("#Node Markers added to document-context", "Text file marker name", context.getName());
		assertEquals("#Node Markers added to document-context", null, context.getIcon());
		assertEquals("#Node Markers added to document-context", "Text file marker desription", context.getDescription());

		manager.remove(textFileMarker);

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Marker", textFileMarker, listener.markerEvent.getMarker());
		assertEquals("Marker", textFileMarker, listener.markerEvent.getSource());
		assertEquals("Marker", context, listener.markerEvent.getContext());
		assertEquals("Marker", ServicesChangedEvent.Type.REMOVED, listener.markerEvent.getType());

		assertEquals("#Markers added to manager", 1, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 1, context.getFileMarkers().size());
		assertEquals("#Node Markers added to document-context", 1, context.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getFileMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getMarkers().size());
		
		assertEquals("#Node Markers added to document-context", "Text file marker 2 name", context.getName());
		assertEquals("#Node Markers added to document-context", null, context.getIcon());
		assertEquals("#Node Markers added to document-context", "Text file marker 2 desription", context.getDescription());

		context.removeServiceContextListener(listener);
		
		listener.markerEvent = null;

		manager.add(textFileMarker);

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("Marker", listener.markerEvent);

		assertEquals("#Markers added to manager", 2, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 2, context.getFileMarkers().size());
		assertEquals("#Node Markers added to document-context", 2, context.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getFileMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getMarkers().size());

		assertEquals("#Node Markers added to document-context", "Text file marker 2 name", context.getName());
		assertEquals("#Node Markers added to document-context", null, context.getIcon());
		assertEquals("#Node Markers added to document-context", "Text file marker 2 desription", context.getDescription());

		manager.remove(textFileMarker);
    }

    public void testFileServices() throws Exception {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		FileContext context = (FileContext)manager.getContext(getClass().getResource("/test.txt").toURI());
		FileContext context2 = (FileContext)manager.getContext(getClass().getResource("/test.xml").toURI());

		TextFileServiceImpl textFileService = new TextFileServiceImpl();
		TextFileMarker textFileMarker = new TextFileMarker();
		textFileService.getMarkers().add(textFileMarker);
		
		manager.add(textFileMarker);

		BaseFileContextListener listener = new BaseFileContextListener();
		context.addServiceContextListener(listener);
		
		manager.add(textFileService);

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Service", textFileService, listener.serviceEvent.getService());
		assertEquals("Service", textFileService, listener.serviceEvent.getSource());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.ADDED, listener.serviceEvent.getType());
		
		assertEquals("Service not added", 1, context.getFileServices().size());
		assertEquals("Service not added", 1, context.getServices().size());
		assertEquals("Service added", 0, context2.getFileServices().size());

		listener.serviceEvent = null;
		
		TextFileServiceImpl2 textFileService2 = new TextFileServiceImpl2();
		textFileService2.getMarkers().add(textFileMarker);

		manager.add(textFileService2);
		
		context.open(textFileService);
		
		assertEquals("executed", "test.txt, {})", textFileService.executed.substring(textFileService.executed.length() - 13));
		
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Test", "Test");

		context.open(textFileService, map);

		assertEquals("executed", "test.txt, {Test=Test})", textFileService.executed.substring(textFileService.executed.length() - 22));

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Service", textFileService2, listener.serviceEvent.getService());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.ADDED, listener.serviceEvent.getType());

		assertEquals("Service not added", 2, context.getFileServices().size());
		assertEquals("Service not added", 2, context.getServices().size());
		assertEquals("Service added", 0, context2.getFileServices().size());

		manager.remove(textFileService);

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Service", textFileService, listener.serviceEvent.getService());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.REMOVED, listener.serviceEvent.getType());

		assertEquals("Service not added", 1, context.getFileServices().size());

		textFileService.getMarkers().clear();
		manager.add(textFileService);

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Service", textFileService, listener.serviceEvent.getService());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.ADDED, listener.serviceEvent.getType());

		assertEquals("Service not added", 2, context.getFileServices().size());
		assertEquals("Service not added", 2, context.getServices().size());
		assertEquals("Service added", 1, context2.getFileServices().size());
    }

    public void testDocumentActions() throws Exception {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		FileContext context = (FileContext)manager.getContext(getClass().getResource("/test.txt").toURI());

		TextFileServiceImpl textFileService = new TextFileServiceImpl();
		TextFileMarker textFileMarker = new TextFileMarker();
		textFileService.getMarkers().add(textFileMarker);
		
		manager.add(textFileService);

		BaseFileContextListener listener = new BaseFileContextListener();
		context.addServiceContextListener(listener);

		TextAction action = new TextAction(textFileService);

		manager.add(action);

		assertNull("Marker", listener.markerEvent);
		assertNull("Service", listener.serviceEvent);
		assertEquals("Action", action, listener.actionEvent.getAction());
		assertEquals("Action", action, listener.actionEvent.getSource());
		assertEquals("Action", context, listener.actionEvent.getContext());
		assertEquals("Action", ServicesChangedEvent.Type.ADDED, listener.actionEvent.getType());
		
		assertEquals("Service not added", 1, context.getFileServices().size());

		context.open(action);
		
		assertEquals("Executed", "test.txt, {})", textFileService.executed.substring(textFileService.executed.length() - 13));
		
		listener.actionEvent = null;

		manager.remove(action);

		assertNull("Marker", listener.markerEvent);
		assertNull("Service", listener.serviceEvent);
		assertEquals("Action", action, listener.actionEvent.getAction());
		assertEquals("Action", action, listener.actionEvent.getSource());
		assertEquals("Action", context, listener.actionEvent.getContext());
		assertEquals("Action", ServicesChangedEvent.Type.REMOVED, listener.actionEvent.getType());

		assertEquals("Service not added", 1, context.getFileServices().size());
    }

	private static class TextFileServiceImpl implements FileService {
		private List<FileMarker> markers = null;
		public String executed = null;

		public TextFileServiceImpl() {
			markers = new ArrayList<FileMarker>();
		}
		
		@Override
		public List<FileMarker> getMarkers() {
			return markers;
		}

		public boolean close() {
			return false;
		}

		public String getDescription() {
			return "Text File Viewer";
		}

		public ImageIcon getIcon() {
			return null;
		}

		public String getIdentifier() {
			return "org.xngr.service.TextFileViewer";
		}

		public String getName() {
			return "Text File Viewer";
		}

		public void open(URI object, Map<String, String> arguments) {
			System.out.println("TxtFileServiceImpl.open("+object+")");
			executed = "TxtFileServiceImpl.open("+object+", "+arguments+")";
		}
	}

	private static class TextFileServiceImpl2 extends TextFileServiceImpl {
		public String getDescription() {
			return "Text File Viewer 2";
		}

		public String getIdentifier() {
			return "org.xngr.service.TextFileViewer2";
		}

		public String getName() {
			return "Text File Viewer 2";
		}

		public void open(URI object, Map<String, String> arguments) {
			System.out.println("TextFileServiceImpl2.open("+object+")");
		}
	}

	private static class TextFileMarker implements FileMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.TextFileMarker";
		}
		
		@Override
		public String getDescription(URI uri) {
			return "Text file marker desription";
		}

		@Override
		public Icon getIcon(URI uri) {
			return null;
		}

		@Override
		public String getName(URI uri) {
			return "Text file marker name";
		}

		@Override
		public String getFileExtension() {
			return "txt";
		}
	}

	private static class TextFileMarker2 extends TextFileMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.TextFileMarker2";
		}
		
		@Override
		public String getDescription(URI uri) {
			return "Text file marker 2 desription";
		}

		@Override
		public String getName(URI uri) {
			return "Text file marker 2 name";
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
	}

	private static class TextAction implements Action {
		Service service = null;
		
		public TextAction(Service service) {
			this.service = service;
		}
		
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.TextAction";
		}
		
		@Override
		public Map<String, String> getArguments() {
			return new HashMap<String, String>();
		}

		@Override
		public String getDescription() {
			return "Text Action";
		}

		@Override
		public Icon getIcon() {
			return null;
		}

		@Override
		public String getName() {
			return "Text Action";
		}

		@Override
		public Map<String, Object> getProperties() {
			return new HashMap<String, Object>();
		}

		@Override
		public Service getService() {
			return service;
		}
	}

	private class BaseFileContextListener implements ServiceContextListener {
		public ServicesChangedEvent serviceEvent = null;
		public MarkersChangedEvent markerEvent = null;
		public ActionsChangedEvent actionEvent = null;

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
