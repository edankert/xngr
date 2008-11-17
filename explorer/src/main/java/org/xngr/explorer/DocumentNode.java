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
import java.util.List;

import javax.swing.Icon;
import javax.swing.ImageIcon;

import org.w3c.dom.Document;
import org.xngr.XService;

/**
 * The default node for a root node for documents.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentNode extends FileNode {
	private static final long serialVersionUID = 8675799494872099543L;
	
    private static final ImageIcon ICON = new ImageIcon(DocumentNode.class.getResource("/org/xngr/explorer/icons/DocumentIcon.gif"));

    private List<XService> services = null;
	private Document document = null;

	/**
	 * The constructor for a document node.
	 *
	 * @param doc the document for the node.
	 */	
	public DocumentNode(File file, Document document, List<XService> services) {
		super(file);
		
		this.document = document;
		this.services = services;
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
	public Document getDocument() {
		return document;
	}

	/**
	 * Gets the default icon for this node.
	 *
	 * @return the document icon.
	 */	
	@Override
	public Icon getIcon() {
		return ICON;
	}
	
	/**
	 * @return a life list of services, update the list to add and remove services.
	 */
	public List<XService> getServices() {
		return services;
	}
} 
