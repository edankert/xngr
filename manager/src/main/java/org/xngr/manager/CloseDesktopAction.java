/*
 * $Id: CloseDesktopAction.java,v 1.4 2007/06/28 13:14:21 edankert Exp $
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

package org.xngr.manager;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

/**
 * Closes/hides the desktop.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:21 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class CloseDesktopAction extends AbstractAction {
	private static final long serialVersionUID = 643821787938117479L;
    
    private Desktop desktop = null;

	/**
	 * Constructor for the action.
	 *
	 * @param desktop the desktop.
	 */
	public CloseDesktopAction( Desktop desktop) {
		super( "Close");
		
		putValue( MNEMONIC_KEY, new Integer( 'C'));

		this.desktop = desktop;

	}

// Implementation of ActionListener
	public void actionPerformed( ActionEvent e) {
		desktop.close();
	}
} 
