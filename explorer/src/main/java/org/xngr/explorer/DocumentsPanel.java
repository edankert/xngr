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

import java.io.File;
import java.util.Enumeration;

import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileSystemView;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.MutableTreeNode;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xngr.explorer.document.DocumentListener;

/**
 * The documents panel, allows for adding and removing exchanger documents also
 * keeps track of document update events and category update events.
 * 
 * @version $Revision: 1.5 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentsPanel extends TreePanel implements
		ExchangerDocumentListener, DocumentListener {
	private static final long serialVersionUID = -2657264019063965525L;
	protected static final FileSystemView FILE_SYSTEM_VIEW = FileSystemView.getFileSystemView();
	protected static final FileComparator FILE_COMPARATOR = new FileComparator();

	// private ServiceManager manager = null;
	private File folder = null;

	private Explorer explorer = null;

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

		getTree().setRootVisible(false);
	}

	/**
	 * Returns a node for the ExchangerDocument supplied.
	 * 
	 * @param document
	 *            the document to get the node for.
	 * 
	 * @return the document node.
	 */
	@SuppressWarnings("unchecked")
	public DocumentNode getNode(ExchangerDocument document) {
		Enumeration<DocumentNode> e = getRoot().children();

		while (e.hasMoreElements()) {
			DocumentNode node = e.nextElement();

			if (node.getDocument() == document) {
				return node;
			}
		}

		return null;
	}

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
			loadDocuments(parent, folder.listFiles());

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
			        Document document = null;

					if (file.isFile()) {
				        try {
					        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
					        factory.setValidating(false);
					        factory.setNamespaceAware(true);
	
				            DocumentBuilder builder = factory.newDocumentBuilder();
				            document = builder.parse(new InputSource(file.toURI().toString()));
						} catch (Exception x) {
							// Do nothing, the document icon will change
							// instead...
						}
					}
					
					FileNode node = null;
					
					if (document != null) {
						node = new DocumentNode(file, document, null);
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
						explorer.setStatus(FileSystemView.getFileSystemView()
								.getSystemDisplayName(folder));
						explorer.setWait(false);
					}
				});
			}
		};

		// Create and start the thread ...
		Thread thread = new Thread(runner);
		thread.start();
	}

	// XDocumentListener implementation!
	public void documentDeleted(ExchangerDocumentEvent event) {
	}

	public void documentUpdated(ExchangerDocumentEvent event) {
		ExchangerDocument document = event.getDocument();

		DocumentNode node = getNode(document);
		node.refresh();

		nodeChanged(node);
	}

	// DocumentListener implementation!
	public void documentRemoved(ExchangerDocument document) {
		setFolder(folder);
	}

	public void documentAdded(ExchangerDocument document) {
		setFolder(folder);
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
