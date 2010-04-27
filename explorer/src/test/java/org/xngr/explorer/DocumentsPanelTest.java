package org.xngr.explorer;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.tree.DefaultTreeModel;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import junit.framework.TestCase;

import org.bounce.xml.NamespaceContextMap;
import org.w3c.dom.Node;
import org.xngr.NodeMarker;
import org.xngr.context.DocumentContext;
import org.xngr.context.TestServiceContextManager;

public class DocumentsPanelTest extends TestCase {

	public void testUpdateTreeNodeAdded() throws IOException, URISyntaxException {
		TestServiceContextManager manager = new TestServiceContextManager();
		SchemaElementMarker schemaElementMarker = new SchemaElementMarker();
		manager.addMarker(schemaElementMarker);

		// get context marker
		DocumentContext context = (DocumentContext)manager.getContext(getClass().getResource("/schema1.xsd").toURI());
		List<NodeTreeNode> roots = DocumentsPanel.buildTreeAndGetRoots(context.getNodeContexts(), new DefaultNodeChangeListener());

		DocumentTreeNode node = new DocumentTreeNode(new File(getClass().getResource("/schema1.xsd").toURI()), context);
		DefaultTreeModel model = new DefaultTreeModel(node);

		assertEquals(1, roots.size());
		assertEquals(2, roots.get(0).getChildCount());

		for (NodeTreeNode root : roots) {
			model.insertNodeInto(root, node, node.getChildCount());
		}

		assertEquals(1, node.getChildCount());
		
		NodeTreeNode child = (NodeTreeNode)node.getChildAt(0); 
		assertEquals(2, child.getChildCount());
		
		DocumentContext updatedContext = (DocumentContext)manager.getContext(getClass().getResource("/schema2.xsd").toURI());
		List<NodeTreeNode> updatedRoots = DocumentsPanel.buildTreeAndGetRoots(updatedContext.getNodeContexts(), new DefaultNodeChangeListener());
		
		assertEquals(1, updatedRoots.size());
		assertEquals(3, updatedRoots.get(0).getChildCount());
		
		node.setDocumentContext(updatedContext);

		DocumentsPanel.updateTree(model, node, updatedRoots, false);
		
		assertEquals(1, node.getChildCount());
		
		assertEquals(child, node.getChildAt(0));
		assertEquals(3, child.getChildCount());
		
		assertEquals("Element: ref = title", ((NodeTreeNode)child.getChildAt(0)).getName());
		assertEquals("Element: ref = name", ((NodeTreeNode)child.getChildAt(1)).getName());
		assertEquals("Element: ref = description", ((NodeTreeNode)child.getChildAt(2)).getName());
	}
	
	public void testUpdateTreeNodeRemoved() throws IOException, URISyntaxException {
		TestServiceContextManager manager = new TestServiceContextManager();
		SchemaElementMarker schemaElementMarker = new SchemaElementMarker();
		manager.addMarker(schemaElementMarker);

		// get context marker
		DocumentContext context = (DocumentContext)manager.getContext(getClass().getResource("/schema2.xsd").toURI());
		List<NodeTreeNode> roots = DocumentsPanel.buildTreeAndGetRoots(context.getNodeContexts(), new DefaultNodeChangeListener());

		DocumentTreeNode node = new DocumentTreeNode(new File(getClass().getResource("/schema2.xsd").toURI()), context);
		DefaultTreeModel model = new DefaultTreeModel(node);

		assertEquals(1, roots.size());
		assertEquals(3, roots.get(0).getChildCount());

		for (NodeTreeNode root : roots) {
			model.insertNodeInto(root, node, node.getChildCount());
		}

		assertEquals(1, node.getChildCount());
		
		NodeTreeNode child = (NodeTreeNode)node.getChildAt(0); 
		assertEquals(3, child.getChildCount());
		
		DocumentContext updatedContext = (DocumentContext)manager.getContext(getClass().getResource("/schema1.xsd").toURI());
		List<NodeTreeNode> updatedRoots = DocumentsPanel.buildTreeAndGetRoots(updatedContext.getNodeContexts(), new DefaultNodeChangeListener());
		
		assertEquals(1, updatedRoots.size());
		assertEquals(2, updatedRoots.get(0).getChildCount());
		
		node.setDocumentContext(updatedContext);

		DocumentsPanel.updateTree(model, node, updatedRoots, false);
		
		assertEquals(1, node.getChildCount());
		
		assertEquals(child, node.getChildAt(0));
		assertEquals(2, child.getChildCount());
		
		assertEquals("Element: ref = title", ((NodeTreeNode)child.getChildAt(0)).getName());
//		assertEquals("Element: ref = name", ((NodeTreeNode)child.getChildAt(1)).getName());
		assertEquals("Element: ref = description", ((NodeTreeNode)child.getChildAt(1)).getName());
	}

