/**
 * 
 */
package org.xngr.explorer;

import java.io.File;

class FolderNode extends FileNode {
	private static final long serialVersionUID = 2624162421220747412L;

	public FolderNode(File file) {
		super(file);
	}

	@Override
	public boolean isLeaf() {
		return false;
	}
}