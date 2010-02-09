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

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.Icon;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xngr.Action;
import org.xngr.DocumentMarker;
import org.xngr.DocumentService;
import org.xngr.FileMarker;
import org.xngr.FileService;
import org.xngr.Marker;
import org.xngr.NodeMarker;
import org.xngr.NodeService;
import org.xngr.Service;

/**
 * The context for a XML document object, containing the file-services,
 * document-services and node-services and actions for the file and
 * document-services.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentContext extends FileContext {
	private Document document = null;

	private QName name = null;

	private List<DocumentService> services = null;
	private List<DocumentMarker> markers = null;
	private List<NodeService> nodeServices = null;
	private List<NodeMarker> nodeMarkers = null;
	private List<NodeContext> contexts = null;

	DocumentContext(ServiceContextManager manager, URI uri, QName name) {
		super(manager, uri);

		services = new ArrayList<DocumentService>();
		markers = new ArrayList<DocumentMarker>();
		nodeServices = new ArrayList<NodeService>();
		nodeMarkers = new ArrayList<NodeMarker>();

		this.name = name;

		for (Service service : manager.getServices()) {
			if (service instanceof DocumentService && isServiceDocument((DocumentService) service, name)) {
				addDocumentService((DocumentService) service);
			} else if (service instanceof NodeService && isServiceDocument((NodeService) service, name)) {
				nodeServices.add((NodeService) service);
			}
		}

		for (Marker marker : manager.getMarkers()) {
			if (marker instanceof DocumentMarker && isMarkerDocument((DocumentMarker) marker, name)) {
				markers.add((DocumentMarker)marker);
			} else if (marker instanceof NodeMarker && isMarkerDocument((NodeMarker) marker, name)) {
				nodeMarkers.add((NodeMarker) marker);
			}
		}
	}

	/**
	 * @return a live-list of document-services, modifications to the list will
	 *         modify the list of document-services.
	 */
	public List<DocumentService> getDocumentServices() {
		return services;
	}

	/**
	 * @return a live-list of document-markers, modifications to the list will
	 *         modify the list of document-markers.
	 */
	public List<DocumentMarker> getDocumentMarkers() {
		return markers;
	}

	/**
	 * @return a list of all the services associated with the document context,
	 *         this is not a 'live' list.
	 */
	@Override
	public List<Service> getServices() {
		List<Service> services = new ArrayList<Service>();

		for (DocumentService service : getDocumentServices()) {
			services.add(service);
		}

		for (FileService service : getFileServices()) {
			services.add(service);
		}

		return services;
	}

	/**
	 * @return a live-list of node-services, modifications to the list will
	 *         modify the list of node-services.
	 */
	List<NodeService> getNodeServices() {
		return nodeServices;
	}

	/**
	 * @return a live-list of node-markers, modifications to the list will
	 *         modify the list of node-services.
	 */
	public List<NodeMarker> getNodeMarkers() {
		return nodeMarkers;
	}

	/**
	 * Opens the supplied service using the Context's URI and an empty HashMap
	 * as arguments.
	 * 
	 * @param service
	 *            the document-service to open.
	 */
	public void open(DocumentService service) {
		open(service, new HashMap<String, String>());
	}

	/**
	 * Opens the supplied service using the action's service, the context's URI
	 * and the arguments defined in the action.
	 * 
	 * @param action
	 *            the action to open the service for.
	 */
	public void open(Action action) {
		if (action.getService() instanceof DocumentService) {
			open((DocumentService)action.getService(), action.getArguments());
		} else {
			super.open(action);
		}
	}

	/**
	 * Opens the supplied service using the Context's URI.
	 * 
	 * @param service
	 *            the document-service to open.
	 * @param arguments
	 *            the arguments
	 */
	public void open(DocumentService service, Map<String, String> arguments) {
		service.open(getURI(), arguments);
	}

	/**
	 * @see FileContext#getIcon(URI) 
	 */
	@Override
	public Icon getIcon() {
		for (DocumentMarker marker : getDocumentMarkers()) {
			Icon icon = marker.getIcon(getURI());
			
			if (icon != null) {
				return icon;
			}
		}

		return super.getIcon();
	}

	/**
	 * @see FileContext#getName(String) 
	 */
	@Override
	public String getName() {
		for (DocumentMarker marker : getDocumentMarkers()) {
			String name = marker.getName(getURI());
			
			if (name != null) {
				return name;
			}
		}

		return super.getName();
	}

	/**
	 * @see FileContext#getDescription(String) 
	 */
	@Override
	public String getDescription() {
		for (DocumentMarker marker : getDocumentMarkers()) {
			String description = marker.getDescription(getURI());
			
			if (description != null) {
				return description;
			}
		}
		
		return super.getDescription();
	}

	/**
	 * @return an unmodifiable List of node contexts which have been selected
	 *         using the XPathExpressions for the different markers. Note:
	 *         Nodes for these node contexts are not editable.
	 */
	public List<NodeContext> getNodeContexts() {
		return Collections.unmodifiableList(getNodeContextsInternal());
	}

	private List<NodeContext> getNodeContextsInternal() {
		if (contexts == null) {
			contexts = new ArrayList<NodeContext>();

			for (NodeMarker marker : nodeMarkers) {
				try {
					generateContexts(contexts, marker);
				} catch (XPathExpressionException e) {
					e.printStackTrace();
				}
			}
		}

		return contexts;
	}

	/**
	 * Adds a document context listener, duplicate listeners will only be added
	 * once.
	 * 
	 * @param listener
	 *            the listener to add to the listener list.
	 */
	public void addDocumentContextListener(DocumentContextListener listener) {
		super.addServiceContextListener(listener);
	}

	/**
	 * Remove the document context listener.
	 * 
	 * @param listener
	 *            the listener to be removed from the listener list.
	 */
	public void removeDocumentContextListener(DocumentContextListener listener) {
		super.removeServiceContextListener(listener);
	}

	/**
	 * Fire an event when a node-context has either been added or removed.
	 * 
	 * @param context
	 *            the node-context
	 * @param type
	 *            the event-type.
	 */
	protected synchronized void fireNodeContextsChanged(NodeContext context, NodeContextsChangedEvent.Type type) {
		for (ServiceContextListener listener : listeners) {
			if (listener instanceof DocumentContextListener) {
				((DocumentContextListener) listener).nodeContextsChanged(new NodeContextsChangedEvent(this, context, type));
			}
		}
	}

	private void generateContexts(List<NodeContext> contexts, NodeMarker marker) throws XPathExpressionException {
		NodeList list = (NodeList)marker.getXPathExpression().evaluate(getDocument(), XPathConstants.NODESET);

		for (int i = 0; i < list.getLength(); i++) {
			NodeContext context = getContext(contexts, list.item(i));

			if (context == null) {
				context = new NodeContext(getServiceContextManager(), this, list.item(i));
				contexts.add(context);
			}

			context.getNodeMarkers().add(marker);
		}
	}

