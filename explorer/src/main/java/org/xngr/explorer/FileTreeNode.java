/**
 * 
 */
package org.xngr.explorer;

import java.io.File;

import javax.swing.Icon;

import org.bounce.image.ImageUtilities;
import org.xngr.FileMarker;
import org.xngr.FileService;
import org.xngr.context.ActionsChangedEvent;
import org.xngr.context.FileContext;
import org.xngr.context.MarkersChangedEvent;
import org.xngr.context.ServiceContextListener;
import org.xngr.context.ServicesChangedEvent;
import org.xngr.explorer.action.DefaultAction;

class FileTreeNode extends AbstractFileTreeNode implements ServiceContextListener {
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
		FileService service = DefaultAction.getService(context);
		Icon icon = null;

		if (service != null && service.getMarkers() != null) {
			for (FileMarker marker : service.getMarkers()) {
				icon = marker.getIcon(context.getURI());

				if (icon != null) {
					break;
				}
			}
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
		FileService service = DefaultAction.getService(context);
		String name = null;

		if (service != null && service.getMarkers() != null) {
			for (FileMarker marker : service.getMarkers()) {
				name = marker.getName(context.getURI());

				if (name != null) {
					break;
				}
			}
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
		FileService service = DefaultAction.getService(context);
		String description = null;

		if (service != null && service.getMarkers() != null) {
			for (FileMarker marker : service.getMarkers()) {
				description = marker.getName(context.getURI());

				if (description != null) {
					break;
				}
			}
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
	 * Set the file Context for this node and fires a node changes event.
	 */
	public void setFileContext(FileContext context) {
		if (this.context != null) {
			this.context.removeServiceContextListener(this);
		}
		
		this.context = context;

		if (this.context != null) {
			this.context.addServiceContextListener(this);
		}

		fireNodeChanged();
	}

	/**
	 * @return the context for this node.
	 */
	public FileContext getFileContext() {
		return context;
	}

	public void actionsChanged(ActionsChangedEvent event) {
		// nothing to be done ...
	}

	public void markersChanged(MarkersChangedEvent event) {
		// update the icon / text
		fireNodeChanged();
	}

	public void servicesChanged(ServicesChangedEvent event) {
		// update the icon / text
		fireNodeChanged();
	}
}