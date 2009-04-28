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
import java.util.Dictionary;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import javax.xml.namespace.QName;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.osgi.framework.BundleContext;
import org.osgi.framework.Filter;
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
import org.xngr.DirectoryService;
import org.xngr.DocumentService;
import org.xngr.FileService;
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
	private List<Service> services = null;
	private List<Action> actions = null;
	private SAXParserFactory factory = null;
	private ServiceTracker serviceTracker = null;
	private ServiceTracker actionTracker = null;

	/**
	 * Initialises the service manager.
	 */
	public ServiceContextManager(BundleContext context) {
		this();

		System.out.println("ServiceContextManager("+context+")");
		this.context = context;

		try {
			serviceTracker = new ServiceTracker(context, context.createFilter("(|(objectClass=" + Service.class.getName() + ")(objectClass=" + DocumentService.class.getName() + ")(objectClass=" + NodeService.class.getName() + ")(objectClass=" + FileService.class.getName() + ")(objectClass=" + DirectoryService.class.getName() + ")(objectClass=" + URIService.class.getName() + "))"), new ServiceServiceTrackerCustomizer());
//			serviceTracker = new ServiceTracker(context, Service.class.getName(), new ServiceServiceTrackerCustomizer());
			serviceTracker.open();
		} catch (InvalidSyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if (serviceTracker.getServices() != null) {
			// set the initial services
			for (Object service : serviceTracker.getServices()) {
				add((Service) service);
			}
		}

		actionTracker = new ServiceTracker(context, Action.class.getName(), new ActionServiceTrackerCustomizer());
		actionTracker.open();

		if (actionTracker.getServices() != null) {
			// set the initial services
			for (Object service : actionTracker.getServices()) {
				add((Action) service);
			}
		}
	}

	protected ServiceContextManager() {
		factory = SAXParserFactory.newInstance();
		factory.setValidating(false);
		factory.setNamespaceAware(true);

		services = new ArrayList<Service>();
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

	List<Service> getServices() {
		return services;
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
		services.add(service);

		fireServicesChanged(service, ServicesChangedEvent.Type.SERVICE_ADDED);
	}

	/**
	 * Adds an action to the manager.
	 * 
	 * @param action
	 *            the to be added action.
	 */
	protected void add(Action action) {
		actions.add(action);

		fireActionsChanged(action, ActionsChangedEvent.Type.ACTION_ADDED);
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
		// Inform the service that it should close ...
		service.close();

		// Remove the service from the list.
		services.remove(service);

		fireServicesChanged((Service) service, ServicesChangedEvent.Type.SERVICE_REMOVED);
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
		// Remove the service from the list.
		actions.remove(action);

		fireActionsChanged(action, ActionsChangedEvent.Type.ACTION_REMOVED);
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
//		if (!uri.getScheme().equals(PROTOCOL_FILE)) {
//			return false;
//		}
//
//		return new File(uri.getPath()).isDirectory();
	}

	private static InputStream getInputStream(URI uri) throws IOException {
		if (uri.getScheme().equals("file")) {
			return new FileInputStream(uri.getPath());
		}
		
		return uri.toURL().openStream();
	}

	/**
	 * Called when information on the page has changed and buttons need to be
	 * enabled or disabled accordingly.
	 */
	protected void fireServicesChanged(Service source, ServicesChangedEvent.Type type) {
		for (ServiceContext context : contexts.keySet()) {
			context.servicesChanged(source, type);
		}
	}

	protected void fireActionsChanged(Action source, ActionsChangedEvent.Type type) {
		for (ServiceContext context : contexts.keySet()) {
			context.actionsChanged(source, type);
		}
	}

	private class ServiceServiceTrackerCustomizer implements ServiceTrackerCustomizer {
		public Object addingService(ServiceReference reference) {
			Service service = (Service) context.getService(reference);
			System.out.println("ServiceManager.addingService(" + reference.getBundle().getSymbolicName() + ") [" + service.getClass().getName() + "]");
			services.add(service);

			fireServicesChanged(service, ServicesChangedEvent.Type.SERVICE_ADDED);

			return service;
		}

		public void modifiedService(ServiceReference reference, Object service) {
			System.out.println("ServiceManager.modifiedService(" + reference.getBundle().getSymbolicName() + ", " + service.getClass().getName() + ")");

			fireServicesChanged((Service) service, ServicesChangedEvent.Type.SERVICE_CHANGED);
		}

		public void removedService(ServiceReference reference, Object service) {
			System.out.println("ServiceManager.removedService(" + reference.getBundle().getSymbolicName() + ", " + service.getClass().getName() + ")");
			((Service) service).close();
			services.remove((Service) service);

			fireServicesChanged((Service) service, ServicesChangedEvent.Type.SERVICE_REMOVED);
		}
	}

	private class ActionServiceTrackerCustomizer implements ServiceTrackerCustomizer {
		public Object addingService(ServiceReference reference) {
			Action action = (Action) context.getService(reference);

			System.out.println("ServiceManager.addingService(" + reference.getBundle().getSymbolicName() + ") [" + action.getClass().getName() + "]");
			actions.add(action);

			fireActionsChanged(action, ActionsChangedEvent.Type.ACTION_ADDED);

			return action;
		}

		public void modifiedService(ServiceReference reference, Object action) {
			fireActionsChanged((Action) action, ActionsChangedEvent.Type.ACTION_CHANGED);
		}

		public void removedService(ServiceReference reference, Object action) {
			System.out.println("ServiceManager.removedService(" + reference.getBundle().getSymbolicName() + ", " + action.getClass().getName() + ")");
			remove((Action) action);
			fireActionsChanged((Action) action, ActionsChangedEvent.Type.ACTION_REMOVED);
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
	
	private class InstanceOfFilter implements Filter {

		@Override
		public boolean match(ServiceReference servicereference) {
			System.out.println("InstanceOfFilter.match((ServiceReference)"+servicereference+")");
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public boolean match(Dictionary dictionary) {
			System.out.println("InstanceOfFilter.match((Dictionary)"+dictionary+")");
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public boolean matchCase(Dictionary dictionary) {
			System.out.println("InstanceOfFilter.matchCase((Dictionary)"+dictionary+")");
			return false;
		}
		
		public String toString() {
			System.out.println("InstanceOfFilter.toString()");
			return super.toString();
		}
		
		public boolean equals(Object object) {
			System.out.println("InstanceOfFilter.equals("+object+")");
			return super.equals(object);
		}
	}

}
