/*
 * $Id: ExplorerNode.java,v 1.4 2007/06/28 13:14:22 edankert Exp $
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

import javax.swing.ImageIcon;
import javax.swing.tree.DefaultMutableTreeNode;

/**
 * The base node class for the explorer tree.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public abstract class ExplorerNode extends DefaultMutableTreeNode implements Comparable<ExplorerNode> {
	public abstract String getName();
	public abstract ImageIcon getIcon();
	public abstract String getDescription();
	public abstract ImageIcon getSelectedIcon();
	
	public ExplorerNode(Object userObject) {
		super(userObject);
	}

	/**
	 * Returns true if the node supplied contains a text or something
	 * that can be used to sort this node.
	 *
	 * @param object the other node.
	 *
	 * @return a positive value if this object is greater than the object supplied.
	 */
	public int compareTo(ExplorerNode object) {
		return getName().compareToIgnoreCase(object.getName());
	}

	/** 
	 * Adds the node to the parent at a sorted location.
	 *
	 * @param the node to be added.
	 */
	public int add(ExplorerNode node) {
		int index = 0;
		
		for (index = 0; index < getChildCount(); index++) {
			if (node.compareTo((ExplorerNode)getChildAt(index)) <= 0) {
				insert(node, index);
				return index;
			}
		}
		
		super.add(node);
		
		return index;
	}
} 
