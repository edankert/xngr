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

import javax.xml.namespace.QName;

/**
 * The representation of a service in the system. Services implementations
 * should extend this class and implement the relevant methods for this class.
 * 
 * @version $Revision: 1.7 $, $Date: 2007/06/28 19:51:56 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface Service {
	/**
	 * @return a unique identifier for the service.
	 */
	public String getIdentifier();

	/**
	 * Return the document root element name, this is used to quickly 
	 * identify XML documents which can potentially be used as input 
	 * for this service.
	 * 
	 * Note: only the namespace-URI and local name of the QName are used 
	 * for comparison, the prefix is always ignored.
	 * 
	 * @return the document root element name.
	 */
	QName getRootElementName();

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
