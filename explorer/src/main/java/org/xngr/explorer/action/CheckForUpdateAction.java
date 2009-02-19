/*
 * $Id: CheckForUpdateAction.java,v 1.4 2007/06/28 13:14:22 edankert Exp $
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
import java.net.URL;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xngr.explorer.ExchangerIdentity;
import org.xngr.explorer.dialog.UpdateDialog;
import org.xngr.utils.DocumentUtilities;

/**
 * Checks the xngr site for an update.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class CheckForUpdateAction extends AbstractAction {
	private static final long serialVersionUID = -8585513738499175400L;

    private static String version = null;
	private static String downloadURL = null;
	private static String features = null;
	private static Exception exception = null;

	private UpdateDialog dialog = null;
	private JFrame frame = null;

 	/**
 	 * The constructor for the action which checks
 	 * for a new version of the application dialog.
 	 *
 	 * @param frame the parent frame.
 	 */
 	public CheckForUpdateAction( JFrame frame) {
 		super( "Check for Update");

	 	putValue( MNEMONIC_KEY, new Integer( 'U'));
	 	putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/Information16.gif")));
	 	putValue( SHORT_DESCRIPTION, "Update");
		
		this.frame = frame;
// 		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_V, InputEvent.CTRL_MASK, false));
 	}
	
	// Gets the version info (only once)...
	private static void getVersionInfo() {
		// first time...
		if ( version == null && exception == null) {
			try {
				URL url = new URL( "http://www.xngr.org/version.xml");
				Document document = DocumentUtilities.readRemoteDocument( url, false);
				Element root = document.getDocumentElement();

				version 	= DocumentUtilities.getElementTextContent(root, "version");
				features 	= DocumentUtilities.getElementTextContent(root, "features");
				downloadURL	= DocumentUtilities.getElementTextContent(root, "url");
			} catch ( Exception e) {
				exception = e;
			}
		} 
	}

	// Only create one dialog for the parent frame, won't change during the running of the app... 	
	private UpdateDialog getDialog() {
		getVersionInfo();

		if ( (version != null) && !version.equals(ExchangerIdentity.getIdentity().getVersion())) {
			dialog = new UpdateDialog( frame, version, features, downloadURL);
		}
		
		return dialog;
	}
	
 	/**
 	 * The implementation of the action that shows the help dialog,
 	 * called after a user action.
 	 *
 	 * @param e the action event.
 	 */
 	public void actionPerformed( ActionEvent event) {
		UpdateDialog dialog = getDialog();
		
		if ( exception != null) {
			JOptionPane.showMessageDialog(	frame,
										    "Could not establish a Connection!",
										    "Error",
										    JOptionPane.ERROR_MESSAGE);
		} else if ( dialog == null) {
			JOptionPane.showMessageDialog(	frame,
										    "No new version available.",
										    "Check for Update",
										    JOptionPane.INFORMATION_MESSAGE);
		} else {
			dialog.setLocationRelativeTo( frame);
			dialog.setVisible( true);
		}
 	}
 }
