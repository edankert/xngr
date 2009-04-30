/**
 * 
 */
package org.xngr.service.viewer;

import java.util.List;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.SwingUtilities;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPathExpression;

import org.osgi.framework.BundleContext;
import org.w3c.dom.Node;
import org.xngr.NodeService;

public class ViewerNodeService implements NodeService {
	private BundleContext context = null;

	public ViewerNodeService(BundleContext context) {
		this.context = context;
	}

	@Override
	public String getIdentifier() {
		return "org.xngr.service.viewer.Viewer.node";
	}

	@Override
	public boolean close() {
		return false;
	}

	@Override
	public List<QName> getRootElementNames() {
		return null;
	}

	@Override
	public String getDescription() {
		return "The default XML Viewer";
	}

	@Override
	public Icon getIcon() {
		return null;
	}

	@Override
	public String getName() {
		return "XML Viewer";
	}

	@Override
	public String getDescription(Node node) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Icon getIcon(Node node) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getName(Node node) {
		
		return node.getNodeName();
	}

	@Override
	public XPathExpression getXPathExpression() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void open(Node node, Map<String, String> arguments) {
		run(node);
	}
	
	private void run(final Node node) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				Viewer viewer = new Viewer(node, new Properties(context));
				viewer.setVisible(true);
			}
		});
	}

}