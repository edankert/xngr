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
	 * associated with an element but with all XML documents.
	 * 
	 * Note: only the namespace-URI and local name of the QName are used for
	 * comparison, the prefix is always ignored.
	 * 
	 * @return the document root element name.
	 */
	QName getRootElementName();

	/**
	 * The icon is normally used to identify the node type and state.
	 * 
	 * @param node
	 *            the node to return the icon for. Note: the provided node
	 *            should not be modified.
	 * 
	 * @return the icon for the node.
	 */
	public ImageIcon getIcon(URI uri);

	/**
	 * The name is normally used to (uniquely) identify the node in a view.
	 * 
	 * @param node
	 *            the node to return the name for. Note: the provided node
	 *            should not be modified.
	 * 
	 * @return the name for the node.
	 */
	public String getName(URI uri);

	/**
	 * The description is normally used to provide more information for the node
	 * or the nature of the node, this information is generally not readily
	 * available but will appear after a user-action, like moving the mouse over
	 * a representation of the node, for instance as a tool-tip
	 * 
	 * @param node
	 *            the node to return the description for. Note: the provided
	 *            node should not be modified.
	 * 
	 * @return the description for the node.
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
