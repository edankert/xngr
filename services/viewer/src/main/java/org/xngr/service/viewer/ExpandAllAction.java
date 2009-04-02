/*
 * $Id: ExpandAllAction.java,v 1.2 2007/06/28 13:14:23 edankert Exp $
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
package org.xngr.service.viewer;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.InputEvent;

import javax.swing.AbstractAction;
import javax.swing.KeyStroke;
import javax.swing.ImageIcon;

/**
 * An action that can be used to expand all nodes in the viewer.
 * 
 * @version $Revision: 1.2 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExpandAllAction extends AbstractAction {
	private static final long serialVersionUID = -8875523531093754459L;

	private static final boolean DEBUG = false;

	private Viewer viewer = null;

	/**
	 * The constructor for the action to expand all nodes in the viewer.
	 * 
	 * @param editor
	 *            the XML viewer
	 */
	public ExpandAllAction(Viewer viewer) {
		super("Expand All");

		if (DEBUG)
			System.out.println("ExpandAllAction( " + viewer + ")");

		putValue(MNEMONIC_KEY, new Integer('E'));
		putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_E, InputEvent.CTRL_MASK, false));
		putValue(SMALL_ICON, new ImageIcon(getClass().getResource("/org/xngr/service/viewer/icons/ExpandAll.gif")));
		putValue(SHORT_DESCRIPTION, "Expand All Nodes");

		this.viewer = viewer;
	}

	/**
	 * The implementation of the expand all action, called after a user action.
	 * 
	 * @param event
	 *            the action event.
	 */
	public void actionPerformed(ActionEvent event) {
		if (DEBUG)
			System.out.println("ExpandAllAction.actionPerformed( " + event + ")");

		viewer.expandAll();
	}
}
