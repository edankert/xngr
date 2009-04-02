/*
 * $Id: SaveAction.java,v 1.8 2007/06/28 13:14:10 edankert Exp $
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
import java.io.IOException;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;

import org.xml.sax.SAXParseException;

/**
 * Validates the editors text and saves it to disk.
 *
 * @version	$Revision: 1.8 $, $Date: 2007/06/28 13:14:10 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class SaveAction extends AbstractAction {
 	private static final long serialVersionUID = 6832499738508012003L;

    private static final boolean DEBUG = false;
	
	private Editor editor = null;

 	/**
	 * The constructor for the action which saves the 
	 * editors text to disk.
	 *
	 * @param editor the editor pane.
	 */
 	public SaveAction( Editor editor) {
		super( "Save");
		
		putValue( MNEMONIC_KEY, new Integer( 'S'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_S, InputEvent.CTRL_MASK, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/service/editor/icons/Save16.gif")));
		putValue( SHORT_DESCRIPTION, "Save");
		
		this.editor = editor;
 	}
 	
	/**
	 * The implementation of the save action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public synchronized void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "SaveAction.actionPerformed( "+event+")");
		
		// Run in Thread!!!
		Runnable runner = new Runnable() {
			public void run()  {
				Exception exception = null;

				try {
					SwingUtilities.invokeLater( new Runnable() {
					    public void run() {
							editor.setWait( true);
						    editor.setStatus( -1, "Parsing...");
					    }
					});

					editor.validateXml();

				} catch ( final SAXParseException e) {
					exception = e;
					
					SwingUtilities.invokeLater( new Runnable() {
					    public void run() {
							editor.setStatus( e.getLineNumber(), e.getMessage());
					    }
					});
				} catch ( final IOException e) {
					exception = e;
					
					SwingUtilities.invokeLater( new Runnable() {
						public void run() {
						    editor.setStatus( 0, "ERROR: "+e.getMessage());
						}
					});
				} finally {
					try {
						if ( exception == null) {
							SwingUtilities.invokeLater( new Runnable() {
							    public void run() {
								    editor.setStatus( -1, "Saving...");
							    }
							});
						}
	
						editor.save();
	
					} catch ( final SAXParseException e) {
						// Don't report any problem, already reported and 
						// otherwise should not be reported.
					} catch ( final IOException e) {
						// Don't report any problem, already reported and 
						// otherwise should not be reported.
					} catch ( final Throwable t) {
						t.printStackTrace();
					} finally {
						if ( exception == null) {
							SwingUtilities.invokeLater( new Runnable() {
							    public void run() {
								    editor.setStatus( -1, "Done");
							    }
							});
						} 

						SwingUtilities.invokeLater( new Runnable() {
						    public void run() {
								editor.setWait( false);
						    }
						});
					}
				}
			}
		};
		
		// Create and start the thread ...
		Thread thread = new Thread( runner);
		thread.start();
 	}
}
