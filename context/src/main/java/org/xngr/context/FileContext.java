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

import org.xngr.FileService;
import org.xngr.Service;
import org.xngr.context.ServicesChangedEvent.Type;

/**
 * The context for a node object, containing all the services.
 * 
 * @version $Revision: 42 $, $Date: 2009-03-18 23:12:35 +0000 (Wed, 18 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class FileContext extends URIServiceContext {
	private List<FileService> fileServices = null;

	/**
	 * Create a node-context object with a node.
	 * 
	 * @param node
	 *            the associated node.
	 */
	FileContext(ServiceContextManager manager, URI uri) {
		super(manager, uri);
		
		fileServices = new ArrayList<FileService>();
	}

	/**
	 * @return a live-list of services, modifications to the list will modify
	 *         the list of services.
	 */
	public List<FileService> getFileServices() {
		return fileServices;
	}

	/**
	 * @return a list of services.
	 */
	public List<Service> getServices() {
		List<Service> services = new ArrayList<Service>();

		for (FileService service : this.fileServices) {
			services.add(service);
		}

		return services;
	}

	public void open(FileService service) {
		service.open(getURI(), new HashMap<String, String>());
	}

	@Override
	void servicesChanged(Service service, Type type) {
		if (service instanceof FileService) {
			if (ServiceContextManager.isServiceFile((FileService)service, getURI())) {
				if (type == ServicesChangedEvent.Type.SERVICE_ADDED) {
					getFileServices().add((FileService)service);
				} else if (type == ServicesChangedEvent.Type.SERVICE_REMOVED) {
					getFileServices().remove(service);
				}
				
				fireServicesChanged(service, type);
			}
		}
	}
}
