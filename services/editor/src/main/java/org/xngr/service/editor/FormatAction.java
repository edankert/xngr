/*
 * $Id: FormatAction.java,v 1.6 2007/06/28 13:14:09 edankert Exp $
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
import java.io.IOException;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;

import org.xml.sax.SAXParseException;

/**
 * Formats the editors text.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:09 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class FormatAction extends AbstractAction {
 	private static final long serialVersionUID = 2171317398978751808L;

    private static final boolean DEBUG = false;
	
	private Editor editor = null;

 	/**
	 * The constructor for the action which formats the 
	 * editors text.
	 *
	 * @param editor the editor pane.
	 */
 	public FormatAction( Editor editor) {
		super( "Format");
		
		putValue( MNEMONIC_KEY, new Integer( 'F'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_F4, 0, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/service/editor/icons/Format16.gif")));
		putValue( SHORT_DESCRIPTION, "Format");
		
		this.editor = editor;
 	}
 	
	/**
	 * The implementation of the format action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "FormatAction.actionPerformed( "+event+")");
		
		try {
			editor.format();
		} catch ( SAXParseException e) {
			editor.setStatus( e.getLineNumber(), e.getMessage());
		} catch ( final IOException e) {
		    editor.setStatus( 0, "ERROR: "+e.getMessage());
		} catch ( Exception e) {
			e.printStackTrace();
		}
		
 	}
}
