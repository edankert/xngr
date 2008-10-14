/*
 * $Id: DocumentNode.java,v 1.6 2007/06/28 13:14:23 edankert Exp $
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
 * The Original Code is eXchaNGeR browser code. (org.xngr.browser.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.explorer;

import java.net.UnknownHostException;

import javax.swing.ImageIcon;

import org.bounce.image.ImageUtilities;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xngr.registry.ServiceManager;
import org.xngr.utils.DocumentUtilities;

/**
 * The default node for a root node for documents.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentNode extends ExplorerNode {
	private static final long serialVersionUID = 8675799494872099543L;
    
    private static final ImageIcon ICON = new ImageIcon(DocumentNode.class.getResource("/org/xngr/explorer/icons/DocumentIcon.gif"));
	private static final ImageIcon SELECTED_ICON = ImageUtilities.createDarkerImage( ICON);
	private static final ImageIcon ERROR_ICON = new ImageIcon(DocumentNode.class.getResource("/org/xngr/explorer/icons/ErrorDocumentIcon.gif"));
	private static final ImageIcon ERROR_SELECTED_ICON = ImageUtilities.createDarkerImage( ERROR_ICON);
	private static final ImageIcon READ_ONLY_ICON = new ImageIcon(DocumentNode.class.getResource("/org/xngr/explorer/icons/ReadOnlyDocumentIcon.gif"));
	private static final ImageIcon READ_ONLY_SELECTED_ICON = ImageUtilities.createDarkerImage( READ_ONLY_ICON);
	private static final ImageIcon REMOTE_DOCUMENT_ICON = new ImageIcon(DocumentNode.class.getResource("/org/xngr/explorer/icons/RemoteDocumentIcon.gif"));
	private static final ImageIcon REMOTE_DOCUMENT_SELECTED_ICON = ImageUtilities.createDarkerImage( REMOTE_DOCUMENT_ICON);
	private static final ImageIcon REMOTE_DOCUMENT_ERROR_ICON = new ImageIcon(DocumentNode.class.getResource("/org/xngr/explorer/icons/RemoteDocumentErrorIcon.gif"));
	private static final ImageIcon REMOTE_DOCUMENT_ERROR_SELECTED_ICON = ImageUtilities.createDarkerImage( REMOTE_DOCUMENT_ERROR_ICON);
	private static final ImageIcon LOADED_REMOTE_DOCUMENT_ICON = new ImageIcon(DocumentNode.class.getResource("/org/xngr/explorer/icons/LoadedRemoteDocumentIcon.gif"));
	private static final ImageIcon LOADED_REMOTE_DOCUMENT_SELECTED_ICON = ImageUtilities.createDarkerImage( LOADED_REMOTE_DOCUMENT_ICON);

	private ExchangerDocument document = null;
	private ServiceManager manager = null;

	/**
	 * The constructor for a document node.
	 *
	 * @param doc the document for the node.
	 */	
	public DocumentNode( ServiceManager manager, ExchangerDocument doc) {
		super(doc.getName());

		this.document = doc;
		this.manager = manager;
		
		refresh();
	}
	
	/**
	 * Reparses this document element nodes, if the document has been loaded.
	 */	
	public void refresh() {
		removeAllChildren();

		if ( document.isLoaded()) {
			try {
				readElement(document.getDocument().getDocumentElement());
			} catch (Exception e) {
				// should not happen
			}
		}
	}
	
	/**
	 * Gets the document for this node.
	 *
	 * @return the document.
	 */	
	public ExchangerDocument getDocument() {
		return document;
	}

	/**
	 * Gets the name for this node.
	 *
	 * @return the name.
	 */	
	public String getName() {
		return document.getName();
	}

	/**
	 * Gets the description for this node.
	 * This description is used for the tooltip text.
	 *
	 * @return the description.
	 */	
	public String getDescription() {
		String description = null;

		if ( document.isError()) {
			Exception e = document.getError();

			if ( document.isRemote()) {
				if ( e instanceof UnknownHostException) {
					description = "[Remote Error] Unknown Host! "+document.getError().getMessage();
				} else {
					description = "[Remote Error] "+document.getError().getMessage();
				}
			} else {
				description = "[Error] "+document.getError().getMessage();
			}
			
		} else if ( document.isRemote()) {
			if ( document.isLoaded()) {
				description = "[Remote] "+document.getURL().toExternalForm();
			} else {
				description = "[Remote Unloaded] "+document.getURL().toExternalForm();
			}
		} else if ( document.isReadOnly()) {
			description = "[RO] "+document.getURL().toExternalForm();
		} else {
			description = document.getURL().toExternalForm();
		}
		
		return description;
	}

	/**
	 * Returns the icon that is shown when the node is selected.
	 *
	 * @return the selected icon.
	 */
	public ImageIcon getSelectedIcon() {
		if ( document.isRemote()) {
			if ( document.isLoaded()) {
				return LOADED_REMOTE_DOCUMENT_SELECTED_ICON;
			} else if ( document.isError()) {
				return REMOTE_DOCUMENT_ERROR_SELECTED_ICON;
			}

			return REMOTE_DOCUMENT_SELECTED_ICON;
		} else if ( document.isError()) {
			return ERROR_SELECTED_ICON;
		} else if ( document.isReadOnly()) {
			return READ_ONLY_SELECTED_ICON;
		} else {
			return SELECTED_ICON;
		}
	}

	/**
	 * Gets the default document icon for this node.
	 *
	 * @return the document icon.
	 */	
	public ImageIcon getIcon() {
		if ( document.isRemote()) {
			if ( document.isLoaded()) {
				return LOADED_REMOTE_DOCUMENT_ICON;
			} else if ( document.isError()) {
				return REMOTE_DOCUMENT_ERROR_ICON;
			}

			return REMOTE_DOCUMENT_ICON;
		} else if ( document.isError()) {
			return ERROR_ICON;
		} else if ( document.isReadOnly()) {
			return READ_ONLY_ICON;
		} else {
			return ICON;
		}
	}

	// Parses the document and adds all the elements to the document node.
	private void readElement(Element parent) {

		if (manager.getHandler(DocumentUtilities.getName(parent), parent.getNamespaceURI()) != null) {
			this.add(new ElementNode(parent, manager));

		} else {
			NodeList nodes = parent.getChildNodes();
		
			for (int i = 0; i < nodes.getLength(); i++) {
                Node node = nodes.item(i);
                
                if (node instanceof Element) {
                    readElement((Element)node);
                }
			}
		}
	}
} 
