package org.xngr.context;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.ImageIcon;

import junit.framework.TestCase;

import org.xngr.Action;
import org.xngr.DirectoryMarker;
import org.xngr.DirectoryService;
import org.xngr.Service;

public class DirectoryContextTest extends TestCase {
    public void testDirectoryMarkers() throws IOException, URISyntaxException {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		DirectoryContext context = (DirectoryContext)manager.getContext(new File(System.getProperty("user.home")).toURI());
		DirectoryContext context2 = (DirectoryContext)manager.getContext(new File(System.getProperty("java.io.tmpdir")).toURI());

		// add a node-marker
		TestDirectoryMarker testDirectoryMarker = new TestDirectoryMarker();
		TestDirectoryMarker2 testDirectoryMarker2 = new TestDirectoryMarker2();
		
		BaseDirectoryContextListener listener = new BaseDirectoryContextListener();
		context.addServiceContextListener(listener);

		manager.add(testDirectoryMarker);
		
		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Marker", testDirectoryMarker, listener.markerEvent.getMarker());
		assertEquals("Marker", context, listener.markerEvent.getContext());
		assertEquals("Marker", ServicesChangedEvent.Type.ADDED, listener.markerEvent.getType());

		assertEquals("#Markers added to manager", 1, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 1, context.getDirectoryMarkers().size());
		assertEquals("#Node Markers added to document-context", 1, context.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getDirectoryMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getMarkers().size());

		manager.add(testDirectoryMarker2);

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Marker", testDirectoryMarker2, listener.markerEvent.getMarker());
		assertEquals("Marker", context, listener.markerEvent.getContext());
		assertEquals("Marker", ServicesChangedEvent.Type.ADDED, listener.markerEvent.getType());

		assertEquals("#Markers added to manager", 2, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 2, context.getDirectoryMarkers().size());
		assertEquals("#Node Markers added to document-context", 2, context.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getDirectoryMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getMarkers().size());

		assertEquals("#Node Markers added to document-context", new File(System.getProperty("user.home")).toURI(), context.getURI());

		manager.remove(testDirectoryMarker);

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Marker", testDirectoryMarker, listener.markerEvent.getMarker());
		assertEquals("Marker", testDirectoryMarker, listener.markerEvent.getSource());
		assertEquals("Marker", context, listener.markerEvent.getContext());
		assertEquals("Marker", ServicesChangedEvent.Type.REMOVED, listener.markerEvent.getType());

		assertEquals("#Markers added to manager", 1, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 1, context.getDirectoryMarkers().size());
		assertEquals("#Node Markers added to document-context", 1, context.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getDirectoryMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getMarkers().size());
		
		assertEquals("#Node Markers added to document-context", new File(System.getProperty("user.home")).toURI(), context.getURI());

		context.removeServiceContextListener(listener);
		
		listener.markerEvent = null;

		manager.add(testDirectoryMarker);

		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);
		assertNull("Marker", listener.markerEvent);

		assertEquals("#Markers added to manager", 2, manager.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 2, context.getDirectoryMarkers().size());
		assertEquals("#Node Markers added to document-context", 2, context.getMarkers().size());
		assertEquals("#Document Markers added to document-context", 0, context2.getDirectoryMarkers().size());
		assertEquals("#Node Markers added to document-context", 0, context2.getMarkers().size());

		assertEquals("#Node Markers added to document-context", new File(System.getProperty("user.home")).toURI(), context.getURI());

