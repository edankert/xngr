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

import java.io.InputStream;

import javax.swing.ImageIcon;

/**
 * The representation of a service in the system. Services implementations
 * should extend this class and implement the relevant methods for this class.
 * 
 * @version $Revision: 1.7 $, $Date: 2007/06/28 19:51:56 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface DocumentService extends Service {

	/**
	 * @return a unique identifier for the service.
	 */
	public String getIdentifier();

	/**
	 * The icon is used to identify that the service has been associated with a
	 * document. This normally changes the icon used for the document.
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
	 * Opens a process using a InputStream and a systemId. Only streams which
	 * represent documents that have the correct root element name will be
	 * passed onto this method.
	 * 
	 * @param stream
	 *            InputStream containing the content to be parsed.
	 * @param systemId
	 *            The systemId which is needed for resolving relative URIs.
	 */
	public void open(InputStream stream, String systemId);
}
