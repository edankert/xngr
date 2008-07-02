/*
 * $Id: OpenElementWithAction.java,v 1.3 2007/06/28 13:14:19 edankert Exp $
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
package org.xngr.explorer.document;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import org.w3c.dom.Element;
import org.xngr.registry.ExchangerService;

/**
 * An action that can be used to 'open' an element.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class OpenElementWithAction extends AbstractAction {
 	private static final long serialVersionUID = 5508869493466113413L;

    private ExchangerService service = null;
 	private Element element = null;
	
 	/**
 	 * The constructor for the action which allows opening of 
 	 * elements. This constructor allows for reuse of the class/
 	 */
 	public OpenElementWithAction() {
 		super();
 	}

 	/**
 	 * The constructor for the action which allows opening of 
 	 * elements.
 	 *
 	 * @param the service used to open the element.
 	 * @param the to be opened element.
 	 */
 	public OpenElementWithAction( ExchangerService service, Element element) {
 		super();
		
		setService( service);
	 	this.element = element;
 	}
 	
 	/**
 	 * Sets the element that should be opened.
 	 *
 	 * @param the element.
 	 */
 	public void setElement( Element element) {
		this.element = element;
 	}
	
 	/**
 	 * Sets the service that is used to open the element.
 	 *
 	 * @param the service.
 	 */
 	public void setService( ExchangerService service) {
	 	this.service = service;

		putValue( NAME, service.getName());
		putValue( SHORT_DESCRIPTION, service.getDescription());
 	}

 	/**
 	 * The implementation of the open element action, called 
 	 * after a user action.
 	 *
 	 * @param the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
		service.open( element);
 	}
 }
