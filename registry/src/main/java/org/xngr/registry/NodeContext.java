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
package org.xngr.registry;

import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Node;
import org.xngr.NodeService;

/**
 * The context for a node object, containing all the services.
 * 
 * @author Edwin
 */
public class NodeContext {
	private Node node = null;
	private DocumentContext context = null;
	private List<NodeService> services = null;
	
	/**
	 * Create a node-context object with a node.
	 * 
	 * @param node the associated node.
	 */
	public NodeContext(DocumentContext context, Node node) {
		this.context = context;
		this.node = node;
		
		services = new ArrayList<NodeService>();
	}
	
	/**
	 * @return the associated node, this node is not editable.
	 */
	public Node getNode() {
		return node;
	}

	/**
	 * @return a new associated node, this node is taken from a new document (using the same unique 
	 *         XPath identifier as the base node) and is editable.
	 */
	public Node newNode() {
		// TODO implement the new node functionality
		return node;
	}

	/**
	 * @return a live-list of services, modifications to the list will modify the list of services.
	 */
	public List<NodeService> getServices() {
		return services;
	}

	/**
	 * @return the default service.
	 */
	public NodeService getDefaultService() {
		// TODO implement a completer default-service mechanism.
		return services.get(0);
	}
}
