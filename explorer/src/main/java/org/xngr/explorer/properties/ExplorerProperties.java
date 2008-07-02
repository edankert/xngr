/*
 * $Id: ExplorerProperties.java,v 1.6 2007/06/28 13:14:14 edankert Exp $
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

import java.awt.Font;

import org.w3c.dom.Element;
import org.xngr.utils.DocumentUtilities;

/**
 * Handles the properties for the Explorer.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExplorerProperties extends ViewProperties {
	private Element element = null;

	/**
	 * Constructor for the explorer properties.
	 *
	 * @param element the element that contains the properties
	 *        for the explorer.
	 */
	public ExplorerProperties( Element element) {
		super( element);
		
		this.element = element;
	}
	
	public int getDividerLocation() {
		return Integer.parseInt(DocumentUtilities.getElementTextContent(element, "divider-location"));
	}
	
	public void setDividerLocation(int pos) {
        DocumentUtilities.setElementContent(element, "divider-location", ""+pos);
	}

	public Font getFont() {
		Element elem = DocumentUtilities.getElement(element, "font-name");
		
		if ( elem == null) {
			return getDefaultFont();
		}
		
		String name = elem.getTextContent();
		
//		System.out.println( "ExplorerProperties.getFont() ["+name+"]");
		int style = Integer.parseInt(DocumentUtilities.getElementTextContent(element, "font-style"));
		int size = Integer.parseInt(DocumentUtilities.getElementTextContent(element, "font-size"));
				
		return new Font(name, style, size);
	}
	
	public void setFont( Font font) {
		Element elem = DocumentUtilities.getElement(element, "font-name");
		
		if (elem == null) {
            DocumentUtilities.appendElementWithTextContent(element, "font-name", font.getName());
		} else {
			elem.setTextContent( ""+font.getName());
		}

		elem = DocumentUtilities.getElement(element, "font-size");
		
		if ( elem == null) {
            DocumentUtilities.appendElementWithTextContent(element, "font-size", ""+font.getSize());
		} else {
			elem.setTextContent( ""+font.getSize());
		}

		elem = DocumentUtilities.getElement(element, "font-style");
		
		if ( elem == null) {
            DocumentUtilities.appendElementWithTextContent(element, "font-style", ""+font.getStyle());
		} else {
			elem.setTextContent( ""+font.getStyle());
		}
	}
	
	/**
	 * Get the default font.
	 *
	 * @return the default font.
	 */
	public static Font getDefaultFont() {
		Font defaultFont = null;
		
		if ( System.getProperty( "mrj.version") != null) {
			defaultFont = new Font( "Courier", Font.PLAIN, 12);
		} else {
			defaultFont = new Font( "monospaced", Font.PLAIN, 12);
		}

		return defaultFont;
	}
} 
