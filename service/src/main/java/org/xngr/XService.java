/*
 * $Id: XService.java,v 1.7 2007/06/28 19:51:56 edankert Exp $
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
 * The Original Code is eXchaNGeR code. (org.xngr.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr;

import java.util.Properties;

import org.w3c.dom.Element;

/**
 * The representation of a service in the system. Services implementations
 * should extend this class and implement the relevant methods for this class.
 * 
 * @version $Revision: 1.7 $, $Date: 2007/06/28 19:51:56 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public abstract class XService {
	private XManager manager = null;
	private Properties properties = null;

	/**
	 * Sets the manager that allows the service to interact with other services
	 * and allows the service to get a programmatic handle to documents and
	 * elements that are already 'internal' to the browser application.
	 * <p>
	 * The manager is automatically set by a browser application when a new
	 * service is instantiated.
	 * 
	 * @param manager
	 *            the global manager.
	 */
	public final void setManager(XManager manager) {
		if (this.manager == null) {
			this.manager = manager;
		}
	}

	/**
	 * Returns the manager that allows the service to interact with other
	 * services and allows the service to get a programmatic handle to documents
	 * and elements that are already 'internal' to the browser application.
	 * 
	 * @return the manager.
	 */
	public XManager getManager() {
		return manager;
	}

	/**
	 * Sets the properties for this service. The properties are automatically
	 * set by a browser application when a new service is instantiated.
	 * <p>
	 * The properties are persisted by the browser application and could
	 * therefor be used by the service to store service specific properties,
	 * like storing the last opened document, the last screen size and position
	 * and more...
	 * 
	 * @param properties
	 *            the service specific properties.
	 */
	public final void setProperties(Properties properties) {
		if (this.properties == null) {
			this.properties = properties;
		}
	}

	/**
	 * Returns the properties for this service.
	 * <p>
	 * The properties are persisted by the browser application and could
	 * therefor be used by the the service to store service specific properties,
	 * like storing the last opened document, the last screen size and position
	 * and more...
	 * 
	 * @return the properties.
	 */
	public Properties getProperties() {
		if (properties == null) {
			properties = new Properties();
		}

		return properties;
	}

	/**
	 * Returns a decorator for the element-type. The decorator will be used to
	 * display the element in a human readable form on the screen. This method
	 * will only be called when the service is set as a default service for the
	 * element-type supplied.
	 * 
	 * @param name
	 *            the local-name of the element.
	 * @param namespaceURI
	 *            the namespace-uri of the element.
	 * 
	 * @return the decorator for the element-type.
	 */
	public abstract XDecorator getDecorator(String name, String namespaceURI);

	/**
	 * Returns a list of actions for the element-type supplied.
	 * 
	 * @param name
	 *            the local-name of the element.
	 * @param namespaceURI
	 *            the namespace-uri of the element.
	 * 
	 * @return the actions for the element-type.
	 */
	public abstract XAction[] getActions(String name, String namespaceURI);

	/**
	 * Opens a process with an element from a document as argument. Only
	 * elements that are associated with this service will be passed to this
	 * method.
	 * 
	 * @param element
	 *            the element to open the process with.
	 */
	public abstract void open(Element element);

	/**
	 * Closes the service, this method is called by the 'browser application'
	 * when the user wants to exit the application. This can be used to save any
	 * data still 'un'saved and to close all open frames.
	 * 
	 * @return false when the 'browser application' should stop its exit
	 *         process, because this service cannot be closed yet. Note: The
	 *         browser, in some cases, might not be able to stop the exit
	 *         process!
	 */
	public abstract boolean close();
}