		manager.remove(testDirectoryMarker);
    }

    public void testDirectoryServices() throws Exception {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		DirectoryContext context = (DirectoryContext)manager.getContext(new File(System.getProperty("user.home")).toURI());
		DirectoryContext context2 = (DirectoryContext)manager.getContext(new File(System.getProperty("java.io.tmpdir")).toURI());

		TestDirectoryServiceImpl testDirectoryService = new TestDirectoryServiceImpl();
		TestDirectoryMarker testDirectoryMarker = new TestDirectoryMarker();
		testDirectoryService.getMarkers().add(testDirectoryMarker);
		
		manager.add(testDirectoryMarker);

		BaseDirectoryContextListener listener = new BaseDirectoryContextListener();
		context.addServiceContextListener(listener);
		
		manager.add(testDirectoryService);

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Service", testDirectoryService, listener.serviceEvent.getService());
		assertEquals("Service", testDirectoryService, listener.serviceEvent.getSource());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.ADDED, listener.serviceEvent.getType());
		
		assertEquals("Service not added", 1, context.getDirectoryServices().size());
		assertEquals("Service not added", 1, context.getServices().size());
		assertEquals("Service added", 0, context2.getDirectoryServices().size());

		listener.serviceEvent = null;
		
		TestDirectoryServiceImpl2 testDirecotoryService2 = new TestDirectoryServiceImpl2();
		testDirecotoryService2.getMarkers().add(testDirectoryMarker);

		manager.add(testDirecotoryService2);
		
		context.open(testDirectoryService);
		
		assertEquals("executed", "TestDirectoryServiceImpl.open("+new File(System.getProperty("user.home")).toURI()+", {})", testDirectoryService.executed);
		
		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Test", "Test");

		context.open(testDirectoryService, map);

		assertEquals("executed", "TestDirectoryServiceImpl.open("+new File(System.getProperty("user.home")).toURI()+", {Test=Test})", testDirectoryService.executed);

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Service", testDirecotoryService2, listener.serviceEvent.getService());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.ADDED, listener.serviceEvent.getType());

		assertEquals("Service not added", 2, context.getDirectoryServices().size());
		assertEquals("Service not added", 2, context.getServices().size());
		assertEquals("Service added", 0, context2.getDirectoryServices().size());

		manager.remove(testDirectoryService);

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Service", testDirectoryService, listener.serviceEvent.getService());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.REMOVED, listener.serviceEvent.getType());

		assertEquals("Service not added", 1, context.getDirectoryServices().size());

		testDirectoryService.getMarkers().clear();
		manager.add(testDirectoryService);

		assertNull("Marker", listener.markerEvent);
		assertNull("Action", listener.actionEvent);
		assertEquals("Service", testDirectoryService, listener.serviceEvent.getService());
		assertEquals("Service", context, listener.serviceEvent.getContext());
		assertEquals("Service", ServicesChangedEvent.Type.ADDED, listener.serviceEvent.getType());

		assertEquals("Service not added", 2, context.getDirectoryServices().size());
		assertEquals("Service not added", 2, context.getServices().size());
		assertEquals("Service added", 1, context2.getDirectoryServices().size());
    }

    public void testDirectoryActions() throws Exception {
		ServiceContextManager manager = new ServiceContextManager();

		// get context marker
		DirectoryContext context = (DirectoryContext)manager.getContext(new File(System.getProperty("user.home")).toURI());

		TestDirectoryServiceImpl testDirectoryService = new TestDirectoryServiceImpl();
		TestDirectoryMarker testDirectoryMarker = new TestDirectoryMarker();
		testDirectoryService.getMarkers().add(testDirectoryMarker);
		
		manager.add(testDirectoryService);

		BaseDirectoryContextListener listener = new BaseDirectoryContextListener();
		context.addServiceContextListener(listener);

		DirectoryAction action = new DirectoryAction(testDirectoryService);

		manager.add(action);

		assertNull("Marker", listener.markerEvent);
		assertNull("Service", listener.serviceEvent);
		assertEquals("Action", action, listener.actionEvent.getAction());
		assertEquals("Action", action, listener.actionEvent.getSource());
		assertEquals("Action", context, listener.actionEvent.getContext());
		assertEquals("Action", ServicesChangedEvent.Type.ADDED, listener.actionEvent.getType());
		
		listener.actionEvent = null;
		
		manager.add(action);

		assertNull("Marker", listener.markerEvent);
		assertNull("Service", listener.serviceEvent);
		assertNull("Action", listener.actionEvent);

		assertEquals("Service not added", 1, context.getDirectoryServices().size());

		context.open(action);
		
		assertEquals("executed", "TestDirectoryServiceImpl.open("+new File(System.getProperty("user.home")).toURI()+", {})", testDirectoryService.executed);
		
		listener.actionEvent = null;

		manager.remove(action);

		assertNull("Marker", listener.markerEvent);
		assertNull("Service", listener.serviceEvent);
		assertEquals("Action", action, listener.actionEvent.getAction());
		assertEquals("Action", action, listener.actionEvent.getSource());
		assertEquals("Action", context, listener.actionEvent.getContext());
		assertEquals("Action", ServicesChangedEvent.Type.REMOVED, listener.actionEvent.getType());

		assertEquals("Service not added", 1, context.getDirectoryServices().size());
		
		manager.stop();
		manager.start();

		manager.dispose();
		
		assertEquals("#Markers added to manager", 0, manager.getMarkers().size());
		assertEquals("#Services added to manager", 0, manager.getServices().size());
    }

	private static class TestDirectoryServiceImpl implements DirectoryService {
		private List<DirectoryMarker> markers = null;
		public String executed = null;

		public TestDirectoryServiceImpl() {
			markers = new ArrayList<DirectoryMarker>();
		}
		
		@Override
		public List<DirectoryMarker> getMarkers() {
			return markers;
		}

		public boolean close() {
			return false;
		}

		public String getDescription() {
			return "Test Directory Viewer";
		}

		public ImageIcon getIcon() {
			return null;
		}

		public String getIdentifier() {
			return "org.xngr.service.TestDirectory";
		}

		public String getName() {
			return "Test Directory Viewer";
		}

		public void open(URI object, Map<String, String> arguments) {
			System.out.println("TestDirectoryServiceImpl.open("+object+")");
			executed = "TestDirectoryServiceImpl.open("+object+", "+arguments+")";
		}

		@Override
		public Map<String, Object> getProperties() {
			// TODO Auto-generated method stub
			return null;
		}
	}

	private static class TestDirectoryServiceImpl2 extends TestDirectoryServiceImpl {
		public String getDescription() {
			return "Test Directory Viewer 2";
		}

		public String getIdentifier() {
			return "org.xngr.service.TestDirectoryViewer2";
		}

		public String getName() {
			return "Test Directory Viewer 2";
		}

		public void open(URI object, Map<String, String> arguments) {
			System.out.println("TestDirectoryServiceImpl2.open("+object+")");
		}
	}

	private static class TestDirectoryMarker implements DirectoryMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.TestDirectoryMarker";
		}
		
		@Override
		public String getDescription(URI uri) {
			return "Test Directory marker desription";
		}

		@Override
		public Icon getIcon(URI uri) {
			return null;
		}

		@Override
		public String getName(URI uri) {
			return "Test Directory marker name";
		}

		@Override
		public String getDirectoryName() {
			String dir = System.getProperty("user.home");
			dir = dir.replace('\\', '/');
			System.out.println(dir.substring(dir.lastIndexOf("/")));
			return dir.substring(dir.lastIndexOf("/") + 1);
		}

		@Override
		public Map<String, Object> getProperties(URI uri) {
			// TODO Auto-generated method stub
			return null;
		}
	}

	private static class TestDirectoryMarker2 extends TestDirectoryMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.TestDirectoryMarker2";
		}
		
		@Override
		public String getDescription(URI uri) {
			return "Test Directory marker 2 desription";
		}

		@Override
		public String getName(URI uri) {
			return "Test Directory marker 2 name";
		}
	}

	private static class OtherDirectoryMarker implements DirectoryMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.OtherDirectoryMarker";
		}
		
		@Override
		public String getDescription(URI uri) {
			return "Other Directory marker desription";
		}

		@Override
		public Icon getIcon(URI uri) {
			return null;
		}

		@Override
		public String getName(URI uri) {
			return "Other Directory marker name";
		}

		@Override
		public String getDirectoryName() {
			String dir = System.getProperty("java.io.tmpdir");
			dir = dir.replace('\\', '/');
			return dir.substring(dir.lastIndexOf("/") + 1);
		}

		@Override
		public Map<String, Object> getProperties(URI uri) {
			// TODO Auto-generated method stub
			return null;
		}
	}

	private static class DirectoryAction implements Action {
		Service service = null;
		
		public DirectoryAction(Service service) {
			this.service = service;
		}
		
		@Override
		public String getIdentifier() {
			return "org.xngr.service.test.DirectoryAction";
		}
		
		@Override
		public Map<String, String> getArguments() {
			return new HashMap<String, String>();
		}

		@Override
		public String getDescription() {
			return "Directory Action";
		}

		@Override
		public Icon getIcon() {
			return null;
		}

		@Override
		public String getName() {
			return "Directory Action";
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

	private class BaseDirectoryContextListener implements ServiceContextListener {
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
