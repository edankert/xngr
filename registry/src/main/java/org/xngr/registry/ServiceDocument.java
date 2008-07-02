/*
 * $Id: ServiceDocument.java,v 1.4 2007/06/28 13:14:14 edankert Exp $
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
package org.xngr.registry;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xngr.utils.DocumentUtilities;

/**
 * The service.xml document representation as located in the 
 * jar file for the service .
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceDocument {
	private Document document = null;
	private String[] extensions = null;
	private ElementType[] elementTypes = null;
	
	/**
	 * The constructor for the service.xml document as found in the 
	 * jar file for the service.
	 *
	 * @param document the dom4j document.
	 */
	public ServiceDocument( Document document) {
		this.document = document;

		List list = getElements(document, "element-type");
		
		if ( list.size() > 0) {
			Iterator elements = list.iterator();
			elementTypes = new ElementType[ list.size()];
			
			for ( int i = 0; i < list.size(); i++) {
				elementTypes[i] = new ElementType( (Element)elements.next());
			}
		}

		List exts = getElements(document, "extension");

		if ( exts.size() > 0) {
			Iterator elements = exts.iterator();
			extensions = new String[exts.size()];
			
			for ( int i = 0; i < exts.size(); i++) {
				extensions[i] = ((Element)elements.next()).getNodeValue();
			}
		}
	}
	
	/**
	 * Returns the services title, this is used as an initial name.
	 *
	 * @return the title of the service.
	 */
	public String getTitle() {
		return getElement(document, "title").getNodeValue();
	}

	/**
	 * Returns the services description, this is used for tool tip text.
	 *
	 * @return the description of the service.
	 */
	public String getDescription() {
		return getElement(document, "description").getNodeValue();
	}

	/**
	 * Returns the services default argument.
	 *
	 * @return the default argument of the service.
	 */
	public String getArgument() {
		return getElement(document, "argument").getNodeValue();
	}

	/**
	 * Returns the author of the service.
	 *
	 * @return the author of the service.
	 */
	public String getAuthor() {
		return getElement(document, "author").getNodeValue();
	}

	/**
	 * Returns the reference to the service, normally a web site.
	 *
	 * @return the reference to the service.
	 */
	public String getReference() {
		return getElement(document, "reference").getNodeValue();
	}

	/**
	 * Returns the version of the service.
	 *
	 * @return the version of the service.
	 */
	public String getVersion() {
		return getElement(document, "version").getNodeValue();
	}

	/**
	 * Returns the location of the service class, 
	 * the class implements XService.
	 *
	 * @return the location of the service 'main' class.
	 */
	public String getService() {
		return getElement(document, "service").getNodeValue();
	}

	/**
	 * Returns the location of the icon for the service. 
	 *
	 * @return the location of the icon.
	 */
	public String getIcon() {
		return getElement(document, "icon").getNodeValue();
	}
	
	/**
	 * Returns the copyright information for this service. 
	 *
	 * @return the copyright information.
	 */
	public String getCopyright() {
		return getElement(document, "copyright").getNodeValue();
	}

	/**
	 * Returns the associated element-types for this service. 
	 *
	 * @return the element-types.
	 */
	public ElementType[] getElementTypes() {
		return elementTypes;
	}

	/**
	 * Returns the list of extension URL. 
	 *
	 * @return the list of extensions.
	 */
	public String[] getExtensions() {
		return extensions;
	}

	/**
	 * A public class used to contain the ElementType information for 
	 * the service. 
	 */
	public class ElementType {
		private Element element = null;

		/**
		 * Constructor for the element-type for a service document.
		 *
		 * @param element the element representing the element-type.
		 */
		public ElementType(Element element) {
			this.element = element;
		}
		
		/**
		 * Returns the local name for this element.
		 *
		 * @return the local name for this element.
		 */
		public String getLocalname() {
			return getElement(element, "localname").getNodeValue();
		}

		/**
		 * Returns the namespace (URI) for this element.
		 *
		 * @return the namespace (URI) for this element.
		 */
		public String getNamespace() {
			return getElement(element, "namespace").getNodeValue();
		}
	}
    
    private static List<Element> getElements(Document document, String name) {
        List<Element> result = new ArrayList<Element>();
        NodeList list = document.getDocumentElement().getChildNodes();
        
        for (int i = 0; i < list.getLength(); i++) {
            Node node = list.item(i);
            
            if (node instanceof Element) {
                if (name.equals(DocumentUtilities.getName((Element)node))) {
                    result.add((Element)node);
                }
            }
        }
        
        return result;
    }

    private static Element getElement(Document document, String name) {
        return getElement(document.getDocumentElement(), name);
    }

    private static Element getElement(Element element, String name) {
        NodeList list = element.getChildNodes();
        
        for (int i = 0; i < list.getLength(); i++) {
            Node node = list.item(i);
            
            if (node instanceof Element) {
                if (name.equals(DocumentUtilities.getName((Element)node))) {
                    return (Element)node;
                }
            }
        }
        
        return null;
    }
} 
