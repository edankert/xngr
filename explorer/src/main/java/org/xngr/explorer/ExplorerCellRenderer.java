/*
 * $Id: ExplorerCellRenderer.java,v 1.4 2007/06/28 13:14:23 edankert Exp $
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
 * The Original Code is eXchaNGeR Skeleton code. (org.xngr.skeleton.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.explorer;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JTree;
import javax.swing.UIManager;
import javax.swing.tree.TreeCellRenderer;

/**
 * The cell renderer for a ExplorerNode.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExplorerCellRenderer extends JLabel implements TreeCellRenderer {
	private static final long serialVersionUID = 7406825236533723232L;

    private boolean selected = false;
	
	/**
	 * The constructor for the renderer, sets the font type etc...
	 */
	public ExplorerCellRenderer() {
		setOpaque( false);
		setFont( getFont().deriveFont( Font.PLAIN));
	}
	
	/**
	  * Configures the renderer based on the passed in components.
	  * The value is set from messaging the tree with
	  * <code>convertValueToText</code>, which ultimately invokes
	  * <code>toString</code> on <code>value</code>.
	  * The foreground color is set based on the selection and the icon
	  * is set based on on leaf and expanded.
	  */
	public Component getTreeCellRendererComponent(JTree tree, Object value,
						  boolean selected,
						  boolean expanded,
						  boolean leaf, int row,
						  boolean hasFocus) {
		this.selected = selected;
		
		if ( value instanceof ExplorerNode) {
			ExplorerNode node = (ExplorerNode)value;

			setText( node.getName());

			if ( selected) {
			    setForeground( UIManager.getColor("Tree.selectionForeground"));
				setIcon( node.getSelectedIcon());
			} else  {
			    setForeground( UIManager.getColor("Tree.textForeground"));
				setIcon( node.getIcon());
			}
			
			// There needs to be a way to specify disabled icons.
			if ( !tree.isEnabled()) {
			    setEnabled( false);
			} else {
			    setEnabled( true);
			}
			
			setToolTipText( node.getDescription());
		    setComponentOrientation( tree.getComponentOrientation());
		} else {
			String stringValue = tree.convertValueToText( value, selected, expanded, leaf, row, hasFocus);
		
			setText(stringValue);

			if ( selected) {
			    setForeground( UIManager.getColor("Tree.selectionForeground"));
			} else  {
			    setForeground( UIManager.getColor("Tree.textForeground"));
			}

		    setComponentOrientation(tree.getComponentOrientation());
		}

		return this;
	}

	private int getLabelStart() {
		Icon currentI = getIcon();
		if(currentI != null && getText() != null) {
		    return currentI.getIconWidth() + Math.max(0, getIconTextGap() - 1);
		}
		return 0;
	}
	
	/**
	 * Paints this cell.
	 *
	 * @param g the graphics object.
	 */
	public void paint(Graphics g) {

		if ( selected) {
			int imageOffset = getLabelStart();

		    Color bsColor = UIManager.getColor("Tree.selectionBorderColor");

		    if (bsColor != null) {
				g.setColor(bsColor);
				if(getComponentOrientation().isLeftToRight()) {
				    g.drawRect(imageOffset, 0, getWidth() - 1 - imageOffset,
					       getHeight() - 1);
				} else {
				    g.drawRect(0, 0, getWidth() - 1 - imageOffset,
					       getHeight() - 1);
				}
		    }
		}
		super.paint(g);
	}
	
} 
