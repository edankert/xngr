/*
 * $Id: FindNextAction.java,v 1.4 2007/06/28 13:14:09 edankert Exp $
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

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;

/**
 * An action that can be used to search the contents of the
 * Xml Editor.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:09 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class FindNextAction extends AbstractAction {
 	private static final long serialVersionUID = 2224104593317366345L;

    private static final boolean DEBUG = false;
	
	private Editor editor = null;
	private String search = null;
	private boolean matchCase = false; 
	private boolean down = false; 

 	/**
	 * The constructor for the action which allows for searching 
	 * the Xml Editor content.
	 *
	 * @param editor the XML Editor
	 */
 	public FindNextAction( Editor editor) {
		super( "Find Next");
		
		if (DEBUG) System.out.println( "FindNextAction( "+editor+")");
		
		putValue( MNEMONIC_KEY, new Integer( 'N'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_F3, 0, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/service/editor/icons/FindAgain16.gif")));
		putValue( SHORT_DESCRIPTION, "Find Next");

		this.editor = editor;
		setEnabled( false);
 	}
 	
	/**
	 * Sets the previous search values. 
	 *
	 * @param search the previous search string.
	 * @param matchCase the previous matchCase value.
	 * @param down the previous direction value.
	 */
	public void setValues( String search, boolean matchCase, boolean down) {
		if ( search != null && (search.length() > 0)) {
			setEnabled( true);
		}
		
		this.search = search;
		this.matchCase = matchCase;
		this.down = down;
	}

	/**
	 * The implementation of the find next action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "FindNextAction.actionPerformed( "+event+")");

		editor.search( search, matchCase, down);
 	}
}
