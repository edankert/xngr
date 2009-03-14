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

import java.net.URI;
import java.util.List;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.xml.namespace.QName;

/**
 * The representation of a service in the system. Services implementations
 * should extend this class and implement the relevant methods for this class.
 * 
 * @version $Revision: 1.7 $, $Date: 2007/06/28 19:51:56 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface DocumentService extends Service {
	/**
	 * Return the document root element name, this is used to quickly identify
	 * XML documents which can be used as input for this service, this method is
	 * allowed to return null, in which case the service/action is not
	 * associated with a specific document but with all XML documents.
	 * 
	 * Note: only the namespace-URI and local name of the QName are used for
	 * comparison, the prefix is always ignored.
	 * 
	 * @return the document root element name.
	 */
	List<QName> getRootElementNames();

	/**
	 * The icon is normally used to identify the uri type and state.
	 * 
	 * @param uri
	 *            the uri to return the icon for.
	 * 
	 * @return the icon for the uri.
	 */
	public ImageIcon getIcon(URI uri);

	/**
	 * The name is normally used to (uniquely) identify the uri in a view.
	 * 
	 * @param uri
	 *            the uri to return the name for.
	 * 
	 * @return the name for the uri.
	 */
	public String getName(URI uri);

	/**
	 * The description is normally used to provide more information for the uri
	 * or the nature of the uri, this information is generally not readily
	 * available but will appear after a user-action, like moving the mouse over
	 * a representation of the uri, for instance as a tool-tip
	 * 
	 * @param uri
	 *            the uri to return the description for.
	 * 
	 * @return the description for the uri.
	 */
	public String getDescription(URI uri);

	/**
	 * Opens a process using a InputStream and a systemId. Only streams which
	 * represent documents that have the correct root element name will be
	 * passed onto this method.
	 * 
	 * @param uri
	 *            uri indicating the content to be parsed.
	 * @param arguments
	 *            a list of arguments name/value pairs which can provide extra
	 *            information for the service.
	 */
	public void open(URI uri, Map<String, String> arguments);
}
