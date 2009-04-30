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

package org.xngr.service.viewer;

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
 * Handles the properties for the Viewer.
 * 
 * @version $Revision: 1.6 $, $Date: 2007/06/28 13:14:13 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Properties {
	private static final int MAX_XPATHS = 10;

	private List<String> xpaths = null;

	private PreferencesService preferences = null;
	private Preferences root = null;

	public Properties(BundleContext context) {
		xpaths = new ArrayList<String>();

		if (context != null) {
			ServiceReference ref = context.getServiceReference(PreferencesService.class.getName());
			preferences = (PreferencesService) context.getService(ref);
			root = preferences.getSystemPreferences();

			Preferences xpath = root.node("editor").node("xpaths");

			for (int i = 0; i < MAX_XPATHS; i++) {
				xpaths.add(xpath.get(String.valueOf(i), ""));
			}
		}
	}

	public Dimension getSize() {
		if (root != null) {
			return new Dimension(root.node("viewer").node("dimension").getInt("width", 600), root.node("viewer").node("dimension").getInt("height", 400));
		}

		return new Dimension(600, 400);
	}

	public void setSize(Dimension dimension) {
		if (root != null) {
			root.node("viewer").node("dimension").putInt("width", dimension.width);
			root.node("viewer").node("dimension").putInt("height", dimension.height);
		}
	}

	public Point getLocation() {
		Toolkit toolkit = Toolkit.getDefaultToolkit();
		Dimension screenSize = toolkit.getScreenSize();
		Dimension size = getSize();

		Point point = new Point((screenSize.width - size.width) / 2, (screenSize.height - size.height) / 2);

		if (root != null) {
			return new Point(root.node("viewer").node("location").getInt("x", point.x), root.node("viewer").node("location").getInt("y", point.y));
		}

		return point;
	}

	public void setLocation(Point point) {
		if (root != null) {
			root.node("viewer").node("location").putInt("x", point.x);
			root.node("viewer").node("location").putInt("y", point.y);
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
	 * Check to find out if the namespaces should be visible.
	 * 
	 * @return true when the namespaces should be visible.
	 */
	public boolean isShowNamespaces() {
		if (root != null) {
			return root.node("viewer").getBoolean("show-namespaces", false);
		}

		return false;
	}

	/**
	 * Set the namespaces (in)visible.
	 * 
	 * @param visible
	 *            true when the namespaces should be visible.
	 */
	public void showNamespaces(boolean visible) {
		if (root != null) {
			root.node("viewer").putBoolean("show-namespaces", visible);
		}
	}

	/**
	 * Check to find out if the attributes should be visible.
	 * 
	 * @return true when the attributes should be visible.
	 */
	public boolean isShowAttributes() {
		if (root != null) {
			return root.node("viewer").getBoolean("show-attributes", false);
		}

		return false;
	}

	/**
	 * Set the attributes (in)visible.
	 * 
	 * @param visible
	 *            true when the attributes should be visible.
	 */
	public void showAttributes(boolean visible) {
		if (root != null) {
			root.node("viewer").putBoolean("show-attributes", visible);
		}
	}

	/**
	 * Check to find out if the element=values should be visible.
	 * 
	 * @return true when the element-values should be visible.
	 */
	public boolean isShowValues() {
		if (root != null) {
			return root.node("viewer").getBoolean("show-values", false);
		}

		return false;
	}

	/**
	 * Set the element-values (in)visible.
	 * 
	 * @param visible
	 *            true when the values should be visible.
	 */
	public void showValues(boolean visible) {
		if (root != null) {
			root.node("viewer").putBoolean("show-values", visible);
		}
	}

	/**
	 * Check to find out if the comments should be visible.
	 * 
	 * @return true when the comments should be visible.
	 */
	public boolean isShowComments() {
		if (root != null) {
			return root.node("viewer").getBoolean("show-comments", false);
		}

		return false;
	}

	/**
	 * Set the comments (in)visible.
	 * 
	 * @param visible
	 *            true when the comments should be visible.
	 */
	public void showComments(boolean visible) {
		if (root != null) {
			root.node("viewer").putBoolean("show-comments", visible);
		}
	}

	/**
	 * Adds a XPath string to the viewer.
	 * 
	 * @param xpath
	 *            the xpath string.
	 */
	public void addXPath(String xpath) {
		if (xpath != null && xpath.length() > 0) {
			int index = -1;

			for (int i = 0; (i < xpaths.size()) && (index == -1); i++) {
				if (xpaths.get(i).equals(xpath)) {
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
		if (root != null) {
			Preferences xpath = root.node("viewer").node("xpaths");
		
			for (int i = 0; i < xpaths.size(); i++) {
				xpath.put(String.valueOf(i), xpaths.get(i));
			}
		}
	}
}
