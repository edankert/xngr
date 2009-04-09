/*
 * $Id: Viewer.java,v 1.11 2007/06/28 13:14:23 edankert Exp $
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
package org.xngr.service.viewer;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.TreePath;
import javax.xml.namespace.NamespaceContext;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathFactory;

import org.bounce.MenuUtilities;
import org.bounce.event.DoubleClickListener;
import org.bounce.util.URIUtils;
import org.bounce.viewer.xml.DOMNodeTree;
import org.bounce.viewer.xml.NodeTreeNode;
import org.bounce.viewer.xml.ScannerUtils;
import org.bounce.xml.NamespaceContextMap;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.w3c.dom.Attr;
import org.w3c.dom.Comment;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;
import org.xngr.DocumentService;
import org.xngr.NodeService;

/**
 * The viewer for a eXchaNGeR document. This gives a tree view of an XML
 * document.
 * 
 * @version $Revision: 1.11 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Viewer extends JFrame implements BundleActivator {

	private static final long serialVersionUID = -7411798861600630936L;

	private static final ImageIcon ICON = new ImageIcon(Viewer.class.getResource("/org/xngr/service/viewer/icons/ViewerIcon.gif"));
	private DOMNodeTree tree = null;

	private JTextField universalNameField = null;
	private JLabel namespacesLabel = null;
	private JLabel valuesLabel = null;
	private JLabel attributesLabel = null;
	private JLabel commentsLabel = null;

	private JCheckBoxMenuItem showAttributesItem = null;
	private JCheckBoxMenuItem showNamespacesItem = null;
	private JCheckBoxMenuItem showValuesItem = null;
	private JCheckBoxMenuItem showCommentsItem = null;

	private Node node = null;
//	private ViewerProperties properties = null;

	private JComboBox xpath = null;

	/**
	 * Constructs an explorer view with the ExplorerProperties supplied.
	 * 
	 * @param properties
	 *            the explorer properties.
	 */
	public Viewer(Node node) {

		setIconImage(ICON.getImage());
		setTitle("eXchaNGeR - " + URIUtils.getName(URIUtils.createURI(node.getBaseURI())));

		this.node = node;

		JMenuBar menu = new JMenuBar();

		// >>> File Menu
		JMenu fileMenu = new JMenu("File");
		fileMenu.setMnemonic('F');

		CloseAction close = new CloseAction(this);
		JMenuItem closeItem = new JMenuItem(close);
		fileMenu.add(closeItem);

		MenuUtilities.alignMenu(fileMenu);
		menu.add(fileMenu);
		// <<< File Menu

		// >>> View menu
		JMenu viewMenu = new JMenu("View");
		viewMenu.setMnemonic('V');

		ExpandAllAction expand = new ExpandAllAction(this);
		JMenuItem expandItem = new JMenuItem(expand);
		expandItem.setAccelerator((KeyStroke) expand.getValue(Action.ACCELERATOR_KEY));
		viewMenu.add(expandItem);

		CollapseAllAction collapse = new CollapseAllAction(this);
		JMenuItem collapseItem = new JMenuItem(collapse);
		collapseItem.setAccelerator((KeyStroke) collapse.getValue(Action.ACCELERATOR_KEY));
		viewMenu.add(collapseItem);

		JMenu showMenu = new JMenu("Show");
		showMenu.setMnemonic('S');
		viewMenu.add(showMenu);

		showAttributesItem = new JCheckBoxMenuItem("Attributes", true);
		showMenu.add(showAttributesItem);
		showAttributesItem.addItemListener(new ItemListener() {

			public void itemStateChanged(ItemEvent e) {
//				properties.showAttributes(showAttributesItem.isSelected());

				if (showAttributesItem.isSelected()) {
					attributesLabel.setText("ATT");
				} else {
					attributesLabel.setText("");
				}

				System.setProperty(ScannerUtils.SHOW_ATTRIBUTES, String.valueOf(showAttributesItem.isSelected()));

				tree.update();
				tree.expand(3);
			}
		});

		showNamespacesItem = new JCheckBoxMenuItem("Namespaces", true);
		showMenu.add(showNamespacesItem);
		showNamespacesItem.addItemListener(new ItemListener() {

			public void itemStateChanged(ItemEvent e) {
//				properties.showNamespaces(showNamespacesItem.isSelected());

				if (showNamespacesItem.isSelected()) {
					namespacesLabel.setText("NS");
				} else {
					namespacesLabel.setText("");
				}

				System.setProperty(ScannerUtils.SHOW_NAMESPACES, String.valueOf(showNamespacesItem.isSelected()));

				tree.update();
				tree.expand(3);
			}
		});

		showValuesItem = new JCheckBoxMenuItem("Values", true);
		showMenu.add(showValuesItem);
		showValuesItem.addItemListener(new ItemListener() {

			public void itemStateChanged(ItemEvent e) {
//				properties.showValues(showValuesItem.isSelected());

				if (showValuesItem.isSelected()) {
					valuesLabel.setText("VAL");
				} else {
					valuesLabel.setText("");
				}

				System.setProperty(ScannerUtils.SHOW_VALUES, String.valueOf(showValuesItem.isSelected()));

				tree.update();
				tree.expand(3);
			}
		});

		showCommentsItem = new JCheckBoxMenuItem("Comments", true);
		showMenu.add(showCommentsItem);
		showCommentsItem.addItemListener(new ItemListener() {

			public void itemStateChanged(ItemEvent e) {
//				properties.showComments(showCommentsItem.isSelected());

				if (showCommentsItem.isSelected()) {
					commentsLabel.setText("COM");
				} else {
					commentsLabel.setText("");
				}

				System.setProperty(ScannerUtils.SHOW_COMMENTS, String.valueOf(showCommentsItem.isSelected()));

				tree.update();
				tree.expand(3);
			}
		});

		MenuUtilities.alignMenu(viewMenu);
		menu.add(viewMenu);
		// <<< View menu

		// >>> Help menu
		JMenu help = new JMenu("Help");
		help.setMnemonic('H');

		ViewerHelpAction helpAction = new ViewerHelpAction();
		JMenuItem helpItem = new JMenuItem(helpAction);
		helpItem.setAccelerator((KeyStroke) helpAction.getValue(HelpAction.ACCELERATOR_KEY));
		help.add(helpItem);

		HelpAction contentsAction = new HelpAction();
		help.add(contentsAction);
		help.addSeparator();

		MenuUtilities.alignMenu(help);
		menu.add(help);
		// <<< Help menu

		try {
			tree = new DOMNodeTree(node);
		} catch (Exception e) {
			e.printStackTrace();
			// should not happen
		}

		tree.addTreeSelectionListener(new TreeSelectionListener() {

			public void valueChanged(TreeSelectionEvent e) {
				TreePath path = tree.getSelectionPath();
				if (path != null) {
					Node node = ((NodeTreeNode) path.getLastPathComponent()).getNode();

					if (node != null) {
						universalNameField.setText(getUniversalName(node));
						xpath.getEditor().setItem(getXPath(node));
					} else {
						universalNameField.setText("");
						xpath.getEditor().setItem(null);
					}
				} else {
					universalNameField.setText(null);
				}
			}
		});

		commentsLabel = new JLabel();
		commentsLabel.addMouseListener(new DoubleClickListener() {
			@Override
			public void doubleClicked(MouseEvent e) {
				showCommentsItem.setSelected(!showCommentsItem.isSelected());
			}
		});
		commentsLabel.setHorizontalAlignment(JLabel.CENTER);
		commentsLabel.setText(showCommentsItem.isSelected() ? "COM" : "");
		commentsLabel.setPreferredSize(new Dimension(35, commentsLabel.getPreferredSize().height));

		namespacesLabel = new JLabel();
		namespacesLabel.addMouseListener(new DoubleClickListener() {
			@Override
			public void doubleClicked(MouseEvent e) {
				showNamespacesItem.setSelected(!showNamespacesItem.isSelected());
			}
		});
		namespacesLabel.setHorizontalAlignment(JLabel.CENTER);
		namespacesLabel.setText(showNamespacesItem.isSelected() ? "NS" : "");
		namespacesLabel.setPreferredSize(new Dimension(35, namespacesLabel.getPreferredSize().height));

		valuesLabel = new JLabel();
		valuesLabel.addMouseListener(new DoubleClickListener() {
			@Override
			public void doubleClicked(MouseEvent e) {
				showValuesItem.setSelected(!showValuesItem.isSelected());
			}
		});
		valuesLabel.setHorizontalAlignment(JLabel.CENTER);
		valuesLabel.setText(showValuesItem.isSelected() ? "VAL" : "");
		valuesLabel.setPreferredSize(new Dimension(35, valuesLabel.getPreferredSize().height));

		attributesLabel = new JLabel();
		attributesLabel.addMouseListener(new DoubleClickListener() {
			@Override
			public void doubleClicked(MouseEvent e) {
				showAttributesItem.setSelected(!showAttributesItem.isSelected());
			}
		});
		attributesLabel.setHorizontalAlignment(JLabel.CENTER);
		attributesLabel.setText(showAttributesItem.isSelected() ? "ATT" : "");
		attributesLabel.setPreferredSize(new Dimension(35, attributesLabel.getPreferredSize().height));

		universalNameField = new JTextField();
		universalNameField.setBorder(null);
		universalNameField.setEditable(false);

		JPanel elementsPanel = new JPanel(new GridLayout(0, 4));
		elementsPanel.add(layout(attributesLabel));
		elementsPanel.add(layout(namespacesLabel));
		elementsPanel.add(layout(valuesLabel));
		elementsPanel.add(layout(commentsLabel));

		JPanel status = new JPanel(new BorderLayout());
		status.setBorder(new EmptyBorder(1, 2, 1, 2));
		status.add(universalNameField, BorderLayout.CENTER);
		status.add(elementsPanel, BorderLayout.EAST);

		JButton select = new JButton("Select");
		select.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				selectButtonPressed();
			}
		});

		xpath = new JComboBox();
		xpath.getEditor().getEditorComponent().addKeyListener(new KeyAdapter() {
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					selectButtonPressed();
				}
			}
		});

		xpath.setFont(xpath.getFont().deriveFont(Font.PLAIN, 12));
		// xpath.setPreferredSize(new Dimension(100, 19));
		xpath.setEditable(true);
		setXPaths();

		JLabel xpathLabel = new JLabel("XPath:");
		// select.setMargin(new Insets(0, 5, 0, 5));
		// select.setFocusPainted( false);

		JPanel xpathPanel = new JPanel(new BorderLayout(5, 0));
		xpathPanel.setBorder(new EmptyBorder(2, 5, 2, 2));
		JPanel xpanel = new JPanel(new BorderLayout());
		xpanel.setBorder(new EmptyBorder(1, 0, 1, 0));
		xpanel.add(xpath, BorderLayout.CENTER);
		xpathPanel.add(xpathLabel, BorderLayout.WEST);
		xpathPanel.add(xpanel, BorderLayout.CENTER);
		xpathPanel.add(select, BorderLayout.EAST);

		JToolBar toolbar = new JToolBar();
		toolbar.setFloatable(false);
		toolbar.add(expand);
		toolbar.add(collapse);
		toolbar.addSeparator();
		toolbar.add(helpAction);

		JPanel north = new JPanel(new BorderLayout(5, 0));
		north.add(xpathPanel, BorderLayout.CENTER);
		north.add(toolbar, BorderLayout.EAST);

		JPanel main = new JPanel(new BorderLayout());
		main.add(new JScrollPane(tree), BorderLayout.CENTER);
		main.add(status, BorderLayout.SOUTH);
		main.add(north, BorderLayout.NORTH);

		setContentPane(main);
		setJMenuBar(menu);

		addWindowListener(new WindowAdapter() {

			public void windowClosing(WindowEvent e) {
				close();
			}
		});

		tree.expand(3);

		setSize(600, 400);
