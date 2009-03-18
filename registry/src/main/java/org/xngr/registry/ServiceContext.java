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
package org.xngr.registry;

import java.util.List;

import org.xngr.Service;

/**
 * The context for a node object, containing all the services.
 * 
 * @version $Revision: 40 $, $Date: 2009-03-17 21:44:32 +0000 (Tue, 17 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface ServiceContext<T> {
	/**
	 * @return a live-list of services, modifications to the list will modify
	 *         the list of services.
	 */
	public List<Service<T>> getServices();

	/**
	 * @return the default service (this is currently the first document-service found),
	 *         or null if no document-service has been defined.
	 */
	public Service<T> getDefaultService();
	
	public void open(Service<T> service);
}
