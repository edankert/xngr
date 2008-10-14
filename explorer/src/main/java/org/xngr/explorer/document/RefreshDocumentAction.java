/*
 * $Id: RefreshDocumentAction.java,v 1.8 2007/06/28 13:14:19 edankert Exp $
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
package org.xngr.explorer.document;

import java.awt.event.ActionEvent;
import java.io.IOException;
import java.net.UnknownHostException;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import org.xml.sax.SAXParseException;
import org.xngr.explorer.Explorer;
import org.xngr.utils.DocumentUtilities;
import org.xngr.explorer.ExchangerDocument;

/**
 * An action that can be used to refresh the contents of a 
 * document from disk...
 *
 * @version	$Revision: 1.8 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class RefreshDocumentAction extends AbstractAction {
 	private static final long serialVersionUID = -8143572400968686045L;

    private static final boolean DEBUG = false;
	
	private ExchangerDocument document = null;
	private Explorer explorer = null;

 	/**
	 * The constructor for the action which allows refreshing
	 * the document content from disk.
	 *
	 * @param frame the parent frame.
	 */
 	public RefreshDocumentAction( Explorer explorer) {
		this( explorer, null);
 	}
 	
	/**
	 * The constructor for the action which allows refreshing
	 * the document content from disk.
	 *
	 * @param frame the parent frame.
	 * @param document the initial document.
	 */
	public RefreshDocumentAction( Explorer explorer, ExchangerDocument document) {
		super( "Load");

		if (DEBUG) System.out.println( "RefreshDocumentAction( "+document+")");

		putValue( MNEMONIC_KEY, new Integer( 'L'));
//		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_S, InputEvent.CTRL_MASK, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/RefreshDocumentIcon.gif")));
		putValue( SHORT_DESCRIPTION, "Load Document");

		this.explorer = explorer;
		this.document = document;
		
		setEnabled( false);
	}

	/**
	 * Set the document for the action.
	 *
	 * @param document the document.
	 */
	public void setDocument( ExchangerDocument document) {
		if (DEBUG) System.out.println( "RefreshDocumentAction.setDocument( "+document+")");
		this.document = document;
		
		setEnabled( document != null);
	}
	

	/**
	 * The implementation of the refresh document action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "RefreshDocumentAction.actionPerformed( "+event+")");

		if ( document != null) {
			Runnable runner = new Runnable() {
				public void run()  {
					final String status = explorer.getStatus();
				
					// Enable wait...
					SwingUtilities.invokeLater( new Runnable() {
					    public void run() {
							explorer.setWait( true);
						    explorer.setStatus( "Loading...");
					    }
					});

					try {
						document.load();
					} catch( final SAXParseException e) {
						SwingUtilities.invokeLater( new Runnable() {
						    public void run() {
								DocumentUtilities.handleParseException( e, explorer, document.getURL());
						    }
						});

					} catch( final UnknownHostException e) {
						SwingUtilities.invokeLater( new Runnable() {
						    public void run() {
								JOptionPane.showMessageDialog(	explorer,
															    "Could not find Host: "+e.getMessage()+"\n"+
																"Please make sure you are Connected!",
															    "Error",
															    JOptionPane.ERROR_MESSAGE);
						    }
						});		
					} catch( final IOException e) {
						e.printStackTrace();

						SwingUtilities.invokeLater( new Runnable() {
						    public void run() {
							    JOptionPane.showMessageDialog(	explorer,
							    							    "Could not Load : "+document.getName()+"\n"+
							    								e.getMessage(),
							    							    "Error",
							    							    JOptionPane.ERROR_MESSAGE);
						    }
						});

					} finally {

						// Enable wait...
						SwingUtilities.invokeLater( new Runnable() {
						    public void run() {
								explorer.setWait( false);
							    explorer.setStatus( status);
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
}
