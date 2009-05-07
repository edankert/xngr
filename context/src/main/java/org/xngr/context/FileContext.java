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

import javax.swing.Icon;

import org.bounce.util.URIUtils;
import org.xngr.Action;
import org.xngr.FileMarker;
import org.xngr.FileService;
import org.xngr.Marker;
import org.xngr.Service;

/**
 * The context for a File/URI object, containing the file-services and actions
 * for the file-services.
 * 
 * @version $Revision: 42 $, $Date: 2009-03-18 23:12:35 +0000 (Wed, 18 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class FileContext extends URIServiceContext {
	private List<FileService> fileServices = null;
	private List<FileMarker> fileMarkers = null;

	FileContext(ServiceContextManager manager, URI uri) {
		super(manager, uri);

		fileServices = new ArrayList<FileService>();
		fileMarkers = new ArrayList<FileMarker>();

		for (Service service : manager.getServices()) {
			if (service instanceof FileService && isServiceFile((FileService) service, uri)) {
				addFileService((FileService) service);
			}
		}
	}

	/**
	 * @return a live-list of file-services, modifications to the list will
	 *         modify the list of file-services.
	 */
	public List<FileService> getFileServices() {
		return fileServices;
	}

	/**
	 * @return a live-list of file-markers, modifications to the list will
	 *         modify the list of file-markers.
	 */
	public List<FileMarker> getFileMarkers() {
		return fileMarkers;
	}

	/**
	 * @return a list of all the services associated with the file context, this
	 *         is not a 'live' list.
	 */
	public List<Service> getServices() {
		return new ArrayList<Service>(fileServices);
	}

	/**
	 * Opens the supplied service using the Context's URI and an empty HashMap
	 * as arguments.
	 * 
	 * @param service
	 *            the file-service to open.
	 */
	public void open(FileService service) {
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
		if (action.getService() instanceof FileService) {
			open((FileService) action.getService(), action.getArguments());
		}
	}

	/**
	 * Returns the most appropriate icon for the context's URI. This method
	 * iterates through the services starting with the 'most specific' service
	 * and ending with the least specific service, returning the first icon it
	 * finds. The method returns null when no icon can be found.
	 * 
	 * @return the icon for the context's uri or null when no icon can be found.
	 */
	public Icon getIcon() {
		for (FileMarker marker : getFileMarkers()) {
			Icon icon = marker.getIcon(getURI());

			if (icon != null) {
				return icon;
			}
		}

		return null;
	}

	/**
	 * Returns the most appropriate name for the context's URI. This method iterates
	 * through the services starting with the 'most specific' service and ending
	 * with the 'least specific' service, returning the first name it finds. The
	 * method returns null when no name can be found.
	 * 
	 * @return the name for the context's uri or null if no name can be found.
	 */
	public String getName() {
		for (FileMarker marker : getFileMarkers()) {
			String name = marker.getName(getURI());

			if (name != null) {
				return name;
			}
		}

		return null;
	}

	/**
	 * Returns the most appropriate description for the context's URI. This method
	 * iterates through the services starting with the 'most specific' service
	 * and ending with the 'least specific' service, returning the first
	 * description it finds. The method returns null when no description can be
	 * found.
	 * 
	 * @return the description for the context's uri or null if no description
	 *         can be found.
	 */
	public String getDescription() {
		for (FileMarker marker : getFileMarkers()) {
			String description = marker.getDescription(getURI());

			if (description != null) {
				return description;
			}
		}

		return null;
	}

	/**
	 * Opens the supplied service using the Context's URI.
	 * 
	 * @param service
	 *            the document-service to open.
	 * @param arguments
	 *            the arguments
	 */
	public void open(FileService service, Map<String, String> arguments) {
		service.open(getURI(), arguments);
	}

	@Override
	public List<Marker> getMarkers() {
		return new ArrayList<Marker>(getFileMarkers());
	}

	@Override
	void servicesChanged(Service service, ServicesChangedEvent.Type type) {
		if (service instanceof FileService) {
			if (isServiceFile((FileService) service, getURI())) {
				if (type == ServicesChangedEvent.Type.ADDED) {
					addFileService((FileService) service);
					getActions().addAll(getServiceContextManager().getActions(service));
				} else if (type == ServicesChangedEvent.Type.REMOVED) {
					getFileServices().remove(service);
					getActions().removeAll(getServiceContextManager().getActions(service));
				}

				fireServicesChanged(service, type);
			}
		}
	}

	@Override
	void markersChanged(Marker marker, ServicesChangedEvent.Type type) {
		if (marker instanceof FileMarker) {
			if (isMarkerFile((FileMarker)marker, getURI())) {
				if (type == MarkersChangedEvent.Type.ADDED) {
					getFileMarkers().add((FileMarker) marker);
				} else if (type == ServicesChangedEvent.Type.REMOVED) {
					getFileMarkers().remove(marker);
				}

				fireMarkersChanged(marker, type);
			}
		}
	}

	private void addFileService(FileService service) {
		if (service.getMarkers() != null && service.getMarkers().size() > 0) {
			// TODO maybe sort by number of extensions, the less the better?
			// add to the beginning of the list
			getFileServices().add(0, (FileService) service);
		} else {
			getFileServices().add((FileService) service);
		}
	}

	private static boolean isServiceFile(FileService service, URI uri) {
		if (service.getMarkers() != null && service.getMarkers().size() > 0) {
			for (FileMarker marker : service.getMarkers()) {
				if (isMarkerFile(marker, uri)) {
					return true;
				}
			}

			return false;
		}

		return true;
	}

	private static boolean isMarkerFile(FileMarker marker, URI uri) {
		if (marker.getFileExtension().equals(URIUtils.getExtension(uri))) {
			return true;
		}
		
		return false;
	}
}
