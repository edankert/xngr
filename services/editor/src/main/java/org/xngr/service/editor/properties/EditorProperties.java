/*
 * $Id: EditorProperties.java,v 1.6 2007/06/28 13:14:13 edankert Exp $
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

package org.xngr.service.editor.properties;

import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Element;
import org.xngr.utils.DocumentUtilities;

/**
 * Handles the properties for the Editor.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:13 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class EditorProperties extends ViewProperties {
	private static final int MAX_SEARCHES = 10;
	private static final int DEFAULT_SPACES = 4;

	private Element element = null;
	private List<String> searches = null;

	/**
	 * Constructor for the editor properties.
	 *
	 * @param element the element that contains the properties,
	 *        for the editor.
	 */
	public EditorProperties( Element element) {
		super( element);
		
		this.element = element;
		
		List<Element> elements = DocumentUtilities.getElements(element, "search");
		searches = new ArrayList<String>();
		
		for (Element e : elements) {
			searches.add(e.getTextContent());
			element.removeChild(e);
		}
	}

	/**
	 * Check to find out if the search matches the case.
	 *
	 * @return true when the search matches case.
	 */
	public boolean isMatchCase() {
		return DocumentUtilities.getElementBooleanContent(element, "search-match-case");
	}

	/**
	 * Set the match-case search property.
	 *
	 * @param matchCase the search property.
	 */
	public void setMatchCase(boolean matchCase) {
        DocumentUtilities.setElementContent(element, "search-match-case", ""+matchCase);
	}

	/**
	 * Set the number of spaces to substitute for a tab.
	 *
	 * @param spaces the number of spaces.
	 */
	public void setSpaces( int spaces) {
        DocumentUtilities.setElementContent(element, "Spaces", ""+spaces);
	}

	/**
	 * Gets the number of spaces to substitute for a tab.
	 *
	 * @return the number of spaces.
	 */
	public int getSpaces() {
		int result = DEFAULT_SPACES;

		try {
			result = Integer.parseInt(DocumentUtilities.getElementTextContent(element, "Spaces"));
		} catch( Exception e) {
			// do nothing
		}
		
		return result;
	}

	/**
	 * Check to find out if the tag completion is enabled.
	 *
	 * @return true when the tag completion is enabled.
	 */
	public boolean isTagCompletion() {
        return DocumentUtilities.getElementBooleanContent(element, "tag-completion");
	}

	/**
	 * Set the tag completion property.
	 *
	 * @param complete the tag completion property.
	 */
	public void setTagCompletion( boolean complete) {
        DocumentUtilities.setElementContent(element, "tag-completion", complete);
	}

	/**
	 * Check to find out if the mixed content should be 
	 * indented when formatting.
	 *
	 * @return true when the mixed content should be indented.
	 */
	public boolean indentMixedContent() {
        return DocumentUtilities.getElementBooleanContent(element, "indent-mixed-content");
	}

	/**
	 * Set wether the mixed content should be indented when formatting.
	 *
	 * @param indent true when the mixed content should be indented.
	 */
	public void setIndentMixedContent(boolean indent) {
        DocumentUtilities.setElementContent(element, "indent-mixed-content", indent);
	}

	/**
	 * Check to find out if the search direction is down.
	 *
	 * @return true when the search direction is down.
	 */
	public boolean isDirectionDown() {
        return DocumentUtilities.getElementBooleanContent(element, "search-direction-down");
	}

	/**
	 * Set the search direction.
	 *
	 * @param downward the search direction.
	 */
	public void setDirectionDown( boolean downward) {
        DocumentUtilities.setElementContent(element, "search-direction-down", downward);
	}

	/**
	 * Adds a Search string to the Editor.
	 *
	 * @param search the search.
	 */
	public void addSearch( String search) {
		if (search != null && search.length() > 0) {
			int index = -1;
			
			for(int i = 0; (i < searches.size()) && (index == -1); i++) {
				if (searches.get(i).equals( search)) {
					index = i;
				}
			}
			
			if (index != -1) {
				searches.remove(index);
			}

			searches.add(0, search);
			
			if (searches.size() > MAX_SEARCHES) {
				searches.remove(MAX_SEARCHES);
			}
		}
	}

	/**
	 * Returns the list of searches.
	 *
	 * @return the list of searches.
	 */
	public List<String> getSearches() {
		return new ArrayList<String>(searches);
	}

	/**
	 * Updates the searches elements.
	 */
	public void update() {
		for ( int i = 0; i < searches.size(); i++) {
            DocumentUtilities.appendElementWithTextContent(element, "search", searches.get( i));
		}
	}
} 
