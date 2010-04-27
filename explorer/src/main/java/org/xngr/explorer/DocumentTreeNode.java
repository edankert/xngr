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
 * The Original Code is eXchaNGeR browser code. (org.xngr.browser.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.explorer;

import java.io.File;

import javax.swing.Icon;

import org.bounce.image.ImageUtilities;
import org.xngr.DocumentMarker;
import org.xngr.DocumentService;
import org.xngr.FileMarker;
import org.xngr.FileService;
import org.xngr.URIService;
import org.xngr.context.DocumentContext;
import org.xngr.context.DocumentContextListener;
import org.xngr.context.NodeContextsChangedEvent;
import org.xngr.explorer.action.DefaultAction;

/**
 * The default node for a root node for documents.
 *
 * @version	$Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentTreeNode extends FileTreeNode implements DocumentContextListener {
	private static final long serialVersionUID = 8675799494872099543L;
	
	private DocumentContext context = null;

	/**
	 * The constructor for a document node.
	 *
	 * @param doc the document for the node.
	 */	
	public DocumentTreeNode(File file, DocumentContext context) {
		super(file, context);
		
		this.context = context;
	}
	
	/**
	 * Gets the document for this node.
	 *
	 * @return the document.
	 */	
	public DocumentContext getDocumentContext() {
		return context;
	}

	/** 
	 * Set the document context for this node.
	 */
	public void setDocumentContext(DocumentContext context) {
		if (this.context != null) {
			this.context.removeDocumentContextListener(this);
		}
		
		this.context = context;

		if (this.context != null) {
			this.context.addDocumentContextListener(this);
		}
		
		fireNodeChanged();
	}

	/**
	 * Gets the default icon for this node.
	 *
	 * @return the document icon.
	 */	
	@Override
	public Icon getIcon() {
		URIService service = DefaultAction.getService(context);
		Icon icon = null;
		
		if (service != null) {
			if (service instanceof DocumentService && ((DocumentService)service).getMarkers() != null) {
				for (DocumentMarker marker : ((DocumentService)service).getMarkers()) {
					icon = marker.getIcon(context.getURI());

					if (icon != null) {
						break;
					}
				}
			} else if (service instanceof FileService && ((FileService)service).getMarkers() != null) {
				for (FileMarker marker : ((FileService)service).getMarkers()) {
					icon = marker.getIcon(context.getURI());

					if (icon != null) {
						break;
					}
				}
			}
		}

		if (icon == null) {
			icon = context.getIcon();
		}
		
		if (icon == null) {
			icon = super.getIcon();
		}
		
		icon = ImageUtilities.resize(icon, 16, 16);

		return icon;
	}

	/**
	 * Gets the name for this node.
	 *
	 * @return the document name.
	 */	
	@Override
	public String getName() {
		URIService service = DefaultAction.getService(context);
		String name = null;
		
		if (service != null) {
			if (service instanceof DocumentService && ((DocumentService)service).getMarkers() != null) {
				for (DocumentMarker marker : ((DocumentService)service).getMarkers()) {
					name = marker.getName(context.getURI());

					if (name != null) {
						break;
					}
				}
			} else if (service instanceof FileService && ((FileService)service).getMarkers() != null) {
				for (FileMarker marker : ((FileService)service).getMarkers()) {
					name = marker.getName(context.getURI());

					if (name != null) {
						break;
					}
				}
			}
		}
		
		if (name == null) {
			name = context.getName();
		}
		
		if (name == null) {
			name = super.getName();
		}

		return name;
	}

	/**
	 * Gets the description for this node.
	 *
	 * @return the document description.
	 */	
	@Override
	public String getDescription() {
		URIService service = DefaultAction.getService(context);
		String description = null;
		
		if (service != null) {
			if (service instanceof DocumentService && ((DocumentService)service).getMarkers() != null) {
				for (DocumentMarker marker : ((DocumentService)service).getMarkers()) {
					description = marker.getDescription(context.getURI());

					if (description != null) {
						break;
					}
				}
			} else if (service instanceof FileService && ((FileService)service).getMarkers() != null) {
				for (FileMarker marker : ((FileService)service).getMarkers()) {
					description = marker.getDescription(context.getURI());

					if (description != null) {
						break;
					}
				}
			}
		}
		
		if (description == null) {
			description = context.getDescription();
		}
		
		if (description == null) {
			description = super.getDescription();
		}

		return description;
	}

	@Override
	public boolean isLeaf() {
		return context.getNodeMarkers().size() == 0;
	}

	public void nodeContextsChanged(NodeContextsChangedEvent event) {
		if (event.getType() == NodeContextsChangedEvent.Type.ADDED) {
			fireNodeChildrenChanged();
		}
	}
} 
