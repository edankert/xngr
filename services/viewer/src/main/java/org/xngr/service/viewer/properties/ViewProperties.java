/*
 * $Id: ViewProperties.java,v 1.3 2007/06/28 13:14:14 edankert Exp $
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

import java.awt.Dimension;
import java.awt.Point;

import org.w3c.dom.Element;
import org.xngr.utils.DocumentUtilities;

/**
 * Handles the generic view properties.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ViewProperties {
	private Element element = null;

	/**
	 * Constructor for the view properties.
	 *
	 * @param element the element that contains the position 
	 *        and dimension of the view.
	 */
	public ViewProperties(Element element) {
		super();
		
		this.element = element;
	}

	/**
	 * Returns the dimension of the View.
	 *
	 * @return the dimension.
	 */
	public Dimension getDimension() {
		Element dimension = DocumentUtilities.getElement(element, "dimension");
		int width = Integer.parseInt(DocumentUtilities.getElementTextContent(dimension, "width"));
		int height = Integer.parseInt(DocumentUtilities.getElementTextContent(dimension, "height"));
		
		return new Dimension(width, height);
	}

	/**
	 * Sets the dimension of the View.
	 *
	 * @param d the dimension.
	 */
	public void setDimension(Dimension d ) {
        Element dimension = DocumentUtilities.getElement(element, "dimension");
        DocumentUtilities.setElementContent(dimension, "width", ""+d.width);
        DocumentUtilities.setElementContent(dimension, "height", ""+d.height);
	}

	/**
	 * Gets the position of the View.
	 *
	 * @return the position.
	 */
	public Point getPosition() {
        Element position = DocumentUtilities.getElement(element, "position");
        int x = Integer.parseInt(DocumentUtilities.getElementTextContent(position, "x"));
        int y = Integer.parseInt(DocumentUtilities.getElementTextContent(position, "y"));

        return new Point(x, y);
	}

	/**
	 * Sets the position of the View.
	 *
	 * @param p the position.
	 */
	public void setPosition(Point p) {
        Element position = DocumentUtilities.getElement(element, "position");
        DocumentUtilities.setElementContent(position, "x", ""+p.x);
        DocumentUtilities.setElementContent(position, "y", ""+p.y);
	}
} 
