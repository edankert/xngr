/**
 * 
 */
package org.xngr.explorer;

import java.io.File;

import org.xngr.registry.FileContext;

class FileTreeNode extends AbstractFileTreeNode {
	private static final long serialVersionUID = 3717042738151403601L;
	
	private FileContext context = null;

	public FileTreeNode(File file, FileContext context) {
    	super(file);

    	this.context = context;
    }
    
	/**
	 * @return the context for this node.
	 */	
	public FileContext getFileContext() {
		return context;
	}
}