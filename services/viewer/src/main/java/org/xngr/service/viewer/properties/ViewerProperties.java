/*
 * $Id: ViewerProperties.java,v 1.6 2007/06/28 13:14:13 edankert Exp $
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

package org.xngr.service.viewer.properties;

import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Element;
import org.xngr.utils.DocumentUtilities;

/**
 * Handles the properties for the Viewer.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:13 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ViewerProperties extends ViewProperties {
	private static final int MAX_XPATHS = 10;

	private Element element = null;

	private List<String> xpaths = null;

	/**
	 * Constructor for the viewer properties.
	 *
	 * @param element the element that contains the properties,
	 *        for the viewer.
	 */
	public ViewerProperties(Element element) {
		super( element);
		
		this.element = element;

		List<Element> elements = DocumentUtilities.getElements(element, "xpath");
		xpaths = new ArrayList<String>();
		
		for (Element e : elements) {
			xpaths.add(e.getTextContent());
			element.removeChild(e);
		}
	}

	/**
	 * Check to find out if the namespaces should be visible.
	 *
	 * @return true when the namespaces should be visible.
	 */
	public boolean isShowNamespaces() {
        return DocumentUtilities.getElementBooleanContent(element, "show-namespaces");
	}

	/**
	 * Set the namespaces (in)visible.
	 *
	 * @param visible true when the namespaces should be visible.
	 */
	public void showNamespaces( boolean visible) {
        DocumentUtilities.setElementContent(element, "show-namespaces", visible);
	}

	/**
	 * Check to find out if the attributes should be visible.
	 *
	 * @return true when the attributes should be visible.
	 */
	public boolean isShowAttributes() {
        return DocumentUtilities.getElementBooleanContent(element, "show-attributes");
	}

	/**
	 * Set the attributes (in)visible.
	 *
	 * @param visible true when the attributes should be visible.
	 */
	public void showAttributes(boolean visible) {
        DocumentUtilities.setElementContent(element, "show-attributes", visible);
	}

	/**
	 * Check to find out if the element=values should be visible.
	 *
	 * @return true when the element-values should be visible.
	 */
	public boolean isShowValues() {
        return DocumentUtilities.getElementBooleanContent(element, "show-values");
	}

	/**
	 * Set the element-values (in)visible.
	 *
	 * @param visible true when the values should be visible.
	 */
	public void showValues(boolean visible) {
        DocumentUtilities.setElementContent(element, "show-values", visible);
	}

	/**
	 * Check to find out if the comments should be visible.
	 *
	 * @return true when the comments should be visible.
	 */
	public boolean isShowComments() {
        return DocumentUtilities.getElementBooleanContent(element, "show-comments");
	}

	/**
	 * Set the comments (in)visible.
	 *
	 * @param visible true when the comments should be visible.
	 */
	public void showComments( boolean visible) {
        DocumentUtilities.setElementContent(element, "show-comments", visible);
	}


	/**
	 * Adds a XPath string to the viewer.
	 *
	 * @param xpath the xpath string.
	 */
	public void addXPath(String xpath) {
		if (xpath != null && xpath.length() > 0) {
			int index = -1;
			
			for(int i = 0; (i < xpaths.size()) && (index == -1); i++) {
				if (xpaths.get(i).equals( xpath)) {
					index = i;
				}
			}
			
			if (index != -1) {
				xpaths.remove(index);
			}

			xpaths.add(0, xpath);
			
			if (xpaths.size() > MAX_XPATHS) {
				xpaths.remove(MAX_XPATHS);
			}
		}
	}

	/**
	 * Returns the list of xpaths.
	 *
	 * @return the list of xpaths.
	 */
	public List<String> getXPaths() {
		return new ArrayList<String>(xpaths);
	}

	/**
	 * Updates the xpaths elements.
	 */
	public void update() {
		for ( int i = 0; i < xpaths.size(); i++) {
            DocumentUtilities.appendElementWithTextContent(element, "xpath", xpaths.get( i));
		}
	}
} 
