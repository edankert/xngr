/*
 * $Id: TreePanel.java,v 1.8 2007/06/28 13:14:23 edankert Exp $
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

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.ToolTipManager;
import javax.swing.border.EmptyBorder;
import javax.swing.event.EventListenerList;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;

import org.bounce.QPanel;
import org.bounce.QTree;
import org.bounce.event.DoubleClickListener;
import org.bounce.event.PopupListener;

/**
 * A panel that holds a tree that can display explorer nodes.
 *
 * @version	$Revision: 1.8 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class TreePanel extends JPanel {
	private static final long serialVersionUID = -4573753265083567344L;

	private EventListenerList listeners = null;

	private QTree tree = null;
	private JScrollPane scrollPane = null;

	/**
	 * Constructs an explorer view with the ExplorerProperties supplied.
	 *
	 * @param root the root node.
	 */
	public TreePanel(DefaultTreeModel model, DefaultTreeCellRenderer renderer) {
		super(new BorderLayout());
		
		listeners = new EventListenerList();
		
		QPanel treePanel = new QPanel(new BorderLayout());
		treePanel.setBackground(Color.white);
		treePanel.setBorder(new EmptyBorder(2, 2, 2, 2));

		tree = new QTree(model);
		tree.putClientProperty("JTree.lineStyle", "None");
		tree.setCellRenderer(renderer);
		
		ToolTipManager.sharedInstance().registerComponent(tree);

		tree.setEditable(false);
		tree.setShowsRootHandles(true);
		tree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
//		tree.setOpaque(false);
//		ExplorerCellRenderer renderer = new ExplorerCellRenderer();
//		tree.setCellRenderer(renderer);
		tree.setRootVisible(true);
//		tree.setCellEditor(new ExplorerCellEditor(tree, renderer));
		tree.setExpandsSelectedPaths(true);

		tree.addTreeSelectionListener(new TreeSelectionListener() {
			public void valueChanged(TreeSelectionEvent event) {
			    fireSelectionChanged(getSelectedNode());
			}
		});

		tree.addMouseListener( new PopupListener() {
			public void popupTriggered( MouseEvent e) {
				TreePath path = tree.getPathForLocation( e.getX(), e.getY());

				if ( path != null && path.equals( tree.getSelectionPath())) {
					ExplorerNode node = (ExplorerNode) path.getLastPathComponent();
					
					firePopupTriggered( e, node);
				}
			}
		});
		
		tree.addMouseListener( new DoubleClickListener() {
			public void doubleClicked( MouseEvent e) {
				TreePath path = tree.getPathForLocation( e.getX(), e.getY());

				if ( path != null && path.equals( tree.getSelectionPath())) {
					DefaultMutableTreeNode node = (DefaultMutableTreeNode)path.getLastPathComponent();
					
					fireDoubleClicked( e, node);
				}
			}
		});

		treePanel.add( tree, BorderLayout.CENTER);

		scrollPane = new JScrollPane(	treePanel,
										JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
										JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

		/**
		 * Work around to make sure the scroll pane shows the vertical 
		 * scrollbar for the first time when resized to a size small enough.
		 * JDK 1.3.0-C 
		 *
		 * Got work around from Bug ID: 4243631 (It should be fixed...)
		 *
		 * ED: Check with JDK1.4
		 */
		scrollPane.getViewport().addComponentListener( new ComponentAdapter() {
			public void componentResized( ComponentEvent e) {
				scrollPane.doLayout();
			}
		});
		
		scrollPane.setBorder(null);
		
		add(scrollPane, BorderLayout.CENTER);
	
//		treeModel.nodeStructureChanged( root);
	}
	
//	/**
//	 * Adds a node to the parent and fires an event for the 
//	 * tree model.
//	 *
//	 * @param parent the parent node.
//	 * @param node the node that needs to be added.
//	 */
//	public void addNode( ExplorerNode parent, ExplorerNode node) {
//		int[] index = new int[1];
//
//		index[0] = parent.add( node);
//		((DefaultTreeModel)tree.getModel()).nodesWereInserted( parent, index);
//	}

	/**
	 * Removes a category from the explorer panel.
	 *
	 * @param the node for the document.
	 */
	public void removeNode( ExplorerNode node) {
		((DefaultTreeModel)tree.getModel()).removeNodeFromParent( node);
	}

	/**
	 * Fires a structure changed event.
	 *
	 * @param the node for the document.
	 */
	public void nodeChanged(DefaultMutableTreeNode node) {
		((DefaultTreeModel)tree.getModel()).nodeStructureChanged( node);
	}

	/**
	 * Gets the trees root node.
	 *
	 * @return the trees root node.
	 */
	public DefaultMutableTreeNode getRoot() {
		return (DefaultMutableTreeNode)tree.getModel().getRoot();
	}

	/**
	 * Gets the tree component.
	 *
	 * @return the tree component.
	 */
	public JTree getTree() {
		return tree;
	}

	/**
	 * Returns the currently selected node, null if nothing 
	 * has been selected.
	 *
	 * @return an explorer node.
	 */
	public DefaultMutableTreeNode getSelectedNode() {
		DefaultMutableTreeNode node = null;
		TreePath path = tree.getSelectionPath();
		
		if ( path != null) {
			node = (DefaultMutableTreeNode)path.getLastPathComponent();
		}	
	
		return node;
	}

	/**
	 * Sets the selected node. 
	 *
	 * @param node the explorer node.
	 */
	public void setSelectedNode( ExplorerNode node) {
		if ( node != null) {
			tree.setSelectionPath( new TreePath( node.getPath()));
		} else {
			tree.clearSelection();
		}
	}

	/**
	 * Sets the selected node. 
	 *
	 * @param node the explorer node.
	 */
	public void setPreferredFont(Font font) {
		tree.setFont(font);
		tree.updateUI();
	}

	/** 
	 * Adds an Explorer listener to the list of listeners.
	 *
	 * @param the explorer listener.
	 */
	public void addTreePanelListener( TreePanelListener listener) {
		listeners.add( TreePanelListener.class, listener);
	}

	/** 
	 * Removes an Explorer listener from the list of listeners.
	 *
	 * @param the explorer listener.
	 */
	public void removeTreePanelListener( TreePanelListener listener) {
		listeners.remove( TreePanelListener.class, listener);
	}

	/** 
	 * Notifies the listeners about a popup trigger on a node.
	 *
	 * @param the mouse event.
	 * @param the node.
	 */
	protected void fireSelectionChanged(DefaultMutableTreeNode node) {
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == TreePanelListener.class) {
				((TreePanelListener)list[i+1]).selectionChanged( node);
		    }
		}
	}

	/** 
	 * Notifies the listeners about a popup trigger on a node.
	 *
	 * @param the mouse event.
	 * @param the node.
	 */
	protected void firePopupTriggered( MouseEvent event, ExplorerNode node) {
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == TreePanelListener.class) {
				((TreePanelListener)list[i+1]).popupTriggered( event, node);
		    }
		}
	}

	/** 
	 * Notifies the listeners about a double click on a node.
	 *
	 * @param the mouse event.
	 * @param the node.
	 */
	protected void fireDoubleClicked(MouseEvent event, DefaultMutableTreeNode node) {
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == TreePanelListener.class) {
				((TreePanelListener)list[i+1]).doubleClicked( event, node);
		    }
		}
	}
} 
