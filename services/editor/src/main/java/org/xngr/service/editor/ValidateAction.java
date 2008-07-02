/*
 * $Id: ValidateAction.java,v 1.6 2007/06/28 13:14:08 edankert Exp $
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
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;

import org.xml.sax.SAXParseException;

/**
 * An action that can be used to validate the XML contents.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:08 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class ValidateAction extends AbstractAction {
 	private static final long serialVersionUID = -955964825247074273L;

    private static final boolean DEBUG = false;
	
	private Editor editor = null;

 	/**
	 * The constructor for the action which allows for validating
	 * the XML content.
	 *
	 * @param editor the XML Editor
	 */
 	public ValidateAction( Editor editor) {
		super( "Parse");

		if (DEBUG) System.out.println( "ValidateAction( "+editor+")");
		
		putValue( MNEMONIC_KEY, new Integer( 'P'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_F6, 0, false));
		
		this.editor = editor;
 	}
 	
	/**
	 * The implementation of the validate action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "ValidateAction.actionPerformed( "+event+")");
		
		// Run in Thread!!!
		Runnable runner = new Runnable() {
			public void run()  {

				try {
					SwingUtilities.invokeLater( new Runnable() {
					    public void run() {
							editor.setWait( true);
						    editor.setStatus( -1, "Parsing...");
					    }
					});

					editor.validateXml();

					SwingUtilities.invokeLater( new Runnable() {
					    public void run() {
							editor.setWait( false);
						    editor.setStatus( -1, "Done");
					    }
					});
				} catch ( final SAXParseException e) {
					SwingUtilities.invokeLater( new Runnable() {
					    public void run() {
							editor.setWait( false);
							editor.setStatus( e.getLineNumber(), e.getMessage());
					    }
					});
				} catch ( final IOException e) {
					SwingUtilities.invokeLater( new Runnable() {
						public void run() {
							editor.setWait( false);
						    editor.setStatus( 0, "ERROR: "+e.getMessage());
						}
					});
				} catch ( final Throwable t) {
					t.printStackTrace();

					SwingUtilities.invokeLater( new Runnable() {
						public void run() {
							editor.setWait( false);
						    editor.setStatus( -100, "ERROR: "+t.getMessage());
						}
					});
				}
			}
		};
		
		// Create and start the thread ...
		Thread thread = new Thread( runner);
		thread.start();
 	}
}
