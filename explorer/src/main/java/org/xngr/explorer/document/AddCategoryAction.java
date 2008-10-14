/*
 * $Id: AddCategoryAction.java,v 1.4 2007/06/28 13:14:19 edankert Exp $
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

import org.xngr.explorer.Explorer;

/**
 * An action that can be used to add a new category to the
 * application.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class AddCategoryAction extends AbstractAction {

	 private static final long serialVersionUID = 2622336963064888991L;

     private Explorer explorer = null;
	 private DocumentCategory parent = null;
	
 	/**
	 * The constructor for the action which allows addition of 
	 * categories to the application.
	 *
	 * @param explorer the parent explorer.
	 */
	public AddCategoryAction( Explorer explorer) {
		 super( "New Category");

		 putValue( MNEMONIC_KEY, new Integer( 'N'));
		 putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/AddCategoryIcon.gif")));
		 putValue( SHORT_DESCRIPTION, "New Category");

		 this.explorer = explorer;
		 
		 setEnabled( false);
	}
 	
	/**
	 * Set the document category for the action.
	 *
	 * @param category the document category.
	 */
	public void setCategory( DocumentCategory category) {
		this.parent = category;
		
		setEnabled( parent != null);
	}

	/**
	 * The implementation of the add category action, called 
	 * after a user action.
	 *
	 * @param the action event.
	 */
 	public void actionPerformed( ActionEvent e) {
		explorer.getCategoriesPanel().createCategory();
 	}
 }
