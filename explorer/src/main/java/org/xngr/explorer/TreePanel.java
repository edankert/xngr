/*
 * $Id$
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
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.ToolTipManager;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeSelectionModel;

import org.bounce.QPanel;
import org.bounce.QTree;

/**
 * A panel that holds a tree that can display explorer nodes.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class TreePanel extends JPanel {
	private static final long serialVersionUID = -4573753265083567344L;

	private QTree tree = null;
	private JScrollPane scrollPane = null;

	/**
	 * Constructs an explorer view with the ExplorerProperties supplied.
	 * 
	 * @param root
	 *            the root node.
	 */
	public TreePanel(DefaultTreeCellRenderer renderer) {
		super(new BorderLayout());

		QPanel treePanel = new QPanel(new BorderLayout());
		treePanel.setBackground(Color.white);
		treePanel.setBorder(new EmptyBorder(2, 2, 2, 2));

		tree = new QTree();
		tree.setModel(new DefaultTreeModel(null));
		tree.putClientProperty("JTree.lineStyle", "None");
		tree.setCellRenderer(renderer);

		ToolTipManager.sharedInstance().registerComponent(tree);

		tree.setEditable(false);
		tree.setShowsRootHandles(true);
		tree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
		tree.setRootVisible(true);
		tree.setExpandsSelectedPaths(true);

		treePanel.add(tree, BorderLayout.CENTER);

		scrollPane = new JScrollPane(treePanel, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

		scrollPane.getVerticalScrollBar().setUnitIncrement(16);

		/**
		 * Work around to make sure the scroll pane shows the vertical scrollbar
		 * for the first time when resized to a size small enough. JDK 1.3.0-C
		 * 
		 * Got work around from Bug ID: 4243631 (It should be fixed...)
		 * 
		 * ED: Check with JDK1.4
		 */
		scrollPane.getViewport().addComponentListener(new ComponentAdapter() {
			public void componentResized(ComponentEvent e) {
				scrollPane.doLayout();
			}
		});

		scrollPane.setBorder(null);

		add(scrollPane, BorderLayout.CENTER);
	}

	/**
	 * Removes a category from the explorer panel.
	 * 
	 * @param the
	 *            node for the document.
	 */
	public void removeNode(ExplorerTreeNode node) {
		((DefaultTreeModel) tree.getModel()).removeNodeFromParent(node);
	}

	/**
	 * Fires a structure changed event.
	 * 
	 * @param the
	 *            node for the document.
	 */
	public void nodeChanged(DefaultMutableTreeNode node) {
		((DefaultTreeModel) tree.getModel()).nodeStructureChanged(node);
	}

	/**
	 * Gets the trees root node.
	 * 
	 * @return the trees root node.
	 */
	public DefaultMutableTreeNode getRoot() {
		return (DefaultMutableTreeNode) tree.getModel().getRoot();
	}

	/**
	 * Gets the tree component.
	 * 
	 * @return the tree component.
	 */
	public JTree getTree() {
		return tree;
	}
}
