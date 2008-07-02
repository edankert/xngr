/*
 * $Id: DocumentProperties.java,v 1.5 2007/06/28 13:14:13 edankert Exp $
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

import java.net.MalformedURLException;
import java.net.URL;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xngr.utils.DocumentUtilities;

/**
 * The base class for the document properties.
 *
 * @version	$Revision: 1.5 $, $Date: 2007/06/28 13:14:13 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentProperties {
	private Element element = null;
	private URL url = null;
	
	/**
	 * Constructor for the document properties.
	 *
	 * @param element the element that contains the name and 
	 *        location of the document.
	 */
	public DocumentProperties(Element element) {
		super();
		
		this.element = element;
		
		// ED: Remove for version 1.0
		if (DocumentUtilities.getElement(element, "validate") == null) {
			DocumentUtilities.appendElementWithTextContent(element, "validate", "false");
		}
	}

	/**
	 * Constructor for the document properties.
	 *
	 * @param location the URL of the document.
	 * @param validate validate when opening the document.
	 */
	public DocumentProperties(Document document, URL location, boolean validate) {
		this(document, location, getFilename( location), validate);
	}

	/**
	 * Constructor for the document properties.
	 *
	 * @param location the URL of the document.
	 * @param name the name of the document.
	 * @param validate validate when opening the document.
	 */
	public DocumentProperties(Document document, URL location, String name, boolean validate) {
		super();
		
		url = location;
        
		this.element = document.createElement("document");
		
		Element locationElement = document.createElement("location");
		locationElement.setTextContent(location.toExternalForm());
		
		Element nameElement = document.createElement("name");
		nameElement.setTextContent(name);

		Element validateElement = document.createElement("validate");
		validateElement.setTextContent(""+validate);

		element.appendChild(locationElement);
		element.appendChild(nameElement);
		element.appendChild(validateElement);
	}

	/**
	 * Returns the URL of the document.
	 *
	 * @return the location.
	 */
	public URL getURL() {
		if ( url == null) {
			try {
				url = new URL(DocumentUtilities.getElement(element, "location").getTextContent());
			} catch( MalformedURLException e) {
				// This should not be possible...
				e.printStackTrace();
			}
		}
		
		return url;
	}

	/**
	 * Sets the URL of the document.
	 *
	 * @param url the document URL (The param should not be null!).
	 */
	public void setURL( URL url) {
		this.url = url;
        
        DocumentUtilities.setElementContent(element, "location", url.toExternalForm());
	}

	/**
	 * Returns the location of the document.
	 *
	 * @return the location.
	 */
	public String getLocation() {
		return DocumentUtilities.getElementTextContent(element, "location");
	}

	/**
	 * Returns the name of the document.
	 *
	 * @return the name.
	 */
	public String getName() {
		return DocumentUtilities.getElementTextContent(element, "name");
	}

	/**
	 * Sets the name of the document.
	 *
	 * @param the name.
	 */
	public void setName( String name) {
        DocumentUtilities.setElementContent(element, "name", name);
	}

	/**
	 * Returns wether this document should be validated.
	 *
	 * @return true when the document should be validated.
	 */
	public boolean validate() {
		return DocumentUtilities.getElementBooleanContent(element, "validate");
	}

	/**
	 * Sets wether this document should be validated.
	 *
	 * @param enabled true when the document should be validated.
	 */
	public void setValidate( boolean enabled) {
        DocumentUtilities.setElementContent(element, "validate", ""+enabled);
	}

	/**
	 * Returns the dom4j Element representation of this document.
	 *
	 * @return the element.
	 */
	public Element getElement() {
		return element;
	}

	// Gets the file part of the URL.	
	private static String getFilename( URL url) {
		String file = url.toExternalForm();
		int index = file.lastIndexOf( "/") + 1;
		
		return file.substring( index);
	}
} 
