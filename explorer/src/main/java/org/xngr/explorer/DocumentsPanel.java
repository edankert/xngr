/*
 * $Id: DocumentsPanel.java,v 1.5 2007/06/28 13:14:23 edankert Exp $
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
import java.util.List;

import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.filechooser.FileSystemView;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreePath;

import org.bounce.event.DoubleClickListener;
import org.bounce.event.PopupListener;
import org.w3c.dom.Element;
import org.xngr.Service;
import org.xngr.explorer.action.ElementPropertiesAction;
import org.xngr.explorer.action.OpenElementAction;
import org.xngr.explorer.action.OpenElementWithAction;
import org.xngr.registry.DocumentContext;
import org.xngr.registry.ServiceAction;

/**
 * The documents panel, allows for adding and removing exchanger documents also
 * keeps track of document update events and category update events.
 * 
 * @version $Revision: 1.5 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentsPanel extends TreePanel {
	private static final long serialVersionUID = -2657264019063965525L;
	protected static final FileSystemView FILE_SYSTEM_VIEW = FileSystemView.getFileSystemView();
	protected static final FileComparator FILE_COMPARATOR = new FileComparator();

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
				FileNode node = (FileNode)getTree().getSelectionPath().getLastPathComponent();
				DocumentsPanel.this.explorer.getFolderPanel().select(node.getFile());
			}
		});
		
		getTree().addMouseListener(new PopupListener() {
			public void popupTriggered(MouseEvent event) {
				TreePath path = getTree().getPathForLocation(event.getX(), event.getY());

				if ( path != null && path.equals(getTree().getSelectionPath())) {
					ExplorerNode node = (ExplorerNode)path.getLastPathComponent();

					if (node != null) {
						popup.removeAll();
	
						if ( node instanceof ElementNode) {
							fillElementPopup(popup, (ElementNode)node);
				
						} else if ( node instanceof DocumentNode) {
							fillDocumentPopup(popup, folder, (DocumentNode)node);
						}
	
						// Show the popup for the specific node.
						popup.show( (Component)event.getSource(), event.getX(), event.getY());
					}
				}
			}
		});
		
		getTree().addTreeSelectionListener(new TreeSelectionListener() {
			public void valueChanged(TreeSelectionEvent event) {
				DefaultMutableTreeNode node = null;
				TreePath path = event.getPath();
				
				if (path != null) {
					node = (DefaultMutableTreeNode)path.getLastPathComponent();
				}	

				if (node instanceof FileNode) {
					DocumentsPanel.this.explorer.setSelectedURI(((FileNode)node).getFile().toURI());
				}
			}
		});
	}

	/**
	 * Returns a node for the ExchangerDocument supplied.
	 * 
	 * @param document
	 *            the document to get the node for.
	 * 
	 * @return the document node.
	 */
//	@SuppressWarnings("unchecked")
//	public DocumentNode getNode(ExchangerDocument document) {
//		Enumeration<DocumentNode> e = getRoot().children();
//
//		while (e.hasMoreElements()) {
//			DocumentNode node = e.nextElement();
//
//			if (node.getDocument() == document) {
//				return node;
//			}
//		}
//
//		return null;
//	}

	/**
	 * Sets the documents as found in the document category.
	 * 
	 * @param folder
	 *            the document category.
	 */
	public void setFolder(File folder) {
		FileNode node = (FileNode) getRoot();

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
			FolderNode parent = new FolderNode(folder);
			((DefaultTreeModel)getTree().getModel()).setRoot(parent);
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

		nodeChanged(node);
	}

	private void loadDocuments(final FileNode parent, final File[] files) {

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
					DocumentContext context  = null;

					if (file.isFile()) {
			        	context = explorer.getServiceManager().getDocumentContext(file.toURI());
					}
					
					FileNode node = null;
					
					if (context != null) {
						node = new DocumentNode(file, context);
					} else {
						node = new FileNode(file);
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
	 * @param menu the popup menu.
	 * @param node the element node.
	 */
	private void fillElementPopup(JPopupMenu menu, ElementNode node) {
		Element element = node.getElement();
		
		menu.add(createOpenMenu(node.getDefaultService(), element));
		menu.add(createOpenWithMenu(node.getServices(), element));
//		menu.add(createActionMenu( handler.getActions(), element));
		menu.addSeparator();
		menu.add(createElementPropertiesMenu(node.getDefaultService(), element));
	}


	private static void fillDocumentPopup(JPopupMenu menu, File folder, DocumentNode document) {
		List<Service> services = document.getDocumentContext().getServices();
		for (Service service : services) {
			menu.add(new ServiceAction(service, document.getDocumentContext().getDocument()));
		}
	}

	private JMenuItem createOpenMenu(Service service, Element element) {
		OpenElementAction action = explorer.getOpenAction();
		
		action.setProperties(service, element);
		
		return new JMenuItem(action);
	}

	private JMenuItem createElementPropertiesMenu(Service service, Element element) {
		ElementPropertiesAction action = explorer.getElementPropertiesAction();
		action.setProperties(service, element);
		
		return new JMenuItem(action);
	}

	private JMenuItem createOpenWithMenu(List<Service> services, Element element) {
		JMenu menu = new JMenu("Open with");

		if (services != null && services.size() > 0) {

			for ( int i = 0; i < services.size(); i++) {
				// ED: Cache the actions and the menu items!
				JMenuItem item = new JMenuItem(new OpenElementWithAction(services.get(i), element ));
				menu.add( item);
			}
		} else {
			menu.setEnabled( false);
		}

		return menu;
	}


	private void addNode(final FileNode node) {
		SwingUtilities.invokeLater(new Runnable() {

			public void run() {
				DefaultTreeModel model = (DefaultTreeModel)getTree().getModel();
				MutableTreeNode root = (MutableTreeNode)model.getRoot();

				for (int i = 0; i < root.getChildCount(); i++) {
					if (FILE_COMPARATOR.compare(node.getFile(), ((FileNode)root.getChildAt(i)).getFile()) < 0) {
						model.insertNodeInto(node, root, i);
						return;
					}
				}

				// Insert it as last item.
				model.insertNodeInto(node, root, root.getChildCount());
			}
		});
	}
}
