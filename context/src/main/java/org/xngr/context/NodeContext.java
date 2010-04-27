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
 * The Original Code is eXchaNGeR Skeleton code. (org.xngr.skeleton.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.context;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.Icon;

import org.w3c.dom.Attr;
import org.w3c.dom.Comment;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;
import org.xngr.Action;
import org.xngr.Marker;
import org.xngr.NodeMarker;
import org.xngr.NodeService;
import org.xngr.Service;

/**
 * The context for a Node object, containing the node-services and actions for
 * the node-services.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class NodeContext extends ServiceContext {
	private Node node = null;
	private DocumentContext context = null;
	private List<NodeMarker> nodeMarkers = null;

	NodeContext(ServiceContextManager manager, DocumentContext context, Node node) {
		super(manager);

		this.context = context;
		this.node = node;

		nodeMarkers = new ArrayList<NodeMarker>();
	}

	/**
	 * @return the associated node, this node should not be changed.
	 */
	public Node getNode() {
		return node;
	}

	/**
	 * @return a list of node-services, this is not a 'live' list.
	 */
	public List<NodeService> getNodeServices() {
		List<NodeService> services = new ArrayList<NodeService>();
		
		for (NodeService service : context.getNodeServices()) {
			if (service.getMarkers() != null && service.getMarkers().size() > 0) {
				for (Marker marker : service.getMarkers()) {
					if (contains(marker)) {
						services.add(0, service);
						break;
					}
				}
			} else {
				services.add(service);
			}
		}
		
		return services;
	}
	
	boolean contains(Marker marker) {
		for (Marker mark : getNodeMarkers()) {
			if (mark.getIdentifier().equals(marker.getIdentifier())) {
				return true;
			}
		}
		
		return false;
	}

	/**
	 * @return a live-list of node-markers, modifications to the list will
	 *         modify the list of node-markers.
	 */
	public List<NodeMarker> getNodeMarkers() {
		return nodeMarkers;
	}

	/**
	 * @return a list of all the services associated with the node context, this
	 *         is not a 'live' list.
	 */
	@Override
	public List<Service> getServices() {
		return new ArrayList<Service>(getNodeServices());
	}
	
	@Override
	public List<Marker> getMarkers() {
		return new ArrayList<Marker>(nodeMarkers);
	}

	/**
	 * Opens the supplied service using a newly created version of the Context's
	 * Node and an empty HashMap as arguments.
	 * 
	 * @param service
	 *            the node-service to open.
	 */
	public void open(NodeService service) {
		open(service, new HashMap<String, String>());
	}

	/**
	 * Opens the supplied service using the action's service, the context's Node
	 * and the arguments defined in the action.
	 * 
	 * @param action
	 *            the action to open the service for.
	 */
	public void open(Action action) {
		if (action.getService() instanceof NodeService) {
			open((NodeService) action.getService(), action.getArguments());
		}
	}

	/**
	 * Opens the supplied service using the Context's Node.
	 * 
	 * @param service
	 *            the document-service to open.
	 * @param arguments
	 *            the arguments
	 */
	public void open(NodeService service, Map<String, String> arguments) {
		Node n = getNode(context.newDocument(), node);
		
		if (n != null) {
			service.open(n, arguments);
		} else {
			System.err.println("Unable to find node: "+node.toString());
		}
	}

	/**
	 * Returns the 'most appropriate' icon for the context's Node. This method iterates
	 * through the markers starting with the 'most specific' marker and ending
	 * with the least specific marker, returning the first icon it finds. The
	 * method returns null when no icon can be found.
	 * 
	 * @return the icon for the context's node or null when no icon can be
	 *         found.
	 */
	public Icon getIcon() {
		for (NodeMarker marker : getNodeMarkers()) {
			Icon icon = marker.getIcon(node);

			if (icon != null) {
				return icon;
			}
		}

		return null;
	}

	/**
	 * Returns the 'most appropriate' name for the context's Node. This method
	 * iterates through the markers starting with the 'most specific' marker
	 * and ending with the 'least specific' marker, returning the first name it
	 * finds. The method returns null when no name can be found.
	 * 
	 * @return the name for the context's node or null if no name can be found.
	 */
	public String getName() {
		for (NodeMarker marker : getNodeMarkers()) {
			String name = marker.getName(node);

			if (name != null) {
				return name;
			}
		}

		return null;
	}

	/**
	 * Returns the 'most appropriate' description for the context's Node. This
	 * method iterates through the markers starting with the 'most specific'
	 * marker and ending with the 'least specific' marker, returning the first
	 * description it finds. The method returns null when no description can be
	 * found.
	 * 
	 * @return the description for the context's node or null if no description
	 *         can be found.
	 */
	public String getDescription() {
		for (NodeMarker marker : getNodeMarkers()) {
			String description = marker.getDescription(node);

			if (description != null) {
				return description;
			}
		}

		return null;
	}

	@Override
	void servicesChanged(Service service, ServicesChangedEvent.Type type) {
		fireServicesChanged(service, type);
	}

	@Override
	void markersChanged(Marker marker, MarkersChangedEvent.Type type) {
		fireMarkersChanged(marker, type);
	}

	/**
	 * Utility method to return the equivalent node contained in 
	 * the document for the node provided.
	 * 
	 * @param document the document to get the equivalent node from.
	 * @param node the node to get the equivalent node for.
	 * 
	 * @return the equivalent node or null.
	 */
	public static Node getNode(Document document, Node node) {
		List<Node> path = getPath(node);
		Node n2 = document;

		for (Node n1 : path) {
			n2 = getNode(n1, n2);
			
			if (n2 == null) {
				break;
			}
		}

		return n2;
	}

	private static Node getNode(Node node1, Node node2) {
		if (node1 instanceof Element) {
			NodeList nodes = null;
			
			if (node2 instanceof Element) {
				nodes = ((Element)node2).getElementsByTagNameNS(node1.getNamespaceURI(), node1.getLocalName());
			} else if (node2 instanceof Document) {
				nodes = ((Document)node2).getElementsByTagNameNS(node1.getNamespaceURI(), node1.getLocalName());
			}

			if (nodes != null) {
				int index = getIndex((Element) node1);
				if (nodes.getLength() > index) {
					return nodes.item(index);
				}
			}
		} else if (node1 instanceof Attr) {
			return ((Element)node2).getAttributeNodeNS(node1.getNamespaceURI(), node1.getLocalName());
		} else if (node1 instanceof Text) {
			List<Text> texts = getTextNodes(node2);
			int index = getIndex((Text) node1);
			
			if (texts.size() > index) {
				return texts.get(index);
			}
		} else if (node1 instanceof Comment) {
			List<Comment> comments = getCommentNodes(node2);
			int index = getIndex((Comment) node1);

			if (comments.size() > index) {
				return comments.get(index);
			}
		} else if (node1 instanceof ProcessingInstruction) {
			List<ProcessingInstruction> pis = getProcessingInstructionNodes(node2);

			int index = getIndex((ProcessingInstruction) node1);
			
			if (pis.size() > index) {
				return pis.get(index);
			}
		} else if (node1 instanceof Document) {
			return node2;
		}

		return null;
	}

	private static int getIndex(Element element) {
		
		NodeList nodes = null;
		
		if (element.getParentNode() instanceof Element) {
			nodes = ((Element)element.getParentNode()).getElementsByTagNameNS(element.getNamespaceURI(), element.getLocalName());
		} else if (element.getParentNode() instanceof Document) {
			nodes = ((Document)element.getParentNode()).getElementsByTagNameNS(element.getNamespaceURI(), element.getLocalName());
		}

		for (int i = 0; i < nodes.getLength(); i++) {
			if (nodes.item(i) == element) {
				return i;
			}
		}

		return -1;
	}

	private static int getIndex(Text text) {
		List<Text> nodes = getTextNodes(text.getParentNode());

		for (int i = 0; i < nodes.size(); i++) {
			if (nodes.get(i) == text) {
				return i;
			}
		}

		return -1;
	}

	private static int getIndex(Comment comment) {
		List<Comment> nodes = getCommentNodes(comment.getParentNode());

		for (int i = 0; i < nodes.size(); i++) {
			if (nodes.get(i) == comment) {
				return i;
			}
		}

		return -1;
	}

	private static int getIndex(ProcessingInstruction pi) {
		List<ProcessingInstruction> nodes = getProcessingInstructionNodes(pi.getParentNode());

		for (int i = 0; i < nodes.size(); i++) {
			if (nodes.get(i) == pi) {
				return i;
			}
		}

		return -1;
	}

	private static List<Text> getTextNodes(Node node) {
		List<Text> texts = new ArrayList<Text>();
		NodeList list = node.getChildNodes();

		for (int i = 0; i < list.getLength(); i++) {
			if (list.item(i) instanceof Text) {
				texts.add((Text) list.item(i));
			}
		}

		return texts;
	}

	private static List<Comment> getCommentNodes(Node node) {
		List<Comment> comments = new ArrayList<Comment>();
		NodeList list = node.getChildNodes();

		for (int i = 0; i < list.getLength(); i++) {
			if (list.item(i) instanceof Comment) {
				comments.add((Comment) list.item(i));
			}
		}

		return comments;
	}

	private static List<ProcessingInstruction> getProcessingInstructionNodes(Node node) {
		List<ProcessingInstruction> pis = new ArrayList<ProcessingInstruction>();
		NodeList list = node.getChildNodes();

		for (int i = 0; i < list.getLength(); i++) {
			if (list.item(i) instanceof ProcessingInstruction) {
				pis.add((ProcessingInstruction) list.item(i));
			}
		}

		return pis;
	}

	private static List<Node> getPath(Node node) {
		List<Node> path = new ArrayList<Node>();

		while (node != null) {
			path.add(0, node);

			if (node instanceof Attr) {
				node = ((Attr) node).getOwnerElement();
			} else {
				node = node.getParentNode();
			}
		}

		return path;
	}
}
