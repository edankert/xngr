/**
 * 
 */
package org.xngr.explorer;

import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeCellRenderer;


class ExplorerNodeRenderer extends DefaultTreeCellRenderer {
	private static final long serialVersionUID = -8038247326841588275L;

	public Component getTreeCellRendererComponent(JTree tree, Object value,
			boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus) {
		Component component = super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);
		
		if (component instanceof JLabel && value instanceof ExplorerTreeNode) {
			((JLabel)component).setText(((ExplorerTreeNode)value).getName()); // + (fileSystemView.isComputerNode(f) ? " [Computer]" : "") + (fileSystemView.isDrive(f) ? " [Drive]" : "") + (fileSystemView.isFileSystem(f) ? " [System]" : "") + (fileSystemView.isRoot(f) ? " [Root]" : "") + (fileSystemView.isFileSystemRoot(f) ? " [System-Root]" : "") + (fileSystemView.isFloppyDrive(f) ? " [Floppy]" : "") + (fileSystemView.isHiddenFile(f) ? " [Hidden]" : "") + (fileSystemView.isTraversable(f) ? " [Traversable]" : "") + (f.isFile() ? " [File]" : "") + (f.isDirectory() ? " [Directory]" : "") + (f.isAbsolute() ? " [Absolute]" : "") + " {"+f.getName()+"}" + " [" + fileSystemView.getSystemTypeDescription(f) + "]");
			((JLabel)component).setIcon(((ExplorerTreeNode)value).getIcon());
			((JLabel)component).setToolTipText(((ExplorerTreeNode)value).getDescription());
		}
		
		return component;
	}
}