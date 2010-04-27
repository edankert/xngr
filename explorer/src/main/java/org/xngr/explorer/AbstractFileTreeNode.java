/**
 * 
 */
package org.xngr.explorer;

import java.io.File;

import javax.swing.Icon;
import javax.swing.filechooser.FileSystemView;

abstract class AbstractFileTreeNode extends ExplorerTreeNode {
	private static final long serialVersionUID = 3717042738151403601L;
	
	protected static final FileSystemView FILE_SYSTEM_VIEW = FileSystemView.getFileSystemView();

	protected long lastModified;
	
	protected File file;
	protected Icon icon;
    protected String name;

	public AbstractFileTreeNode(File file) {
    	super(file);

    	this.lastModified = file.lastModified();

    	this.file = file;
    }
    
	public void resetModified() {
		this.lastModified = file.lastModified();
    }

	public void setFile(File file) {
		this.lastModified = file.lastModified();

    	this.file = file;
    }

	public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        final AbstractFileTreeNode other = (AbstractFileTreeNode) obj;
        if (file == null) {
            if (other.file != null) {
                return false;
            }
        } else if (!file.equals(other.file)) {
            return false;
        }
        return true;
    }
    
    public File getFile() {
        return file;
    }
    
    public String getName() {
        if (name == null && file != null) {
            name = FILE_SYSTEM_VIEW.getSystemDisplayName(file);
        }
        return name;
    }
    

	public Icon getIcon() {
        if (icon == null && file != null) {
        	icon = FILE_SYSTEM_VIEW.getSystemIcon(file);
        }
        
        return icon;
    }

    public int hashCode() {
        return 31 + ((file == null) ? 0 : file.toString().hashCode());
    }
    
    public boolean isLeaf() {
        return true;
    }
    
    public String toString() {
        return file == null ? super.toString() : getName();
    }

	@Override
	public String getDescription() {
		return null;
	}
	
	public boolean isModified() {
		return lastModified != file.lastModified();
	}
}