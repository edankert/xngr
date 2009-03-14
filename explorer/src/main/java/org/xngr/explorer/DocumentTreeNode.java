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

import java.io.File;

import javax.swing.Icon;
import javax.swing.ImageIcon;

import org.xngr.NodeService;
import org.xngr.Service;
import org.xngr.registry.DocumentContext;

/**
 * The default node for a root node for documents.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentTreeNode extends FileTreeNode {
	private static final long serialVersionUID = 8675799494872099543L;
	
    private static final ImageIcon ICON = new ImageIcon(DocumentTreeNode.class.getResource("/org/xngr/explorer/icons/DocumentIcon.gif"));

	private DocumentContext context = null;

	/**
	 * The constructor for a document node.
	 *
	 * @param doc the document for the node.
	 */	
	public DocumentTreeNode(File file, DocumentContext context) {
		super(file);
		
		this.context = context;
	}
	
	/**
	 * Reparses this document element nodes, if the document has been loaded.
	 */	
	public void refresh() {
		removeAllChildren();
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
	 * Gets the default icon for this node.
	 *
	 * @return the document icon.
	 */	
	@Override
	public Icon getIcon() {
		Icon icon = context.getDefaultService().getIcon();
		
		if (icon == null) {
			icon = ICON;
		}
		
		return icon;
	}

	/**
	 * Gets the default icon for this node.
	 *
	 * @return the document icon.
	 */	
	@Override
	public boolean isLeaf() {
		for (Service service : context.getServices()) {
			if (service instanceof NodeService) {
				return false;
			}
		}
		
		return true;
	}
} 
