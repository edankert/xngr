/*
 * $Id$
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
package org.xngr.explorer.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import org.xngr.Service;
import org.xngr.registry.ServiceContext;

/**
 * The wrapper that transforms an XAction into a real swing action.
 *
 * @version	$Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceAction<T> extends AbstractAction {
	private static final long serialVersionUID = -6798337236560792902L;
    
    protected Service<T> service = null;
    protected ServiceContext<T> context = null;

 	protected ServiceAction(String name) {
 		super(name);
 	}

    /**
 	 * Constructs the action for the XAction. 
 	 *
 	 * @param the XAction implementation.
 	 * @param the element.
 	 */
 	public ServiceAction(ServiceContext<T> context, Service<T> service) {
 		this.context = context;
		this.service = service;
		
		putValue(NAME, service.getName());
	 	putValue(SMALL_ICON, service.getIcon());
	 	putValue(SHORT_DESCRIPTION, service.getDescription());
 	}

 	/**
 	 * The implementation of action, called after a user action.
 	 *
 	 * @param the action event.
 	 */
 	public void actionPerformed(ActionEvent e) {
 		context.open(service);
 	}
} 
