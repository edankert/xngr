/*
 * $Id: DeleteCategoryAction.java,v 1.4 2007/06/28 13:14:19 edankert Exp $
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
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;

import org.xngr.explorer.Explorer;

/**
 * An action that can be used to delete a category from the
 * application.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class DeleteCategoryAction extends AbstractAction {
	private static final long serialVersionUID = 6969760367119203125L;
    
    private Explorer explorer = null;
	
	/**
	 * The constructor for the action which allows deletion of 
	 * categories from the application.
	 *
	 * @param explorer the parent frame.
	 */
	public DeleteCategoryAction( Explorer explorer) {
		super( "Delete Category");

		putValue( MNEMONIC_KEY, new Integer( 'D'));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/RemoveCategoryIcon.gif")));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_DELETE, 0, false));
		putValue( SHORT_DESCRIPTION, "Delete Category");

		this.explorer = explorer;

		setEnabled( false);
	}

	/**
	 * Set the document category for the action.
	 *
	 * @param category the document category.
	 */
	public void setCategory( DocumentCategory category) {
		if ( category != null) {
			if ( !category.isEmpty() || category.isRoot()) {
				setEnabled( false);
			} else {
				setEnabled( true);
			}
		} else { 
			setEnabled( false);
		}
	}

	/**
	 * The implementation of the delete category action, called 
	 * after a user action.
	 *
	 * @param the action event.
	 */
	public void actionPerformed( ActionEvent e) {
		int value = JOptionPane.showConfirmDialog( 
								explorer, 
		    					"Are you sure you want to remove this category?",
								"Please confirm",
		    					JOptionPane.YES_NO_OPTION);
	
		if ( value == JOptionPane.YES_OPTION) {
			explorer.getCategoriesPanel().removeCategory();
		}
	}
}
