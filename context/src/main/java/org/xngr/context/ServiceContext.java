/*
 * $Id: DocumentContext.java 40 2009-03-17 21:44:32Z edankert $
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

import java.util.ArrayList;
import java.util.List;

import org.xngr.Action;
import org.xngr.Marker;
import org.xngr.Service;

/**
 * The context for an object, containing all the associated services and
 * actions.
 * 
 * @version $Revision: 40 $, $Date: 2009-03-17 21:44:32 +0000 (Tue, 17 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public abstract class ServiceContext {
	private List<Action> actions = null;
	private ServiceContextManager manager = null;
	List<ServiceContextListener> listeners = null;

	ServiceContext(ServiceContextManager manager) {
		this.manager = manager;

		listeners = new ArrayList<ServiceContextListener>();
	}

	/**
	 * @return the latest list of actions for all the services specified for the
	 *         context.
	 */
	public List<Action> getActions() {
		if (actions == null) {
			actions = new ArrayList<Action>();
			
			for (Service service : getServices()) {
				actions.addAll(manager.getActions(service));
			}
		}
		
		return actions;
	}

	/**
	 * @return a list of all the services associated with the context, this is
	 *         not a 'live' list.
	 */
	public abstract List<Service> getServices();

	/**
	 * @return a list of all the markers associated with the context, this is
	 *         not a 'live' list.
	 */
	public abstract List<Marker> getMarkers();

	/**
	 * Adds a service context listener, duplicate listeners will only be added
	 * once.
	 * 
	 * @param listener
	 *            the listener to add to the listener list.
	 */
	public void addServiceContextListener(ServiceContextListener listener) {
		if (!listeners.contains(listener)) {
			listeners.add(listener);
		}
	}

	/**
	 * Remove the service context listener.
	 * 
	 * @param listener
	 *            the listener to be removed from the listener list.
	 */
	public void removeServiceContextListener(ServiceContextListener listener) {
		listeners.remove(listener);
	}

	/**
	 * Fire an event when a marker has been changed, added or removed.
	 * 
	 * @param marker
	 *            the changed, added or removed marker.
	 * @param type
	 *            the event-type.
	 */
	protected synchronized void fireMarkersChanged(Marker marker, MarkersChangedEvent.Type type) {
		for (ServiceContextListener listener : listeners) {
			listener.markersChanged(new MarkersChangedEvent(this, marker, type));
		}
	}

	/**
	 * Fire an event when a service has been changed, added or removed.
	 * 
	 * @param service
	 *            the changed, added or removed service.
	 * @param type
	 *            the event-type.
	 */
	protected synchronized void fireServicesChanged(Service service, ServicesChangedEvent.Type type) {
		for (ServiceContextListener listener : listeners) {
			listener.servicesChanged(new ServicesChangedEvent(this, service, type));
		}
	}

	/**
	 * Fire an event when an action has been changed, added or removed.
	 * 
	 * @param action
	 *            the changed, added or removed action.
	 * @param type
	 *            the event-type.
	 */
	protected synchronized void fireActionsChanged(Action action, ActionsChangedEvent.Type type) {
		for (ServiceContextListener listener : listeners) {
			listener.actionsChanged(new ActionsChangedEvent(this, action, type));
		}
	}

	ServiceContextManager getServiceContextManager() {
		return manager;
	}

	/*
	 * Fires an event when an action has been added/removed or changed which is
	 * associated with a service associated with this context.
	 */
	void actionsChanged(Action action, ActionsChangedEvent.Type type) {
		for (Service service : getServices()) {
			if (action.getService() == service) {
				if (type == ActionsChangedEvent.Type.ADDED && !getActions().contains(action)) {
					getActions().add(action);
				} else if (type == ActionsChangedEvent.Type.REMOVED) {
					getActions().remove(action);
				}
				
				fireActionsChanged(action, type);
				return;
			}
		}
	}

	/*
	 * Fires an event when a service has been added/removed or changed which is
	 * associated with this context.
	 */
	abstract void servicesChanged(Service service, ServicesChangedEvent.Type type);

	/*
	 * Fires an event when a marker has been added/removed or changed which is
	 * associated with this context.
	 */
	abstract void markersChanged(Marker marker, MarkersChangedEvent.Type type);

	/**
	 * Removes all listeners and the reference to the manager.
	 */
	public void dispose() {
		listeners.clear();
		manager = null;
	}
}
