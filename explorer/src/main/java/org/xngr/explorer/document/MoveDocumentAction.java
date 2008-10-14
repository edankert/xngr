/*
 * $Id: MoveDocumentAction.java,v 1.3 2007/06/28 13:14:19 edankert Exp $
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

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

import org.xngr.explorer.Explorer;
import org.xngr.explorer.ExchangerDocument;

/**
 * An action that can be used to move documents.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class MoveDocumentAction extends AbstractAction {
 	private static final long serialVersionUID = 739718135198361668L;

    private static final boolean DEBUG = false;

 	private ExchangerDocument document = null;
 	private DocumentCategory category = null;
 	private SelectCategoryDialog dialog = null;
 	private JFrame frame = null;
	
 	/**
	 * The constructor for the action which allows moving of documents.
	 *
	 * @param frame the parent frame.
	 */
 	public MoveDocumentAction( Explorer explorer) {
 		super( "Move");

 		if (DEBUG) System.out.println( "AddDocumentAction( "+frame+", "+category+")");

		putValue( MNEMONIC_KEY, new Integer( 'v'));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/MoveDocumentIcon.gif")));
		putValue( SHORT_DESCRIPTION, "Move Document");

		this.frame = explorer;
		
		dialog = new SelectCategoryDialog( explorer, explorer.getRootCategory());
		dialog.setLocationRelativeTo( frame);
		
		setEnabled( false);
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
	 * Set the document for the action.
	 *
	 * @param document the document.
	 */
	public void setDocument( ExchangerDocument document) {
		this.document = document;
		
		setEnabled( document != null);
	}

	/**
	 * The implementation of the move document action, called 
	 * after a user action.
	 *
	 * @param the action event.
	 */
 	public void actionPerformed( ActionEvent e) {
 		if (DEBUG) System.out.println( "MoveDocumentAction.actionPerformed( "+e+")");

		dialog.init();
		dialog.setVisible( true);
		
		if ( !dialog.isCancelled()) {
			DocumentCategory newCategory = dialog.getSelectedCategory();
			// use a copy here, since the remove will force an update of the document...
			ExchangerDocument documentCopy = document;
			
			if ( newCategory != null) {
				category.remove( documentCopy);
				newCategory.add( documentCopy);
			}
 		}
 	}
 }