//	private void addService(List<NodeContext> contexts, NodeService service) throws XPathExpressionException {
//		if (contexts != null) {
//			for (NodeMarker marker : service.getMarkers()) {
//				NodeList list = (NodeList) marker.getXPathExpression().evaluate(getDocument(), XPathConstants.NODESET);
//	
//				for (int i = 0; i < list.getLength(); i++) {
//					NodeContext context = getContext(contexts, list.item(i));
//	
//					if (context == null) {
//						context = new NodeContext(getServiceContextManager(), this, list.item(i));
//	
//						contexts.add(context);
//						context.getNodeServices().add(service);
//						context.getActions().addAll(getServiceContextManager().getActions(service));
//	
//						fireNodeContextsChanged(context, NodeContextsChangedEvent.Type.ADDED);
//					} else {
//						addNodeService(context, service);
//						context.getActions().addAll(getServiceContextManager().getActions(service));
//	
//						context.servicesChanged(service, ServicesChangedEvent.Type.ADDED);
//					}
//				}
//			}
//		}
//	}

	private void addMarker(List<NodeContext> contexts, NodeMarker marker) throws XPathExpressionException {
		if (contexts != null) {
			NodeList list = (NodeList) marker.getXPathExpression().evaluate(getDocument(), XPathConstants.NODESET);

			for (int i = 0; i < list.getLength(); i++) {
				NodeContext context = getContext(contexts, list.item(i));

				if (context == null) {
					context = new NodeContext(getServiceContextManager(), this, list.item(i));

					contexts.add(context);
					context.getNodeMarkers().add(marker);
					fireNodeContextsChanged(context, NodeContextsChangedEvent.Type.ADDED);
				} else if (!context.contains(marker)) {
					context.getNodeMarkers().add(marker);
					context.markersChanged(marker, MarkersChangedEvent.Type.ADDED);
				}
			}
		}
	}

	private void removeMarker(List<NodeContext> contexts, NodeMarker marker) {
		if (contexts != null) {
			for (NodeContext context : new ArrayList<NodeContext>(contexts)) {
				if (context.getNodeMarkers().remove(marker)) {
					if (context.getNodeMarkers().size() == 0) {
						contexts.remove(context);
						fireNodeContextsChanged(context, NodeContextsChangedEvent.Type.REMOVED);
					} else {
						context.markersChanged(marker, MarkersChangedEvent.Type.REMOVED);
					}
				}
			}
		}
	}

	private void serviceChanged(List<NodeContext> contexts, NodeService service, ServicesChangedEvent.Type type) {
		if (contexts != null) {
			for (NodeContext context : contexts) {
				if (contains(context.getNodeMarkers(), service) || service.getMarkers() == null || service.getMarkers().size() == 0) {
					context.servicesChanged(service, type);
				}
			}
		}
	}
	
	private boolean contains(List<NodeMarker> markers, NodeService service) {
		for (NodeMarker serviceMarker : service.getMarkers()) {
	 		for (NodeMarker marker : markers) {
				if (serviceMarker.getIdentifier().equals(marker.getIdentifier())) {
					return true;
				}
			}
		}

		return false;
	}

	private void fireActionsChanged(List<NodeContext> contexts, Action action, ActionsChangedEvent.Type type) {
		if (contexts != null) {
			for (NodeContext context : contexts) {
				if (context.getNodeServices().contains(action.getService())) {
					context.actionsChanged(action, type);
				}
			}
		}
	}

	private static NodeContext getContext(List<NodeContext> contexts, Node node) {
		if (contexts != null) {
			for (NodeContext context : contexts) {
				if (node == context.getNode()) {
					return context;
				}
			}
		}

		return null;
	}

	private Document getDocument() {
		if (document == null) {
			document = newDocument();
		}

		return document;
	}

	/**
	 * @return a newly created document.
	 */
	Document newDocument() {
		Document document = null;
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setValidating(false);
		factory.setNamespaceAware(true);

		try {
			DocumentBuilder builder = factory.newDocumentBuilder();
			document = builder.parse(new InputSource(getURI().toString()));
		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		} catch (SAXException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return document;
	}

	@Override
	void servicesChanged(Service service, ServicesChangedEvent.Type type) {
		if (service instanceof FileService) {
			super.servicesChanged(service, type);
		} else if (service instanceof DocumentService) {
			if (isServiceDocument((DocumentService) service, name)) {
				if (type == ServicesChangedEvent.Type.ADDED) {
					addDocumentService((DocumentService) service);
					getActions().addAll(getServiceContextManager().getActions(service));
				} else if (type == ServicesChangedEvent.Type.REMOVED) {
					getDocumentServices().remove(service);
					getActions().removeAll(getServiceContextManager().getActions(service));
				}

				fireServicesChanged(service, type);
			}
		} else if (service instanceof NodeService) {
			if (isServiceDocument((NodeService) service, name)) {

				if (type == ServicesChangedEvent.Type.ADDED) {
					getNodeServices().add((NodeService) service);
				} else if (type == ServicesChangedEvent.Type.REMOVED) {
					getNodeServices().remove(service);
				}

				serviceChanged(getNodeContextsInternal(), (NodeService) service, type);
			}
		}
	}

	@Override
	void markersChanged(Marker marker, MarkersChangedEvent.Type type) {
		if (marker instanceof FileMarker) {
			super.markersChanged(marker, type);
		} else if (marker instanceof DocumentMarker) {
			if (isMarkerDocument((DocumentMarker) marker, name)) {
				if (type == MarkersChangedEvent.Type.ADDED) {
					getDocumentMarkers().add((DocumentMarker) marker);
				} else if (type == MarkersChangedEvent.Type.REMOVED) {
					getDocumentMarkers().remove(marker);
				}

				fireMarkersChanged(marker, type);
			}
		} else if (marker instanceof NodeMarker) {
			if (isMarkerDocument((NodeMarker) marker, name)) {
				if (type == ServicesChangedEvent.Type.ADDED) {
					getNodeMarkers().add((NodeMarker) marker);

					try {
						addMarker(getNodeContextsInternal(), (NodeMarker) marker);
					} catch (XPathExpressionException e) {
						e.printStackTrace();
					}
				} else if (type == ServicesChangedEvent.Type.REMOVED) {
					getNodeMarkers().remove(marker);
					removeMarker(getNodeContextsInternal(), (NodeMarker) marker);
				} else {
					markerChanged(getNodeContextsInternal(), (NodeMarker) marker);
				}

				fireMarkersChanged(marker, type);
			}
		}
	}

	private void markerChanged(List<NodeContext> contexts, NodeMarker marker) {
		if (contexts != null) {
			for (NodeContext context : contexts) {
				if (context.getNodeMarkers().contains(marker)) {
					context.markersChanged(marker, ServicesChangedEvent.Type.CHANGED);
				}
			}
		}
	}

	private void addDocumentService(DocumentService service) {
		if (service.getMarkers() != null && service.getMarkers().size() > 0) {
			// add to the beginning of the list
			getDocumentServices().add(0, (DocumentService)service);
		} else {
			getDocumentServices().add((DocumentService)service);
		}
	}

	private static boolean isServiceDocument(DocumentService service, QName name) {
		List<DocumentMarker> markers = service.getMarkers();
		
		if (markers != null && markers.size() > 0) {
			for (DocumentMarker marker : markers) {
				if (isMarkerDocument(marker, name)) {
					return true;
				}
			}

			return false;
		}

		return true;
	}

	private static boolean isMarkerDocument(DocumentMarker marker, QName name) {
		QName rootName = marker.getRootElementName();
		
		if (name.getLocalPart().equals(rootName.getLocalPart()) && equals(name.getNamespaceURI(), rootName.getNamespaceURI())) {
			return true;
		}

		return false;
	}

	private static boolean isServiceDocument(NodeService service, QName name) {
		List<NodeMarker> markers = service.getMarkers();

		if (markers != null && markers.size() > 0) {
			for (NodeMarker marker : markers) {
				if (isMarkerDocument(marker, name)) {
					return true;
				}
			}

			return false;
		}

		return true;
	}

	private static boolean isMarkerDocument(NodeMarker marker, QName name) {
		for (QName rootName : marker.getRootElementNames()) {
			if (name.getLocalPart().equals(rootName.getLocalPart()) && equals(name.getNamespaceURI(), rootName.getNamespaceURI())) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Fires an event when an action has been added/removed or changed which is
	 * associated with a service associated with this context.
	 * 
	 * @param event
	 *            the ActionsChangedEvent
	 */
	void actionsChanged(Action action, ActionsChangedEvent.Type type) {
		super.actionsChanged(action, type);

		if (action.getService() instanceof NodeService) {
			fireActionsChanged(getNodeContextsInternal(), action, type);
		}
	}

	private static boolean equals(String value1, String value2) {
		if (value1 == null && value2 == null) {
			return true;
		} else if (value1 == null || value2 == null) {
			return false;
		}

		return value1.equals(value2);

	}

	/**
	 * Removes all listeners and the reference to the manager, removes the
	 * context from the list of contexts maintained by the context-manager and
	 * also removes all links to the node-contexts.
	 */
	public void dispose() {
		super.dispose();

		if (contexts != null) {
			contexts.clear();
		}
	}
}
