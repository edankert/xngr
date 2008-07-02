/*
 * $Id: LoadAction.java,v 1.2 2007/06/28 13:14:09 edankert Exp $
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
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;

/**
 * Loads the editors text from file.
 *
 * @version	$Revision: 1.2 $, $Date: 2007/06/28 13:14:09 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class LoadAction extends AbstractAction {
 	private static final long serialVersionUID = -5121401334515867374L;

    private static final boolean DEBUG = false;
	
	private Editor editor = null;

 	/**
	 * The constructor for the action which loads the 
	 * editors text from file.
	 *
	 * @param editor the editor pane.
	 */
 	public LoadAction( Editor editor) {
		super( "Load");
		
		putValue( MNEMONIC_KEY, new Integer( 'L'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_L, InputEvent.CTRL_MASK, false));
		putValue( SHORT_DESCRIPTION, "Re load");
		
		this.editor = editor;
 	}
 	
	/**
	 * The implementation of the save action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public synchronized void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "LoadAction.actionPerformed( "+event+")");
		
		// Run in Thread!!!
		Runnable runner = new Runnable() {
			public void run()  {

				SwingUtilities.invokeLater( new Runnable() {
				    public void run() {
						editor.setWait( true);
					    editor.setStatus( -1, "Loading...");
				    }
				});

				SwingUtilities.invokeLater( new Runnable() {
				    public void run() {
						try {
						    editor.load();
					    } catch ( final Throwable t) {
					    	t.printStackTrace();
		
					    	SwingUtilities.invokeLater( new Runnable() {
					    		public void run() {
					    			editor.setWait( false);
					    		    editor.setStatus( -1, "ERROR: "+t.getMessage());
					    		}
					    	});
					    }
							
				    }
				});

				SwingUtilities.invokeLater( new Runnable() {
				    public void run() {
						editor.setWait( false);
					    editor.setStatus( -1, "Done");
				    }
				});
			}
		};
		
		// Create and start the thread ...
		Thread thread = new Thread( runner);
		thread.start();
 	}
}
