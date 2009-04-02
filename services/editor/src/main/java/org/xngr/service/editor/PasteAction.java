/*
 * $Id: PasteAction.java,v 1.4 2007/06/28 13:14:11 edankert Exp $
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
import java.awt.event.InputEvent;

import javax.swing.AbstractAction;
import javax.swing.JEditorPane;
import javax.swing.KeyStroke;
import javax.swing.ImageIcon;

/**
 * An action that can be used to paste from the clipboard.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:11 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class PasteAction extends AbstractAction {
 	private static final long serialVersionUID = -683520553203363869L;

    private static final boolean DEBUG = false;
	
	private JEditorPane editor = null;

 	/**
	 * The constructor for the action which allows for searching 
	 * the Xml Editor content.
	 *
	 * @param editor the XML Editor
	 */
 	public PasteAction(JEditorPane editor) {
		super( "Paste");
		
		if (DEBUG) System.out.println( "PasteAction( "+editor+")");
		
		putValue( MNEMONIC_KEY, new Integer( 'P'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_V, InputEvent.CTRL_MASK, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/service/editor/icons/Paste16.gif")));
		putValue( SHORT_DESCRIPTION, "Paste");

		this.editor = editor;
 	}
 	
	/**
	 * The implementation of the search action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "FindAction.actionPerformed( "+event+")");
		
		editor.paste();
 	}
}
