/*
 * $Id: AddRemoteDocumentAction.java,v 1.4 2007/06/28 13:14:19 edankert Exp $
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
import java.net.MalformedURLException;
import java.net.URL;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import org.xngr.explorer.properties.DocumentProperties;
import org.xngr.explorer.ExchangerDocument;

/**
 * An action that can be used to add a new remote document to the
 * application.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class AddRemoteDocumentAction extends AbstractAction {
 	private static final long serialVersionUID = -7337079187216048038L;
    
    private DocumentCategory category = null;
 	private RemoteDocumentEditorDialog dialog = null;
 	private JFrame frame = null;
	
 	/**
	 * The constructor for the action which allows addition of 
	 * remote documents to the application.
	 *
	 * @param frame the parent frame.
	 */
 	public AddRemoteDocumentAction( JFrame frame) {
 		super( "Add Remote Document");

		putValue( MNEMONIC_KEY, new Integer( 't'));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/AddRemoteDocumentIcon.gif")));
		putValue( SHORT_DESCRIPTION, "Add Remote Document");

		this.frame = frame;
		dialog = new RemoteDocumentEditorDialog( frame);
		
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

	/**
	 * The implementation of the add document action, called 
	 * after a user action.
	 *
	 * @param the action event.
	 */
 	public void actionPerformed( ActionEvent e) {

		dialog.setProperties( "", "http://", false);
		dialog.setLocationRelativeTo( frame);
		dialog.setVisible( true);
		
		if ( !dialog.isCancelled() && dialog.getName() != null && dialog.getName().length() > 1) {
		
			try {
		        URL url = new URL( dialog.getURL());

				if ( url.getProtocol().equalsIgnoreCase( "http")) {
				
					if ( category.find( url) == null) {
                        DocumentProperties properties = new DocumentProperties(category.getProperties().getElement().getOwnerDocument(), url, dialog.getName(), dialog.isValidate());
                        ExchangerDocument document = new ExchangerDocument(properties);
						
						category.add(document);
					}
				} else {
					JOptionPane.showMessageDialog(	frame,
												    "The "+url.getProtocol()+" protocol is not supported for a Remote Document!\n",
												    "Document Error",
												    JOptionPane.ERROR_MESSAGE);
				}
			} catch ( MalformedURLException mue) {
				JOptionPane.showMessageDialog(	frame,
											    "Invalid URL: "+dialog.getURL()+"\n"+
												mue.getMessage(),
											    "Document Error",
											    JOptionPane.ERROR_MESSAGE);
			} 
 		}
 	}
 }
