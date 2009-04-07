/*
 * $Id: AddAddressAction.java,v 1.1.1.1 2002/02/16 16:08:56 edankert Exp $
 *
 * Copyright (c) 2002, Edwin Dankert, All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without 
 * modification, are permitted provided that the following conditions are met:
 * * Redistributions of source code must retain the above copyright notice, 
 *	 this list of conditions and the following disclaimer.
 * * Redistributions in binary form must reproduce the above copyright 
 * 	 notice, this list of conditions and the following disclaimer in the 
 *	 documentation and/or other materials provided with the distribution. 
 * * Neither the name of 'Edwin Dankert' nor the names of its contributors 
 *	 may  be used to endorse or promote products derived from this software 
 *	 without specific prior written permission. 
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" 
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE 
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE 
 * ARE DISCLAIMED. IN NO EVENT SHALL THE REGENTS OR CONTRIBUTORS BE LIABLE FOR 
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL 
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR 
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER 
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, 
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE 
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.xngr.service.example.address.editor.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JFrame;

import org.w3c.dom.Element;
import org.xngr.service.example.address.editor.AddressEditorDialog;
import org.xngr.service.example.address.editor.AddressFactory;
import org.xngr.service.example.address.editor.AddressTableModel;

/**
 * An action that handles adding addresses.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:56 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class AddAddressAction extends AbstractAction {
	private static final long serialVersionUID = -5987575865009320715L;

	private AddressEditorDialog editor = null;
	private AddressTableModel tableModel = null;
	private Element parent = null;
	private JFrame frame = null;

	/**
	 * Constructs an action that can add an address.
	 * 
	 * @param the
	 *            parent frame.
	 * @param the
	 *            table model.
	 * @param the
	 *            parent element.
	 */
	public AddAddressAction(JFrame frame, AddressTableModel tableModel, Element parent) {
		super("Add Address");

		editor = new AddressEditorDialog(frame);

		this.tableModel = tableModel;
		this.parent = parent;
		this.frame = frame;
	}

	/**
	 * The implementation of the add address action, called after a user action.
	 * 
	 * @param the
	 *            action event.
	 */
	public void actionPerformed(ActionEvent e) {
		Element address = AddressFactory.createAddress(parent.getOwnerDocument());

		editor.setLocationRelativeTo(frame);
		editor.setElement(address);
		editor.setVisible(true);

		if (!editor.isCancelled()) {
			parent.appendChild(address);

			// Refresh the table...
			tableModel.setAddresses(parent.getElementsByTagName("address"));
		}
	}
}