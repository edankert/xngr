/**
 * 
 */
package org.xngr.service.editor;

import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.SwingUtilities;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.osgi.framework.BundleContext;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xngr.DocumentService;

public class EditorDocumentService implements DocumentService {
	private BundleContext context = null;
	
	public EditorDocumentService(BundleContext context) {
		this.context = context;
	}
	
	@Override
	public String getIdentifier() {
		return "org.xngr.service.editor.Editor";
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
		return "The default XML Editor";
	}

	@Override
	public Icon getIcon() {
		return null;
	}

	@Override
	public String getName() {
		return "XML Editor";
	}

	@Override
	public String getDescription(URI uri) {
		return null;
	}

	@Override
	public Icon getIcon(URI uri) {
		return null;
	}

	@Override
	public String getName(URI uri) {
		return null;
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
				Editor editor = new Editor(document, new Properties(context));
				editor.setVisible(true);
			}
		});
	}
}