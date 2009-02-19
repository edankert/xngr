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
package org.xngr.explorer.action;

import java.awt.event.ActionEvent;
import java.net.URI;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

import org.xngr.explorer.dialog.DocumentPropertiesDialog;

/**
 * An action that can be used to show the properties dialog 
 * for a document (remote and normal).
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:18 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class DocumentPropertiesAction extends AbstractAction {
 	private static final long serialVersionUID = -539782595965488170L;

 	private URI uri = null;
 	private DocumentPropertiesDialog dialog = null;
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

		this.frame = frame;
		
		setEnabled( false);
 	}

 	/**
 	 * Set the document for the action.
 	 *
 	 * @param the document.
 	 */
 	public void setURI(URI uri) {
		setEnabled(uri != null);
 	}

 	/**
 	 * The implementation of the document action, called 
 	 * after a user action.
 	 *
 	 * @param the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
	 	dialog.setProperties(uri);
	 	dialog.setLocationRelativeTo( frame);
	 	dialog.setVisible( true);
 	}
 }
