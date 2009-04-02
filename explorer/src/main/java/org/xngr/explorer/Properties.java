package org.xngr.explorer;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Toolkit;
import java.net.URI;
import java.net.URISyntaxException;

import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import org.osgi.service.prefs.BackingStoreException;
import org.osgi.service.prefs.Preferences;
import org.osgi.service.prefs.PreferencesService;

public class Properties {
    private PreferencesService preferences = null;
    private Preferences root = null;

	public Properties(BundleContext context) {
		if (context != null) {
			ServiceReference ref = context.getServiceReference(PreferencesService.class.getName());
		    preferences = (PreferencesService) context.getService(ref);
		    root = preferences.getSystemPreferences();
		}
	}
	
	public Dimension getSize() {
		if (root != null) {
			return new Dimension(root.node("explorer").node("dimension").getInt("width", 600), root.node("explorer").node("dimension").getInt("height", 400));
		} 

		return new Dimension(600, 400);
	}

	public void setSize(Dimension dimension) {
		if (root != null) {
			root.node("explorer").node("dimension").putInt("width", dimension.width);
			root.node("explorer").node("dimension").putInt("height", dimension.height);
		} 
	}

	public Point getLocation() {
		Toolkit toolkit = Toolkit.getDefaultToolkit();
		Dimension screenSize = toolkit.getScreenSize();
		Dimension size = getSize();
		
		Point point = new Point((screenSize.width - size.width) / 2, (screenSize.height - size.height) / 2);

		if (root != null) {
			return new Point(
					root.node("explorer").node("location").getInt("x", point.x), 
					root.node("explorer").node("location").getInt("y", point.y));
		} 

		return point;
	}
	
	public void setLocation(Point point) {
		if (root != null) {
			root.node("explorer").node("location").putInt("x", point.x);
			root.node("explorer").node("location").putInt("y", point.y);
		} 
	}

	public URI getURI() throws URISyntaxException {
		if (root != null) {
			String uri = root.node("explorer").get("uri", null);
			
			if (uri != null) {
				return new URI(uri);
			}
		} 

		return null;
	}

	public void setURI(URI uri) throws URISyntaxException {
		if (root != null) {
			root.node("explorer").put("uri", uri.toString());
		} 
	}

	public int getDividerLocation() {
		if (root != null) {
			return root.node("explorer").getInt("divider", 200);
		} 

		return 200;
	}

	public void setDividerLocation(int location) {
		if (root != null) {
			root.node("explorer").putInt("divider", location);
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
}
