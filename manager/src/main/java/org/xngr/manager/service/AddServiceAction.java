/*
 * $Id: AddServiceAction.java,v 1.8 2007/06/28 13:14:14 edankert Exp $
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
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.net.URL;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;

import org.bounce.DefaultFileFilter;
import org.xngr.registry.ExchangerService;
import org.xngr.registry.ServiceFactory;
import org.xngr.registry.ServiceManager;
import org.xngr.registry.properties.ConfigurationProperties;

/**
 * An action that can be used to add a new service to the
 * application.
 *
 * @version	$Revision: 1.8 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class AddServiceAction extends AbstractAction {
 	private static final long serialVersionUID = 3467411226018553464L;

    private static final boolean DEBUG = false;
	
 	private ConfigurationProperties properties = null;
 	private ServiceManager manager = null;
	private JFileChooser chooser = null;
	private JFrame frame = null;
	
 	/**
	 * The constructor for the action which allows addition of 
	 * services to the application.
	 *
	 * @param frame the parent frame.
	 * @param properties the main configuration properties.
	 * @param manager the service manager.
	 */
 	public AddServiceAction( JFrame frame, ConfigurationProperties properties, ServiceManager manager) {
 		super( "Add Service");

 		if (DEBUG) System.out.println( "AddServiceAction( "+frame+", "+properties+", "+manager+")");

 		putValue( MNEMONIC_KEY, new Integer( 'A'));
 		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/browser/icons/AddServiceIcon.gif")));
 		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_N, InputEvent.CTRL_MASK, false));
 		putValue( SHORT_DESCRIPTION, "Add Service");

		this.properties = properties;
		this.manager = manager;
		this.frame = frame;
 	}
 	
	// The creation of the file chooser causes an inspection of all 
	// the drives, this can take some time so only do this when necessary.
	private JFileChooser getFileChooser() {
		if ( chooser == null) {
			chooser = new JFileChooser();
			chooser.setFileFilter( new DefaultFileFilter( "jar", "eXchaNGeR Service"));
		}
		
		return chooser;
	}

	/**
	 * The implementation of the add service action, called 
	 * after a user action.
	 *
	 * @param e the action event.
	 */
 	public void actionPerformed( ActionEvent e) {
 		if (DEBUG) System.out.println( "AddServiceAction.actionPerformed( "+e+")");

    	int value = getFileChooser().showDialog( frame, "Open Service");
		
    	if ( value == JFileChooser.APPROVE_OPTION) {
			try {
	            URL url = getFileChooser().getSelectedFile().toURL();
                ExchangerService service = ServiceFactory.FACTORY.createService(properties, url);

				if ( service != null) {
		    		properties.addService( service.getServiceProperties());
					manager.add( service);
				}
			} catch ( Exception exception) {
				JOptionPane.showMessageDialog(	frame,
											    exception.getMessage(),
											    "Service Error",
											    JOptionPane.ERROR_MESSAGE);
			} 
    	}
 	}
 }
