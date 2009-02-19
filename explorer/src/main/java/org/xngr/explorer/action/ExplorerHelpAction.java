/*
 * $Id: ExplorerHelpAction.java,v 1.6 2007/06/28 13:14:22 edankert Exp $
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
import java.awt.event.KeyEvent;
import java.io.File;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;

import org.bounce.util.BrowserLauncher;

/**
 * An action that can be used to show the explorer help information.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class ExplorerHelpAction extends AbstractAction {
 	private static final long serialVersionUID = 2730861306267514985L;
	
 	/**
 	 * The constructor for the action which shows
 	 * the explorer help browser window.
 	 *
 	 * @param frame the parent frame.
 	 */
 	public ExplorerHelpAction() {
 		super("Explorer Help");

	 	putValue(MNEMONIC_KEY, new Integer('H'));
 		putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0, false));
	 	putValue(SMALL_ICON, new ImageIcon(getClass().getResource("/org/xngr/explorer/icons/Help16.gif")));
 		putValue(SHORT_DESCRIPTION, "Explorer Help");
 	}
 	
 	/**
 	 * The implementation of the action that shows the explorer 
	 * help browser window, called after a user action.
 	 *
 	 * @param e the action event.
 	 */
 	public void actionPerformed(ActionEvent e) {
		try {
	 		File file = new File(System.getProperty("user.dir")+File.separator+"help/explorer.htm");

	 		BrowserLauncher.openURL(file.toURI().toString());
		} catch ( Exception x) {
			x.printStackTrace();
		}
 	}
 }
