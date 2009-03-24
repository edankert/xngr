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

package org.xngr.registry;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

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
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLReader;
import org.xngr.DirectoryService;
import org.xngr.DocumentService;
import org.xngr.FileService;
import org.xngr.NodeService;
import org.xngr.Service;

/**
 * Manages the services in the system, allows for adding, removing and
 * associating services.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceManager implements ServiceTrackerCustomizer {
	private BundleContext context = null;
	private List<Service> services = null;
	private SAXParserFactory factory = null;
	private ServiceTracker tracker = null;

	/**
	 * Initialises the service manager.
	 */
	public ServiceManager(BundleContext context) {
		this();

		this.context = context;

		tracker = new ServiceTracker(context, Service.class.getName(), this);

		if (tracker.getServices() != null) {
			// set the initial services
			for (Object service : tracker.getServices()) {
				add((Service) service);
			}
		}
	}

	public ServiceManager() {
		factory = SAXParserFactory.newInstance();
		factory.setValidating(false);
		factory.setNamespaceAware(true);

		services = new ArrayList<Service>();
	}

	/**
	 * Returns a vector of all the available services.
	 * 
	 * @return the services.
	 */
	public List<Service> getServices() {
		return services;
	}

	/**
	 * Returns the services for this node.
	 * 
	 * @param node
	 *            the node to get service for.
	 * 
	 * @return List of services found for the node.
	 */
	public List<Service> getServices(Node node) {
		return services;
	}

	/**
	 * Returns the default service for this node.
	 * 
	 * @param node
	 *            the node to get service for.
	 * 
	 * @return the default service found for the node.
	 */
	public Service getDefaultService(Node node) {
		return services.get(0);
	}

	/**
	 * Returns the default service for this node.
	 * 
	 * @param node
	 *            the node to get service for.
	 * 
	 * @return the default service found for the node.
	 */
	public void setDefaultService(Node node, Service service) {
	}

	/**
	 * Adds a service to the application.
	 * 
	 * @param service
	 *            the to be added service.
	 */
	public void add(Service service) {
		// Check the service, if duplicate location don't add...
		services.add(service);

		// Add all actions from this service to all already
		// existing element-types handlers.
		// addActions(service);

		// List<ElementTypeProperties> elementTypes =
		// service.getElementTypeProperties();
		//		
		// if ( elementTypes != null) {
		// for ( int i = 0; i < elementTypes.size(); i++) {
		// ElementTypeProperties props = elementTypes.get(i);
		// QName qname = new QName(props.getLocalname(), props.getNamespace());
		//
		// ElementTypeHandler handler = handlers.get(qname);
		//
		// // Element-type is not yet supported.
		// if ( handler == null) {
		// // Create a new element-type handler.
		// handler = new ElementTypeHandler(props.getLocalname(),
		// props.getNamespace());
		//
		// // Add the new element-type handler to the list.
		// handlers.put(qname, handler);
		//					
		// // Add the service to the element-type handler!
		// // Before the event is fired.
		// handler.addService(service);
		//					
		// // Get all actions from all services for this element-type.
		// setActions(handler);
		//					
		// // Inform listeners that the element-type has been added
		// // and is supported from now on!
		// fireElementTypeAdded(props.getLocalname(), props.getNamespace()); //
		// Allows for an update of the documents etc...
		// } else {
		// // Add the service to the element-type handler.
		// handler.addService(service);
		// }
		// }
		// }
	}

	// /**
	// * Notifies the listeners about a removal of an element-type.
	// *
	// * @param type the removed element-type.
	// */
	// protected void fireElementTypeRemoved(String name, String namespaceURI) {
	// // Guaranteed to return a non-null array
	// Object[] list = listeners.getListenerList();
	//		
	// // Process the listeners last to first, notifying
	// // those that are interested in this event
	// for ( int i = list.length-2; i >= 0; i -= 2) {
	// if ( list[i] == ElementTypeListener.class) {
	// ((ElementTypeListener)list[i+1]).elementTypeRemoved(name, namespaceURI);
	// }
	// }
	// }

	/**
	 * Notifies the listeners about an addition of an element-type.
	 * 
	 * @param type
	 *            the added element-type.
	 */
	// protected void fireElementTypeAdded(String name, String namespaceURI) {
	// // Guaranteed to return a non-null array
	// Object[] list = listeners.getListenerList();
	//		
	// // Process the listeners last to first, notifying
	// // those that are interested in this event
	// for ( int i = list.length-2; i >= 0; i -= 2) {
	// if ( list[i] == ElementTypeListener.class) {
	// ((ElementTypeListener)list[i+1]).elementTypeAdded(name, namespaceURI);
	// }
	// }
	// }
	/**
	 * Sends a close event to all the services.
	 */
	public void close() {
		for (int i = 0; i < services.size(); i++) {
			services.get(i).close();
		}
	}

	/**
	 * Removes a service from the application.
	 * 
	 * @param service
	 *            the to be removed service.
	 */
	public void remove(Service service) {
		// Inform the service that it should close ...
		service.close();

		// Remove the service from the list.
		services.remove(service);

		// Remove the actions for this service from all element-type handlers.
		// removeActions(service);

		// // Remove the service from the associated list of services...
		// List<ElementTypeProperties> elementTypes =
		// service.getElementTypeProperties();
		//
		// for (ElementTypeProperties props : elementTypes) {
		// QName qname = new QName(props.getLocalname(), props.getNamespace());
		//
		// ElementTypeHandler handler = handlers.get(qname);
		// handler.removeService( service);
		//
		// if ( handler.getServices().size() == 0) {
		// handlers.remove(qname);
		// // Element type has been removed, is no longer supported!
		// fireElementTypeRemoved(props.getLocalname(), props.getNamespace());
		// // Allow for updating the documents, etc...
		// }
		// }
	}

	/**
	 * Checks wether the element type is supported by any of the services.
	 * 
	 * @param type
	 *            the type of the element.
	 * 
	 * @return true, when a service has been found that supports the element
	 *         type.
	 */
	public boolean isSupported(Node node) {
		return true;
	}

	// Get all the actions fromm all available services for this
	// element-type and set them in the handler.
	// private void setActions(ElementTypeHandler handler) {
	// for ( int i = 0; i < services.size(); i++) {
	// XService service = services.get(i);
	// List<XAction> actions = service.getActions();
	//			
	// if (actions != null) {
	// for (XAction action : actions) {
	// handler.addAction(action);
	// }
	// }
	// }
	// }

	public Object addingService(ServiceReference reference) {
		Service service = (Service)context.getService(reference);
		System.out.println("ServiceManager.addingService(" + reference.getBundle().getSymbolicName() + ") [" + service.getClass().getName() + "]");
		add(service);
		return service;
	}

	public void modifiedService(ServiceReference reference, Object service) {
		System.out.println("ServiceManager.modifiedService(" + reference.getBundle().getSymbolicName() + ", " + service.getClass().getName() + ")");
		remove((Service) service);
		add((Service) service);
	}

	public void removedService(ServiceReference reference, Object service) {
		System.out.println("ServiceManager.removedService(" + reference.getBundle().getSymbolicName() + ", " + service.getClass().getName() + ")");
		remove((Service) service);
	}

	/**
	 * @param document
	 *            the document to find the services for.
	 * @return a list with nor services mappings for the document.
	 */
	public DocumentContext getDocumentContext(URI uri) {
		QName rootElementName = null;

		try {
			rootElementName = getRootElementName(uri);
		} catch (IOException e) {
		}

		if (rootElementName != null) {
			DocumentContext context = new DocumentContext(uri);

			for (Service service : services) {
				if (service instanceof DocumentService && isServiceDocument((DocumentService)service, rootElementName)) {
					context.getDocumentServices().add((DocumentService)service);
				} else if (service instanceof NodeService && isServiceDocument((NodeService)service, rootElementName)) {
					context.getNodeServices().add((NodeService)service);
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
			if (service instanceof FileService && isServiceFile((FileService)service, uri)) {
				context.getFileServices().add((FileService)service);
			}
		}

		return context;
	}

	public FileContext getFileContext(URI uri) {
		FileContext context = new FileContext(uri);

		for (Service service : services) {
			if (service instanceof FileService && isServiceFile((FileService)service, uri)) {
				context.getFileServices().add((FileService)service);
			}
		}

		if (context.getFileServices().size() > 0 || context.getFileServices().size() > 0) {
			return context;
		}

		return null;
	}

	public DirectoryContext getDirectoryContext(URI uri) {
		DirectoryContext context = new DirectoryContext(uri);

		for (Service service : services) {
			if (service instanceof DirectoryContext) {
				context.getDirectoryServices().add((DirectoryService)service);
			}
		}

		if (context.getDirectoryServices().size() > 0 || context.getDirectoryServices().size() > 0) {
			return context;
		}

		return null;
	}

	//	private Document getDocument(URI uri) {
//		Document document = null;
//		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
//		factory.setValidating(false);
//		factory.setNamespaceAware(true);
//
//		try {
//			DocumentBuilder builder = factory.newDocumentBuilder();
//			document = builder.parse(new InputSource(uri.toString()));
//		} catch (SAXException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		} catch (ParserConfigurationException e) {
//			e.printStackTrace();
//		}
//
//		return document;
//	}
//
	
	private boolean isServiceDocument(DocumentService service, QName name) {
		return isServiceDocument(((DocumentService)service).getRootElementNames(), name);
	}

	private boolean isServiceDocument(NodeService service, QName name) {
		return isServiceDocument(((NodeService)service).getRootElementNames(), name);
	}

	private boolean isServiceDocument(List<QName> qnames, QName name) {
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

	private boolean isServiceFile(FileService service, URI uri) {
		return isServiceFile(((FileService)service).getExtensions(), uri);
	}

	private boolean isServiceFile(List<String> extensions, URI uri) {
		if (extensions != null) {
			WildcardFileFilter filter = new WildcardFileFilter(extensions);

			return filter.accept(URIUtils.toFile(uri));
		}

		return true;
	}

	public static String getName(Element element) {
		if (element.getLocalName() == null) {
			return element.getTagName();
		}

		return element.getLocalName();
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

	class RootElementNameContentHandler implements ContentHandler {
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