//		setLocation(properties.getPosition());
	}

	/**
	 * Closes the Viewer frame.
	 */
	public void close() {
//		properties.setDimension(getSize());
//		properties.setPosition(getLocation());

		dispose();
	}

	/**
	 * Check to find out if namespaces should be visible.
	 * 
	 * @return true if namespaces are visible.
	 */
	public boolean showNamespaces() {
		return showNamespacesItem.isSelected();
	}

	/**
	 * Check to find out if attributes should be visible.
	 * 
	 * @return true if attributes are visible.
	 */
	public boolean showAttributes() {
		return showAttributesItem.isSelected();
	}

	/**
	 * Check to find out if comments should be visible.
	 * 
	 * @return true if comments are visible.
	 */
	public boolean showComments() {
		return showCommentsItem.isSelected();
	}

	/**
	 * Check to find out if values should be visible.
	 * 
	 * @return true if values are visible.
	 */
	public boolean showValues() {
		return showValuesItem.isSelected();
	}

	/**
	 * Collapses all the nodes in the tree.
	 */
	public void collapseAll() {
		tree.collapseAll();
		tree.expand(1);
	}

	/**
	 * Expands all the nodes in the tree.
	 */
	public void expandAll() {
		tree.expandAll();
	}

	public void setPreferredFont(Font font) {
		xpath.setFont(font.deriveFont(Font.PLAIN, 12));

		universalNameField.setFont(font.deriveFont(Font.PLAIN, 12));
		tree.setFont(font);
		tree.updateUI();
	}

	private void selectButtonPressed() {

		List<Node> nodes = null;

		try {
			String xpathString = (String) xpath.getEditor().getItem();
			nodes = getNodes(xpathString);

			tree.expand(1);
			tree.clearSelection();

			List<TreePath> paths = new ArrayList<TreePath>();

			for (Node node : nodes) {
				paths.add(tree.getPathForNode(node));
			}

			tree.setSelectionPaths(paths.toArray(new TreePath[] {}));
//			properties.addXPath(xpathString);

			setXPaths();

		} catch (Throwable t) {
			t.printStackTrace();
			JOptionPane.showMessageDialog(this, t.getMessage(), "XPath Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void setXPaths() {
		if (xpath.getItemCount() > 0) {
			xpath.removeAllItems();
		}

//		List<String> xpaths = properties.getXPaths();
//
//		for (int i = 0; i < xpaths.size(); i++) {
//			xpath.addItem(xpaths.get(i));
//		}
	}

	private static String getXPath(Node node) {
		StringBuilder builder = new StringBuilder();
		while (node != null) {
			if (node instanceof Comment) {
				builder.insert(0, "/comment()");
			} else if (node instanceof Text) {
				builder.insert(0, "/text()");
			} else if (node instanceof ProcessingInstruction) {
				builder.insert(0, "/processing-instruction()");
			} else if (node instanceof Element) {
				builder.insert(0, "/" + ScannerUtils.getQName((Element) node));
			}
			node = node.getParentNode();
		}

		return builder.toString();
	}

	private static String getUniversalName(Node node) {
		if (node instanceof Element) {
			if (((Element) node).getNamespaceURI() != null) {
				return "{" + ((Element) node).getNamespaceURI() + "}" + ScannerUtils.getName((Element) node);
			}

			return ScannerUtils.getName((Element) node);
		}

		return "";
	}
	
	private static JPanel layout(JLabel label) {
		JPanel panel = new JPanel(new BorderLayout());
		panel.add(label, BorderLayout.CENTER);
		panel.add(new JSeparator(SwingConstants.VERTICAL), BorderLayout.WEST);
		
		return panel;
	}
	
	
 	public List<Node> getNodes(String path) throws Exception {
        List<Node> nodes = new ArrayList<Node>();
        
        XPathFactory xpathFactory = XPathFactory.newInstance("http://java.sun.com/jaxp/xpath/dom");

        XPath xpath = xpathFactory.newXPath();
        xpath.setNamespaceContext(getNamespaceContext(node));

        XPathExpression expression = xpath.compile(path);

        Object list = expression.evaluate(node, XPathConstants.NODESET);

        for (int i = 0; i < ((NodeList)list).getLength(); i++) {
            nodes.add(((NodeList)list).item(i));
        }
        
        return nodes;
 	}
 	
	private static NamespaceContext getNamespaceContext(Node node) {
		Element root = null;
		
		if (node instanceof Document) {
			root = ((Document)node).getDocumentElement();
		} else {
			if (node.getOwnerDocument() != null) {
				root = node.getOwnerDocument().getDocumentElement();
			}
		}
		
		NamedNodeMap attributes = root.getAttributes();
		NamespaceContextMap map = new NamespaceContextMap(); 

		for (int i = 0; i < attributes.getLength(); i++) {
			Attr attribute = (Attr)attributes.item(i);
			String prefix = attribute.getPrefix();

			if (prefix != null && prefix.length() > 0 && "xmlns".equals(prefix)) {
				map.put(ScannerUtils.getName(attribute), attribute.getValue());
			}
		}
		
		return map;
	}
	
	public void start(BundleContext context) throws Exception {
		System.out.println(context.getBundle().getHeaders().get(org.osgi.framework.Constants.BUNDLE_NAME) + " starting...");

		DocumentService service = new ViewerDocumentService();
		context.registerService(DocumentService.class.getName(), service, new Hashtable<Object, Object>());
		
		NodeService nodeService = new ViewerNodeService();
		context.registerService(NodeService.class.getName(), nodeService, new Hashtable<Object, Object>());
		
		System.out.println("Service registered: Viewer Service");
	}

	public void stop(BundleContext arg0) throws Exception {
	}
}
