/**
 * 
 */
package org.xngr.explorer;

import java.io.File;

class FolderTreeNode extends FileTreeNode {
	private static final long serialVersionUID = 2624162421220747412L;

	public FolderTreeNode(File file) {
		super(file);
	}

	@Override
	public boolean isLeaf() {
		return false;
	}
}