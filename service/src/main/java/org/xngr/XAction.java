/*
 * $Id: XAction.java,v 1.3 2007/06/28 13:14:19 edankert Exp $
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
 * The action specifies different ways of using an element. The normal way of
 * associating an element by adding a service for the element-type can be used
 * for opening, changing and moving the element. The action however makes it
 * possible to make <b>use</b> of the element in other ways. If the element is
 * an 'address' for example, the action could be: - 'send an email (to the
 * address)' or - 'create an account (for the address)'.
 * 
 * @version $Revision: 1.3 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface XAction extends Filter {
	/**
	 * 
	 * @return a unique identifier for the action.
	 */
	public String getIdentifier();

	/**
	 * Executes the action.
	 * 
	 * @param node
	 *            the node to execute this action for.
	 */
	public void execute(Node node);

	/**
	 * Returns wether the action is enabled and can be executed for this
	 * element.
	 * 
	 * @param node
	 *            the specific node to check.
	 * 
	 * @return <code>true</code>, when the action can be executed for the
	 *         node.
	 */
	public boolean isEnabled(Node node);

	/**
	 * Returns the name for the action as displayed to the user. This can for
	 * example be used as text for a button.
	 * 
	 * @return the name for this action.
	 */
	public String getName();

	/**
	 * Returns the description for the action as can be displayed to the user.
	 * This can for example be used as tool-tip text.
	 * 
	 * @return the description for this action.
	 */
	public String getDescription();

	/**
	 * Returns the icon for the action as could be used to display to the user.
	 * This can for example be used as an icon for a button.
	 * 
	 * @return the icon for this action.
	 */
	public ImageIcon getIcon();
}
