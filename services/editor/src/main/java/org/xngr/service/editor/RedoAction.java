/*
 * $Id: RedoAction.java,v 1.4 2007/06/28 13:14:10 edankert Exp $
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
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;

/**
 * An action that can be used to redo a previous undo 
 * Xml Editor.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:10 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class RedoAction extends AbstractAction {
 	private static final long serialVersionUID = 3008193294999635611L;

    private static final boolean DEBUG = false;
	
	private Editor editor = null;

 	/**
	 * The constructor for the action which allows to redo 
	 * a previous undo.
	 *
	 * @param editor the Editor.
	 */
 	public RedoAction( Editor editor) {
		super( "Redo");
		
		if (DEBUG) System.out.println( "RedoAction( "+editor+")");
		
		putValue( MNEMONIC_KEY, new Integer( 'R'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_Y, InputEvent.CTRL_MASK, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/service/editor/icons/Redo16.gif")));
		putValue( SHORT_DESCRIPTION, "Redo");

		this.editor = editor;
 	}
	 	
	/**
	 * The implementation of the redo action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "RedoAction.actionPerformed( "+event+")");
		
		editor.redo();
 	}
}
