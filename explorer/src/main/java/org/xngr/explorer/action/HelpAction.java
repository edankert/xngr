/*
 * $Id: HelpAction.java,v 1.4 2007/06/28 13:14:22 edankert Exp $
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
import java.io.File;

import javax.swing.AbstractAction;

import org.bounce.util.BrowserLauncher;

/**
 * An action that can be used to show the help information.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class HelpAction extends AbstractAction {
 	private static final long serialVersionUID = -3027685354104742846L;
	
 	/**
 	 * The constructor for the action which shows
 	 * the help dialog.
 	 *
 	 * @param frame the parent frame.
 	 */
 	public HelpAction() {
 		super( "Contents");

	 	putValue( MNEMONIC_KEY, new Integer( 'C'));
// 		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_V, InputEvent.CTRL_MASK, false));
 	}
 	
 	/**
 	 * The implementation of the action that shows the help dialog,
 	 * called after a user action.
 	 *
 	 * @param e the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
		try {
	 		File file = new File( System.getProperty( "user.dir")+File.separator+"help/contents.htm");
	 		String url = file.toURI().toString();

	 		BrowserLauncher.openURL( url);
		} catch ( Exception x) {
			x.printStackTrace();
		}
 	}
 }
