/*
 * $Id: CloseAction.java,v 1.3 2007/06/28 13:14:10 edankert Exp $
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

import javax.swing.AbstractAction;

/**
 * An action that can be used to close the Xml Editor.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:10 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class CloseAction extends AbstractAction {
 	private static final long serialVersionUID = -5080943119951305826L;

    private static final boolean DEBUG = false;
	
	private Editor editor = null;

 	/**
	 * The constructor for the action which allows for closing 
	 * the Xml Editor.
	 *
	 * @param editor the XML Editor
	 */
 	public CloseAction( Editor editor) {
		super( "Close");
		
		if (DEBUG) System.out.println( "CloseAction( "+editor+")");
		
		putValue( MNEMONIC_KEY, new Integer( 'C'));
//		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_F, InputEvent.CTRL_MASK, false));

		this.editor = editor;
 	}
 	
	/**
	 * The implementation of the close action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "CloseAction.actionPerformed( "+event+")");
		
		editor.close();
 	}
}
