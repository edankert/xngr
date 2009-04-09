/**
 * 
 */
package org.xngr.explorer;

import java.io.File;

import javax.swing.Icon;

import org.bounce.image.ImageUtilities;
import org.xngr.URIService;
import org.xngr.context.FileContext;
import org.xngr.explorer.action.DefaultAction;

class FileTreeNode extends AbstractFileTreeNode {
	private static final long serialVersionUID = 3717042738151403601L;

	private FileContext context = null;

	public FileTreeNode(File file, FileContext context) {
		super(file);

		this.context = context;
	}

	/**
	 * Gets the default icon for this node.
	 * 
	 * @return the document icon.
	 */
	@Override
	public Icon getIcon() {
		URIService service = DefaultAction.getService(context);
		Icon icon = null;

		if (service != null) {
			icon = service.getIcon(context.getURI());
		}

		if (icon == null) {
			icon = context.getIcon();
		}

		if (icon == null) {
			icon = super.getIcon();
		}

		icon = ImageUtilities.resize(icon, 16, 16);

		return icon;
	}

	/**
	 * Gets the name for this node.
	 * 
	 * @return the document name.
	 */
	@Override
	public String getName() {
		URIService service = DefaultAction.getService(context);
		String name = null;

		if (service != null) {
			name = service.getName(context.getURI());
		}

		if (name == null) {
			name = context.getName();
		}

		if (name == null) {
			name = super.getName();
		}

		return name;
	}

	/**
	 * Gets the description for this node.
	 * 
	 * @return the document description.
	 */
	@Override
	public String getDescription() {
		URIService service = DefaultAction.getService(context);
		String description = null;

		if (service != null) {
			description = service.getName(context.getURI());
		}

		if (description == null) {
			description = context.getDescription();
		}

		if (description == null) {
			description = super.getDescription();
		}

		return description;
	}

	/**
	 * @return the context for this node.
	 */
	public FileContext getFileContext() {
		return context;
	}
}