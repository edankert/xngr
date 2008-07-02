/*
 * $Id: DesktopLayout.java,v 1.3 2007/06/28 13:14:21 edankert Exp $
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

import java.awt.FlowLayout;
import java.awt.Container;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Insets;

import javax.swing.JViewport;

/**
 * Handles the lay out of the components on the Desktop...
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:21 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DesktopLayout extends FlowLayout {
	private static final long serialVersionUID = 3222604799741551676L;

    /**
	 * The constructor for the layout that returns the correct size
	 * when the components can no longer be displayed beside each other.
	 */
	public DesktopLayout() {
		super( FlowLayout.LEFT, 0, 0);
	}

    /**
     * Returns the preferred size for the target.
	 *
	 * @param target the target container to get the size for.
	 *
     * @return the preferred size of the container.
     */
    public Dimension preferredLayoutSize( Container target) {
		Insets insets = target.getInsets();
		int hgap = getHgap();
		int vgap = getVgap();
		
		Dimension targetSize = null;

		if ( target.getParent() instanceof JViewport) {
		    targetSize = target.getParent().getSize();
		} else {
			targetSize = target.getSize();
		}
		
//		System.out.println( "target size = "+target.getSize()+" real size = "+targetSize);
		int maxwidth = targetSize.width - (insets.left + insets.right + hgap*2);
		int nmembers = target.getComponentCount();
		int xPos = 0;
		int maxHeight = 0;
		Dimension dim = new Dimension(0, 0);
		for (int i = 0 ; i < nmembers ; i++) {
			Component m = target.getComponent(i);
			if (m.isVisible()) {
				Dimension d = m.getPreferredSize();
				
				if (xPos + d.width > maxwidth && xPos != 0) {
					xPos = 0;
					dim.height += maxHeight + vgap;
					maxHeight = 0;
				}
				xPos += d.width;
				dim.width = Math.max( dim.width, xPos);
				
				xPos += hgap;
				
				maxHeight = Math.max( maxHeight, d.height);
			}
		}
		dim.height += maxHeight + vgap;
		dim.width += insets.left + insets.right ;
		dim.height += insets.top + insets.bottom;
		
		return dim;
    }

    /**
     * Returns the minimum size for the target, this is equal to the 
	 * preferred size.
     *
     * @param target the target container to get the size for.
     *
     * @return the preferred size of the container.
     */
    public Dimension minimuLayoutSize( Container target) {
		return preferredLayoutSize( target);
    }
} 
