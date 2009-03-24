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
 * The Original Code is eXchaNGeR Core code. (org.xngr.browser.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.explorer;

import javax.swing.Icon;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xngr.NodeService;
import org.xngr.explorer.action.DefaultAction;
import org.xngr.registry.DocumentContext;
import org.xngr.registry.NodeContext;

/**
 * The default node for an element in a document.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class NodeTreeNode extends ExplorerTreeNode {
	private static final long serialVersionUID = -3783139821436856654L;

	private NodeContext context = null;
	private DocumentContext documentContext = null;

	/**
	 * The constructor for the element node.
	 * 
	 * @param element
	 *            the element for the node.
	 * @param handler
	 *            the handler for the element for the node.
	 */
	public NodeTreeNode(NodeContext context) {
		super(context.getNode().toString());
		this.context = context;
		this.documentContext = documentContext;

		read(context.getNode());
	}

	/**
	 * The element represented by this node.
	 * 
	 * @return the element.
	 */
	public NodeContext getNodeContext() {
		return context;
	}

	/**
	 * The element represented by this node.
	 * 
	 * @return the element.
	 */
	public DocumentContext getDocumentContext() {
		return documentContext;
	}

	/**
	 * The name for this node.
	 * 
	 * @return the name for the element.
	 */
	public String getName() {
		return getDefaultService().getName(context.getNode());
	}

	/**
	 * The description for this node.
	 * 
	 * @return the description for the element.
	 */
	public String getDescription() {
		return getDefaultService().getDescription(context.getNode());
	}

	/**
	 * Returns the icon that is shown when the node is selected.
	 * 
	 * @return the selected icon.
	 */
	public Icon getSelectedIcon() {
		return getIcon();
	}

	/**
	 * The icon for this node.
	 * 
	 * @return the icon for the element.
	 */
	public Icon getIcon() {
		return getDefaultService().getIcon(context.getNode());
	}

	/**
	 * Returns a string version of this node.
	 * 
	 * @return the name for the element.
	 */
	public String toString() {
		return getName();
	}

	// Parses the document and adds all the elements to the document node.
	private void read(Node parent) {

		NodeList list = parent.getChildNodes();

		for (int i = 0; i < list.getLength(); i++) {
			Node node = list.item(i);

			if (node instanceof Element) {
				// this.add(new ElementNode(node));
			}
		}
	}
	
	private NodeService getDefaultService() {
		return DefaultAction.getService(context);
	}
}
