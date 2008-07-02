/*
 * $Id: XDecorator.java,v 1.2 2007/06/28 13:14:19 edankert Exp $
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

import javax.swing.ImageIcon;

import org.w3c.dom.Element;

/**
 * Describes the presentation of a XElement. It can return a name, a description
 * and an icon for an element. The default service for an element-type has to
 * provide the decorator, there is only one active decorator for an
 * element-type.
 * 
 * @version $Revision: 1.2 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface XDecorator {

	/**
	 * Returns the icon for the specific element.
	 * 
	 * @param element
	 *            the element to return the icon for.
	 * 
	 * @return the icon for the element.
	 */
	public ImageIcon getIcon(Element element);

	/**
	 * Returns the name for the specific element...
	 * 
	 * @param element
	 *            the element to get the name for.
	 * 
	 * @return the name for the element.
	 */
	public String getName(Element element);

	/**
	 * Returns the description for the specific element...
	 * 
	 * @param element
	 *            the element to get the description for.
	 * 
	 * @return the description for the element.
	 */
	public String getDescription(Element element);
}
