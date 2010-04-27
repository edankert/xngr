/*
 * $Id$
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

import java.util.Map;

import javax.swing.Icon;

/**
 * The representation of a service in the system. Services implementations
 * should extend this class and implement the relevant methods for this class.
 * 
 * This interface is not intended to be implemented directly.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface Service {
	/**
	 * @return a unique identifier for the service.
	 */
	public String getIdentifier();

	/**
	 * The icon is used to visually identify the service.
	 * 
	 * @return the icon for the service.
	 */
	public Icon getIcon();

	/**
	 * The name is normally used to identify the service.
	 * 
	 * @return a name for the service.
	 */
	public String getName();

	/**
	 * The description is normally used to provide more information for the
	 * service or the nature of the service, this information is generally not
	 * readily available but will appear after a user-action, like moving the
	 * mouse over a representation of the document, for instance as a tool-tip
	 * 
	 * @return the description for the service.
	 */
	public String getDescription();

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
	public boolean close();
	
	/**
	 * Specify properties associated with the service. For instance an application 
	 * could provide a property which specifies a different size icon, different 
	 * type of description, etc ...
	 * 
	 * @return the properties to associate the service with application specific
	 *         functionality, null is allowed.
	 */
	public Map<String, Object> getProperties();
}
