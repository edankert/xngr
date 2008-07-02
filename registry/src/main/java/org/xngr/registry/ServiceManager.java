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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.swing.event.EventListenerList;

import org.xngr.XAction;
import org.xngr.registry.properties.ElementTypeProperties;

/**
 * Manages the services in the system, allows for adding, removing 
 * and associating services.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceManager {
	private static final boolean DEBUG = false;
	private EventListenerList listeners = null;
	private List<ExchangerService> services = null;
	private HashMap<QName, ElementTypeHandler> handlers = null;
	
	/** 
	 * Initialises the service manager.
	 */
	public ServiceManager() {
		if (DEBUG) System.out.println( "ServiceManager.ServiceManager()");
		services = new ArrayList<ExchangerService>();
		handlers = new HashMap<QName, ElementTypeHandler>();
		listeners = new EventListenerList();
	}
	
	/** 
	 * Returns a vector of all the available services.
	 *
	 * @return the services.
	 */
	public List<ExchangerService> getServices() {
		if (DEBUG) System.out.println( "ServiceManager.getServices()");

		return services;
	}
	
	/** 
	 * Returns the handler for this element-type.
	 *
	 * @param type the type of the element.
	 *
	 * @return handler for the element-type.
	 */
	public ElementTypeHandler getHandler(String name, String namespaceURI) {
		return handlers.get(new QName(name, namespaceURI));
	}

	/** 
	 * Adds a service to the application.
	 *
	 * @param service the to be added service.
	 */
	public void add( ExchangerService service) {
		if (DEBUG) System.out.println( "ServiceManager.add( "+service+")");

		// Check the service, if duplicate location don't add...
		services.add(service);

		// Add all actions from this service to all already 
		// existing element-types handlers.
		addActions(service);
		
		List<ElementTypeProperties> elementTypes = service.getElementTypeProperties();
		
		if ( elementTypes != null) {
			for ( int i = 0; i < elementTypes.size(); i++) {
				ElementTypeProperties props = elementTypes.get(i);
                QName qname = new QName(props.getLocalname(), props.getNamespace());

				ElementTypeHandler handler = handlers.get(qname);

				// Element-type is not yet supported.
				if ( handler == null) {
					// Create a new element-type handler.
					handler = new ElementTypeHandler(props.getLocalname(), props.getNamespace());

					// Add the new element-type handler to the list.
					handlers.put(qname, handler);
					
					// Add the service to the element-type handler!
					// Before the event is fired.
					handler.addService(service);
					
					// Get all actions from all services for this element-type.
					setActions(handler);
					
					// Inform listeners that the element-type has been added 
					// and is supported from now on!
					fireElementTypeAdded(props.getLocalname(), props.getNamespace()); // Allows for an update of the documents etc...
				} else {
					// Add the service to the element-type handler.
					handler.addService(service);
				}
			}
		}
		
		fireServiceAdded( service);
	}

	/** 
	 * Sends a close event to all the services.
	 */
	public void close() {
		if (DEBUG) System.out.println( "ServiceManager.close()");

		for (int i = 0; i < services.size(); i++) {
			services.get(i).close();
		}
	}
	

	/** 
	 * Removes a service from the application.
	 *
	 * @param service the to be removed service.
	 */
	public void remove( ExchangerService service) {
		if (DEBUG) System.out.println( "ServiceManager.remove( "+service+")");
		
		// Inform the service that it should close ...
		service.close();
		
		// Remove the service from the list.
		services.remove(service);
		
		// Remove the actions for this service from all element-type handlers.
		removeActions( service);
		
		// Remove the service from the associated list of services...
		List<ElementTypeProperties> elementTypes = service.getElementTypeProperties();

		for ( int i = 0; i < elementTypes.size(); i++) {
			ElementTypeProperties props = elementTypes.get(i);
			QName qname = new QName(props.getLocalname(), props.getNamespace());

			ElementTypeHandler handler = handlers.get(qname);
			handler.removeService( service);

			if ( handler.getServices().size() == 0) {
				handlers.remove(qname); 
				// Element type has been removed, is no longer supported!
				fireElementTypeRemoved(props.getLocalname(), props.getNamespace()); // Allow for updating the documents, etc...
			}
		}
		
		fireServiceRemoved( service);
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
	public boolean isSupported(String name, String namespaceURI) {
		return handlers.containsKey(new QName(name, namespaceURI));
	}

	/** 
	 * Returns an array of element-handlers that are supported by the 
	 * services.
	 *
	 * @return the supported element-types.
	 */
	public QName[] getSupportedElementTypes() {
		return convert(handlers.keySet());
	}

	/** 
	 * Adds a Service listener to the list of listeners.
	 *
	 * @param listener the service listener.
	 */
	public void addServiceListener( ServiceListener listener) {
		listeners.add(ServiceListener.class, listener);
	}

	/** 
	 * Removes a Service listener from the list of listeners.
	 *
	 * @param listener the service listener.
	 */
	public void removeServiceListener( ServiceListener listener) {
		listeners.remove(ServiceListener.class, listener);
	}

	/** 
	 * Adds an Element-type listener to the list of listeners.
	 *
	 * @param listener the element-type listener.
	 */
	public void addElementTypeListener( ElementTypeListener listener) {
		listeners.add(ElementTypeListener.class, listener);
	}

	/** 
	 * Removes an element-type listener from the list of listeners.
	 *
	 * @param listener the element-type listener.
	 */
	public void removeElementTypeListener( ElementTypeListener listener) {
		listeners.remove(ElementTypeListener.class, listener);
	}

	/** 
	 * Notifies the listeners about a removal of a service.
	 *
	 * @param service the removed service.
	 */
	protected void fireServiceRemoved(ExchangerService service) {
		if (DEBUG) System.out.println( "ServiceManager.fireServiceRemoved( "+service+")");
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == ServiceListener.class) {
				((ServiceListener)list[i+1]).serviceRemoved( service);
		    }
		}
	}

	/** 
	 * Notifies the listeners about an addition of a service.
	 *
	 * @param service the added service.
	 */
	protected void fireServiceAdded( ExchangerService service) {
		if (DEBUG) System.out.println( "ServiceManager.fireServiceAdded( "+service+")");
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == ServiceListener.class) {
				((ServiceListener)list[i+1]).serviceAdded( service);
		    }
		}
	}

	/** 
	 * Notifies the listeners about a removal of an element-type.
	 *
	 * @param type the removed element-type.
	 */
	protected void fireElementTypeRemoved(String name, String namespaceURI) {
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == ElementTypeListener.class) {
				((ElementTypeListener)list[i+1]).elementTypeRemoved(name, namespaceURI);
		    }
		}
	}

	/** 
	 * Notifies the listeners about an addition of an element-type.
	 *
	 * @param type the added element-type.
	 */
	protected void fireElementTypeAdded(String name, String namespaceURI) {
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == ElementTypeListener.class) {
				((ElementTypeListener)list[i+1]).elementTypeAdded(name, namespaceURI);
		    }
		}
	}

	// Add all actions from this service to allready existing handlers...
	private void addActions( ExchangerService service) {
		QName[] types = getSupportedElementTypes();

		if ( types != null) {
			for ( int i = 0; i < types.length; i++) {
				XAction[] actions = service.getActions(types[i].getName(), types[i].getNamespace());
		
				if ( actions != null) {
					ElementTypeHandler handler = handlers.get(types[i]);
				
					for ( int j = 0; j < actions.length; j++) {
						handler.addAction( actions[j]);
					}
				}
			}
		}
	}

	// Removes all actions for this service from allready existing handlers...
	private void removeActions( ExchangerService service) {
		QName[] types = getSupportedElementTypes();

		if (types != null) {
			for (int i = 0; i < types.length; i++) {
				XAction[] actions = service.getActions(types[i].getName(), types[i].getNamespace());
		
				if (actions != null) {
					ElementTypeHandler handler = handlers.get(types[i]);
				
					for (int j = 0; j < actions.length; j++) {
						handler.removeAction(actions[j]);
					}
				}
			}
		}
	}

	// Get all the actions fromm all available services for this 
	// element-type and set them in the handler.
	private void setActions( ElementTypeHandler handler) {
		for ( int i = 0; i < services.size(); i++) {
			ExchangerService service = services.get(i);
			XAction[] actions = service.getActions(handler.getName(), handler.getNamespaceURI());
			
			if ( actions != null) {
				for ( int j = 0; j < actions.length; j++) {
					handler.addAction( actions[j]);
				}
			}
		}
	}

	// Converts a list element-types to an array of element-types.
	private QName[] convert(Set<QName> list) {
        QName[] result = null;
		
		if ( list != null && list.size() > 0) {
			Iterator types = list.iterator();
			result = new QName[list.size()];
			
			for ( int i = 0; i < list.size(); i++) {
				result[i] = (QName)types.next();
			}
		}
		
		return result;
	}
    
    /**
     * Represents an element-type in the system. An element-type is
     * defined by an element's (local)name and a namespace.
     *
     * @version $Revision: 1.4 $, $Date: 2007/06/28 13:14:14 $
     * @author Edwin Dankert <edankert@gmail.com>
     */
    public class QName {
        private String name = null;
        private String namespace = null;
        private String universalname = null;

        /**
         * Constructs an element-type for the given name and 
         * namespace.
         *
         * @param localname the (local)name of the element-type.
         * @param namespace the namespace (URI) of the element-type.
         */ 
        public QName(String localname, String namespace) {
            this.name = localname;
            this.namespace = namespace;

            StringBuffer buffer = new StringBuffer();
            if ( namespace != null && namespace.length() > 0) {
                buffer.append( "{");
                buffer.append( namespace);
                buffer.append( "}");
            }
            
            buffer.append( name);

            universalname = buffer.toString();  
        }

        /**
         * Returns the namespace (URI) for this element-type.
         *
         * @return the namespace.
         */ 
        public String getNamespace() {
            return namespace;
        }
        
        /**
         * Returns the (local) name for this element-type.
         *
         * @return the (local) name.
         */ 
        public String getName() {
            return name;
        }

        /**
         * Returns the (universal) name for this element-type.
         * The name is in the form:
         * {namespace}localname
         *
         * @return the (universal) name.
         */ 
        public String getUniversalname() {
            return universalname;
        }

        /**
         * Checks wether this element-type is equal to 
         * the object supplied.
         *
         * @param object the ElementType to check.
         *
         * @return true when equal.
         */ 
        public boolean equals( Object object) {
            boolean result = false;
            
            if ( object != null && object instanceof QName) {
                QName type = (QName)object;

                if ( type == this) {
                    result = true;
                } else {
                    if ( universalname == type.getUniversalname()) {
                        result = true;
                    } else if ( universalname != null && type.getUniversalname() != null) {
                        if ( universalname.equals( type.getUniversalname())) {
                            result = true;
                        }
                    }
                }
            }

            return result;
        }

        /**
         * Overrides Object.hashCode(), because it should be 
         * possible to use the XElementType as a key in a hashtable.
         *
         * @return the code.
         */
        public int hashCode() {
            return universalname.hashCode();
        }
        
        /**
         * Overrides Object.toString(), it returns the universal name.
         *
         * @return the universal name.
         */
        public String toString() {
            return universalname;
        }
        
    } 
} 
