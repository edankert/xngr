/*
 * $Id: DesktopController.java,v 1.7 2007/06/28 13:14:21 edankert Exp $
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

package org.xngr.manager;

import java.util.HashMap;

import javax.swing.JToolBar;

import org.xngr.registry.ExchangerService;
import org.xngr.registry.ServiceListener;
import org.xngr.registry.ServiceManager;
import org.xngr.registry.properties.ConfigurationProperties;
import org.xngr.manager.service.AddServiceAction;
import org.xngr.manager.service.DeleteServiceAction;
import org.xngr.manager.service.ServicePropertiesAction;
import org.xngr.manager.ui.CheckForUpdateAction;
import org.xngr.manager.ui.ShowAboutDialogAction;

/**
 * The controller for the desktop, handles the addition of 
 * shortcuts to the desktop and the creation of actions for 
 * the shortcuts.
 *
 * @version	$Revision: 1.7 $, $Date: 2007/06/28 13:14:21 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DesktopController implements ServiceListener {
	private static final boolean DEBUG = false;

	private HashMap<ExchangerService, Shortcut> shortcuts = null;
	
	private ConfigurationProperties properties = null;
	private ServiceManager manager = null;
	private Desktop desktop = null;
	private DesktopMenuBar menubar = null;

	private AddServiceAction addServiceAction = null;
	private DeleteServiceAction deleteServiceAction = null;
	private ServicePropertiesAction servicePropertiesAction = null;

	/**
	 * Constructor for the desktop.
	 */
	public DesktopController( ConfigurationProperties properties, Desktop desktop, ServiceManager manager) {
		if (DEBUG) System.out.println( "DesktopController( "+properties+", "+manager+", "+desktop+")");

		this.manager = manager;
		this.desktop = desktop;
		this.properties = properties;
		this.shortcuts = new HashMap<ExchangerService, Shortcut>();
		
		addServiceAction = new AddServiceAction( desktop, properties, manager);
		deleteServiceAction = new DeleteServiceAction( desktop, manager);
		servicePropertiesAction = new ServicePropertiesAction( desktop);
		
		JToolBar toolbar = desktop.getToolBar();
		toolbar.add( addServiceAction);
		toolbar.addSeparator();
		toolbar.add( deleteServiceAction);
		toolbar.add( servicePropertiesAction);
		toolbar.addSeparator();
		toolbar.add( new DesktopHelpAction());
		toolbar.add( new CheckForUpdateAction( desktop));
		toolbar.add( new ShowAboutDialogAction( desktop));
		
		menubar = new DesktopMenuBar(desktop, addServiceAction, deleteServiceAction, servicePropertiesAction);
		desktop.setJMenuBar( menubar);

		manager.addServiceListener( this);
	}
	
	/**
	 * Creates and adds a new shortcut for the service to the desktop.
	 *
	 * @param the service.
	 * @param the service properties.
	 */
	private void addService( ExchangerService service) {
		if (DEBUG) System.out.println( "DesktopController.addService( "+service+")");

		Shortcut shortcut = new Shortcut( service);//service.getIcon());
		shortcuts.put( service, shortcut);

		shortcut.setDeleteAction( new DeleteServiceAction( desktop, manager));
		shortcut.setPropertiesAction( new ServicePropertiesAction( desktop));
		
		desktop.addShortcut( shortcut);
	}
	
	/**
	 * Invoked when a new service has been added to the application.
	 *
	 * @param the service event.
	 */
	public void serviceAdded( ExchangerService service) {
		if (DEBUG) System.out.println( "DesktopController.serviceAdded( "+service+")");
		addService( service);
	}

	/**
	 * Invoked when a service has been removed from the application.
	 *
	 * @param the service event.
	 */
	public void serviceRemoved( ExchangerService service) {
		if (DEBUG) System.out.println( "DesktopController.serviceRemoved( "+service+")");
		desktop.removeShortcut(shortcuts.get( service));
		properties.removeService(service.getServiceProperties());
	}
} 
