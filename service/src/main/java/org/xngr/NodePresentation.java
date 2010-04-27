/*
 * $Id: $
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
 * The Original Code is eXchaNGeR code. (org.xngr.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2009 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr;

import java.util.Map;

import javax.swing.Icon;

import org.w3c.dom.Node;

/**
 * The presentation of a node in the system.
 * 
 * @version $Revision: 51 $, $Date: 2009-03-24 22:37:03 +0000 (Tue, 24 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
interface NodePresentation extends Presentation {
	/**
	 * The icon is normally used to identify the object type and state.
	 * 
	 * @param node
	 *            the node to return the icon for. 
	 *            Note: the provided node should not be modified.
	 * 
	 * @return the icon for the node.
	 */
	public Icon getIcon(Node node);

	/**
	 * The name is normally used to (uniquely) identify the object in a view.
	 * 
	 * @param node
	 *            the node to return the name for. 
	 *            Note: the provided node should not be modified.
	 * 
	 * @return the name for the node.
	 */
	public String getName(Node node);

	/**
	 * The description is normally used to provide more information for the
	 * node or the nature of the node, this information is generally not
	 * readily available but will appear after a user-action, like moving the
	 * mouse over a representation of the node, for instance as a tool-tip
	 * 
	 * @param node
	 *            the node to return the description for. 
	 *            Note: the provided node should not be modified.
	 * 
	 * @return the description for the node.
	 */
	public String getDescription(Node node);
	
	/**
	 * Specify application specific properties associated with the node. For instance 
	 * an application could provide functionality which uses a different size icon, 
	 * or a different type of description, etc for the Node.
	 * 
	 * @param node
	 *            the node to return the properties for. 
	 *            Note: the provided node should not be modified.
	 * 
	 * @return the properties associated with the node, null is allowed.
	 */
	public Map<String, Object> getProperties(Node node);
}
