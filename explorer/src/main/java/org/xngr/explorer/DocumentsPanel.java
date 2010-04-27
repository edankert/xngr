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
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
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
import org.xngr.context.DirectoryContext;
import org.xngr.context.DocumentContext;
import org.xngr.context.FileContext;
import org.xngr.context.NodeContext;
import org.xngr.context.ServiceContext;
import org.xngr.explorer.utils.MenuUtils;

/**
 * The documents panel, allows for adding and removing exchanger documents also
 * keeps track of document update events and category update events.
 * 
 * @version $Revision$, $Date: 2009-04-09 23:11:18 +0100 (Thu, 09 Apr 2009)
 *          $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentsPanel extends TreePanel implements NodeChangeListener {
	private static final long serialVersionUID = -2657264019063965525L;
	protected static final FileSystemView FILE_SYSTEM_VIEW = FileSystemView.getFileSystemView();
	protected static final FileComparator FILE_COMPARATOR = new FileComparator();

	// private ServiceManager manager = null;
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

				if (e.getKeyCode() == KeyEvent.VK_F5) {
					refreshSelectedNode();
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
							MenuUtils.fillPopup(DocumentsPanel.this.explorer, popup, ((NodeTreeNode) node).getNodeContext());
						} else if (node instanceof DocumentTreeNode) {
							MenuUtils.fillPopup(DocumentsPanel.this.explorer, popup, ((DocumentTreeNode) node).getDocumentContext());
						} else if (node instanceof DirectoryTreeNode) {
							MenuUtils.fillPopup(DocumentsPanel.this.explorer, popup, ((DirectoryTreeNode) node).getDirectoryContext());
						} else if (node instanceof FileTreeNode) {
							MenuUtils.fillPopup(DocumentsPanel.this.explorer, popup, ((FileTreeNode) node).getFileContext());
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
					DocumentsPanel.this.explorer.getRefreshAction().setEnabled(true);

					if (node instanceof DocumentTreeNode) {
						DocumentsPanel.this.explorer.setSelectedFile(((DocumentTreeNode) node).getFile());
						DocumentsPanel.this.explorer.setContext(((DocumentTreeNode) node).getDocumentContext());
					} else if (node instanceof NodeTreeNode) {
						DocumentsPanel.this.explorer.setContext(((NodeTreeNode) node).getNodeContext());
						DocumentsPanel.this.explorer.getRefreshAction().setEnabled(false);
					} else if (node instanceof DirectoryTreeNode) {
						DocumentsPanel.this.explorer.setSelectedFile(((DirectoryTreeNode) node).getFile());
						DocumentsPanel.this.explorer.setContext(((DirectoryTreeNode) node).getDirectoryContext());
						DocumentsPanel.this.explorer.getRefreshAction().setEnabled(false);
					} else {
						DocumentsPanel.this.explorer.setSelectedFile(((FileTreeNode) node).getFile());
						DocumentsPanel.this.explorer.setContext(((FileTreeNode) node).getFileContext());
					}

					DocumentsPanel.this.explorer.getRefreshAction().setPanel(DocumentsPanel.this);
				} else {
					DocumentsPanel.this.explorer.setContext(null);
				}
			}
		});

		getTree().addTreeWillExpandListener(new TreeWillExpandListener() {

			public void treeWillCollapse(TreeExpansionEvent event) throws ExpandVetoException {
			}

			public void treeWillExpand(TreeExpansionEvent event) throws ExpandVetoException {
				final ExplorerTreeNode node = (ExplorerTreeNode) event.getPath().getLastPathComponent();

				if (node.getChildCount() == 0) {
					DocumentsPanel.this.explorer.setWait(true);
					DocumentsPanel.this.explorer.setStatus("Loading...");

					// Create a runnable object ...
					Runnable runner = new Runnable() {
						public void run() {
							DocumentContext context = ((DocumentTreeNode) node).getDocumentContext();
							final List<NodeTreeNode> roots = buildTreeAndGetRoots(context.getNodeContexts(), DocumentsPanel.this);

							SwingUtilities.invokeLater(new Runnable() {
								public void run() {
									DefaultTreeModel model = (DefaultTreeModel) getTree().getModel();

									for (NodeTreeNode root : roots) {
										model.insertNodeInto(root, node, node.getChildCount());
									}

									DocumentsPanel.this.explorer.clearProgress();
									DocumentsPanel.this.explorer.setStatus("Done");
									DocumentsPanel.this.explorer.setWait(false);
								}
							});
						}
					};

					// Create and start the thread ...
					Thread thread = new Thread(runner);
					thread.start();
				}
			}
		});

		getTree().addFocusListener(new FocusListener() {
			public void focusGained(FocusEvent e) {
				DocumentsPanel.this.explorer.focusGained();
			}

			public void focusLost(FocusEvent e) {
			}
		});
	}

	/**
	 * Called periodically and after the tool gets focus.
	 */
	@SuppressWarnings("unchecked")
	public void refreshUpdatedNodes() {
		final DirectoryTreeNode root = (DirectoryTreeNode) ((DefaultTreeModel) getTree().getModel()).getRoot();
		final File[] files = FILE_SYSTEM_VIEW.getFiles(root.getFile(), false);
		Enumeration<AbstractFileTreeNode> children = root.children();
		final List<AbstractFileTreeNode> fileNodes = new ArrayList<AbstractFileTreeNode>();
		
		while (children.hasMoreElements()) {
			fileNodes.add(children.nextElement());
		}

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
					AbstractFileTreeNode node = getNode(fileNodes, file);
					
					if (node == null) {
						addNode(processFile(file, getContext(file)));
					} else {
						fileNodes.remove(node);
						
						if (node.isModified()) {
							modified(node, file);
						}
					}

					progress++;
				}
				
				for (AbstractFileTreeNode node : fileNodes) {
					removeNode(node);
				}

				// Finish progress...
				// Disable wait...
				SwingUtilities.invokeLater(new Runnable() {
					public void run() {
						explorer.clearProgress();
						explorer.setStatus("Done");
						explorer.setWait(false);
					}
				});
			}
		};

		// Create and start the thread ...
		Thread thread = new Thread(runner);
		thread.start();
	}

	public void refreshSelectedNode() {
		TreePath path = getTree().getSelectionPath();

		if (path != null) {
			final ExplorerTreeNode node = (ExplorerTreeNode) path.getLastPathComponent();

			if (node instanceof FileTreeNode) {
				final File file = ((FileTreeNode) node).getFile();

				explorer.setWait(true);
				explorer.setStatus("Loading...");

				Runnable runner = new Runnable() {
					public void run() {
						final AbstractFileTreeNode newNode = processFile(file, getContext(file));
						removeListener((FileTreeNode)node);

						SwingUtilities.invokeLater(new Runnable() {
							public void run() {
								((DefaultTreeModel) getTree().getModel()).removeNodeFromParent(node);
								addNode(newNode);
								getTree().setSelectionPath(new TreePath(newNode.getPath()));

								explorer.clearProgress();
								explorer.setStatus("Done");
								explorer.setWait(false);
							}
						});
					}
				};

				// Create and start the thread ...
				Thread thread = new Thread(runner);
				thread.start();
			}
		}
	}

	private static Node getParent(Node node) {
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
		if (folder != null) {
			removeListeners();
			
			DirectoryTreeNode parent = new DirectoryTreeNode(folder, null);
			((DefaultTreeModel) getTree().getModel()).setRoot(parent);
			loadDocuments(parent, FILE_SYSTEM_VIEW.getFiles(folder, false));
		}

		nodeChanged(getRoot());
	}

	private void removeListeners() {
		MutableTreeNode root = (MutableTreeNode)getTree().getModel().getRoot();

		for (int i = 0; i < root.getChildCount(); i++) {
			removeListener(((AbstractFileTreeNode)root.getChildAt(i)));
		}
	}

	private void removeListener(AbstractFileTreeNode node) {
		node.removeNodeChangedListener(this);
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
					final AbstractFileTreeNode node = processFile(file, getContext(file));
					final int i = progress;

					SwingUtilities.invokeLater(new Runnable() {
						public void run() {
							addNode(node);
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
						explorer.setStatus("Done");
						explorer.setWait(false);
					}
				});
			}
		};

		// Create and start the thread ...
		Thread thread = new Thread(runner);
		thread.start();
	}
	
	private ServiceContext getContext(File file) {
		ServiceContext context = null;
		
		try {
			context = explorer.getServiceManager().getContext(file.toURI());
		} catch (IOException e) {
			// should never happen
			e.printStackTrace();
		}
		
		return context;
	}

	private AbstractFileTreeNode processFile(File file, ServiceContext context) {
		AbstractFileTreeNode node = null;

		if (context instanceof DocumentContext) {
			node = new DocumentTreeNode(file, (DocumentContext) context);
			node.addNodeChangedListener(this);
		} else if (context instanceof FileContext) {
			node = new FileTreeNode(file, (FileContext) context);
			node.addNodeChangedListener(this);
		} else {
			node = new LeafDirectoryTreeNode(file, (DirectoryContext) context);
			node.addNodeChangedListener(this);
		}

		return node;
	}

	private static synchronized void updateNode(DefaultTreeModel model, final ExplorerTreeNode node) {
		model.nodeChanged(node);
	}

	private synchronized void replaceNode(ExplorerTreeNode oldNode, ExplorerTreeNode newNode, DefaultTreeModel model) {
		MutableTreeNode parent = (MutableTreeNode) oldNode.getParent();

		model.insertNodeInto(newNode, parent, parent.getIndex(oldNode));
		model.removeNodeFromParent(oldNode);

//		if (parent != null && parent.getIndex(oldNode) != -1) {
//			model.insertNodeInto(newNode, parent, parent.getIndex(oldNode));
//			model.removeNodeFromParent(oldNode);
//		} else { // should not happen
//			parent = (MutableTreeNode) model.getRoot();
//			model.insertNodeInto(newNode, parent, parent.getChildCount());
//		}
	}

	private synchronized void addNode(final AbstractFileTreeNode node) {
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

	protected static List<NodeTreeNode> buildTreeAndGetRoots(List<NodeContext> contexts, NodeChangeListener listener) {
		List<NodeTreeNode> list = new ArrayList<NodeTreeNode>();
		HashMap<Node, NodeTreeNode> map = new HashMap<Node, NodeTreeNode>();

		for (NodeContext context : contexts) {
			NodeTreeNode node = new NodeTreeNode(context);
			node.addNodeChangedListener(listener);

			map.put(context.getNode(), node);
			list.add(node);
		}

		for (NodeTreeNode item : list) {
			Node node = getParent(item.getNodeContext().getNode());
			NodeTreeNode parent = null;

			while (node != null && parent == null) {
				parent = map.get(node);
				node = getParent(node);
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
	
	private AbstractFileTreeNode getNode(List<AbstractFileTreeNode> nodes, File file) {
		for (AbstractFileTreeNode node : nodes) {
			if (node.getFile().equals(file)) {
				return node;
			}
		}

		return null;
	}

	protected void modified(AbstractFileTreeNode oldNode, File file) {
		DefaultTreeModel model = (DefaultTreeModel)getTree().getModel();
		ServiceContext context = getContext(file);
		
		if (oldNode instanceof DirectoryTreeNode) {
			oldNode.resetModified();
			updateNode(model, oldNode);
		} else if (oldNode instanceof DocumentTreeNode) {
			if (context instanceof DocumentContext) {
				//   update the modified value
				//   re-parse the document,
				//   update the document-context
				((DocumentTreeNode)oldNode).setDocumentContext((DocumentContext)context);

				//   update the nodes
				updateTree(model, oldNode, buildTreeAndGetRoots(((DocumentContext) context).getNodeContexts(), this), false);
			} else { // replace the node!
				replaceNode(oldNode, processFile(file, context), model);
			}
			
		} else if (oldNode instanceof FileTreeNode) {
			if (context instanceof DocumentContext) { // replace the node!
				replaceNode(oldNode, processFile(file, context), model);
			} else {
				oldNode.resetModified();
				updateNode(model, oldNode);
			}
		}
	}

	@SuppressWarnings("unchecked")
	public static void updateTree(DefaultTreeModel model, MutableTreeNode parent, List<NodeTreeNode> siblings, boolean real) {
		List<NodeTreeNode> list = convert((Enumeration<NodeTreeNode>)parent.children());

		NodeTreeNode previousNode = null;
		
		for (NodeTreeNode node : siblings) {
			NodeTreeNode currentNode = findChildNode(list, node, real);
			
			if (currentNode == null) {
				int index = 0;
				
				if (previousNode != null) {
					index = parent.getIndex(previousNode) + 1;
				}
				
				model.insertNodeInto(node, parent, index);
				
				previousNode = node;
			} else {
				// Go to the next level!
				updateTree(model, currentNode, convert((Enumeration<NodeTreeNode>)node.children()), real);

				currentNode.setNodeContext(node.getNodeContext());
				model.nodeChanged(currentNode);
				list.remove(currentNode);

				previousNode = currentNode;
			}
		}
		
		// remove not updated nodes ...
		for (NodeTreeNode node : list) {
			model.removeNodeFromParent(node);
		}
	}

	/*
	 * Find the equivalent child-node from the parent or null of nothing could be found.
	 *  
	 * @param parent
	 * @param node
	 * @return
	 */
	public static NodeTreeNode findChildNode(List<NodeTreeNode> list, NodeTreeNode node, boolean real) {
		if (list.size() > 0) {
			if (!real) {
				Node oldNode = NodeContext.getNode(list.get(0).getNodeContext().getNode().getOwnerDocument(), node.getNodeContext().getNode());
		
				if (oldNode != null) {
					for (NodeTreeNode child : list) {
						if (child.getNodeContext().getNode() == oldNode) {
							return child;
						}
					}
				}
			} else {
				for (NodeTreeNode child : list) {
					if (child.getNodeContext() == node.getNodeContext()) {
						return child;
					}
				}
			}
		}
		
		return null;
	}
	
	public static List<NodeTreeNode> convert(Enumeration<NodeTreeNode> enumeration) {
		List<NodeTreeNode> list = new ArrayList<NodeTreeNode>();
	
		while (enumeration.hasMoreElements()) {
			list.add(enumeration.nextElement());
		}
		
		return list;
	}

	public void nodeChanged(NodeChangedEvent event) {
		updateNode((DefaultTreeModel)getTree().getModel(), event.getNode());
	}

	public void nodeRemoved(NodeChangedEvent event) {
		removeNode(event.getNode());
	}

	public void nodeChildrenChanged(NodeChangedEvent event) {
		if (event.getNode() instanceof DocumentTreeNode) {
			updateTree((DefaultTreeModel)getTree().getModel(), event.getNode(), buildTreeAndGetRoots(((DocumentTreeNode)event.getNode()).getDocumentContext().getNodeContexts(), this), true);
		}
	}

	/**
	 * Update Events:
	 * [1] User generated refresh on a specific node:
	 *     Results in:
	 * [x] - checking if node changed, if so reloading the contents:
	 * [x]   - changed from file to document
	 * [x]   - changed from document to file
	 * [x]   - file changed
	 * [x]   - document changed
	 * [x]     - update the nodes
	 * [x]       - update changed nodes,
	 * [x]       - remove removed nodes,
	 * [x]       - add added nodes.
	 *           
	 * [2] Document or File Marker added
	 * [x] - update document or file node
	 *     
	 * [3] Document or File Marker removed
	 * [x] - update document or file node
	 *     
	 * [4] Node Marker added
	 *     - re-build node tree.
     *     - update the nodes
     *       - update changed nodes (nodes should be the same ==),
     *       - add added nodes.
     *       
	 * [5] Node Marker removed
	 *     - re-build node tree.
     *     - update the nodes
     *       - update changed nodes (nodes should be the same ==),
     *       - remove removed nodes.
	 */
}
