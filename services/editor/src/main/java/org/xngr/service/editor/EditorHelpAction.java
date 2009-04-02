/*
 * $Id: EditorHelpAction.java,v 1.5 2007/06/28 13:14:09 edankert Exp $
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
 * The Initial Developer of the Original Code is Cladonia Ltd.. Portions created 
 * by the Initial Developer are Copyright (C) 2002 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@cladonia.com>
 */
package org.xngr.service.editor;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;

import org.bounce.util.BrowserLauncher;

/**
 * An action that can be used to show the editor help information.
 *
 * @version	$Revision: 1.5 $, $Date: 2007/06/28 13:14:09 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class EditorHelpAction extends AbstractAction {
 	private static final long serialVersionUID = 7450506796430632980L;
	
 	/**
 	 * The constructor for the action which shows
 	 * the editor help browser window.
 	 *
 	 * @param frame the parent frame.
 	 */
 	public EditorHelpAction() {
 		super( "Editor Help");

	 	putValue( MNEMONIC_KEY, new Integer( 'H'));
 		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_F1, 0, false));
	 	putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/service/editor/icons/Help16.gif")));
 		putValue( SHORT_DESCRIPTION, "Help");
 	}
 	
 	/**
 	 * The implementation of the action that shows the editor
	 * help browser window, called after a user action.
 	 *
 	 * @param e the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
		try {
	 		File file = new File( System.getProperty( "user.dir")+File.separator+"help/editor.htm");
	 		String url = file.toURI().toString();

	 		BrowserLauncher.openURL( url);
		} catch ( Exception x) {
			x.printStackTrace();
		}
 	}
 }
