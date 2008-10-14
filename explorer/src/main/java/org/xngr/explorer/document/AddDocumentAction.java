/*
 * $Id: AddDocumentAction.java,v 1.11 2007/06/28 13:14:19 edankert Exp $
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

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import org.bounce.DefaultFileFilter;
import org.xml.sax.SAXParseException;
import org.xngr.explorer.ExchangerDocument;
import org.xngr.explorer.Explorer;
import org.xngr.explorer.properties.DocumentProperties;
import org.xngr.utils.DocumentUtilities;

/**
 * An action that can be used to add a new document to the
 * application.
 *
 * @version	$Revision: 1.11 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class AddDocumentAction extends AbstractAction {
 	private static final long serialVersionUID = -7053674069896424135L;

    private static final boolean DEBUG = false;

 	private DocumentCategory category = null;
 	private JFileChooser chooser = null;
 	private JDialog dialog = null;
 	private Explorer explorer = null;
 	private JCheckBox validate = null;
 	private int result = JFileChooser.ERROR_OPTION;
	
 	/**
	 * The constructor for the action which allows addition of 
	 * documents to the application.
	 *
	 * @param frame the parent frame.
	 */
 	public AddDocumentAction( Explorer explorer) {
 		super( "Add Document");

 		if (DEBUG) System.out.println( "AddDocumentAction( "+explorer+", "+category+")");

		putValue( MNEMONIC_KEY, new Integer( 'A'));
//		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_N, InputEvent.CTRL_MASK, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/AddDocumentIcon.gif")));
		putValue( SHORT_DESCRIPTION, "Add Document");

		this.explorer = explorer;
		
		setEnabled( false);
 	}
 	
	/**
	 * Set the document category for the action.
	 *
	 * @param category the document category.
	 */
	public void setCategory( DocumentCategory category) {
		this.category = category;
		
		setEnabled( category != null);
	}

	// The creation of the file chooser causes an inspection of all 
	// the drives, this can take some time so only do this when necessary.
	private JDialog getFileChooserDialog() {
		if ( dialog == null) {
			chooser = new JFileChooser();
			chooser.setMultiSelectionEnabled( true);
			chooser.setFileFilter( new DefaultFileFilter( "xml", "XML Document"));
			chooser.setDialogType( JFileChooser.OPEN_DIALOG);

			chooser.addActionListener( new ActionListener() {
				public void actionPerformed( ActionEvent e) {
					if ( e.getActionCommand().equals( JFileChooser.APPROVE_SELECTION)) {
						result = JFileChooser.APPROVE_OPTION;
					} else if ( e.getActionCommand().equals( JFileChooser.CANCEL_SELECTION)) {
						result = JFileChooser.CANCEL_OPTION;
					} else {
						result = JFileChooser.ERROR_OPTION;
					}
					
					dialog.setVisible( false);
				}
			});
			
			validate = new JCheckBox( "Validate");
			validate.setHorizontalTextPosition( JCheckBox.LEFT);
			validate.setBorder( null);
			
			JPanel validatePanel = new JPanel( new FlowLayout( FlowLayout.RIGHT, 0, 0));
			validatePanel.setBorder( new EmptyBorder( 0, 10, 10, 10));
			validatePanel.add( validate);

			JPanel panel = new JPanel( new BorderLayout());
			panel.add( chooser, BorderLayout.CENTER);
			panel.add( validatePanel, BorderLayout.SOUTH);
			
			dialog = new JDialog( explorer, "Open XML Document", true);

			dialog.setContentPane( panel);

			dialog.setLocationRelativeTo( explorer);
			dialog.pack();
		}
		
		chooser.rescanCurrentDirectory();
		validate.setSelected( false);
		
		return dialog;
	}
	
	/**
	 * The implementation of the add document action, called 
	 * after a user action.
	 *
	 * @param the action event.
	 */
 	public void actionPerformed( ActionEvent e) {
 		if (DEBUG) System.out.println( "AddDocumentAction.actionPerformed( "+e+")");

		getFileChooserDialog().setVisible(true);
		
		if ( result == JFileChooser.APPROVE_OPTION) {
			File file[] = chooser.getSelectedFiles();
			
			for ( int i = 0; i < file.length; i++) {
			
				try {
			        URL url = file[i].toURL();

					if ( category.find( url) == null) {
                        DocumentProperties properties = new DocumentProperties(category.getProperties().getElement().getOwnerDocument(), url, validate.isSelected());

                        final ExchangerDocument document = new ExchangerDocument(properties);
						final String status = explorer.getStatus();

						category.add(document);
						
						Runnable runner = new Runnable() {
							public void run()  {
							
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
				} catch ( MalformedURLException mue) {
					// This should never happen, just report and continue				
					mue.printStackTrace();
				}
			}
					
 		}
 	}
 }
