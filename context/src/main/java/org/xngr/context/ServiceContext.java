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
import org.xngr.Service;


/**
 * The context for an object, containing all the associated services and actions.
 * 
 * @version $Revision: 40 $, $Date: 2009-03-17 21:44:32 +0000 (Tue, 17 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public abstract class ServiceContext {
	private ServiceContextManager manager = null;
	
	ServiceContext(ServiceContextManager manager) {
		this.manager = manager;
	}
	
	/**
	 * @return the latest list of actions for all the services specified for the context.
	 */
	public List<Action> getActions() {
		List<Action> actions = new ArrayList<Action>();
		
		for (Service service : getServices()) {
			actions.addAll(manager.getActions(service));
		}
		
		return actions;
	}
	
	/**
	 * @return the list of all the services.
	 */
	public abstract List<Service> getServices();
	
	ServiceContextManager getServiceContextManager() {
		return manager;
	}
}
