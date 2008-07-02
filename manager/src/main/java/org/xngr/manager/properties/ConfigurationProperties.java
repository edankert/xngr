/*
 * $Id: ConfigurationProperties.java,v 1.10 2007/06/28 13:14:13 edankert Exp $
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
 * The Original Code is eXchaNGeR browser code. (org.xngr.browser.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.manager.properties;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xngr.utils.DocumentUtilities;
import org.xngr.manager.properties.DesktopProperties;
import org.xngr.manager.properties.EditorProperties;
import org.xngr.manager.properties.ServiceProperties;
import org.xngr.manager.properties.ViewerProperties;

/**
 * Handles the eXchaNGeR configuration document.
 *
 * @version	$Revision: 1.10 $, $Date: 2007/06/28 13:14:13 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ConfigurationProperties {
	public static final String XNGR_HOME = System.getProperty( "user.home")+File.separator+".xngr"+File.separator;
	private static final String PROPERTIES_FILE = ".xngr.xml";

	private Document document = null;
	private DesktopProperties desktopProperties = null;
	private EditorProperties editorProperties = null;
	private ViewerProperties viewerProperties = null;
	private Element root = null;
	private List<ServiceProperties> services = null;
	private URL url = null;
	
	/**
	 * Creates the Configuration Document wrapper.
	 * It reads in the root element and sets the list of services.
	 *
	 * @param the url to the XML document.
	 */
	public ConfigurationProperties() {
		File dir = new File(XNGR_HOME);

		if ( !dir.exists()) {
			dir.mkdir();
		}
		
		File file = new File( dir, PROPERTIES_FILE);

		try {
			url = file.toURL(); // MalformedURLException
		} catch( Exception e) {
			// Should never happen, am not sure what to do in this case...
			e.printStackTrace();
		}

		document = readDocument( url);
		
		// First time, create the document...
		if ( document == null) {
			this.document = createDocument();
		}

		root = document.getDocumentElement();

		desktopProperties = new DesktopProperties(DocumentUtilities.getElement(root, "desktop"));
		editorProperties = new EditorProperties(DocumentUtilities.getElement(root, "editor"));
		viewerProperties = new ViewerProperties(DocumentUtilities.getElement(root, "viewer"));

		List<Element> elements = DocumentUtilities.getElements(root, "service");

		services = new ArrayList<ServiceProperties>();
		
		for (Element e : elements) {
			services.add(new ServiceProperties(e));
		}
	}
	
	/**
	 * Returns true when the desktop is shown.
	 *
	 * @return the desktop visibility.
	 */
	public boolean isShowDesktop() {
		return DocumentUtilities.getElementBooleanContent(root, "show-desktop");
	}

	/**
	 * Set the desktop (in)visible.
	 *
	 * @param visible true when the desktop should be visible.
	 */
	public void showDesktop(boolean visible) {
        DocumentUtilities.setElementContent(root, "show-desktop", visible);
	}

	/**
	 * Returns the properties for the desktop.
	 *
	 * @return the desktop properties.
	 */
	public DesktopProperties getDesktop() {
		return desktopProperties;
	}

	/**
	 * Returns the properties for the editor.
	 *
	 * @return the editor properties.
	 */
	public EditorProperties getEditor() {
		return editorProperties;
	}

	/**
	 * Returns the properties for the viewer.
	 *
	 * @return the viewer properties.
	 */
	public ViewerProperties getViewer() {
		return viewerProperties;
	}

	/**
	 * Returns a list of Service Properties.
	 *
	 * @return a list of service properties.
	 */
	public List<ServiceProperties> getServices() {
		return services;
	}

	/**
	 * Adds a service to the properties.
	 * 
	 * @param the service properties.
	 */
	public void addService( ServiceProperties service) {
		root.appendChild(service.getElement());
		services.add(service);
	}
	
	/**
	 * Removes a service from the document and the list of services.
	 *
	 * @param service the service properties.
	 */
	public void removeService( ServiceProperties service) {
		root.removeChild(service.getElement());
		services.remove(service);
	}

	/**
	 * Saves the configuration properties to disk.
	 */
	public void save() {
		// Make sure the properties are uptodate...
		editorProperties.update();
		viewerProperties.update();

        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        
        try {
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(new FileOutputStream(url.getFile()));
            transformer.setOutputProperty("media-type", "text/xml");
            transformer.setOutputProperty("indent", "yes");
            transformer.setOutputProperty("method", "xml");
            transformer.setOutputProperty("version", "1.0");
            transformer.transform(source, result);
        } catch (TransformerConfigurationException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (TransformerException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
	}
    
    public Document getDocument() {
        return document;
    }
	
	private Document createDocument() {
		Document document = null;
        
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            factory.setCoalescing(true);

            document = factory.newDocumentBuilder().newDocument();

            Element rootElement = document.createElement("xngr-config");
            
            DocumentUtilities.appendElementWithTextContent(rootElement, "show-desktop", ""+false);
            rootElement.appendChild(createExplorer(document));
            rootElement.appendChild(createDesktop(document));
            rootElement.appendChild(createEditor(document));
            rootElement.appendChild(createViewer(document));
            rootElement.appendChild(createRootCategory(document));
            
            document.appendChild(rootElement);
        } catch (ParserConfigurationException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
		
		return document;
	}
	
	private Element createRootCategory(Document document) {
		Element category = document.createElement("category");
        DocumentUtilities.appendElementWithTextContent(category, "name", "Categories");

		return category;
	}

	private Element createExplorer(Document document) {
		Element explorer = createViewElement(document, "explorer", 0, 0, 600, 400);
        DocumentUtilities.appendElementWithTextContent(explorer, "divider-location", "200");

		return explorer;
	}

	private Element createDesktop(Document document) {
		return createViewElement(document, "desktop", 100, 100, 300, 250);
	}

	private Element createEditor(Document document) {
		Element editor = null;

		editor = createViewElement(document, "editor", 0, 0, 600, 550);

        DocumentUtilities.appendElementWithTextContent(editor, "search-match-case", ""+false);
        DocumentUtilities.appendElementWithTextContent(editor, "search-direction-down", ""+true);
        DocumentUtilities.appendElementWithTextContent(editor, "spaces", ""+4);
        DocumentUtilities.appendElementWithTextContent(editor, "tag-completion", ""+true);

		return editor;
	}

	private Element createViewer(Document document) {
		Element viewer = null;

		viewer = createViewElement(document, "viewer", 0, 0, 600, 550);

        DocumentUtilities.appendElementWithTextContent(viewer, "show-namespaces", ""+false);
        DocumentUtilities.appendElementWithTextContent(viewer, "show-attributes", ""+false);
        DocumentUtilities.appendElementWithTextContent(viewer, "show-values", ""+false);
        DocumentUtilities.appendElementWithTextContent(viewer, "show-comments", ""+false);
		
		return viewer;
	}

	private Element createViewElement(Document document, String name, int posX, int posY, int w, int h) {
		Element view = document.createElement(name);
		Element position = document.createElement("position");
		Element x = document.createElement("x");
		x.setTextContent(""+posX);
		Element y = document.createElement("y");
		y.setTextContent(""+posY);
		position.appendChild(x);
		position.appendChild(y);

		Element dimension = document.createElement("dimension");
		Element width = document.createElement("width");
		width.setTextContent( ""+w);
		Element height = document.createElement("height");
		height.setTextContent( ""+h);
		dimension.appendChild(width);
		dimension.appendChild(height);
		
		view.appendChild(position);
		view.appendChild(dimension);
		
		return view;
	}
	
	private Document readDocument(URL url) {
		Document document = null;
		
		try { 
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            factory.setCoalescing(true);
            
            document = factory.newDocumentBuilder().parse(url.toExternalForm());
		} catch(Exception e) {
			// The first time starting up the application...
		}
		
		return document;
	}
} 
