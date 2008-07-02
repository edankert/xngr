/*
 * $Id: ExchangerService.java,v 1.6 2007/06/28 19:51:56 edankert Exp $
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
package org.xngr.registry;

import java.util.List;
import java.util.Properties;

import javax.swing.ImageIcon;

import org.bounce.image.ImageLoader;
import org.w3c.dom.Element;
import org.xngr.XAction;
import org.xngr.XDecorator;
import org.xngr.XManager;
import org.xngr.XService;
import org.xngr.registry.properties.ElementTypeProperties;
import org.xngr.registry.properties.ServiceProperties;

/**
 * The representation of a service in the system.
 * Services implementations should extend this class and implement 
 * the relevant methods for this class.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 19:51:56 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExchangerService {
	private XService service = null;
	private ServiceProperties properties = null;
	private ServiceDocument defaultProperties = null;

	public ExchangerService( XService service, ServiceProperties properties, ServiceDocument defaultProperties) {
		this.service = service;
		this.properties = properties;
		this.defaultProperties = defaultProperties;
	}
	
	public ServiceProperties getServiceProperties() {
		return properties;
	}

	public XService getService() {
		return service;
	}

	public ServiceDocument getServiceDocument() {
		return defaultProperties;
	}

	public List<ElementTypeProperties> getElementTypeProperties() {
		return properties.getElementTypes();
	}

	public ElementTypeProperties getElementTypeProperties(String name, String namespaceURI) {
        List<ElementTypeProperties> elementTypes = properties.getElementTypes();
		
		if ( elementTypes != null && name != null) {
			for ( int i = 0; i < elementTypes.size(); i++) {
				ElementTypeProperties props = elementTypes.get(i);

				if ( props.getLocalname().equals(name) && props.getNamespace().equals(namespaceURI)) {
					return props;
				}
			}
		}

		return null;
	}

	public ImageIcon getIcon() {
		return ImageLoader.get().getImage( service.getClass().getResource( properties.getIconLocation()));
	}

	public String getName() {
		return properties.getName();
	}

	public String getDescription() {
		return properties.getDescription();
	}

	public String getLocation() {
		return properties.getLocation();
	}

	// Implementation of XService...
	public XManager getManager() {
		return service.getManager();
	}

	public Properties getProperties() {
		return service.getProperties();
	}

	public XDecorator getDecorator(String name, String namespaceURI) {
		return service.getDecorator(name, namespaceURI);
	}
		
	public XAction[] getActions(String name, String namespaceURI) {
		return service.getActions(name, namespaceURI);
	}

	public void open( Element element) {
		service.open( element);
	}
	
	public boolean close() {
		/* Perform the close on the service, this allows the service
		 * to finish its processes correctly and store the info in the
		 * properties.
		 */
		boolean result = service.close();
		
		Properties props = service.getProperties();
		
		if ( props != null) {
			properties.setProperties(props);
		}
		
		return result;
	}
	
	public String toString() {
		return getName();
	}
} 
