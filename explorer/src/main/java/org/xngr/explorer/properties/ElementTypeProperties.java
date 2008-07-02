/*
 * $Id: ElementTypeProperties.java,v 1.3 2007/06/28 13:14:14 edankert Exp $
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

package org.xngr.explorer.properties;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xngr.utils.DocumentUtilities;

/**
 * The base class for the element-type properties.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ElementTypeProperties {
	private Element element = null;

	/**
	 * Constructor for the element-type properties.
	 *
	 * @param the dom4j element that contains the properties.
	 */
	public ElementTypeProperties(Element element) {
		super();
		
		this.element = element;
	}

	/**
	 * Constructor for the service element.
	 *
	 * @param isDefault indicates wether the associated service 
	 *        is the default service.
	 * @param the (local)name for the element-type.
	 * @param the namespace (URI) for the element-type.
	 */
	public ElementTypeProperties(Document document, boolean isdefault, String localname, String namespace) {
		super();
		
		this.element = document.createElement("element-type");
		element.setAttribute("default", ""+isdefault);
		
		DocumentUtilities.appendElementWithTextContent(element, "localname", localname);
        DocumentUtilities.appendElementWithTextContent(element, "namespace", namespace);
	}

	/**
	 * Returns wether the association is the default association.
	 *
	 * @return true when a default association.
	 */
	public boolean isDefault() {
		boolean isdefault = false;
		
		if (element.getAttribute("default").equals(Boolean.TRUE.toString())) {
			isdefault = true;
		}
		
		return isdefault;
	}

	/**
	 * Sets (resets) wether the association is the default association.
	 *
	 * @param enabled true when the association is the default association.
	 */
	public void setDefault( boolean enabled) {
		String attribute = Boolean.TRUE.toString();
		
		if ( !enabled) {
			attribute = Boolean.FALSE.toString();
		} 
		
        element.setAttribute("default", attribute);
	}
	
	/**
	 * Gets the (local)name of the element-type.
	 *
	 * @retrun the (local)name of the element-type.
	 */
	public String getLocalname() {
        return DocumentUtilities.getElementTextContent(element, "localname");
	}
	
	/**
	 * Gets the namespace (URI) of the element-type.
	 *
	 * @retrun the namespace (URI) of the element-type.
	 */
	public String getNamespace() {
        return DocumentUtilities.getElementTextContent(element, "namespace");
	}

	/**
	 * Gets the dom4j element.
	 *
	 * @retrun the element.
	 */
	public Element getElement() {
		return element;
	}
} 
