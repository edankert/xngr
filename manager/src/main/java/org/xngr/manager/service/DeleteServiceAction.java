/*
 * $Id: DeleteServiceAction.java,v 1.6 2007/06/28 13:14:14 edankert Exp $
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
import java.awt.event.KeyEvent;
import java.net.URL;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;

import org.xngr.manager.Desktop;
import org.xngr.registry.ExchangerService;
import org.xngr.registry.ServiceFactory;
import org.xngr.registry.ServiceManager;

/**
 * An action that can be used to delete a service from the
 * application.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class DeleteServiceAction extends AbstractAction {
 	private static final long serialVersionUID = 246083950092776076L;

    private static final boolean DEBUG = false;

	private ServiceManager manager = null;
	private Desktop desktop = null;
	
	/**
	 * The constructor for the action which allows deletion of 
	 * services from the application.
	 *
	 * @param desktop the service desktop.
	 * @param manager the service manager.
	 */
	public DeleteServiceAction( Desktop desktop, ServiceManager manager) {
		super( "Remove");
		
		if (DEBUG) System.out.println( "DeleteServiceAction( "+desktop+", "+manager+")");
		
		putValue( MNEMONIC_KEY, new Integer( 'R'));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/browser/icons/RemoveServiceIcon.gif")));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_DELETE, 0, false));
		putValue( SHORT_DESCRIPTION, "Remove Service");

		this.desktop = desktop;
		this.manager = manager;
	}
	
	/**
	 * The implementation of the delete service action, called 
	 * after a user action.
	 *
	 * @param e the action event.
	 */
	public void actionPerformed( ActionEvent e) {
		if (DEBUG) System.out.println( "DeleteServiceAction.actionPerformed( "+e+")");

		int value = JOptionPane.showConfirmDialog( 
								desktop, 
		    					"Are you sure you want to remove this service?",
								"Please confirm",
		    					JOptionPane.YES_NO_OPTION);
	
		if ( value == JOptionPane.YES_OPTION) {
			ExchangerService service = desktop.getSelectedShortcut().getService();

			URL url = null;

			try {
				url = new URL( service.getLocation());
			} catch ( Exception x) {}

			manager.remove( service);
			ServiceFactory.FACTORY.removeService( url);
		}
	}
}
