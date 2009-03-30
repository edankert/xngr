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

import java.awt.Component;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;
import javax.swing.event.TreeExpansionEvent;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.event.TreeWillExpandListener;
import javax.swing.filechooser.FileSystemView;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.ExpandVetoException;
import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreePath;

import org.bounce.event.DoubleClickListener;
import org.bounce.event.PopupListener;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xngr.Service;
import org.xngr.context.DirectoryContext;
import org.xngr.context.DocumentContext;
import org.xngr.context.FileContext;
import org.xngr.context.NodeContext;
import org.xngr.context.ServiceContext;
import org.xngr.explorer.action.DefaultAction;

/**
 * The documents panel, allows for adding and removing exchanger documents also
 * keeps track of document update events and category update events.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentsPanel extends TreePanel {
	private static final long serialVersionUID = -2657264019063965525L;
	protected static final FileSystemView FILE_SYSTEM_VIEW = FileSystemView.getFileSystemView();
	protected static final FileComparator FILE_COMPARATOR = new FileComparator();

	// private ServiceManager manager = null;
	private File folder = null;
	Explorer explorer = null;
	private JPopupMenu popup = null;

	/**
	 * Constructs a panel that shows the documents in a tree.
	 * 
	 * @param explorer
	 *            the explorer window to indicate progress.
	 * @param properties
	 *            the explorer properties.
	 */
	public DocumentsPanel(Explorer explorer) {
		super(new ExplorerNodeRenderer());

		this.explorer = explorer;
		popup = new JPopupMenu();

		getTree().setRootVisible(false);

		getTree().addMouseListener(new DoubleClickListener() {
			@Override
			public void doubleClicked(MouseEvent event) {
				TreePath path = getTree().getPathForLocation(event.getX(), event.getY());
				
				if (path != null) {
					ExplorerTreeNode node = (ExplorerTreeNode) path.getLastPathComponent();

					if (node instanceof DirectoryTreeNode) {
						DocumentsPanel.this.explorer.getFolderPanel().select(((DirectoryTreeNode) node).getFile());
					} else if (node.isLeaf()) {
						DocumentsPanel.this.explorer.getDefaultServiceAction().actionPerformed(null);
					}
				}
			}
		});
		
		getTree().addKeyListener(new KeyAdapter() {
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					TreePath path = getTree().getSelectionPath();
					
					if (path != null) {
						ExplorerTreeNode node = (ExplorerTreeNode) path.getLastPathComponent();

						if (node instanceof DirectoryTreeNode) {
							DocumentsPanel.this.explorer.getFolderPanel().select(((DirectoryTreeNode) node).getFile());
						} else {
							DocumentsPanel.this.explorer.getDefaultServiceAction().actionPerformed(null);
						}
					}
				}
			}
		});

		getTree().addMouseListener(new PopupListener() {
			public void popupTriggered(MouseEvent event) {
				TreePath path = getTree().getPathForLocation(event.getX(), event.getY());

				if (path != null && path.equals(getTree().getSelectionPath())) {
					ExplorerTreeNode node = (ExplorerTreeNode) path.getLastPathComponent();

					if (node != null) {
						popup.removeAll();

						if (node instanceof NodeTreeNode) {
							DocumentsPanel.this.explorer.fillPopup(popup, (NodeTreeNode) node);
						} else if (node instanceof DocumentTreeNode) {
							DocumentsPanel.this.explorer.fillPopup(popup, (DocumentTreeNode) node);
						} else if (node instanceof DirectoryTreeNode) {
							DocumentsPanel.this.explorer.fillPopup(popup, (DirectoryTreeNode) node);
						} else if (node instanceof FileTreeNode) {
							DocumentsPanel.this.explorer.fillPopup(popup, (FileTreeNode) node);
						}

						// Show the popup for the specific node.
						popup.show((Component) event.getSource(), event.getX(), event.getY());
					}
				}
			}
		});

		getTree().addTreeSelectionListener(new TreeSelectionListener() {
			public void valueChanged(TreeSelectionEvent event) {
				if (event.getNewLeadSelectionPath() != null) {
					DefaultMutableTreeNode node = null;
					TreePath path = event.getPath();

					if (path != null) {
						node = (DefaultMutableTreeNode) path.getLastPathComponent();
					}

					DocumentsPanel.this.explorer.setSelectedFile(null);

					if (node instanceof DocumentTreeNode) {
						DocumentsPanel.this.explorer.setSelectedFile(((DocumentTreeNode) node).getFile());

						DocumentsPanel.this.explorer.getDefaultServiceAction().setProperties(((DocumentTreeNode) node).getDocumentContext(), DefaultAction.getService(((DocumentTreeNode) node).getDocumentContext()));
					} else if (node instanceof NodeTreeNode) {
						DocumentsPanel.this.explorer.getDefaultServiceAction().setProperties(((NodeTreeNode) node).getNodeContext(), DefaultAction.getService(((NodeTreeNode) node).getNodeContext()));
					} else if (node instanceof DirectoryTreeNode) {
						DocumentsPanel.this.explorer.setSelectedFile(((DirectoryTreeNode) node).getFile());
						DocumentsPanel.this.explorer.getDefaultServiceAction().setProperties(((DirectoryTreeNode) node).getDirectoryContext(), DefaultAction.getService(((DirectoryTreeNode) node).getDirectoryContext()));
					} else {
						DocumentsPanel.this.explorer.setSelectedFile(((FileTreeNode) node).getFile());

						DocumentsPanel.this.explorer.getDefaultServiceAction().setProperties(((FileTreeNode) node).getFileContext(), DefaultAction.getService(((FileTreeNode) node).getFileContext()));
					}
				} else {
					DocumentsPanel.this.explorer.getDefaultServiceAction().setProperties((ServiceContext) null, (Service) null);
				}
			}
		});

		getTree().addTreeWillExpandListener(new TreeWillExpandListener() {

			public void treeWillCollapse(TreeExpansionEvent event) throws ExpandVetoException {
			}

			public void treeWillExpand(TreeExpansionEvent event) throws ExpandVetoException {
				ExplorerTreeNode node = (ExplorerTreeNode) event.getPath().getLastPathComponent();

				if (node.getChildCount() == 0) {
					if (node instanceof DocumentTreeNode) {
						DocumentContext context = ((DocumentTreeNode) node).getDocumentContext();
						List<NodeTreeNode> roots = buildTreeAndGetRoots(context.getNodeContexts());

						for (NodeTreeNode root : roots) {
							node.add(root);
						}
					}
				}
			}

		});
	}
	
	private Node getParent(Node node) {
		if (node instanceof Attr) {
			return ((Attr) node).getOwnerElement();
		} else if (node instanceof Document) {
			return null;
		}

		return node.getParentNode();
	}

	/**
	 * Sets the documents as found in the document category.
	 * 
	 * @param folder
	 *            the document category.
	 */
	public void setFolder(File folder) {
		this.folder = folder;

		if (folder != null) {
			DirectoryTreeNode parent = new DirectoryTreeNode(folder, null);
			((DefaultTreeModel) getTree().getModel()).setRoot(parent);
			loadDocuments(parent, FILE_SYSTEM_VIEW.getFiles(folder, false));
		}

		nodeChanged(getRoot());
	}

	private void loadDocuments(final AbstractFileTreeNode parent, final File[] files) {

		// Create a runnable object ...
		Runnable runner = new Runnable() {
			public void run() {
				int progress = 0;

				// Enable wait...
				SwingUtilities.invokeLater(new Runnable() {
					public void run() {
						explorer.setWait(true);
						explorer.setStatus("Loading...");
					}
				});

				for (File file : files) {
					ServiceContext context;
					try {
						context = explorer.getServiceManager().getContext(file.toURI());
						AbstractFileTreeNode node = null;
						
						if (context instanceof DocumentContext) {
							node = new DocumentTreeNode(file, (DocumentContext)context);
						} else if (context instanceof FileContext) {
							node = new FileTreeNode(file, (FileContext)context);
						} else {
							node = new LeafDirectoryTreeNode(file, (DirectoryContext)context);
						}
	
						addNode(node);
					} catch (IOException e) {
						e.printStackTrace();
					}

					final int i = progress;

					// Set progress...
					SwingUtilities.invokeLater(new Runnable() {
						public void run() {
							explorer.setProgress(files.length, i);
						}
					});

					progress++;
				}

				// Finish progress...
				// Disable wait...
				SwingUtilities.invokeLater(new Runnable() {
					public void run() {
						explorer.clearProgress();
						explorer.setStatus(FileSystemView.getFileSystemView().getSystemDisplayName(folder));
						explorer.setWait(false);
					}
				});
			}
		};

		// Create and start the thread ...
		Thread thread = new Thread(runner);
		thread.start();
	}

	private void addNode(final AbstractFileTreeNode node) {
		SwingUtilities.invokeLater(new Runnable() {

			public void run() {
				DefaultTreeModel model = (DefaultTreeModel) getTree().getModel();
				MutableTreeNode root = (MutableTreeNode) model.getRoot();

				for (int i = 0; i < root.getChildCount(); i++) {
					if (FILE_COMPARATOR.compare(node.getFile(), ((AbstractFileTreeNode) root.getChildAt(i)).getFile()) < 0) {
						model.insertNodeInto(node, root, i);
						return;
					}
				}

				// Insert it as last item.
				model.insertNodeInto(node, root, root.getChildCount());
			}
		});
	}

	private static class LeafDirectoryTreeNode extends DirectoryTreeNode {
		private static final long serialVersionUID = -2505615004734883905L;

		public LeafDirectoryTreeNode(File file, DirectoryContext context) {
			super(file, context);
		}

		@Override
		public boolean isLeaf() {
			return true;
		}
	}

	private List<NodeTreeNode> buildTreeAndGetRoots(List<NodeContext> contexts) {
		List<NodeTreeNode> list = new ArrayList<NodeTreeNode>();
		HashMap<Node, NodeTreeNode> map = new HashMap<Node, NodeTreeNode>();

		for (NodeContext context : contexts) {
			NodeTreeNode node = new NodeTreeNode(context);

			map.put(context.getNode(), node);
			list.add(node);
		}

		for (NodeTreeNode item : list) {
			Node node = getParent(item.getNodeContext().getNode());
			NodeTreeNode parent = null;

			while (node != null && parent == null) {
				node = getParent(node);
				parent = map.get(node);
			}

			if (parent != null) {
				parent.add(item);
			}
		}

		List<NodeTreeNode> rootNodes = new ArrayList<NodeTreeNode>();
		for (NodeTreeNode item : list) {
			if (item.getParent() == null) {
				rootNodes.add(item);
			}
		}

		return rootNodes;
	}

}
