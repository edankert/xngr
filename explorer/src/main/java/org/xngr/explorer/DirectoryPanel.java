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

import java.io.File;
import java.util.Arrays;

import javax.swing.event.TreeExpansionEvent;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.event.TreeWillExpandListener;
import javax.swing.filechooser.FileSystemView;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.ExpandVetoException;
import javax.swing.tree.TreePath;

public class DirectoryPanel extends TreePanel {
	private static final long serialVersionUID = 4980416851023659035L;
	protected static final FileSystemView FILE_SYSTEM_VIEW = FileSystemView.getFileSystemView();
	private Explorer explorer = null;

	public DirectoryPanel(Explorer explorer) {
		super(new DefaultTreeModel(new DirectoryTreeNode(getRootFile(), explorer.getServiceManager().getDirectoryContext(getRootFile().toURI()))), new ExplorerNodeRenderer());
		
		this.explorer = explorer;
		
		DefaultTreeModel model = (DefaultTreeModel)getTree().getModel();
		addChildren((DirectoryTreeNode)model.getRoot());

		getTree().addTreeWillExpandListener(new TreeWillExpandListener() {

			public void treeWillCollapse(TreeExpansionEvent event) throws ExpandVetoException {
			}

			public void treeWillExpand(TreeExpansionEvent event) throws ExpandVetoException {
				DirectoryTreeNode folder = (DirectoryTreeNode)event.getPath().getLastPathComponent();
				
				if (folder.getChildCount() == 0) {
					addChildren(folder);
				}
			}
			
		});
		
		getTree().addTreeSelectionListener(new TreeSelectionListener() {
			public void valueChanged(TreeSelectionEvent event) {
				File folder = null;
				DefaultMutableTreeNode node = null;
				TreePath path = event.getPath();
				
				if (path != null) {
					node = (DefaultMutableTreeNode)path.getLastPathComponent();
				}	

				if (node != null) {
					folder = ((DirectoryTreeNode)node).getFile();
				}

				DirectoryPanel.this.explorer.setSelectedURI(folder != null ? folder.toURI() : null);
				DirectoryPanel.this.explorer.getDocumentsPanel().setFolder(folder);
			}
		});
	}

	private static File getRootFile() {
		File root = null;

		File[] roots = FileSystemView.getFileSystemView().getRoots();
		if (roots != null && roots.length > 0) {
			root = roots[0];
		}
		
		if (root == null) {
			root = new File(".");
		}

		return root;
	}
	
	public void select(File file) {
		if (!file.isFile()) {
			DirectoryTreeNode selectedNode = (DirectoryTreeNode)getTree().getSelectionPath().getLastPathComponent();
			
			if (selectedNode.getChildCount() == 0) {
				addChildren(selectedNode);
			}
			
			DirectoryTreeNode node = getNode(file, selectedNode);
	
			if (node != null) {
				getTree().setSelectionPath(new TreePath(node.getPath()));
			}
		}
	}
	
	public DirectoryTreeNode getNode(File file, DirectoryTreeNode node) {
		for (int i = 0; i < node.getChildCount(); i++) {
			DirectoryTreeNode child = (DirectoryTreeNode)node.getChildAt(i);
			File f = child.getFile();

			System.out.println("file.getPath() = '"+file.getPath()+"' f.getPath() = '"+f.getPath()+"'");

			if (file.equals(f)) {
				return child;
			}
		}
		
		return null;
	}

	private void addChildren(DirectoryTreeNode parent) {
		DefaultTreeModel model = (DefaultTreeModel)getTree().getModel();
		File[] files = FILE_SYSTEM_VIEW.getFiles(parent.getFile(), false);
		Arrays.sort(files, new FileComparator());
		
		for (File f : files) {
			if (f.isDirectory()) {
				model.insertNodeInto(new DirectoryTreeNode(f, explorer.getServiceManager().getDirectoryContext(f.toURI())), parent, parent.getChildCount());
			}
		}
	}
}