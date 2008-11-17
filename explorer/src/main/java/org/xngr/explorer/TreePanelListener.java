/*
 * $Id: TreePanelListener.java,v 1.2 2002/10/22 14:21:24 edankert Exp $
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

import java.awt.event.MouseEvent;

import java.util.EventListener;

import javax.swing.tree.DefaultMutableTreeNode;

/**
 * Allows for listening to Tree Panel mouse and selection events.
 *
 * @version	$Revision: 1.2 $, $Date: 2002/10/22 14:21:24 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface TreePanelListener extends EventListener {
	/** 
	 * Called when a node has been right clicked.
	 *
	 * @param event the mouse event for the right clicked node.
	 * @param node the selected node.
	 */
	public void popupTriggered( MouseEvent event, DefaultMutableTreeNode node);
	
	/** 
	 * Called when a node has been double clicked.
	 *
	 * @param event the mouse event for the right clicked node.
	 * @param node the selected node.
	 */
	public void doubleClicked( MouseEvent event, DefaultMutableTreeNode node);

	/** 
	 * Called when a node has been selected.
	 *
	 * @param node the selected node.
	 */
	public void selectionChanged( DefaultMutableTreeNode node);
} 
