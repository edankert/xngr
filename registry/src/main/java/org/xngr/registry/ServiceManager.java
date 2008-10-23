/*
 * $Id: ServiceManager.java,v 1.4 2007/06/28 13:14:14 edankert Exp $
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
package org.xngr.registry;

import java.util.ArrayList;
import java.util.List;

import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import org.osgi.util.tracker.ServiceTrackerCustomizer;
import org.w3c.dom.Node;
import org.xngr.XService;

/**
 * Manages the services in the system, allows for adding, removing 
 * and associating services.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceManager implements ServiceTrackerCustomizer {
	private BundleContext context = null;
	private List<XService> services = null;
	
	/** 
	 * Initialises the service manager.
	 */
	public ServiceManager(BundleContext context) {
		services = new ArrayList<XService>();
	}
	
	/** 
	 * Returns a vector of all the available services.
	 *
	 * @return the services.
	 */
	public List<XService> getServices() {
		return services;
	}
	
	/** 
	 * Returns the services for this node.
	 *
	 * @param node the node to get service for.
	 *
	 * @return List of services found for the node.
	 */
	public List<XService> getServices(Node node) {
		return services;
	}

	/** 
	 * Returns the default service for this node.
	 *
	 * @param node the node to get service for.
	 *
	 * @return the default service found for the node.
	 */
	public XService getDefaultService(Node node) {
		return services.get(0);
	}

	/** 
	 * Returns the default service for this node.
	 *
	 * @param node the node to get service for.
	 *
	 * @return the default service found for the node.
	 */
	public void setDefaultService(Node node, XService service) {
	}

	/** 
	 * Adds a service to the application.
	 *
	 * @param service the to be added service.
	 */
	public void add(XService service) {
		// Check the service, if duplicate location don't add...
		services.add(service);

		// Add all actions from this service to all already 
		// existing element-types handlers.
//		addActions(service);
		
//		List<ElementTypeProperties> elementTypes = service.getElementTypeProperties();
//		
//		if ( elementTypes != null) {
//			for ( int i = 0; i < elementTypes.size(); i++) {
//				ElementTypeProperties props = elementTypes.get(i);
//                QName qname = new QName(props.getLocalname(), props.getNamespace());
//
//				ElementTypeHandler handler = handlers.get(qname);
//
//				// Element-type is not yet supported.
//				if ( handler == null) {
//					// Create a new element-type handler.
//					handler = new ElementTypeHandler(props.getLocalname(), props.getNamespace());
//
//					// Add the new element-type handler to the list.
//					handlers.put(qname, handler);
//					
//					// Add the service to the element-type handler!
//					// Before the event is fired.
//					handler.addService(service);
//					
//					// Get all actions from all services for this element-type.
//					setActions(handler);
//					
//					// Inform listeners that the element-type has been added 
//					// and is supported from now on!
//					fireElementTypeAdded(props.getLocalname(), props.getNamespace()); // Allows for an update of the documents etc...
//				} else {
//					// Add the service to the element-type handler.
//					handler.addService(service);
//				}
//			}
//		}
	}
	
//	/** 
//	 * Notifies the listeners about a removal of an element-type.
//	 *
//	 * @param type the removed element-type.
//	 */
//	protected void fireElementTypeRemoved(String name, String namespaceURI) {
//		// Guaranteed to return a non-null array
//		Object[] list = listeners.getListenerList();
//		
//		// Process the listeners last to first, notifying
//		// those that are interested in this event
//		for ( int i = list.length-2; i >= 0; i -= 2) {
//		    if ( list[i] == ElementTypeListener.class) {
//				((ElementTypeListener)list[i+1]).elementTypeRemoved(name, namespaceURI);
//		    }
//		}
//	}

	/** 
	 * Notifies the listeners about an addition of an element-type.
	 *
	 * @param type the added element-type.
	 */
//	protected void fireElementTypeAdded(String name, String namespaceURI) {
//		// Guaranteed to return a non-null array
//		Object[] list = listeners.getListenerList();
//		
//		// Process the listeners last to first, notifying
//		// those that are interested in this event
//		for ( int i = list.length-2; i >= 0; i -= 2) {
//		    if ( list[i] == ElementTypeListener.class) {
//				((ElementTypeListener)list[i+1]).elementTypeAdded(name, namespaceURI);
//		    }
//		}
//	}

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
	 * @param service the to be removed service.
	 */
	public void remove(XService service) {
		// Inform the service that it should close ...
		service.close();
		
		// Remove the service from the list.
		services.remove(service);
		
		// Remove the actions for this service from all element-type handlers.
//		removeActions(service);
		
//		// Remove the service from the associated list of services...
//		List<ElementTypeProperties> elementTypes = service.getElementTypeProperties();
//
//		for (ElementTypeProperties props : elementTypes) {
//			QName qname = new QName(props.getLocalname(), props.getNamespace());
//
//			ElementTypeHandler handler = handlers.get(qname);
//			handler.removeService( service);
//
//			if ( handler.getServices().size() == 0) {
//				handlers.remove(qname); 
//				// Element type has been removed, is no longer supported!
//				fireElementTypeRemoved(props.getLocalname(), props.getNamespace()); // Allow for updating the documents, etc...
//			}
//		}
	}
	
	/** 
	 * Checks wether the element type is supported by any of the 
	 * services.
	 *
	 * @param type the type of the element.
	 *
	 * @return true, when a service has been found that supports 
	 *         the element type.
	 */
	public boolean isSupported(Node node) {
		return true;
	}

	// Get all the actions fromm all available services for this 
	// element-type and set them in the handler.
//	private void setActions(ElementTypeHandler handler) {
//		for ( int i = 0; i < services.size(); i++) {
//			XService service = services.get(i);
//			List<XAction> actions = service.getActions();
//			
//			if (actions != null) {
//				for (XAction action : actions) {
//					handler.addAction(action);
//				}
//			}
//		}
//	}

	public Object addingService(ServiceReference reference) {
		XService service = (XService)context.getService(reference);
		add(service);
		return service;
	}

	public void modifiedService(ServiceReference reference, Object arg1) {
		XService service = (XService)context.getService(reference);
		remove(service);
		add(service);
	}

	public void removedService(ServiceReference reference, Object arg1) {
		XService service = (XService)context.getService(reference);
		remove(service);
	} 
} 
