/*
 * $Id$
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
 * The Original Code is eXchaNGeR Core code. (org.xngr.browser.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.explorer;

import javax.swing.Icon;
import javax.swing.ImageIcon;

import org.bounce.image.ImageUtilities;
import org.bounce.xml.DOMUtils;
import org.w3c.dom.Attr;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Comment;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;
import org.xngr.NodeMarker;
import org.xngr.NodeService;
import org.xngr.context.ActionsChangedEvent;
import org.xngr.context.MarkersChangedEvent;
import org.xngr.context.NodeContext;
import org.xngr.context.ServiceContextListener;
import org.xngr.context.ServicesChangedEvent;
import org.xngr.explorer.action.DefaultAction;

/**
 * The default node for an element in a document.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class NodeTreeNode extends ExplorerTreeNode implements ServiceContextListener {
	private static final long serialVersionUID = -3783139821436856654L;
	private static final Icon ATTRIBUTE_ICON = new ImageIcon(NodeTreeNode.class.getResource("/org/xngr/explorer/icons/att_URI_obj.gif"));
	private static final Icon ELEMENT_ICON = new ImageIcon(NodeTreeNode.class.getResource("/org/xngr/explorer/icons/element.gif"));
	private static final Icon TEXT_ICON = new ImageIcon(NodeTreeNode.class.getResource("/org/xngr/explorer/icons/genericvariable_obj.gif"));
	private static final Icon COMMENT_ICON = new ImageIcon(NodeTreeNode.class.getResource("/org/xngr/explorer/icons/genericvariable_obj_disabled.gif"));
	private static final Icon PROCESSING_INSTRUCTION_ICON = new ImageIcon(NodeTreeNode.class.getResource("/org/xngr/explorer/icons/change_obj.gif"));

	private NodeContext context = null;

	/**
	 * The constructor for the element node.
	 * 
	 * @param element
	 *            the element for the node.
	 * @param handler
	 *            the handler for the element for the node.
	 */
	public NodeTreeNode(NodeContext context) {
		super(context.getNode().toString());
		this.context = context;

		read(context.getNode());
	}

	/**
	 * The element represented by this node.
	 * 
	 * @return the element.
	 */
	public NodeContext getNodeContext() {
		return context;
	}

	/** 
	 * Set the node context for this node.
	 */
	public void setNodeContext(NodeContext context) {
		this.context = context;
	}

	/**
	 * The name for this node.
	 * 
	 * @return the name for the element.
	 */
	public String getName() {
		NodeService service = getDefaultService();
		String name = null;
		
		if (service != null && service.getMarkers() != null) {
			for (NodeMarker marker : service.getMarkers()) {
				name = marker.getName(context.getNode());

				if (name != null) {
					break;
				}
			}
		}

		if (name == null) {
			name = context.getName();
		}

		if (name == null) {
			Node node = context.getNode();
			if (node instanceof Element) {
				String uri = ((Element) node).getNamespaceURI();
				if (uri != null) {
					name = "{" + uri + "}" + ((Element) node).getLocalName();
				} else {
					name = ((Element) node).getLocalName();
				}
			} else if (node instanceof Attr) {
				String uri = ((Attr) node).getNamespaceURI();
				if (uri != null) {
					name = "{" + uri + "}" + ((Attr) node).getLocalName() + "=\"" + ((Attr) node).getTextContent() + "\"";
				} else {
					name = ((Attr) node).getLocalName() + "=\"" + ((Attr) node).getTextContent() + "\"";
				}
			} else if (node instanceof ProcessingInstruction) {
				name = ((ProcessingInstruction) node).getTarget() + " " + ((ProcessingInstruction) node).getData();
			} else if (node instanceof CharacterData) {
				name = ((CharacterData) node).getTextContent();

				if (name != null) {
					name = name.replace('\n', ' ').replace('\r', ' ').replace('\t', ' ');
				}
			}
		}

		if (name != null && name.length() > 80) {
			name = name.substring(0, 80) + "...";
		}

		return name;
	}

	/**
	 * The description for this node.
	 * 
	 * @return the description for the element.
	 */
	public String getDescription() {
		NodeService service = getDefaultService();
		String description = null;
		
		if (service != null && service.getMarkers() != null) {
			for (NodeMarker marker : service.getMarkers()) {
				description = marker.getDescription(context.getNode());

				if (description != null) {
					break;
				}
			}
		}

		if (description == null) {
			description = context.getName();
		}

		if (description == null) {
			Node node = context.getNode();
			StringBuilder builder = new StringBuilder();

			while (node != null) {
				if (node instanceof Comment) {
					builder.insert(0, "/comment()");
				} else if (node instanceof Text) {
					builder.insert(0, "/text()");
				} else if (node instanceof Element) {
					builder.insert(0, "/" + DOMUtils.getQName((Element) node));
				} else if (node instanceof ProcessingInstruction) {
					builder.insert(0, "/processing-instruction()");
				} else if (node instanceof Attr) {
					builder.insert(0, "/@" + DOMUtils.getQName((Attr) node));
				}
				node = node.getParentNode();
			}

			description = builder.toString();
		}

		return description;
	}

	/**
	 * Returns the icon that is shown when the node is selected.
	 * 
	 * @return the selected icon.
	 */
	public Icon getSelectedIcon() {
		return getIcon();
	}

	/**
	 * The icon for this node.
	 * 
	 * @return the icon for the element.
	 */
	public Icon getIcon() {
		NodeService service = getDefaultService();
		Icon icon = null;
		
		if (service != null && service.getMarkers() != null) {
			for (NodeMarker marker : service.getMarkers()) {
				icon = marker.getIcon(context.getNode());

				if (icon != null) {
					break;
				}
			}
		}

		if (icon == null) {
			icon = context.getIcon();
		}

		if (icon == null) {
			Node node = context.getNode();

			if (node instanceof Comment) {
				icon = COMMENT_ICON;
			} else if (node instanceof Text) {
				icon = TEXT_ICON;
			} else if (node instanceof Element) {
				icon = ELEMENT_ICON;
			} else if (node instanceof ProcessingInstruction) {
				icon = PROCESSING_INSTRUCTION_ICON;
			} else if (node instanceof Attr) {
				icon = ATTRIBUTE_ICON;
			}
		}

		icon = ImageUtilities.resize(icon, 16, 16);

		return icon;
	}

	/**
	 * Returns a string version of this node.
	 * 
	 * @return the name for the element.
	 */
	public String toString() {
		return getName();
	}

	// Parses the document and adds all the elements to the document node.
	private void read(Node parent) {

		NodeList list = parent.getChildNodes();

		for (int i = 0; i < list.getLength(); i++) {
			Node node = list.item(i);

			if (node instanceof Element) {
				// this.add(new ElementNode(node));
			}
		}
	}

	private NodeService getDefaultService() {
		return DefaultAction.getService(context);
	}

	public void actionsChanged(ActionsChangedEvent event) {
	}

	public void markersChanged(MarkersChangedEvent event) {
		if (context.getMarkers().size() == 0) {
			fireNodeRemoved();
		} else {
			fireNodeChanged();
		}
	}

	public void servicesChanged(ServicesChangedEvent event) {
	}
}
