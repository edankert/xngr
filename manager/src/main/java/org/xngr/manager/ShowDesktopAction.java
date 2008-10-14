/*
 * $Id: ShowDesktopAction.java,v 1.4 2007/06/28 13:14:21 edankert Exp $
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
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;

/**
 * Shows the Desktop frame.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:21 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ShowDesktopAction extends AbstractAction implements ComponentListener {
	private static final long serialVersionUID = 8380323496430898879L;

    private Desktop desktop = null;

	/**
	 * Constructor for the action.
	 *
	 * @param desktop the desktop.
	 */
	public ShowDesktopAction( Desktop desktop) {
		super( "Show Desktop");
		
		this.desktop = desktop;

		putValue( MNEMONIC_KEY, new Integer( 'D'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_D, InputEvent.CTRL_MASK, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/manager/icons/DesktopIcon.gif")));
		putValue( SHORT_DESCRIPTION, "Show Desktop");

		desktop.addComponentListener( this);
		setEnabled( true);
	}

// Implementation of ComponentListener
	public void componentResized( ComponentEvent e) {}
	public void componentMoved( ComponentEvent e) {}

	public void componentHidden( ComponentEvent e) {
		setEnabled( true);
	}
	
	public void componentShown( ComponentEvent e) {
		setEnabled( false);
	}
	
// Implementation of ActionListener
	public void actionPerformed( ActionEvent e) {
		desktop.setVisible(true);
	}
} 
