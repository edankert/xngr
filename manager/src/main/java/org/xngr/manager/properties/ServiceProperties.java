/*
 * $Id: ServiceProperties.java,v 1.5 2007/06/28 19:51:55 edankert Exp $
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

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xngr.registry.properties.ElementTypeProperties;
import org.xngr.utils.DocumentUtilities;

/**
 * Handles the properties for a Service.
 *
 * @version	$Revision: 1.5 $, $Date: 2007/06/28 19:51:55 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceProperties {
	private Element element = null;
	private List<ElementTypeProperties> elementTypes = null;

	/**
	 * Constructor for the service properties.
	 *
	 * @param the element that contains the name and location children.
	 */
	public ServiceProperties(Element element) {
		super();
		
		this.element = element;
		
		List<Element> elements = DocumentUtilities.getElements(element, "element-type");
		elementTypes = new ArrayList<ElementTypeProperties>();
		
		for (Element e : elements) {
			elementTypes.add(new ElementTypeProperties(e));
		}
	}

	/**
	 * Constructor for the service element.
	 *
	 * @param the name element of the service.
	 * @param the location element of the service.
	 */
	public ServiceProperties(Document document, String name, String description, String iconPath, String location, String argument) {
		super();
		
		elementTypes = new ArrayList<ElementTypeProperties>();

		this.element = document.createElement("service");
		
		DocumentUtilities.appendElementWithTextContent(element, "name", name);
        DocumentUtilities.appendElementWithTextContent(element, "description", description);
        DocumentUtilities.appendElementWithTextContent(element, "icon", iconPath);
        DocumentUtilities.appendElementWithTextContent(element, "location", location);
        DocumentUtilities.appendElementWithTextContent(element, "argument", argument);
        DocumentUtilities.appendElement(element, "properties");
	}

	/**
	 * Returns the name of the service.
	 *
	 * @return the name.
	 */
	public String getName() {
        return DocumentUtilities.getElementTextContent(element, "name");
	}

	/**
	 * Changes the name of the service.
	 *
	 * @param name the name of the service.
	 */
	public void setName( String name) {
        DocumentUtilities.setElementContent(element, "name", name);
	}

	/**
	 * Returns the description of the service.
	 *
	 * @return the description.
	 */
	public String getDescription() {
        return DocumentUtilities.getElementTextContent(element, "description");
	}

	/**
	 * Changes the description of the service.
	 *
	 * @param description the description of the service.
	 */
	public void setDescription( String description) {
        DocumentUtilities.setElementContent(element, "description", description);
	}

	/**
	 * Returns the argument of the service.
	 *
	 * @return the argument.
	 */
	public String getArgument() {
        return DocumentUtilities.getElementTextContent(element, "argument");
	}

	/**
	 * Changes the argument for the service.
	 *
	 * @param argument the argument for the service.
	 */
	public void setArgument( String argument) {
        DocumentUtilities.setElementContent(element, "argument", argument);
	}

	/**
	 * Returns the location of the service.
	 *
	 * @return the location.
	 */
	public String getLocation() {
        return DocumentUtilities.getElementTextContent(element, "location");
	}

	/**
	 * Returns the location of the icon.
	 *
	 * @return the icon location.
	 */
	public String getIconLocation() {
        return DocumentUtilities.getElementTextContent(element, "icon");
	}

	/**
	 * Sets the location of the icon.
	 *
	 * @param location the icon location.
	 */
	public void setIconLocation(String location) {
        DocumentUtilities.setElementContent(element, "icon", location);
	}

	/**
	 * Sets the properties for this service.
	 * String[X][0] = name
	 * String[X][1] = value
	 *
	 * @param strings the properties.
	 */
	public void setProperties(Properties props) {
		Element properties = DocumentUtilities.getElement(element, "properties");
        clear(properties);
		
		if (props != null) {
            Set<Object> keys = props.keySet();
			for (Object key : keys) {
                DocumentUtilities.appendElementWithTextContent(properties, key.toString(), props.get(key).toString());
			}
		}
	}

	/**
	 * Gets the properties for this service.
	 * String[X][0] = name
	 * String[X][1] = value
	 *
	 * @return the properties.
	 */
	public Properties getProperties() {
		Properties props = null;
		Element properties = DocumentUtilities.getElement(element, "properties");
		List<Element> elements = getElements(properties);

		if (elements.size() != 0) {
			props = new Properties();
			
			for (int i = 0; i < elements.size(); i++) {
				Element prop = elements.get(i);

                props.put(DocumentUtilities.getName(prop), prop.getTextContent());
			}
		}
		
		return props;
	}

	/**
	 * Returns the Element representation of this services element.
	 *
	 * @return the element.
	 */
	public Element getElement() {
		return element;
	}

	/**
	 * Returns a vector of associations.
	 *
	 * @return the list.
	 */
	public List<ElementTypeProperties> getElementTypes() {
		return elementTypes;
	}

	/**
	 * Adds an association to the service.
	 * 
	 * @param isDefault wether this is the default association.
	 * @param localname the (local) name of the element-type.
	 * @param namespace the namespace (URI) of the element-type.
	 *
	 * @return the newly created element type properties.
	 */
	public ElementTypeProperties addElementType( boolean isdefault, String localname, String namespace) {
		ElementTypeProperties elementType = new ElementTypeProperties(element.getOwnerDocument(), isdefault, localname, namespace);
		element.appendChild(elementType.getElement());
		elementTypes.add(elementType);

		return elementType;
	}
	
	/**
	 * Removes an association from the service.
	 *
	 * @param elementType the associated element.
	 */
	public void removeElementType( ElementTypeProperties elementType) {
		element.removeChild(elementType.getElement());
		elementTypes.remove(elementType);
	}
    
    private static void clear(Element element) {
        NodeList nodes = element.getChildNodes();
        
        for (int i = 0; i < nodes.getLength(); i++) {
            element.removeChild(nodes.item(i));
        }
    }

    private static List<Element> getElements(Element element) {
        List<Element> result = new ArrayList<Element>();
        NodeList nodes = element.getChildNodes();
        
        for (int i = 0; i < nodes.getLength(); i++) {
            Node node = nodes.item(i);
            if (node instanceof Element) {
                result.add((Element)node);
            }
        }
        
        return result;
    }
} 
