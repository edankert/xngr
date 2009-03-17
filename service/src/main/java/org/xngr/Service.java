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

import java.util.Map;

import javax.swing.ImageIcon;

/**
 * The representation of a service in the system. Services implementations
 * should extend this class and implement the relevant methods for this class.
 * 
 * @version $Revision: 1.7 $, $Date: 2007/06/28 19:51:56 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface Service<T extends Object> {
	/**
	 * @return a unique identifier for the service.
	 */
	public String getIdentifier();

	/**
	 * The icon is used to visually identify the service.
	 * 
	 * @return the icon for the service.
	 */
	public ImageIcon getIcon();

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
	 * The icon is normally used to identify the object type and state.
	 * 
	 * @param object
	 *            the object to return the icon for. Note: the provided object
	 *            should not be modified.
	 * 
	 * @return the icon for the object.
	 */
	public ImageIcon getIcon(T object);

	/**
	 * The name is normally used to (uniquely) identify the object in a view.
	 * 
	 * @param object
	 *            the object to return the name for. Note: the provided object
	 *            should not be modified.
	 * 
	 * @return the name for the object.
	 */
	public String getName(T object);

	/**
	 * The description is normally used to provide more information for the
	 * object or the nature of the object, this information is generally not
	 * readily available but will appear after a user-action, like moving the
	 * mouse over a representation of the object, for instance as a tool-tip
	 * 
	 * @param object
	 *            the object to return the description for. Note: the provided
	 *            object should not be modified.
	 * 
	 * @return the description for the object.
	 */
	public String getDescription(T object);

	/**
	 * Opens a process using the object provided. Only objects which have been
	 * filtered using the filtering methods are passed onto this method.
	 * 
	 * @param object
	 *            the object to be opened.
	 * @param arguments
	 *            a list of arguments name/value pairs which can provide extra
	 *            information for the service.
	 */
	public void open(T object, Map<String, String> arguments);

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
}
