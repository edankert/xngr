/*
 * $Id: OpenElementAction.java,v 1.5 2007/06/28 13:14:19 edankert Exp $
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
import javax.swing.ImageIcon;

import org.w3c.dom.Element;

import org.xngr.registry.ElementTypeHandler;
import org.xngr.registry.ExchangerService;

/**
 * An action that can be used to 'open' an element.
 *
 * @version	$Revision: 1.5 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class OpenElementAction extends AbstractAction {
 	private static final long serialVersionUID = 6459708654255711796L;

 	private Element element = null;
	private ElementTypeHandler handler = null;
		
 	/**
 	 * The constructor for the action which allows opening of 
 	 * elements.
 	 *
 	 * @param the service manager.
 	 */
 	public OpenElementAction() {
 		super( "Open");

	 	putValue( MNEMONIC_KEY, new Integer( 'O'));
	 	putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/Open16.gif")));
 		putValue( SHORT_DESCRIPTION, "Open");
		
		setEnabled( false);
 	}
	
	/**
	 * Sets the element that needs to be opened.
	 *
	 * @param the element.
	 */
	public void setProperties( ElementTypeHandler handler, Element element) {
		this.element = element;
		this.handler = handler;
		
		setEnabled( element != null);
	}
 	
 	/**
 	 * The implementation of the open element action, called 
 	 * after a user action.
 	 *
 	 * @param the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
		ExchangerService defaultService = handler.getDefaultService();

		if ( defaultService != null) {
 			defaultService.open( element);
		}
 	}
 }
