/*
 * $Id: ExplorerCellEditor.java,v 1.3 2007/06/28 13:14:23 edankert Exp $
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
import java.awt.Dimension;

import java.util.EventObject;

import javax.swing.border.LineBorder;

import javax.swing.JTree;
import javax.swing.JTextField;

import javax.swing.DefaultCellEditor;
import javax.swing.tree.DefaultTreeCellEditor;

import java.awt.Component;

/**
 * The cell editor for a ExplorerNode.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExplorerCellEditor extends DefaultTreeCellEditor { //implements ActionListener, TreeCellEditor, TreeSelectionListener {

    /**
     * Constructs an explorer cell editor.
     *
     * @param tree a JTree object
     * @param renderer the Explorer TreeCellRenderer
     */
    public ExplorerCellEditor( JTree tree, ExplorerCellRenderer renderer) {
		super( tree, null, new RealCellEditor( renderer));
    }

    /**
     * Returns the editor component.
     */
    public Component getTreeCellEditorComponent(JTree tree, Object value, boolean isSelected, boolean expanded, boolean leaf, int row) {
		if ( value instanceof ExplorerNode) {
			editingIcon = ((ExplorerNode)value).getSelectedIcon();
		}
		Component comp = super.getTreeCellEditorComponent( tree, value, isSelected, expanded, leaf, row);
		
		if ( editingComponent instanceof JTextField) {
			((JTextField)editingComponent).setText( ((ExplorerNode)value).getName());
			((JTextField)editingComponent).selectAll();
		}
		return comp;
    }

	// Overrides the stuff in DefaultTreeCellEditor
//    protected void determineOffset( JTree tree, Object value, boolean isSelected, boolean expanded, boolean leaf, int row) {
//	    offset = explorerRenderer.getIconTextGap() + editingIcon.getIconWidth();
//    }
	
    private static class RealCellEditor extends DefaultCellEditor {
		private static final long serialVersionUID = -4857810529628123741L;
        
        public RealCellEditor( ExplorerCellRenderer renderer) {
			super( new DefaultTextField( renderer));
		}
	    public boolean shouldSelectCell(EventObject event) {
	    	boolean retValue = super.shouldSelectCell(event);
	    	getComponent().requestFocus();

	    	return retValue;
		}
    }

    private static class DefaultTextField extends JTextField {
		private static final long serialVersionUID = -457768575361473042L;

        private ExplorerCellRenderer renderer = null;

	    public DefaultTextField( ExplorerCellRenderer renderer) {
			this.renderer = renderer;
			
			setFont( renderer.getFont());
			setBorder( new LineBorder( Color.darkGray, 1));
			setBackground( Color.white);
	    }
		
	    public Dimension getPreferredSize() {
	        Dimension size = super.getPreferredSize();
	    	Dimension rSize = renderer.getPreferredSize();
	    	size.height = rSize.height;

	        return size;
	    }
    }
}
