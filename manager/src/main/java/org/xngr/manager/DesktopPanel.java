/*
 * $Id: DesktopPanel.java,v 1.3 2007/06/28 13:14:21 edankert Exp $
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

import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Color;

import javax.swing.JViewport;
import javax.swing.Scrollable;

import org.bounce.QPanel;

/**
 * The desktop panel, can be used to place on a Scroll pane.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:21 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DesktopPanel extends QPanel implements Scrollable {
	private static final long serialVersionUID = -7457807775131052307L;
	
	/**
	 * The constructor for the panel that is used to lay 
	 * out the shortcut buttons.
	 */
	public DesktopPanel() {
		super( new DesktopLayout());

		setGradientBackground( true);
		setBackground( Color.white);
	}
	 
// Implementation of Scrollable...
	public Dimension getPreferredScrollableViewportSize() {
		return getPreferredSize();
	}

	public int getScrollableBlockIncrement( Rectangle visibleRect, int orientation, int direction) {
		return 30;
	}

	public int getScrollableUnitIncrement( Rectangle visibleRect, int orientation, int direction ) {
		return 30;
	}

	public boolean getScrollableTracksViewportHeight() {
		boolean resize = false;

		if (getParent() instanceof JViewport) {
		    if ( ((JViewport)getParent()).getHeight() > getPreferredSize().height) {
				resize = true;
		    }
		}

		return resize;
	}

	public boolean getScrollableTracksViewportWidth() {
		return true;
	}

	/**
	 * Returns the preferred size of this panel, to make sure that
	 * the scrollpane shows when necessary.
	 *
	 * @return the preferred size for this panel.
	 */
	public Dimension getPreferredSize() {
		return getLayout().preferredLayoutSize( this);
	}
} 
