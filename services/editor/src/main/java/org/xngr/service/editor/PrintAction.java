/*
 * $Id: PrintAction.java,v 1.2 2007/06/28 13:14:10 edankert Exp $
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
 * The Initial Developer of the Original Code is Cladonia Ltd.. Portions created 
 * by the Initial Developer are Copyright (C) 2002 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@cladonia.com>
 */
package org.xngr.service.editor;

import java.awt.print.PrinterException;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.InputEvent;

import javax.swing.text.PlainDocument;

import javax.swing.AbstractAction;
import javax.swing.KeyStroke;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 * An action that can be used to print the XML Document.
 *
 * @version	$Revision: 1.2 $, $Date: 2007/06/28 13:14:10 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class PrintAction extends AbstractAction {
 	private static final long serialVersionUID = -3269753681325701132L;
    private static final boolean DEBUG = false;
	private Editor parent = null;
	
 	/**
	 * The constructor for the action which prints the current document.
	 *
	 * @param parent the Editor main class.
	 */
 	public PrintAction( Editor parent) {
		super( "Print");
		
		if (DEBUG) System.out.println( "PrintAction( "+parent+")");
		
		putValue( MNEMONIC_KEY, new Integer( 'P'));
		putValue( ACCELERATOR_KEY, KeyStroke.getKeyStroke( KeyEvent.VK_P, InputEvent.CTRL_MASK, false));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/service/editor/icons/Print16.gif")));
		putValue( SHORT_DESCRIPTION, "Print");
		
		this.parent = parent;
 	}
 	
	/**
	 * The implementation of the print action, called 
	 * after a user action.
	 *
	 * @param event the action event.
	 */
 	public void actionPerformed( ActionEvent event) {
 		if (DEBUG) System.out.println( "PrintAction.actionPerformed( "+event+")");

		TextPrinter printer = TextPrinter.getPrinter();
		
		printer.setFont( parent.getEditor().getFont());
		printer.setPrintHeader( true);
		printer.setPrintLineNumber( false);
		printer.setWrapText( true);

		try {
			printer.print( (PlainDocument)parent.getEditor().getDocument(), parent.getDocument().getDocumentURI(), 2);
		} catch ( PrinterException e) {
			JOptionPane.showMessageDialog( 
									parent, 
			    					"Error printing the Document.",
									"Printing Error",
			    					JOptionPane.ERROR_MESSAGE);
			e.printStackTrace();
		}
 	}
}
