/*
 * $Id: ServiceEvent.java,v 1.3 2007/06/28 13:14:14 edankert Exp $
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

import java.util.EventObject;


/**
 * An event that hold a service as its source.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceEvent extends EventObject {
	private static final long serialVersionUID = 1850448773445133006L;

    /**
	 * Creates a service event, used to indicate changes in the service.
	 *
	 * @param service the service the event is fired for.
	 */
	public ServiceEvent(ExchangerService service) {
		super( service);
	}
	
	/**
	 * Returns the service the event has been fired for.
	 *
	 * @return the service the event is fired for.
	 */
	public ExchangerService getService() {
		return (ExchangerService)getSource();
	}
} 
