/*
 * $Id: CategoryProperties.java,v 1.3 2007/06/28 13:14:14 edankert Exp $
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

import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xngr.utils.DocumentUtilities;

/**
 * The base class for the category properties.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class CategoryProperties {
	private Element element = null;
	private List<CategoryProperties> categories = null;
	private List<DocumentProperties> documents = null;
	
	/**
	 * Constructor for the category properties.
	 *
	 * @param the element that contains the name of the category.
	 */
	public CategoryProperties(Element element) {
		super();
		
		this.element = element;

		documents = new ArrayList<DocumentProperties>();
		loadDocuments();

		categories = new ArrayList<CategoryProperties>();
		loadCategories();
	}
	
	/**
	 * Constructor for the category properties.
	 *
	 * @param name the name of the category.
	 */
	public CategoryProperties(Element parent, String name) {
		super();
		Document document = parent.getOwnerDocument();
        
		this.element = document.createElement("category");
		
		Element nameElement = document.createElement("name");
		nameElement.setTextContent(name);

		element.appendChild(nameElement);
		
        documents = new ArrayList<DocumentProperties>();
        categories = new ArrayList<CategoryProperties>();
	}

	private void loadCategories() {
		List<Element> elements = DocumentUtilities.getElements(element, "category");
		
		for (Element element : elements) {
			categories.add(new CategoryProperties(element));
		}
	}

	private void loadDocuments() {
		List<Element> elements = DocumentUtilities.getElements(element, "document");
		
        for (Element element : elements) {
			documents.add(new DocumentProperties(element));
		}
	}

	/**
	 * Returns the name of the category.
	 *
	 * @return the name.
	 */
	public String getName() {
		return DocumentUtilities.getElementTextContent(element, "name");
	}

	/**
	 * Sets the name of the category.
	 *
	 * @param the name.
	 */
	public void setName(String name) {
        DocumentUtilities.setElementContent(element, "name", name);
	}

	/**
	 * Adds the category properties.
	 * 
	 * @param properties the category properties.
	 */
	public void addCategory(CategoryProperties properties) {
		element.appendChild(properties.getElement());
		categories.add(properties);
	}

	/**
	 * Removes a category from the parent property.
	 *
	 * @param properties the category properties.
	 */
	public void removeCategory( CategoryProperties properties) {
		element.removeChild(properties.getElement());
		categories.remove(properties);
	}

	/**
	 * Returns the properties for the child categories.
	 *
	 * @return a list of Category Properties.
	 */
	public List<CategoryProperties> getCategories() {
		return categories;
	}

	/**
	 * Adds the document properties to the category.
	 * 
	 * @param properties the document properties.
	 */
	public void addDocument(DocumentProperties properties) {
		element.appendChild(properties.getElement());
		documents.add(properties);
	}

	/**
	 * Removes a document from the category.
	 *
	 * @param properties the document properties.
	 */
	public void removeDocument(DocumentProperties properties) {
		element.removeChild(properties.getElement());
		documents.remove(properties);
	}

	/**
	 * Returns the properties for the documents in 
	 * this category.
	 *
	 * @return a list of Document Properties.
	 */
	public List<DocumentProperties> getDocuments() {
		return documents;
	}

	/**
	 * Returns the dom4j Element representation of this category.
	 *
	 * @return the element.
	 */
	public Element getElement() {
		return element;
	}
} 
