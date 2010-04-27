/**
 * 
 */
package org.xngr.service.viewer;

import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.SwingUtilities;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.osgi.framework.BundleContext;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xngr.DocumentMarker;
import org.xngr.DocumentService;

public class ViewerDocumentService implements DocumentService {
	private BundleContext context = null;
	
	public ViewerDocumentService(BundleContext context) {
		this.context = context;
	}
	
	@Override
	public List<DocumentMarker> getMarkers() {
		return null;
	}

	@Override
	public String getIdentifier() {
		return "org.xngr.service.viewer.Viewer.document";
	}

	@Override
	public boolean close() {
		return false;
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
	public void open(URI uri, Map<String, String> arguments) {
		Document document = null;
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setValidating(false);
		factory.setNamespaceAware(true);

		try {
			DocumentBuilder builder = factory.newDocumentBuilder();
			document = builder.parse(new InputSource(uri.toString()));

			run(document);
		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		} catch (SAXException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private void run(final Document document) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				Viewer viewer = new Viewer(document, new Properties(context));
				viewer.setVisible(true);
			}
		});
	}

	@Override
	public Map<String, Object> getProperties() {
		return null;
	}
}