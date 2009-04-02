/*
 * $Id: TagAction.java,v 1.3 2007/06/28 13:14:09 edankert Exp $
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
import javax.swing.KeyStroke;
import javax.swing.ImageIcon;

/**
 * An action that can be used to tag the selected text.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:09 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class TagAction extends AbstractAction {
 	private static final long serialVersionUID = -2692066086613934746L;

    private static final boolean DEBUG = false;
	
	private TagDialog dialog = null;
	private Editor editor = null;

 	/**
	 * The constructor for the action which tags the selected text.
	 *
	 * @param editor the XML Editor
	 */
 	public TagAction( Editor editor) {
		super( "Tag...");
		
		if (DEBUG) System.out.println( "TagAction( "+editor+")");
		
		putValue( MNEMONIC_KEY, new Integer( 'T'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_T, InputEvent.CTRL_MASK, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/service/editor/icons/Tag16.gif")));
		putValue( SHORT_DESCRIPTION, "Tag...");

		this.editor = editor;
 	}
 	
	/**
	 * The implementation of the tag action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "TagAction.actionPerformed( "+event+")");
		
		if ( dialog == null) {
			dialog = new TagDialog( editor);
		}

		dialog.init();
		dialog.setVisible( true);
 	}
}
