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

package org.xngr.service.editor;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import org.osgi.service.prefs.BackingStoreException;
import org.osgi.service.prefs.Preferences;
import org.osgi.service.prefs.PreferencesService;

/**
 * Handles the properties for the Editor.
 * 
 * @version $Revision: 1.6 $, $Date: 2007/06/28 13:14:13 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Properties {
	private static final int MAX_SEARCHES = 10;
	private static final int DEFAULT_SPACES = 4;

	private PreferencesService preferences = null;
	private Preferences root = null;
	private List<String> searches = null;

	/**
	 * Constructor for the editor properties.
	 * 
	 * @param element
	 *            the element that contains the properties, for the editor.
	 */
	public Properties(BundleContext context) {
		searches = new ArrayList<String>();

		if (context != null) {
			ServiceReference ref = context.getServiceReference(PreferencesService.class.getName());
			preferences = (PreferencesService) context.getService(ref);
			root = preferences.getSystemPreferences();

			Preferences search = root.node("editor").node("searches");

			for (int i = 0; i < MAX_SEARCHES; i++) {
				searches.add(search.get(String.valueOf(i), ""));
			}
		}
	}

	public Dimension getSize() {
		if (root != null) {
			return new Dimension(root.node("editor").node("dimension").getInt("width", 600), root.node("editor").node("dimension").getInt("height", 400));
		}

		return new Dimension(600, 400);
	}

	public void setSize(Dimension dimension) {
		if (root != null) {
			root.node("editor").node("dimension").putInt("width", dimension.width);
			root.node("editor").node("dimension").putInt("height", dimension.height);
		}
	}

	public Point getLocation() {
		Toolkit toolkit = Toolkit.getDefaultToolkit();
		Dimension screenSize = toolkit.getScreenSize();
		Dimension size = getSize();

		Point point = new Point((screenSize.width - size.width) / 2, (screenSize.height - size.height) / 2);

		if (root != null) {
			return new Point(root.node("editor").node("location").getInt("x", point.x), root.node("editor").node("location").getInt("y", point.y));
		}

		return point;
	}

	public void setLocation(Point point) {
		if (root != null) {
			root.node("editor").node("location").putInt("x", point.x);
			root.node("editor").node("location").putInt("y", point.y);
		}
	}

	public void flush() {
		if (root != null) {
			try {
				root.flush();
			} catch (BackingStoreException e) {
				// Unable to store the properties
				e.printStackTrace();
			}
		}
	}

	/**
	 * Check to find out if the search matches the case.
	 * 
	 * @return true when the search matches case.
	 */
	public boolean isMatchCase() {
		if (root != null) {
			return root.node("editor").getBoolean("search-match-case", false);
		}
		
		return false;
	}

	/**
	 * Set the match-case search property.
	 * 
	 * @param matchCase
	 *            the search property.
	 */
	public void setMatchCase(boolean matchCase) {
		if (root != null) {
			root.node("editor").putBoolean("search-match-case", matchCase);
		}
	}

	/**
	 * Set the number of spaces to substitute for a tab.
	 * 
	 * @param spaces
	 *            the number of spaces.
	 */
	public void setSpaces(int spaces) {
		if (root != null) {
			root.node("editor").putInt("spaces", spaces);
		}
	}

	/**
	 * Gets the number of spaces to substitute for a tab.
	 * 
	 * @return the number of spaces.
	 */
	public int getSpaces() {
		if (root != null) {
			return root.node("editor").getInt("spaces", DEFAULT_SPACES);
		}
		
		return DEFAULT_SPACES;
	}

	/**
	 * Check to find out if the tag completion is enabled.
	 * 
	 * @return true when the tag completion is enabled.
	 */
	public boolean isTagCompletion() {
		if (root != null) {
			return root.node("editor").getBoolean("tag-completion", false);
		}
		
		return false;
	}

	/**
	 * Set the tag completion property.
	 * 
	 * @param complete
	 *            the tag completion property.
	 */
	public void setTagCompletion(boolean complete) {
		if (root != null) {
			root.node("editor").putBoolean("tag-completion", complete);
		}
	}

	/**
	 * Check to find out if the mixed content should be indented when
	 * formatting.
	 * 
	 * @return true when the mixed content should be indented.
	 */
	public boolean indentMixedContent() {
		if (root != null) {
			return root.node("editor").getBoolean("indent-mixed-content", false);
		}

		return false;
	}

	/**
	 * Set wether the mixed content should be indented when formatting.
	 * 
	 * @param indent
	 *            true when the mixed content should be indented.
	 */
	public void setIndentMixedContent(boolean indent) {
		if (root != null) {
			root.node("editor").putBoolean("indent-mixed-content", indent);
		}
	}

	/**
	 * Check to find out if the search direction is down.
	 * 
	 * @return true when the search direction is down.
	 */
	public boolean isDirectionDown() {
		if (root != null) {
			return root.node("editor").getBoolean("search-direction-down", false);
		}
		
		return false;
	}

	/**
	 * Set the search direction.
	 * 
	 * @param downward
	 *            the search direction.
	 */
	public void setDirectionDown(boolean downward) {
		if (root != null) {
			root.node("editor").putBoolean("search-direction-down", downward);
		}
	}

	/**
	 * Adds a Search string to the Editor.
	 * 
	 * @param search
	 *            the search.
	 */
	public void addSearch(String search) {
		if (search != null && search.length() > 0) {
			int index = -1;

			for (int i = 0; (i < searches.size()) && (index == -1); i++) {
				if (searches.get(i).equals(search)) {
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
		if (root != null) {
			Preferences search = root.node("editor").node("searches");
		
			for (int i = 0; i < searches.size(); i++) {
				search.put(String.valueOf(i), searches.get(i));
			}
		}
	}
}
