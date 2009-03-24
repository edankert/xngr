/**
 * 
 */
package org.xngr.explorer;

import java.io.File;

import org.xngr.registry.DirectoryContext;

class DirectoryTreeNode extends AbstractFileTreeNode {
	private static final long serialVersionUID = 2624162421220747412L;
	private DirectoryContext context = null;

	public DirectoryTreeNode(File file, DirectoryContext context) {
		super(file);
		
		this.context = context;
	}
	
	public DirectoryContext getDirectoryContext() {
		return context;
	}

	@Override
	public boolean isLeaf() {
		return false;
	}
}