/*
 * $Id: ServicePropertiesAction.java,v 1.4 2007/06/28 13:14:14 edankert Exp $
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
package org.xngr.manager.service;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;

import org.xngr.manager.Desktop;
import org.xngr.manager.Shortcut;
import org.xngr.registry.ExchangerService;

/**
 * An action that can be used to show the properties dialog 
 * for a service.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class ServicePropertiesAction extends AbstractAction {
	private static final long serialVersionUID = 83277295907275658L;

    private static ServicePropertiesDialog dialog = null;
	private Desktop desktop = null;
	
 	/**
 	 * The constructor for the action which shows
 	 * the properties dialog for the service.
 	 *
 	 * @param desktop the parent frame.
 	 */
 	public ServicePropertiesAction( Desktop desktop) {
 		super( "Properties");
		
		putValue( MNEMONIC_KEY, new Integer( 'P'));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/browser/icons/ServicePropertiesIcon.gif")));
		putValue( SHORT_DESCRIPTION, "Service Properties");

	 	this.desktop = desktop;
	
	 	dialog = new ServicePropertiesDialog( desktop);
 	}
	
 	/**
 	 * The implementation of the service properties action, called 
 	 * after a user action.
 	 *
 	 * @param e the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
		Shortcut shortcut = desktop.getSelectedShortcut();

		if (shortcut != null) {
			ExchangerService service = shortcut.getService();
			
			dialog.setProperties( service);
			dialog.setLocationRelativeTo( desktop);
			dialog.setVisible( true);
	
	 		// Update the shortcut...
	 		shortcut.setText( service.getName());
		}
 	}
 }
