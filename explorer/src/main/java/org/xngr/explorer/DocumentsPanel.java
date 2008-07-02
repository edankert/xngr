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

import java.util.Enumeration;

import javax.swing.ImageIcon;
import javax.swing.SwingUtilities;

import org.xngr.explorer.document.DocumentCategory;
import org.xngr.explorer.document.DocumentListener;
import org.xngr.registry.ServiceManager;

/**
 * The documents panel, allows for adding and removing exchanger documents
 * also keeps track of document update events and category update events.
 *
 * @version	$Revision: 1.5 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentsPanel extends TreePanel implements ExchangerDocumentListener, DocumentListener {
	private static final long serialVersionUID = -2657264019063965525L;
    private ServiceManager manager = null;
	private DocumentCategory category = null;
	private Explorer explorer = null;

	/**
	 * Constructs a panel that shows the documents in a tree.
	 *
	 * @param explorer the explorer window to indicate progress.
	 * @param properties the explorer properties.
	 */
	public DocumentsPanel( Explorer explorer, ServiceManager manager) {
		super( new DefaultRootExplorerNode());
		
		this.manager = manager;
		this.explorer = explorer;
	}

	/**
	 * Returns a node for the ExchangerDocument supplied.
	 *
	 * @param document the document to get the node for.
	 *
	 * @return the document node.
	 */
	@SuppressWarnings("unchecked")
	public DocumentNode getNode( ExchangerDocument document) {
		Enumeration<DocumentNode> e = getRoot().children();
		
		while ( e.hasMoreElements()) {
			DocumentNode node = e.nextElement();

			if ( node.getDocument() == document) {
				return node;
			}
		}
		
		return null;
	}

	/**
	 * Sets the documents as found in the document category.
	 *
	 * @param category the document category.
	 */
	public void setCategory( DocumentCategory category) {
		ExchangerDocument[] documents = null;
		ExplorerNode node = getRoot();
		node.removeAllChildren();

		if ( this.category != null) {
			this.category.removeDocumentListener( this);
			
			// Remove all previous document listeners ...
			documents = this.category.getDocuments();

			for ( int i = 0; i < documents.length; i++) {
				// Remove document listener ...
				documents[i].removeListener( this);
			}
		}

		this.category = category;
		
		if ( category != null) {				
			category.addDocumentListener( this);
			documents = category.getDocuments();
			
			for ( int i = 0; i < documents.length; i++) {
				node.add( new DocumentNode( manager, documents[i]));
				documents[i].addListener( this);
			}
	
			loadDocuments( documents); // Load the documents in a thread...
		}
		
		nodeChanged( node);
	}
	
	private void loadDocuments( final ExchangerDocument[] documents) {
	
		// Create a runnable object ...
		Runnable runner = new Runnable() {
			public void run()  {
				// Enable wait...
				SwingUtilities.invokeLater( new Runnable() {
				    public void run() {
						explorer.setWait( true);
					    explorer.setStatus( "Loading...");
				    }
				});

				for ( int i = 0; i < documents.length; i++) {
					if ( !documents[i].isLoaded() && !documents[i].isError() && !documents[i].isRemote()) {
						try {
							documents[i].load();
						} catch ( Exception x) {
							// Do nothing, the document icon will change instead...
						}
					}

					final int progress = i;
					// Set progress...
					SwingUtilities.invokeLater( new Runnable() {
					    public void run() {
							explorer.setProgress( documents.length, progress + 1);
					    }
					});
				}

				// Finish progress...
				// Disable wait...
				SwingUtilities.invokeLater( new Runnable() {
				    public void run() {
						explorer.clearProgress();
					    explorer.setStatus( category.getName());
					    explorer.setWait( false);
				    }
				});
			} 
		};

		// Create and start the thread ...
		Thread thread = new Thread( runner);
		thread.start();
	}
	
// XDocumentListener implementation!
	public void documentDeleted(ExchangerDocumentEvent event) {}

	public void documentUpdated(ExchangerDocumentEvent event) {
		ExchangerDocument document = event.getDocument();

		DocumentNode node = getNode( document);
		node.refresh();
		
		nodeChanged( node);
	}

// DocumentListener implementation!
	public void documentRemoved( ExchangerDocument document) {
		setCategory( category);
	}

	public void documentAdded( ExchangerDocument document) {
		setCategory( category);
	}

	/* 
	 * Just a simple default inplementation of the Explorer node, 
	 * won't be visible.
	 */
	private static class DefaultRootExplorerNode extends ExplorerNode {
		private static final long serialVersionUID = 5300340469311043913L;
		public DefaultRootExplorerNode() {
			super("Root");
		}

        public String getName() {
			return "Root";
		}
		public ImageIcon getSelectedIcon() {
			return null;
		}

		public ImageIcon getIcon() {
			return null;
		}
		public String getDescription() {
			return "root node";
		}
	}
} 
