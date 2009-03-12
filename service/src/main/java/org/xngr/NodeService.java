/*
 * $Id: XService.java,v 1.7 2007/06/28 19:51:56 edankert Exp $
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
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr;

import javax.swing.ImageIcon;

import org.w3c.dom.Node;

/**
 * The representation of a service in the system. Services implementations
 * should extend this class and implement the relevant methods for this class.
 * 
 * @version $Revision: 1.7 $, $Date: 2007/06/28 19:51:56 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface NodeService extends Filter {

	/**
	 * @return a unique identifier for the service.
	 */
	public String getIdentifier();

	/**
	 * @param node
	 *            the icon is normally used to identify the node type and state.
	 *            Note: the provided node should not be changed.
	 * 
	 * @return the icon for the node.
	 */
	public ImageIcon getIcon(Node node);

	/**
	 * @param node
	 *            the name is normally used to (uniquely) identify the node in a
	 *            view. Note: the provided node should not be changed.
	 * 
	 * @return the name for the node.
	 */
	public String getName(Node node);

	/**
	 * @param node
	 *            the description is normally used to provide more information
	 *            for the node or the nature of the node, this information is
	 *            generally not readily available but will appear after a
	 *            user-action, like moving the mouse over a representation of
	 *            the node, for instance as a tool-tip. Note: the provided node
	 *            should not be changed.
	 * 
	 * @return the description for the node.
	 */
	public String getDescription(Node node);

	/**
	 * Opens a process using a DOM node. Only nodes that have been found using
	 * the service's XPathExpression will be passed onto this method. This node
	 * is guaranteed to be a newly created 'once-off' node and can be changed.
	 * 
	 * @param node
	 *            the node to open the process with, this node is a newly
	 *            created node and can be changed.
	 */
	public void open(Node node);

	/**
	 * Closes the service, this method is called by the 'browser application'
	 * when the user wants to exit the application. This can be used to save any
	 * data still 'un'saved and to close all open frames.
	 * 
	 * @return false when the 'browser application' should stop its exit
	 *         process, because this service cannot be closed yet. Note: The
	 *         browser, in some cases, might not be able to stop the exit
	 *         process!
	 */
	public boolean close();
}
