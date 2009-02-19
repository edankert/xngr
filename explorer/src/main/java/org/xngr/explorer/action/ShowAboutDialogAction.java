/*
 * $Id: ShowAboutDialogAction.java,v 1.4 2007/06/28 13:14:22 edankert Exp $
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
import javax.swing.ImageIcon;
import javax.swing.JFrame;

import org.xngr.explorer.dialog.AboutDialog;

/**
 * An action that can be used to show the about dialog.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class ShowAboutDialogAction extends AbstractAction {
 	private static final long serialVersionUID = 6646176308317718150L;

 	private AboutDialog dialog = null;
	
 	/**
 	 * The constructor for the action which shows
 	 * the about dialog.
 	 *
 	 * @param frame the parent frame.
 	 */
 	public ShowAboutDialogAction( JFrame frame) {
 		super( "About");
		
		putValue( MNEMONIC_KEY, new Integer( 'A'));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/About16.gif")));
		putValue( SHORT_DESCRIPTION, "About");

		dialog = new AboutDialog( frame);
 	}
 	
 	/**
 	 * The implementation of the action that shows the about dialog,
 	 * called after a user action.
 	 *
 	 * @param e the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
 		dialog.setLocationRelativeTo( dialog.getOwner());
 		dialog.setVisible( true);
 	}
 }
