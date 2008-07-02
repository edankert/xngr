/*
 * $Id: ElementTypeHandler.java,v 1.3 2007/06/28 13:14:14 edankert Exp $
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

import org.xngr.XAction;
import org.xngr.XDecorator;
import org.xngr.registry.properties.ElementTypeProperties;

/**
 * Stores a list of services, actions and the default service for a 
 * specific element type.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ElementTypeHandler {
	private static final boolean DEBUG = false;
	private List<ExchangerService> services = null;
	private List<XAction> actions = null;
	private ExchangerService defaultService = null;
	private String name = null;
    private String namespaceURI = null;
	private XDecorator decorator = null;
	
	/**
	 * Creates an element type handler for a specific element-type.
	 *
	 * @param type the supported element-type.
	 */
	public ElementTypeHandler(String name, String namespaceURI) {
		services = new ArrayList<ExchangerService>();
		actions = new ArrayList<XAction>();

		this.name = name;
        this.namespaceURI = namespaceURI;
	}

	/** 
	 * Returns the type of the supported element.
	 *
	 * @return the services.
	 */
	public String getName() {
		return name;
	}

    public String getNamespaceURI() {
        return namespaceURI;
    }

    /**
	 * Sets the default service.
	 *
	 * @param service the service that is from now on the default service.
	 *
	 * @return true if the service has been changed.
	 */
	public boolean setDefaultService( ExchangerService service) {
		if (DEBUG) System.out.println( "ElementTypeHandler.setDefaultService( "+service+")");

		return setDefault( service, true);
	}

	/**
	 * Returns the default service.
	 *
	 * @return the default service.
	 */
	public ExchangerService getDefaultService() {
		if (DEBUG) System.out.println( "ElementTypeHandler.getDefaultService()");

		return defaultService;
	}

	/**
	 * Returns the active decorator.
	 *
	 * @return the active decorator.
	 */
	public XDecorator getDecorator() {
		if (DEBUG) System.out.println( "ElementTypeHandler.getDecorator()");

		return decorator;
	}

	/**
	 * Returns a list of all the services associated with this 
	 * element type.
	 *
	 * @return a list of services.
	 */
	public List<ExchangerService> getServices() {
		if (DEBUG) System.out.println( "ElementTypeHandler.getServices()");
		return services;
	}

	/**
	 * Adds a service to the list of services, a service is only 
	 * added when the service does not exist in the list and the element-type
	 * is supported by the service.
	 *
	 * @param service the service to be added.
	 * 
	 * @return true when the service has been added to the list.
	 */
	public boolean addService( ExchangerService service) {
		if (DEBUG) System.out.println( "ElementTypeHandler.addService( "+service+")");
		boolean result = false;

		ElementTypeProperties props = service.getElementTypeProperties(name, namespaceURI);

		if ( props != null) {
			services.add(service);
			result = true;
			
			if ( props.isDefault() || (defaultService == null)) {
				setDefaultService( service);
			}
		}
		
		return result;
	}

	/**
	 * Removes a service from the list of services,
	 * if the service is the default service, the first service in the 
	 * list is set as the default service.
	 *
	 * @param service the service to be removed.
	 */
	public void removeService( ExchangerService service) {
		if (DEBUG) System.out.println( "ElementTypeHandler.removeService( "+service+")");

		services.remove(service);
		
		if ( isDefault( service)) {
			if ( services.size() > 0) {
				setDefaultService(services.get(0));
			}
		}
	}

	/**
	 * Returns a list of all the actions for this 
	 * element type.
	 *
	 * @return a list of actions.
	 */
	public List<XAction> getActions() {
		if (DEBUG) System.out.println( "ElementTypeHandler.getActions()");
		return actions;
	}

	/**
	 * Adds an action to the list of actions, an action is only 
	 * added when the action does not exist in the list.
	 *
	 * @param action the action for this type.
	 * 
	 * @return true when the action has been added to the list.
	 */
	public boolean addAction(XAction action) {
		if (DEBUG) System.out.println( "ElementTypeHandler.addAction( "+action+")");

		return actions.add(action);
	}

	/**
	 * Removes an action from the list of actions.
	 *
	 * @param action the action to be removed.
	 *
	 * @return true if the action has been removed.
	 */
	public boolean removeAction(XAction action) {
		if (DEBUG) System.out.println( "ElementTypeHandler.removeAction( "+action+")");
		
		return actions.remove(action);
	}

	// Sets/resets the default service.
	private boolean setDefault( ExchangerService service, boolean enabled) {
		if (DEBUG) System.out.println( "ElementTypeHandler.setDefault( "+service+")");
		boolean result = false;
		
		ElementTypeProperties properties = service.getElementTypeProperties(name, namespaceURI);

		if ( properties != null) {
			if ( enabled) {
				resetDefault();
				defaultService = service;
				decorator = service.getDecorator(name, namespaceURI);
			}
			
			properties.setDefault( enabled);
			result = true;
		}
		
		return result;
	}

	// Resets the default value for all services.
	private final void resetDefault() {
		for ( int i = 0; i < services.size(); i++) {
			setDefault(services.get( i), false);
		}
	}
	
	// Checks wether the service is the default service for this element-type
	private boolean isDefault( ExchangerService service) {
		boolean result = false;
		ElementTypeProperties props = service.getElementTypeProperties(name, namespaceURI);

		if ( props != null && props.isDefault()) {
			result = true;
		}
		
		return result;
	}
} 
