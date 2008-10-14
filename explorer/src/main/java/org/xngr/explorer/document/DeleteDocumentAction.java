/*
 * $Id: DeleteDocumentAction.java,v 1.6 2007/06/28 13:14:19 edankert Exp $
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
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;

import org.xngr.explorer.ExchangerDocument;

/**
 * An action that can be used to delete a document from the
 * application.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class DeleteDocumentAction extends AbstractAction {
 	private static final long serialVersionUID = 2277510427386155879L;
    
    private static final boolean DEBUG = false;
	private DocumentCategory category = null;
	private ExchangerDocument document = null;
	private JFrame parent = null;
	
	/**
	 * The constructor for the action which allows deletion of 
	 * documents from the application.
	 *
	 * @param parent the parent frame.
	 */
	public DeleteDocumentAction( JFrame parent) {
		super( "Remove");

		putValue( MNEMONIC_KEY, new Integer( 'R'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_DELETE, 0, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/RemoveDocumentIcon.gif")));
		putValue( SHORT_DESCRIPTION, "Remove Document");

		this.parent = parent;
		
		setEnabled( false);
	}

	/**
	 * Set the document for the action.
	 *
	 * @param document the document.
	 */
	public void setDocument( ExchangerDocument document) {
		this.document = document;
		
		setEnabled( document != null);
	}
	
	/**
	 * Set the document category for the action.
	 *
	 * @param category the document category.
	 */
	public void setCategory( DocumentCategory category) {
		this.category = category;
	}

	/**
	 * The implementation of the delete document action, called 
	 * after a user action.
	 *
	 * @param the action event.
	 */
	public void actionPerformed( ActionEvent e) {
		if (DEBUG) System.out.println( "DeleteDocumentAction.actionPerformed( "+e+")");

		int value = JOptionPane.showConfirmDialog( 
								parent, 
		    					"Are you sure you want to remove this document?",
								"Please confirm",
		    					JOptionPane.YES_NO_OPTION);
	
		if ( value == JOptionPane.YES_OPTION) {
			category.remove( document);
		}
	}
}
