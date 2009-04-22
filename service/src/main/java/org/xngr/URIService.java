/*
 * $Id: FileService.java 37 2009-03-17 20:21:33Z edankert $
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

/**
 * The representation of a service associated with a uri.
 * 
 * This interface is not intended to be implemented directly.
 * 
 * @version $Revision: 37 $, $Date: 2009-03-17 20:21:33 +0000 (Tue, 17 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface URIService extends Service, URIPresentation {
	/**
	 * Opens a process using the object provided. Only objects which have been
	 * filtered using the filtering methods are passed onto this method. It is
	 * recommended to 'open' all services initially in a new thread.
	 * 
	 * @param object
	 *            the object to be opened.
	 * @param arguments
	 *            a list of arguments name/value pairs which can provide extra
	 *            information for the service.
	 */
	public void open(URI uri, Map<String, String> arguments);
}