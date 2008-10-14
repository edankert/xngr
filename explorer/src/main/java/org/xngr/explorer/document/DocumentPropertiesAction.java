/*
 * $Id: DocumentPropertiesAction.java,v 1.4 2007/06/28 13:14:18 edankert Exp $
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

import org.xngr.explorer.ExchangerDocument;

/**
 * An action that can be used to show the properties dialog 
 * for a document (remote and normal).
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:18 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class DocumentPropertiesAction extends AbstractAction {
 	private static final long serialVersionUID = -539782595965488170L;

 	private ExchangerDocument document = null;
 	private DocumentPropertiesDialog dialog = null;
	private RemoteDocumentEditorDialog remoteDialog = null;
	private JFrame frame = null;
	
 	/**
 	 * The constructor for the action which shows
 	 * the properties dialog for the document (remote and normal).
 	 */
 	public DocumentPropertiesAction( JFrame frame) {
 		super( "Properties");
		
		putValue( MNEMONIC_KEY, new Integer( 'P'));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/DocumentPropertiesIcon.gif")));
		putValue( SHORT_DESCRIPTION, "Document Properties");

		dialog = new DocumentPropertiesDialog( frame);
		remoteDialog = new RemoteDocumentEditorDialog( frame);

		this.frame = frame;
		
		setEnabled( false);
 	}

 	/**
 	 * Set the document for the action.
 	 *
 	 * @param the document.
 	 */
 	public void setDocument( ExchangerDocument document) {
 		this.document = document;
		
		setEnabled( document != null);
 	}

 	/**
 	 * The implementation of the document action, called 
 	 * after a user action.
 	 *
 	 * @param the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
	 	if ( document.isRemote()) {
		 	remoteDialog.setProperties( document.getName(), document.getURL().toExternalForm(), document.getProperties().validate());
		 	remoteDialog.setLocationRelativeTo( frame);
		 	remoteDialog.setVisible( true);
		 	
		 	if ( !remoteDialog.isCancelled()) {
		 		try {
		 	        URL url = new URL( remoteDialog.getURL());

		 			if ( url.getProtocol().equalsIgnoreCase( "http")) {
		 				document.getProperties().setValidate( remoteDialog.isValidate());
		 				document.setProperties( url, remoteDialog.getName());
		 			} else {
		 				JOptionPane.showMessageDialog(	frame,
		 											    "The "+url.getProtocol()+" protocol is not supported for a Remote Document!\n",
		 											    "Document Error",
		 											    JOptionPane.ERROR_MESSAGE);
		 			}
		 		} catch ( MalformedURLException mue) {
		 			JOptionPane.showMessageDialog(	frame,
		 										    "Invalid URL: "+remoteDialog.getURL()+"\n"+
		 											mue.getMessage(),
		 										    "Document Error",
		 										    JOptionPane.ERROR_MESSAGE);
		 		} 
		 	}
		
	 	} else {
		 	dialog.setProperties( document);
		 	dialog.setLocationRelativeTo( frame);
		 	dialog.setVisible( true);
	 	}
 	}
 }
