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

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import javax.xml.namespace.QName;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.osgi.framework.BundleContext;
import org.osgi.framework.InvalidSyntaxException;
import org.osgi.framework.ServiceReference;
import org.osgi.util.tracker.ServiceTracker;
import org.osgi.util.tracker.ServiceTrackerCustomizer;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLReader;
import org.xngr.Action;
import org.xngr.DirectoryMarker;
import org.xngr.DirectoryService;
import org.xngr.DocumentMarker;
import org.xngr.DocumentService;
import org.xngr.FileMarker;
import org.xngr.FileService;
import org.xngr.Marker;
import org.xngr.NodeMarker;
import org.xngr.NodeService;
import org.xngr.Service;
import org.xngr.URIService;

/**
 * Manages the association of services and actions with URIs and Nodes.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceContextManager {
	private static final Object DUMMY = new Object();

	private BundleContext context = null;
	private Map<ServiceContext, Object> contexts = null;
	private List<Marker> markers = null;
	private List<Service> services = null;
	private List<Action> actions = null;
	private SAXParserFactory factory = null;
	private ServiceTracker markerTracker = null;
	private ServiceTracker serviceTracker = null;
	private ServiceTracker actionTracker = null;

	/**
	 * Initialises the service manager.
	 */
	public ServiceContextManager(BundleContext context) {
		this();

		this.context = context;

		try {
			serviceTracker = new ServiceTracker(context, context.createFilter(createFilterString(new Class[] {Service.class, DocumentService.class, NodeService.class, FileService.class,  DirectoryService.class, URIService.class})), new ServiceServiceTrackerCustomizer());
			serviceTracker.open();
		} catch (InvalidSyntaxException e) {
			e.printStackTrace();
		}

		try {
			markerTracker = new ServiceTracker(context, context.createFilter(createFilterString(new Class[] {Marker.class, DocumentMarker.class, NodeMarker.class, FileMarker.class,  DirectoryMarker.class})), new MarkerServiceTrackerCustomizer());
			markerTracker.open();
		} catch (InvalidSyntaxException e) {
			e.printStackTrace();
		}

		actionTracker = new ServiceTracker(context, Action.class.getName(), new ActionServiceTrackerCustomizer());
		actionTracker.open();
	}

	protected ServiceContextManager() {
		factory = SAXParserFactory.newInstance();
		factory.setValidating(false);
		factory.setNamespaceAware(true);

		services = new ArrayList<Service>();
		markers = new ArrayList<Marker>();
		actions = new ArrayList<Action>();
		contexts = new WeakHashMap<ServiceContext, Object>();
	}

	List<Action> getActions(Service service) {
		List<Action> serviceActions = new ArrayList<Action>();

		for (Action action : actions) {
			if (action.getService() == service) {
				serviceActions.add(action);
			}
		}

		return serviceActions;
	}

	List<Service> getServices(Marker marker) {
		List<Service> markerServices = new ArrayList<Service>();

		for (Service service : services) {
			for (Marker mark : getMarkers(service)) {
				if (mark.getIdentifier().equals(marker.getIdentifier())) {
					markerServices.add(service);
					break;
				}
			}
		}

		return markerServices;
	}

	List<Service> getServices() {
		return services;
	}

	List<Marker> getMarkers() {
		return markers;
	}

	void addContext(ServiceContext context) {
		contexts.put(context, DUMMY);
	}

	void removeContext(ServiceContext context) {
		contexts.remove(context);
	}

	/**
	 * Adds a service to the manager.
	 * 
	 * @param service
	 *            the to be added service.
	 */
	protected void add(Service service) {
		for (Service serv : services) {
			if (serv.getIdentifier().equals(service.getIdentifier())) {
				System.out.println("Service with identifier: " + serv.getIdentifier() + " already added.");
				return;
			}
		}

		System.out.println("ServiceContextManager ADDING Service (" + service.getClass().getName() + ")");

		services.add(service);

		fireServicesChanged(service, ServicesChangedEvent.Type.ADDED);
	}

	/**
	 * Adds an action to the manager.
	 * 
	 * @param action
	 *            the to be added action.
	 */
	protected void add(Action action) {
		for (Action act : actions) {
			if (act.getIdentifier().equals(action.getIdentifier())) {
				System.out.println("Action with identifier: " + act.getIdentifier() + " already added.");
				return;
			}
		}

		System.out.println("ServiceContextManager ADDING Action (" + action.getClass().getName() + ")");

		actions.add(action);

		fireActionsChanged(action, ActionsChangedEvent.Type.ADDED);
	}

	/**
	 * Adds a marker to the manager.
	 * 
	 * @param marker
	 *            the to be added marker.
	 */
	protected void add(Marker marker) {
		for (Marker mark : markers) {
			if (mark.getIdentifier().equals(marker.getIdentifier())) {
				System.out.println("Marker with identifier: " + mark.getIdentifier() + " already added.");
				return;
			}
		}
		
		System.out.println("ServiceContextManager ADDING Marker (" + marker.getClass().getName() + ")");

		markers.add(marker);

		fireMarkersChanged(marker, MarkersChangedEvent.Type.ADDED);
	}

	/**
	 * Calls close on the service and removes it from the manager. Only use this
	 * to remove services which have not been registered using the OSGI
	 * bundle-context.
	 * 
	 * @param service
	 *            the service to be removed from the manager.
	 */
	protected void remove(Service service) {
		System.out.println("ServiceContextManager Service (" + service.getClass().getName() + ") REMOVED");

		// Inform the service that it should close ...
		service.close();
		services.remove(service);

		fireServicesChanged(service, ServicesChangedEvent.Type.REMOVED);
	}

	/**
	 * Calls close on the service and removes it from the manager. Only use this
	 * to remove services which have not been registered using the OSGI
	 * bundle-context.
	 * 
	 * @param service
	 *            the service to be removed from the manager.
	 */
	protected void remove(Action action) {
		System.out.println("ServiceContextManager Action (" + action.getClass().getName() + ") REMOVED");

		// Remove the service from the list.
		actions.remove(action);

		fireActionsChanged(action, ServicesChangedEvent.Type.REMOVED);
	}

	/**
	 * Removes a marker from the manager.
	 * 
	 * @param marker
	 *            the to be removed marker.
	 */
	protected void remove(Marker marker) {
		System.out.println("ServiceContextManager Marker (" + marker.getClass().getName() + ") REMOVED");

		markers.remove(marker);

		fireMarkersChanged(marker, MarkersChangedEvent.Type.REMOVED);
	}

	/**
	 * @param uri
	 *            the uri to find the service-context for, cannot be null.
	 * @return a service-context (directory-context, document-context,
	 *         file-context) providing the services and actions mapped for the
	 *         URI and stream.
	 * @throws IOException
	 *             when no stream can be opened (or closed) for the URI.
	 */
	public ServiceContext getContext(URI uri) throws IOException {
		if (isDirectory(uri)) {
			return getDirectoryContext(uri);
		} else {
			InputStream stream = getInputStream(uri);
			QName rootElementName = null;

			try {
				rootElementName = getRootElementName(stream, uri);
			} catch (IOException e) {
				// the document is not an xml document
			} finally {
				stream.close();
			}

			if (rootElementName != null) {
				return getDocumentContext(uri, rootElementName);
			}
		}

		return getFileContext(uri);
	}

	/**
	 * Stops the tracking of Services and Actions.
	 */
	public void stop() {
		if (serviceTracker != null) {
			serviceTracker.close();
			actionTracker.close();
		}
	}

	/**
	 * Starts the tracking of Services and Actions, only needs to be used after
	 * a stop() has been called.
	 */
	public void start() {
		if (serviceTracker != null) {
			serviceTracker.open();
			actionTracker.open();
		}
	}

	/**
	 * Releases all the resources.
	 */
	public void dispose() {
		contexts.clear();

		stop();

		services.clear();
		actions.clear();
	}

	/**
	 * Called when services have been changed.
	 * 
	 * @param source the changed service
	 * @param type the type of change, ADDED, REMOVED or CHANGED.
	 */
	protected void fireServicesChanged(Service source, ServicesChangedEvent.Type type) {
		for (ServiceContext context : contexts.keySet()) {
			context.servicesChanged(source, type);
		}
	}

	/**
	 * Called when markers have been changed.
	 * 
	 * @param source the changed marker
	 * @param type the type of change, ADDED, REMOVED or CHANGED.
	 */
	protected void fireMarkersChanged(Marker source, MarkersChangedEvent.Type type) {
		for (ServiceContext context : contexts.keySet()) {
			context.markersChanged(source, type);
		}
	}

	/**
	 * Called when actions have been changed.
	 * 
	 * @param source the changed action
	 * @param type the type of change, ADDED, REMOVED or CHANGED.
	 */
	protected void fireActionsChanged(Action source, ActionsChangedEvent.Type type) {
		for (ServiceContext context : contexts.keySet()) {
			context.actionsChanged(source, type);
		}
	}

	private DocumentContext getDocumentContext(URI uri, QName rootElementName) {
		return new DocumentContext(this, uri, rootElementName);
	}

	private FileContext getFileContext(URI uri) {
		return new FileContext(this, uri);
	}

	private DirectoryContext getDirectoryContext(URI uri) {
		return new DirectoryContext(this, uri);
	}

	private QName getRootElementName(InputStream stream, URI uri) throws IOException {
		BufferedInputStream bufferedStream = new BufferedInputStream(stream);
		bufferedStream.mark(32);

		if (isXML(bufferedStream)) {
			bufferedStream.reset();
			RootElementNameContentHandler handler = new RootElementNameContentHandler();

			try {
				SAXParser parser = factory.newSAXParser();
				XMLReader reader = parser.getXMLReader();

				reader.setContentHandler(handler);
				reader.setEntityResolver(new EntityResolver() {
					public InputSource resolveEntity(String s, String s1) throws SAXException, IOException {
						return new InputSource(new StringReader(""));
					}
				});
				reader.setErrorHandler(new SimpleErrorHandler());

				InputSource source = new InputSource(bufferedStream);
				source.setSystemId(uri.toString());

				reader.parse(source);
			} catch (RootElementFoundException e) {
				return handler.getRootElementName();
			} catch (ParserConfigurationException e) {
			} catch (SAXException e) {
			} catch (IOException e) {
			}
		}

		return null;
	}

	private boolean isXML(InputStream stream) throws IOException {
		int ch = stream.read();

		while (Character.isWhitespace(ch)) {
			ch = (char) stream.read();
		}

		return ((char) ch) == '<';
	}

	private static boolean isDirectory(URI uri) {
		return uri.getPath().endsWith("/");
		// if (!uri.getScheme().equals(PROTOCOL_FILE)) {
		// return false;
		// }
		//
		// return new File(uri.getPath()).isDirectory();
	}

	private static InputStream getInputStream(URI uri) throws IOException {
		if (uri.getScheme().equals("file")) {
			return new FileInputStream(uri.getPath());
		}

		return uri.toURL().openStream();
	}

	private class ServiceServiceTrackerCustomizer implements ServiceTrackerCustomizer {
		public Object addingService(ServiceReference reference) {
			Service service = (Service) context.getService(reference);
			
			add(service);

			return service;
		}

		public void modifiedService(ServiceReference reference, Object service) {
			System.out.println("ServiceContextManager Service (" + service.getClass().getName() + ") MODIFIED");

			fireServicesChanged((Service) service, ServicesChangedEvent.Type.CHANGED);
		}

		public void removedService(ServiceReference reference, Object service) {
			remove((Service)service);
		}
	}

	private class MarkerServiceTrackerCustomizer implements ServiceTrackerCustomizer {
		public Object addingService(ServiceReference reference) {
			Marker marker = (Marker)context.getService(reference);
			
			add(marker);

			return marker;
		}

		public void modifiedService(ServiceReference reference, Object marker) {
			System.out.println("ServiceContextManager Marker (" + marker.getClass().getName() + ") MODIFIED");

			fireMarkersChanged((Marker)marker, MarkersChangedEvent.Type.CHANGED);
		}

		public void removedService(ServiceReference reference, Object marker) {
			remove((Marker) marker);
		}
	}

	private class ActionServiceTrackerCustomizer implements ServiceTrackerCustomizer {
		public Object addingService(ServiceReference reference) {
			Action action = (Action) context.getService(reference);

			add(action);
			
			return action;
		}

		public void modifiedService(ServiceReference reference, Object action) {
			System.out.println("ServiceContextManager Action (" + action.getClass().getName() + ") MODIFIED");

			fireActionsChanged((Action) action, ActionsChangedEvent.Type.CHANGED);
		}

		public void removedService(ServiceReference reference, Object action) {
			remove((Action) action);
		}
	}

	private class RootElementNameContentHandler implements ContentHandler {
		private QName rootElementName = null;

		public void characters(char[] ch, int start, int length) throws SAXException {
		}

		public void endDocument() throws SAXException {
		}

		public void endElement(String uri, String localName, String qName) throws SAXException {
		}

		public void endPrefixMapping(String prefix) throws SAXException {
		}

		public void ignorableWhitespace(char[] ch, int start, int length) throws SAXException {
		}

		public void processingInstruction(String target, String data) throws SAXException {
		}

		public void setDocumentLocator(Locator locator) {
		}

		public void skippedEntity(String name) throws SAXException {
		}

		public void startDocument() throws SAXException {
		}

		public void startElement(String uri, String localName, String qName, Attributes atts) throws SAXException {
			rootElementName = new QName(uri, localName);
			throw new RootElementFoundException();
		}

		public void startPrefixMapping(String prefix, String uri) throws SAXException {
		}

		public QName getRootElementName() {
			return rootElementName;
		}
	}

	public class RootElementFoundException extends SAXException {
		private static final long serialVersionUID = -485347883939928825L;

		public RootElementFoundException() {
			super("Root Element Found");
		}
	}

	public class SimpleErrorHandler implements ErrorHandler {
		public void warning(SAXParseException e) throws SAXException {
			throw e;
		}

		public void error(SAXParseException e) throws SAXException {
			throw e;
		}

		public void fatalError(SAXParseException e) throws SAXException {
			throw e;
		}
	}
	
	@SuppressWarnings("unchecked")
	private static String createFilterString(Class[] classes) {
		StringBuilder builder = new StringBuilder("(|");
		 for (Class clazz : classes) {
			 builder.append("(objectClass=");
			 builder.append(clazz.getName());
			 builder.append(")");
		 }
		 
		 builder.append(")");
		 
		 return builder.toString(); 
	}
	
	private static List<Marker> getMarkers(Service service) {
		List<Marker> result = null;
		
		if (service instanceof FileService) {
			result = new ArrayList<Marker>(((FileService)service).getMarkers());
		} else if (service instanceof DocumentService) {
			result = new ArrayList<Marker>(((DocumentService)service).getMarkers());
		} else if (service instanceof NodeService) {
			result = new ArrayList<Marker>(((NodeService)service).getMarkers());
		} else if (service instanceof DirectoryService) {
			result = new ArrayList<Marker>(((DirectoryService)service).getMarkers());
		}
		
		return result;
	}
}
