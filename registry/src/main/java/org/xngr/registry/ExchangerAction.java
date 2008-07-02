/*
 * $Id: ExchangerAction.java,v 1.3 2007/06/28 13:14:22 edankert Exp $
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

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import org.w3c.dom.Element;
import org.xngr.XAction;

/**
 * The wrapper that transforms an XAction into a real swing action.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExchangerAction extends AbstractAction {
	private static final long serialVersionUID = -6798337236560792902L;
    
    private XAction action = null;
	private Element element = null;

 	/**
 	 * Constructs the action without a XAction, this allows for reuse. 
 	 */
 	public ExchangerAction() {}

 	/**
 	 * Constructs the action for the XAction. 
	 *
	 * @param the XAction implementation.
 	 */
	public ExchangerAction( XAction action) {
		setAction( action);
	}
	
 	/**
 	 * Constructs the action for the XAction. 
 	 *
 	 * @param the XAction implementation.
 	 * @param the element.
 	 */
 	public ExchangerAction( XAction action, Element element) {
 		setAction( action);
		setElement( element);
 	}

 	/**
 	 * Sets the action for this wrapper.
	 *
	 * @param the XAction implementation.
 	 */	
 	public void setAction( XAction action) {
		this.action = action;
		
		putValue( NAME, action.getName());
	 	putValue( SMALL_ICON, action.getIcon());
	 	putValue( SHORT_DESCRIPTION, action.getDescription());
 	}

 	/**
 	 * Sets the element for this action.
 	 *
 	 * @param the element.
 	 */	
 	public void setElement( Element element) {
 		this.element = element;
		setEnabled( action.isEnabled( element));
 	}

 	/**
 	 * The implementation of action, called after a user action.
 	 *
 	 * @param the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
		action.execute( element);
 	}
} 
