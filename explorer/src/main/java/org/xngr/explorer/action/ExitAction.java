/*
 * $Id: ExitAction.java,v 1.4 2007/06/28 13:14:23 edankert Exp $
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

/**
 * An action that can be used to exit the exchanger application.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class ExitAction extends AbstractAction {
 	private static final long serialVersionUID = 7445095879054600221L;

	private Explorer explorer = null;
	
 	/**
 	 * The constructor for the action which exits 
 	 * the explorer window.
 	 *
 	 * @param explorer the explorer frame.
 	 */
 	public ExitAction( Explorer explorer) {
 		super( "Exit");

	 	putValue( MNEMONIC_KEY, new Integer( 'x'));
		
		this.explorer = explorer;
 	}
 	
 	/**
 	 * The implementation of the action that exits the explorer 
	 * window, called after a user action.
 	 *
 	 * @param e the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
		explorer.fireClosingEvent();
 	}
 }
