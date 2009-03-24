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
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.swing.JMenu;
import javax.swing.JMenuItem;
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
import org.xngr.DirectoryService;
import org.xngr.DocumentService;
import org.xngr.FileService;
import org.xngr.NodeService;
import org.xngr.Service;
import org.xngr.explorer.action.DefaultAction;
import org.xngr.explorer.action.ServiceAction;
import org.xngr.registry.DirectoryContext;
import org.xngr.registry.DocumentContext;
import org.xngr.registry.FileContext;
import org.xngr.registry.NodeContext;
import org.xngr.registry.ServiceContext;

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

	private DefaultAction defaultServiceAction = null;

	// private ServiceManager manager = null;
	private File folder = null;
	private Explorer explorer = null;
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
		super(new DefaultTreeModel(null), new ExplorerNodeRenderer());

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
					} else {
						getDefaultServiceAction().actionPerformed(null);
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
							fillPopup(popup, (NodeTreeNode) node);
						} else if (node instanceof DocumentTreeNode) {
							fillPopup(popup, (DocumentTreeNode) node);
						} else if (node instanceof DirectoryTreeNode) {
							fillPopup(popup, (DirectoryTreeNode) node);
						} else if (node instanceof FileTreeNode) {
							fillPopup(popup, (FileTreeNode) node);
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

						getDefaultServiceAction().setProperties(((DocumentTreeNode) node).getDocumentContext(), DefaultAction.getService(((DocumentTreeNode) node).getDocumentContext()));
					} else if (node instanceof NodeTreeNode) {
						getDefaultServiceAction().setProperties(((NodeTreeNode) node).getNodeContext(), DefaultAction.getService(((NodeTreeNode) node).getNodeContext()));
					} else if (node instanceof DirectoryTreeNode) {
						DocumentsPanel.this.explorer.setSelectedFile(((DirectoryTreeNode) node).getFile());
						getDefaultServiceAction().setProperties(((DirectoryTreeNode) node).getDirectoryContext(), DefaultAction.getService(((DirectoryTreeNode) node).getDirectoryContext()));
					} else {
						DocumentsPanel.this.explorer.setSelectedFile(((FileTreeNode) node).getFile());

						getDefaultServiceAction().setProperties(((FileTreeNode) node).getFileContext(), DefaultAction.getService(((FileTreeNode) node).getFileContext()));
					}
				} else {
					getDefaultServiceAction().setProperties((ServiceContext) null, (Service) null);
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
	 * Returns a node for the ExchangerDocument supplied.
	 * 
	 * @param document
	 *            the document to get the node for.
	 * 
	 * @return the document node.
	 */
	// @SuppressWarnings("unchecked")
	// public DocumentNode getNode(ExchangerDocument document) {
	// Enumeration<DocumentNode> e = getRoot().children();
	//
	// while (e.hasMoreElements()) {
	// DocumentNode node = e.nextElement();
	//
	// if (node.getDocument() == document) {
	// return node;
	// }
	// }
	//
	// return null;
	// }
	/**
	 * Sets the documents as found in the document category.
	 * 
	 * @param folder
	 *            the document category.
	 */
	public void setFolder(File folder) {
		// DirectoryTreeNode node = (DirectoryTreeNode)getRoot();

		// if (node.getChildCount() > 0) {
		// node.removeAllChildren();
		// }

		if (this.folder != null) {
			// this.folder.removeDocumentListener( this);

			// Remove all previous document listeners ...
			// documents = this.folder.getDocuments();

			// for ( int i = 0; i < documents.length; i++) {
			// // Remove document listener ...
			// documents[i].removeListener( this);
			// }
		}

		this.folder = folder;

		if (folder != null) {
			DirectoryTreeNode parent = new DirectoryTreeNode(folder, null);
			((DefaultTreeModel) getTree().getModel()).setRoot(parent);
			loadDocuments(parent, FILE_SYSTEM_VIEW.getFiles(folder, false));

			// folder.addDocumentListener( this);
			// documents = folder.getDocuments();
			//			
			// for ( int i = 0; i < documents.length; i++) {
			// node.add( new DocumentNode( manager, documents[i]));
			// documents[i].addListener( this);
			// }
			//	
			// loadDocuments( documents); // Load the documents in a thread...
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
					AbstractFileTreeNode node = null;

					if (file.isFile()) {
						DocumentContext context = explorer.getServiceManager().getDocumentContext(file.toURI());

						if (context != null) {
							node = new DocumentTreeNode(file, context);
						} else {
							FileContext fileContext = explorer.getServiceManager().getFileContext(file.toURI());
							node = new FileTreeNode(file, fileContext);
						}
					} else {
						node = new LeafDirectoryTreeNode(file, explorer.getServiceManager().getDirectoryContext(file.toURI()));
					}

					addNode(node);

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

	/**
	 * Fills a popupmenu with all element specific actions.
	 * 
	 * @param menu
	 *            the popup menu.
	 * @param node
	 *            the element node.
	 */
	private void fillPopup(JPopupMenu menu, NodeTreeNode node) {
		NodeContext context = node.getNodeContext();

		menu.add(createOpenMenu());
		menu.add(createOpenWithMenu(context));
	}

	private void fillPopup(JPopupMenu menu, DocumentTreeNode document) {
		menu.add(createOpenMenu());
		menu.add(createOpenWithMenu(document.getDocumentContext()));
	}

	private void fillPopup(JPopupMenu menu, FileTreeNode document) {
		menu.add(createOpenMenu());
		menu.add(createOpenWithMenu(document.getFileContext()));
	}

	private void fillPopup(JPopupMenu menu, DirectoryTreeNode document) {
		menu.add(createOpenMenu());
		menu.add(createOpenWithMenu(document.getDirectoryContext()));
	}

	private JMenuItem createOpenMenu() {
		return new JMenuItem(getDefaultServiceAction());
	}

	private JMenuItem createOpenWithMenu(NodeContext context) {
		JMenu menu = new JMenu("Open with");

		if (context != null) {
			for (NodeService service : context.getNodeServices()) {
				// ED: Cache the actions and the menu items!
				JMenuItem item = new JMenuItem(new ServiceAction(context, service));
				menu.add(item);
			}
		}

		return menu;
	}

	private JMenuItem createOpenWithMenu(DocumentContext context) {
		JMenu menu = new JMenu("Open with");

		if (context != null) {
			for (DocumentService service : context.getDocumentServices()) {
				JMenuItem item = new JMenuItem(new ServiceAction(context, service));
				menu.add(item);
			}
			for (FileService service : context.getFileServices()) {
				JMenuItem item = new JMenuItem(new ServiceAction(context, service));
				menu.add(item);
			}
		}

		return menu;
	}

	private JMenuItem createOpenWithMenu(FileContext context) {
		JMenu menu = new JMenu("Open with");

		if (context != null) {
			for (FileService service : context.getFileServices()) {
				// ED: Cache the actions and the menu items!
				JMenuItem item = new JMenuItem(new ServiceAction(context, service));
				menu.add(item);
			}
		}

		return menu;
	}

	private JMenuItem createOpenWithMenu(DirectoryContext context) {
		JMenu menu = new JMenu("Open with");

		if (context != null) {
			for (DirectoryService service : context.getDirectoryServices()) {
				// ED: Cache the actions and the menu items!
				JMenuItem item = new JMenuItem(new ServiceAction(context, service));
				menu.add(item);
			}
		}

		return menu;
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

	public DefaultAction getDefaultServiceAction() {
		if (defaultServiceAction == null) {
			defaultServiceAction = new DefaultAction();
		}

		return defaultServiceAction;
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
