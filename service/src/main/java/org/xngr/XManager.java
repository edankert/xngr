/*
 * $Id: XManager.java,v 1.3 2007/06/28 13:14:19 edankert Exp $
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

import org.w3c.dom.Element;

/**
 * The Manager allows services to interact with other services and returns
 * handles to available documents and elements.
 * 
 * @version $Revision: 1.3 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface XManager {
	/**
	 * Opens the element with the default service.
	 * 
	 * @param element
	 *            the element to be opened.
	 */
	public void open(Element element);

	/**
	 * Returns the actions that are associated with the name and namespace URI.
	 * 
	 * @param name
	 *            the local-name of the element.
	 * @param namespaceURI
	 *            the namespace-uri of the element.
	 * 
	 * @return the actions associated with the name and namespace URI.
	 */
	public XAction[] getActions(String name, String namespaceURI);
}
