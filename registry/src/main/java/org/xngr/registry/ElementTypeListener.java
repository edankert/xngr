/*
 * $Id: ElementTypeListener.java,v 1.3 2007/06/28 13:14:14 edankert Exp $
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
 * The Original Code is eXchaNGeR browser code. (org.xngr.browser.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.registry;

import java.util.EventListener;

/**
 * Allows for listening to events from the service manager 
 * fired when adding and removing a service.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface ElementTypeListener extends EventListener {
	/** 
	 * Called when an element-type has been added.
	 *
	 * @param type the added element-type.
	 */
	public void elementTypeAdded(String name, String namespaceURI);

	/** 
	 * Called when an element-type has been removed.
	 *
	 * @param type the removed element-type.
	 */
	public void elementTypeRemoved(String name, String namespaceURI);
} 
