/*
 * $Id: SelectFontAction.java,v 1.2 2007/06/28 13:14:23 edankert Exp $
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

import javax.swing.AbstractAction;

import org.xngr.explorer.Explorer;
import org.xngr.explorer.dialog.SelectFontDialog;

/**
 * Shows the Desktop frame.
 *
 * @version	$Revision: 1.2 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class SelectFontAction extends AbstractAction {
	private static final long serialVersionUID = 7773305988954401419L;

    private Explorer explorer = null;
	private SelectFontDialog dialog = null;

	/**
	 * Constructor for the action.
	 *
	 * @param desktop the desktop.
	 */
	public SelectFontAction( Explorer explorer) {
		super( "Select Font");
		
		this.explorer = explorer;

		putValue( MNEMONIC_KEY, new Integer( 'F'));
		putValue( SHORT_DESCRIPTION, "Select Font");

		setEnabled( true);
	}

// Implementation of ActionListener
	public void actionPerformed( ActionEvent e) {
		if ( dialog == null) {
			dialog = new SelectFontDialog( explorer);
		}
		
//		dialog.setSelectedFont( explorer.getPreferredFont());
//		dialog.setVisible(true);
//		
//		if ( !dialog.isCancelled()) {
//			explorer.setPreferredFont( dialog.getSelectedFont());
//		}
	}
} 
