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

import java.util.ArrayList;
import java.util.List;

import javax.swing.Icon;
import javax.swing.tree.DefaultMutableTreeNode;

/**
 * The base node class for the explorer tree.
 *
 * @version	$Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public abstract class ExplorerTreeNode extends DefaultMutableTreeNode {
	private static final long serialVersionUID = -7243335051066940489L;

	private List<NodeChangeListener> listeners = null;

	public abstract String getName();
	public abstract Icon getIcon();
	public abstract String getDescription();
	
	public ExplorerTreeNode(Object userObject) {
		super(userObject);
		
		listeners = new ArrayList<NodeChangeListener>();
	}
	
	/**
	 * Adds a service context listener, duplicate listeners will only be added
	 * once.
	 * 
	 * @param listener
	 *            the listener to add to the listener list.
	 */
	public void addNodeChangedListener(NodeChangeListener listener) {
		if (!listeners.contains(listener)) {
			listeners.add(listener);
		}
	}

	protected synchronized void fireNodeChanged() {
		for (NodeChangeListener listener : listeners) {
			listener.nodeChanged(new NodeChangedEvent(this));
		}
	}

	protected synchronized void fireNodeRemoved() {
		for (NodeChangeListener listener : listeners) {
			listener.nodeRemoved(new NodeChangedEvent(this));
		}
	}

	protected synchronized void fireNodeChildrenChanged() {
		for (NodeChangeListener listener : listeners) {
			listener.nodeChildrenChanged(new NodeChangedEvent(this));
		}
	}

	/**
	 * Remove the node change listener.
	 * 
	 * @param listener
	 *            the listener to be removed from the listener list.
	 */
	public void removeNodeChangedListener(NodeChangeListener listener) {
		listeners.remove(listener);
	}
} 
