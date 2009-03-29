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
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import javax.xml.namespace.QName;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.apache.commons.io.filefilter.WildcardFileFilter;
import org.bounce.util.URIUtils;
import org.osgi.framework.BundleContext;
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

		this.context = context;

		serviceTracker = new ServiceTracker(context, Service.class.getName(), new ServiceServiceTrackerCustomizer());

		if (serviceTracker.getServices() != null) {
			// set the initial services
			for (Object service : serviceTracker.getServices()) {
				add((Service) service);
			}
		}

		actionTracker = new ServiceTracker(context, Action.class.getName(), new ActionServiceTrackerCustomizer());

		if (actionTracker.getServices() != null) {
			// set the initial services
			for (Object service : actionTracker.getServices()) {
				add((Action) service);
			}
		}
	}

	public ServiceContextManager() {
		factory = SAXParserFactory.newInstance();
		factory.setValidating(false);
		factory.setNamespaceAware(true);

		services = new ArrayList<Service>();
		actions = new ArrayList<Action>();
		contexts = Collections.synchronizedMap(new WeakHashMap<ServiceContext, Object>());;
	}

	/**
	 * Returns the actions for the provided service.
	 * 
	 * @param service
	 *            the service to get actions for.
	 * 
	 * @return List of actions found for the service.
	 */
	List<Action> getActions(Service service) {
		List<Action> serviceActions = new ArrayList<Action>();

		for (Action action : actions) {
			if (action.getService() == service) {
				serviceActions.add(action);
			}
		}

		return serviceActions;
	}

	/**
	 * Adds a service-context to the manager.
	 * 
	 * @param context
	 *            the to be added context.
	 */
	void addContext(ServiceContext context) {
		contexts.put(context, DUMMY);
	}

	/**
	 * Removes a service-context from the manager.
	 * 
	 * @param context
	 *            the to be removed contexts.
	 */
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

		fireServicesChanged((Service)service, ServicesChangedEvent.Type.SERVICE_REMOVED);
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
	 *            the uri to find the service-context for.
	 * @return a service-context providing the services mapped for the URI.
	 */
	public ServiceContext getContext(URI uri) {
		if (uri.getPath().endsWith("/")) {
			return getDirectoryContext(uri);
		} else {
			QName rootElementName = null;

			try {
				rootElementName = getRootElementName(uri);
			} catch (IOException e) {
				// the document is not an xml document
			}

			if (rootElementName != null) {
				return getDocumentContext(uri);
			}
		}

		return getFileContext(uri);
	}

	/**
	 * @param uri
	 *            the uri to find the document-context for.
	 * @return a document-context providing the services mapped for the XML
	 *         Document.
	 */
	private DocumentContext getDocumentContext(URI uri) {
		QName rootElementName = null;

		try {
			rootElementName = getRootElementName(uri);
		} catch (IOException e) {
		}

		if (rootElementName != null) {
			DocumentContext context = new DocumentContext(this, uri, rootElementName);

			for (Service service : services) {
				if (service instanceof DocumentService && isServiceDocument((DocumentService) service, rootElementName)) {
					context.getDocumentServices().add((DocumentService) service);
				} else if (service instanceof NodeService && isServiceDocument((NodeService) service, rootElementName)) {
					context.getNodeServices().add((NodeService) service);
				}
			}

			if (context.getDocumentServices().size() > 0 || context.getNodeServices().size() > 0) {
				addFileServices(uri, context);
				return context;
			}
		}

		return null;
	}

	private FileContext addFileServices(URI uri, DocumentContext context) {
		for (Service service : services) {
			if (service instanceof FileService && isServiceFile((FileService) service, uri)) {
				context.getFileServices().add((FileService) service);
				context.getActions().addAll(getActions(service));
			}
		}

		return context;
	}

	private FileContext getFileContext(URI uri) {
		FileContext context = new FileContext(this, uri);

		for (Service service : services) {
			if (service instanceof FileService && isServiceFile((FileService) service, uri)) {
				context.getFileServices().add((FileService) service);
				context.getActions().addAll(getActions(service));
			}
		}

		if (context.getFileServices().size() > 0 || context.getFileServices().size() > 0) {
			return context;
		}

		return null;
	}

	private DirectoryContext getDirectoryContext(URI uri) {
		DirectoryContext context = new DirectoryContext(this, uri);

		for (Service service : services) {
			if (service instanceof DirectoryContext) {
				context.getDirectoryServices().add((DirectoryService) service);
				context.getActions().addAll(getActions(service));
			}
		}

		if (context.getDirectoryServices().size() > 0 || context.getDirectoryServices().size() > 0) {
			return context;
		}

		return null;
	}

	static boolean isServiceDocument(DocumentService service, QName name) {
		return isServiceDocument(((DocumentService) service).getRootElementNames(), name);
	}

	static boolean isServiceDocument(NodeService service, QName name) {
		return isServiceDocument(((NodeService) service).getRootElementNames(), name);
	}

	private static boolean isServiceDocument(List<QName> qnames, QName name) {
		if (qnames != null) {
			for (QName rootName : qnames) {
				if (name.getLocalPart().equals(rootName.getLocalPart()) && equals(name.getNamespaceURI(), rootName.getNamespaceURI())) {
					return true;
				}
			}

			return false;
		}

		return true;
	}

	static boolean isServiceFile(FileService service, URI uri) {
		return isServiceFile(((FileService) service).getExtensions(), uri);
	}

	private static boolean isServiceFile(List<String> extensions, URI uri) {
		if (extensions != null) {
			WildcardFileFilter filter = new WildcardFileFilter(extensions);

			return filter.accept(URIUtils.toFile(uri));
		}

		return true;
	}

	public static boolean equals(String value1, String value2) {
		if (value1 == null && value2 == null) {
			return true;
		} else if (value1 == null || value2 == null) {
			return false;
		}

		return value1.equals(value2);

	}

	private QName getRootElementName(URI uri) throws IOException {
		if (isXML(uri)) {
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
				reader.parse(new InputSource(uri.toString()));
			} catch (RootElementFoundException e) {
				return handler.getRootElementName();
			} catch (ParserConfigurationException e) {
			} catch (SAXException e) {
			} catch (IOException e) {
			}
		}

		return null;
	}

	private boolean isXML(URI uri) throws IOException {
		InputStream stream = new BufferedInputStream(new FileInputStream(new File(uri)));

		int ch = stream.read();

		while (Character.isWhitespace(ch)) {
			ch = (char) stream.read();
		}

		return ((char) ch) == '<';
	}

	/**
	 * Called when information on the page has changed and buttons need to be
	 * enabled or disabled accordingly.
	 */
	protected synchronized void fireServicesChanged(Service source, ServicesChangedEvent.Type type) {
		for (ServiceContext context : contexts.keySet()) {
			context.servicesChanged(source, type);
		}
	}

	protected synchronized void fireActionsChanged(Action source, ActionsChangedEvent.Type type) {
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

			fireServicesChanged((Service)service, ServicesChangedEvent.Type.SERVICE_CHANGED);
		}

		public void removedService(ServiceReference reference, Object service) {
			System.out.println("ServiceManager.removedService(" + reference.getBundle().getSymbolicName() + ", " + service.getClass().getName() + ")");
			((Service)service).close();
			services.remove((Service) service);

			fireServicesChanged((Service)service, ServicesChangedEvent.Type.SERVICE_REMOVED);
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
			fireActionsChanged((Action)action, ActionsChangedEvent.Type.ACTION_CHANGED);
		}

		public void removedService(ServiceReference reference, Object action) {
			System.out.println("ServiceManager.removedService(" + reference.getBundle().getSymbolicName() + ", " + action.getClass().getName() + ")");
			remove((Action) action);
			fireActionsChanged((Action)action, ActionsChangedEvent.Type.ACTION_REMOVED);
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

}
