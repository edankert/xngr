/*
 * $Id: DocumentContext.java 42 2009-03-18 23:12:35Z edankert $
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

import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.bounce.util.URIUtils;
import org.xngr.Action;
import org.xngr.DirectoryMarker;
import org.xngr.DirectoryService;
import org.xngr.Marker;
import org.xngr.Service;
import org.xngr.context.ServiceContextEvent.Type;

/**
 * The context for a directory object, containing the directory services and
 * actions.
 * 
 * @version $Revision: 42 $, $Date: 2009-03-18 23:12:35 +0000 (Wed, 18 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DirectoryContext extends URIServiceContext {
	private List<DirectoryMarker> markers = null;
	private List<DirectoryService> services = null;

	DirectoryContext(ServiceContextManager manager, URI uri) {
		super(manager, uri);

		services = new ArrayList<DirectoryService>();
		markers = new ArrayList<DirectoryMarker>();
		
		for (Service service : manager.getServices()) {
			if (service instanceof DirectoryContext) {
				services.add((DirectoryService) service);
			}
		}
	}

	/**
	 * @return a list of all the services associated with the directory context,
	 *         this is not a 'live' list.
	 */
	@Override
	public List<Service> getServices() {
		return new ArrayList<Service>(getDirectoryServices());
	}

	/**
	 * @return a live-list of directory-markers, modifications to the list will
	 *         modify the list of directory-markers.
	 */
	public List<DirectoryMarker> getDirectoryMarkers() {
		return markers;
	}

	/**
	 * @return a live-list of services for the directory-context, modifications
	 *         to the list will modify the list of directory-services.
	 */
	public List<DirectoryService> getDirectoryServices() {
		return services;
	}

	/**
	 * Opens the supplied service using the Context's URI and an empty HashMap
	 * as arguments.
	 * 
	 * @param service the directory-service to open.
	 */
	public void open(DirectoryService service) {
		service.open(getURI(), new HashMap<String, String>());
	}

	/**
	 * Opens the supplied service using the action's service, the context's URI
	 * and the arguments defined in the action.
	 * 
	 * @param action
	 *            the action to open the service for.
	 */
	public void open(Action action) {
		if (action.getService() instanceof DirectoryService) {
			open((DirectoryService)action.getService(), action.getArguments());
		}
	}

	/**
	 * Opens the supplied service using the Context's URI.
	 * 
	 * @param service
	 *            the document-service to open.
	 * @param arguments
	 *            the arguments
	 */
	public void open(DirectoryService service, Map<String, String> arguments) {
		service.open(getURI(), arguments);
	}

	@Override
	public List<Marker> getMarkers() {
		return new ArrayList<Marker>(markers);
	}

	@Override
	void servicesChanged(Service service, ServicesChangedEvent.Type type) {
		if (service instanceof DirectoryService) {
			if (isServiceDirectory((DirectoryService)service, getURI())) {
				if (type == ServicesChangedEvent.Type.ADDED) {
					getDirectoryServices().add((DirectoryService) service);
					getActions().addAll(getServiceContextManager().getActions(service));
				} else if (type == ServicesChangedEvent.Type.REMOVED) {
					getDirectoryServices().remove(service);
					getActions().removeAll(getServiceContextManager().getActions(service));
				}

				fireServicesChanged(service, type);
			}
		}
	}

	@Override
	void markersChanged(Marker marker, Type type) {
		if (marker instanceof DirectoryMarker) {
			if (isMarkerDirectory((DirectoryMarker)marker, getURI())) {
				if (type == MarkersChangedEvent.Type.ADDED) {
					getDirectoryMarkers().add((DirectoryMarker) marker);
				} else if (type == ServicesChangedEvent.Type.REMOVED) {
					getDirectoryMarkers().remove(marker);
				}

				fireMarkersChanged(marker, type);
			}
		}
	}
	
	private static boolean isServiceDirectory(DirectoryService service, URI uri) {
		if (service.getMarkers() != null && service.getMarkers().size() > 0) {
			for (DirectoryMarker marker : service.getMarkers()) {
				if (isMarkerDirectory(marker, uri)) {
					return true;
				}
			}

			return false;
		}

		return true;
	}

	private static boolean isMarkerDirectory(DirectoryMarker marker, URI uri) {
		if (marker.getDirectoryName().equals(URIUtils.getDirectoryName(uri))) {
			return true;
		}
		
		return false;
	}
}
