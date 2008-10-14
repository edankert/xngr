/*
 * $Id: CategoryNode.java,v 1.4 2007/06/28 13:14:23 edankert Exp $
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
package org.xngr.explorer;

import java.util.Enumeration;

import javax.swing.ImageIcon;

import org.xngr.explorer.document.DocumentCategory;

/**
 * The default node for categories.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class CategoryNode extends ExplorerNode {
	private static final long serialVersionUID = 9155904803291513762L;

    private static final ImageIcon ICON = new ImageIcon(ExplorerNode.class.getResource("/org/xngr/explorer/icons/CategoryIcon.gif"));
	private static final ImageIcon SELECTED_ICON = new ImageIcon(ExplorerNode.class.getResource("/org/xngr/explorer/icons/SelectedCategoryIcon.gif"));
	private static final ImageIcon ROOT_ICON = new ImageIcon(ExplorerNode.class.getResource("/org/xngr/explorer/icons/RootCategoryIcon.gif"));
	private DocumentCategory category = null;

	/**
	 * The constructor for a category node.
	 *
	 * @param category the document category for the node.
	 */	
	public CategoryNode( DocumentCategory category) {
		super(category.getName());
		this.category = category;
		
		DocumentCategory[] categories = category.getCategories();
		
		if ( categories != null) {
			for ( int i = 0; i < categories.length; i++) {
				add( new CategoryNode( categories[i]));
			}
		}
	}
	
	/**
	 * Gets the document category for this node.
	 *
	 * @return the category.
	 */	
	public DocumentCategory getCategory() {
		return category;
	}

	/**
	 * Gets the a node for the document category.
	 *
	 * @param category the DocumentCategory.
	 *
	 * @return the node, or null if not found.
	 */	
	@SuppressWarnings("unchecked")
	public CategoryNode getNode( DocumentCategory category) {
		Enumeration<CategoryNode> e = children();

		while ( e.hasMoreElements()) {
			CategoryNode node = e.nextElement();
			CategoryNode result = node.getNode( category);
			
			if ( result != null) {
				return result;
			}
		}
		
		if ( category == this.category) {
			return this;
		}
		
		return null;
	}

	/**
	 * Sets the name for this node.
	 *
	 * @param name the new name.
	 */	
	public void setName( String name) {
		category.setName( name);
	}

	/**
	 * Sets the user object for the category.
	 *
	 * @param object the new name.
	 */	
	public void setUserObject( Object object) {
		setName( (String)object);
	}

	/**
	 * Gets the name for this node.
	 *
	 * @return the name.
	 */	
	public String getName() {
		return category.getName();
	}

	/**
	 * Gets the description for this node.
	 * This description is used for the tooltip text.
	 *
	 * @return the description.
	 */	
	public String getDescription() {
		return category.getName();
	}

	/**
	 * Gets the selected category icon for this node.
	 *
	 * @return the selected category icon.
	 */	
	public ImageIcon getSelectedIcon() {
		if ( category.isRoot()) {
			return ROOT_ICON;
		} 

		return SELECTED_ICON; 
	}

	/**
	 * Gets the default category icon for this node.
	 *
	 * @return the category icon.
	 */	
	public ImageIcon getIcon() {
		if ( category.isRoot()) {
			return ROOT_ICON;
		}

        return ICON; 
	}
	
	public Object getUserObject() {
		return getName();
	}
} 
