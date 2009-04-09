/*
 * $Id: ServiceAction.java 38 2009-03-17 21:41:26Z edankert $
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
package org.xngr.explorer.action;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;

import org.xngr.explorer.DirectoryPanel;
import org.xngr.explorer.DocumentsPanel;

/**
 * The wrapper that transforms an XAction into a real swing action.
 *
 * @version	$Revision: 38 $, $Date: 2009-03-17 21:41:26 +0000 (Tue, 17 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class RefreshAction extends AbstractAction {
	private static final long serialVersionUID = -6798337236560792902L;
	private DocumentsPanel documents = null;
	private DirectoryPanel directories = null;    
	/**
 	 * Constructs the action for the XAction. 
 	 *
 	 * @param the XAction implementation.
 	 * @param the element.
 	 */
 	public RefreshAction() {
		super("Refresh");

		putValue(MNEMONIC_KEY, new Integer('R'));
		putValue(SMALL_ICON, new ImageIcon(getClass().getResource("/org/xngr/explorer/icons/Refresh16.gif")));
		putValue(SHORT_DESCRIPTION, "Refresh");
		putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0, false));

		setEnabled(false);
 	}

	public void setPanel(DocumentsPanel panel) {
		documents = panel;
		directories = null;
	}

	public void setPanel(DirectoryPanel panel) {
		directories = panel;
		documents = null;
	}

	public void actionPerformed(ActionEvent actionevent) {
		if (directories != null) {
			directories.refreshSelectedNode();
		} else {
			documents.refreshSelectedNode();
		}
	}

}