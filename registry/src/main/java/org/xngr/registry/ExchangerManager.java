/*
 * $Id: ExchangerManager.java,v 1.5 2007/06/28 13:14:22 edankert Exp $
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

import java.util.List;

import org.w3c.dom.Element;
import org.xngr.XAction;
import org.xngr.XManager;
import org.xngr.utils.DocumentUtilities;

/**
 * The Manager allows services to interact with other services
 * and returns handles to available documents and elements.
 *
 * @version	$Revision: 1.5 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExchangerManager implements XManager {
	private ServiceManager serviceManager = null;

	public ExchangerManager(ServiceManager serviceManager) {
		this.serviceManager = serviceManager;
	}

 	/**
 	 * Opens the element with the default service.
 	 *
 	 * @param the element to be opened.
 	 */	
 	public void open(Element element) {
		if ( element != null) {
			ExchangerService service = serviceManager.getHandler(DocumentUtilities.getName(element), element.getNamespaceURI()).getDefaultService();
			service.open( element);
		}			
 	}

 	/**
 	 * Returns the actions that are associated with the element-type.
 	 *
 	 * @param the element-type of the actions.
	 *
 	 * @return the actions associated with the element-type.
 	 */	
 	public XAction[] getActions(String name, String namespaceURI) {
		ElementTypeHandler handler = serviceManager.getHandler(name, namespaceURI);
		List<XAction> list = handler.getActions();

		XAction[] actions = new XAction[ list.size()];;
		
		for ( int i = 0; i < list.size(); i++) {
			actions[i] = list.get(i);
		}

		return actions;
 	}
} 
