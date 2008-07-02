/*
 * $Id: View.java,v 1.4 2007/06/28 13:14:22 edankert Exp $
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

package org.xngr.utils.ui;

import java.awt.event.WindowEvent;

import javax.swing.JFrame;

/**
 * The View frame, for the exchanger application.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class View extends JFrame {
	private static final long serialVersionUID = -4481635154073963430L;

    private static final boolean DEBUG = false;

	/**
	 * Constructor for the view.
	 */
	public View() {
		super();
		if (DEBUG) System.out.println( "View()");
	}

	/**
	 * Closes the View.
	 */
	public void close() {
		setVisible(false);
	}

	/**
	 * Fires a closing event to all registered listeners.
	 */
	public void fireClosingEvent() {
		processWindowEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
	}
} 
