/*
 * $Id: CategoriesPanel.java,v 1.3 2007/06/28 13:14:23 edankert Exp $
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
 * The Original Code is eXchaNGeR Skeleton code. (org.xngr.skeleton.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.explorer;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.tree.TreePath;

import org.xngr.explorer.document.CategoryListener;
import org.xngr.explorer.document.DocumentCategory;
import org.xngr.explorer.properties.CategoryProperties;

/**
 * The categories panel.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class CategoriesPanel extends TreePanel implements CategoryListener {
	private static final long serialVersionUID = 290573907621176830L;
    private DocumentCategory selectedCategory = null;

	/**
	 * Constructs an explorer view with the ExplorerProperties supplied.
	 *
	 * @param properties the explorer properties.
	 */
	public CategoriesPanel( DocumentCategory root) {
		super(new CategoryNode(root));
		
		getTree().setRootVisible(true);
		getTree().setEditable(true);
//		getTree().getInvokesStopCellEditing()
		
		getTree().addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent event) {
            	System.out.println(event.getOppositeComponent().getParent().getParent());
            	if (event.getOppositeComponent().getParent().getParent() != getTree() && getTree().isEditing()) {
                	getTree().getCellEditor().stopCellEditing();
                }
            }
        });

	}
	
	/**
	 * Creates a new default category in the currently selected category.
	 */
	public void createCategory() {
		CategoryNode node = (CategoryNode)getSelectedNode();
		DocumentCategory parent = node.getCategory();

		DocumentCategory category = new DocumentCategory( parent, new CategoryProperties(parent.getProperties().getElement(), "New Category"));
		
		parent.add( category);

		CategoryNode catNode = new CategoryNode( category);
		addNode( node, catNode);
		getTree().startEditingAtPath( new TreePath( catNode.getPath()));
	}

	/**
	 * Removes the currently selected directory.
	 */
	public void removeCategory() {
		CategoryNode node = (CategoryNode)getSelectedNode();
		CategoryNode parent = (CategoryNode)node.getParent();
		parent.getCategory().remove( node.getCategory());

		getTree().setSelectionPath( new TreePath( parent.getPath()));

		removeNode( node);
	}

	/**
	 * Starts editing the currently selected directory.
	 */
	public void editCategory() {
		CategoryNode node = (CategoryNode)getSelectedNode();

		getTree().startEditingAtPath(new TreePath(node.getPath()));
	}

	/**
	 * Selects the node identified by the category.
	 *
	 * @param category the document category to select the node for.
	 */
	public void selectNode(DocumentCategory category) {
		CategoryNode node = getNode( category);
		
		if ( node != null) {
			TreePath path = new TreePath(node.getPath());
		
			getTree().setSelectionPath( path);
		} else {
			getTree().clearSelection();
		}
	}

	/**
	 * Returns a node for the DocumentCategory supplied.
	 *
	 * @param category the document category to get the node for.
	 *
	 * @param the category node.
	 */
	public CategoryNode getNode( DocumentCategory category) {
		List<DocumentCategory> tree = new ArrayList<DocumentCategory>();
		DocumentCategory parent = category.getParent();

		tree.add(category);
		
		while ( parent != null) {
			tree.add( parent);
			parent = parent.getParent();
		}
		
		CategoryNode node = (CategoryNode)getRoot();
		
		if (node.getCategory() == tree.get(tree.size()-1)) {
			tree.remove(node.getCategory());
			
			for (int i = tree.size(); (i > 0) && (node != null); i--) {
				node = node.getNode(tree.get(i-1));
			}
		} else {
			node = null;
		}
		
		return node;
	}
	
	protected void fireSelectionChanged(ExplorerNode node) {
		if ( selectedCategory != null) {
			selectedCategory.removeCategoryListener( this);
		}
		
		selectedCategory = null;
		
		if ( node != null) {
			selectedCategory = ((CategoryNode)node).getCategory();
			selectedCategory.addCategoryListener( this);
		}
		
		super.fireSelectionChanged( node);
	}
	
// Implementation of CategoryListener
	public void categoryAdded(DocumentCategory category) {
//		CategoryNode node = (CategoryNode)getSelectedNode();
//		addNode( node, new CategoryNode( category));
	}

	public void categoryRemoved(DocumentCategory category) {
//		CategoryNode node = (CategoryNode)getSelectedNode();
//		CategoryNode parent = (CategoryNode)node.getParent();
//
//		getTree().setSelectionPath( new TreePath( parent.getPath()));
//
//		removeNode( node);
//		nodeChanged( parent);
	}

	public void categoryChanged(DocumentCategory category) {
		nodeChanged(getSelectedNode());
	}
} 
