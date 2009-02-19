/*
 * $Id: ElementPropertiesAction.java,v 1.4 2007/06/28 13:14:19 edankert Exp $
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
package org.xngr.explorer.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JFrame;

import org.w3c.dom.Element;
import org.xngr.Service;
import org.xngr.explorer.dialog.ElementPropertiesDialog;

/**
 * An action that can be used to show the properties dialog 
 * for an element.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class ElementPropertiesAction extends AbstractAction {
 	private static final long serialVersionUID = 2030705151789450619L;

    private JFrame frame = null;
	
 	private Element element = null;
 	private Service service = null;
	private ElementPropertiesDialog dialog = null;
	
 	/**
 	 * An empty constructor for the action which shows
 	 * the properties dialog for the element.
 	 *
 	 * @param frame the parent frame.
 	 */
 	public ElementPropertiesAction( JFrame frame) {
	 	super( "Properties");

	 	putValue( MNEMONIC_KEY, new Integer( 'P'));
		
		this.frame = frame;
		
		dialog = new ElementPropertiesDialog( frame);
 	}

	/**
	 * Sets the properties for the dialog.
	 *
	 * @param handler the handler for this type of element.
	 * @param element the element to show the properties for.
	 */
	public void setProperties(Service service, Element element) {
		this.service = service;
		this.element = element;
		
		setEnabled(service != null && element != null);
	}

 	/**
 	 * The implementation of the element properties action, called 
 	 * after a user action.
 	 *
 	 * @param the action event.
 	 */
 	public void actionPerformed( ActionEvent e) {
		dialog.setProperties(service, element);
		dialog.setLocationRelativeTo( frame);
		dialog.setVisible( true);
 	}
 }