	public void testDocumentNodesChanged() throws IOException, URISyntaxException {
		TestServiceContextManager manager = new TestServiceContextManager();
		SchemaElementMarker schemaElementMarker = new SchemaElementMarker();
		SchemaAttributeMarker schemaAttributeMarker = new SchemaAttributeMarker();
		manager.addMarker(schemaElementMarker);

		// get context marker
		DocumentContext context = (DocumentContext)manager.getContext(getClass().getResource("/schema1.xsd").toURI());
		List<NodeTreeNode> roots = DocumentsPanel.buildTreeAndGetRoots(context.getNodeContexts(), new DefaultNodeChangeListener());

		DocumentTreeNode node = new DocumentTreeNode(new File(getClass().getResource("/schema1.xsd").toURI()), context);
		DefaultTreeModel model = new DefaultTreeModel(node);

		assertEquals(1, roots.size());
		assertEquals(2, roots.get(0).getChildCount());

		for (NodeTreeNode root : roots) {
			model.insertNodeInto(root, node, node.getChildCount());
		}

		assertEquals(1, node.getChildCount());
		
		NodeTreeNode child = (NodeTreeNode)node.getChildAt(0); 
		assertEquals(2, child.getChildCount());
		
		manager.addMarker(schemaAttributeMarker);

		List<NodeTreeNode> updatedRoots = DocumentsPanel.buildTreeAndGetRoots(context.getNodeContexts(), new DefaultNodeChangeListener());
		
		assertEquals(1, updatedRoots.size());
		assertEquals(4, updatedRoots.get(0).getChildCount());
		
		node.setDocumentContext(context);

		DocumentsPanel.updateTree(model, node, updatedRoots, true);
		
		assertEquals(1, node.getChildCount());
		
		assertEquals(child, node.getChildAt(0));
		assertEquals(4, child.getChildCount());
		
		assertEquals("Element: ref = title", ((NodeTreeNode)child.getChildAt(0)).getName());
		assertEquals("Element: ref = description", ((NodeTreeNode)child.getChildAt(1)).getName());
		assertEquals("Attribute: name = uri", ((NodeTreeNode)child.getChildAt(2)).getName());
		assertEquals("Attribute: name = prefix", ((NodeTreeNode)child.getChildAt(3)).getName());

		manager.removeMarker(schemaAttributeMarker);
		updatedRoots = DocumentsPanel.buildTreeAndGetRoots(context.getNodeContexts(), new DefaultNodeChangeListener());
		
		assertEquals(1, updatedRoots.size());
		assertEquals(2, updatedRoots.get(0).getChildCount());
		
		node.setDocumentContext(context);

		DocumentsPanel.updateTree(model, node, updatedRoots, true);
		
		assertEquals(1, node.getChildCount());
		
		assertEquals(child, node.getChildAt(0));
		assertEquals(2, child.getChildCount());
		
		assertEquals("Element: ref = title", ((NodeTreeNode)child.getChildAt(0)).getName());
		assertEquals("Element: ref = description", ((NodeTreeNode)child.getChildAt(1)).getName());
	}

	private static class SchemaElementMarker implements NodeMarker {
		public String getIdentifier() {
			return "org.xngr.service.test.SchemaElementMarker";
		}
		
		public XPathExpression getXPathExpression() {
			XPathExpression expression = null;

			XPath path = XPathFactory.newInstance().newXPath();
			
			NamespaceContextMap context = new NamespaceContextMap();
			context.put("xs", "http://www.w3.org/2001/XMLSchema");
			path.setNamespaceContext(context);

			try {
				expression = path.compile("//xs:element");
			} catch (XPathExpressionException e) {
				e.printStackTrace();
			}
			
			return expression;
		}

		public List<QName> getRootElementNames() {
			return Arrays.asList(new QName[]{new QName("http://www.w3.org/2001/XMLSchema", "schema")});
		}

		public String getDescription(Node node) {
			return "Schema Element Viewer";
		}

		public String getName(Node node) {
			Node attribute = node.getAttributes().getNamedItem("name");

			if (attribute != null) {
				return "Element: name = "+attribute.getTextContent();
			}

			attribute = node.getAttributes().getNamedItem("ref");
 			
			return "Element: ref = "+attribute.getTextContent();
		}

		public ImageIcon getIcon(Node node) {
			return null;
		}

		public Map<String, Object> getProperties(Node node) {
			return null;
		}
	}

	private static class SchemaAttributeMarker implements NodeMarker {
		public String getIdentifier() {
			return "org.xngr.service.test.SchemaAttributeMarker";
		}
		
		public XPathExpression getXPathExpression() {
			XPathExpression expression = null;

			XPath path = XPathFactory.newInstance().newXPath();
			
			NamespaceContextMap context = new NamespaceContextMap();
			context.put("xs", "http://www.w3.org/2001/XMLSchema");
			path.setNamespaceContext(context);

			try {
				expression = path.compile("//xs:attribute");
			} catch (XPathExpressionException e) {
				e.printStackTrace();
			}
			
			return expression;
		}

		public List<QName> getRootElementNames() {
			return Arrays.asList(new QName[]{new QName("http://www.w3.org/2001/XMLSchema", "schema")});
		}

		public String getDescription(Node node) {
			return "Schema Attribute Viewer";
		}

		public String getName(Node node) {
			Node attribute = node.getAttributes().getNamedItem("name");

			if (attribute != null) {
				return "Attribute: name = "+attribute.getTextContent();
			}

			attribute = node.getAttributes().getNamedItem("ref");
 			
			return "Attribute: ref = "+attribute.getTextContent();
		}

		public ImageIcon getIcon(Node node) {
			return null;
		}

		public Map<String, Object> getProperties(Node node) {
			return null;
		}

	}
	
	public static class DefaultNodeChangeListener implements NodeChangeListener {
		public void nodeChanged(NodeChangedEvent event) {
		}

		public void nodeChildrenChanged(NodeChangedEvent event) {
		}

		public void nodeRemoved(NodeChangedEvent event) {
		}
	}
}
