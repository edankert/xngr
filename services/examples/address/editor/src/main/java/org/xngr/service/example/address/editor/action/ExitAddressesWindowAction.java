/*
 * $Id: ExitAddressesWindowAction.java,v 1.1.1.1 2002/02/16 16:08:57 edankert Exp $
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
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;

import javax.swing.AbstractAction;
import javax.swing.JFrame;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Element;

/**
 * An action that handles the an exit from the address window and saves the
 * addresses.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:57 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class ExitAddressesWindowAction extends AbstractAction {
	private static final long serialVersionUID = -4159698389609522978L;

	private Element parent = null;
	private JFrame frame = null;

	/**
	 * Constructs an action that exits the address window.
	 * 
	 * @param frame
	 *            the parent frame.
	 * @param parent
	 *            the parent element for the address.
	 */
	public ExitAddressesWindowAction(JFrame frame, Element parent) {
		super("Exit");

		this.frame = frame;
		this.parent = parent;
	}

	/**
	 * The implementation of the remove address action, called after a user
	 * action.
	 * 
	 * @param the
	 *            action event.
	 */
	public void actionPerformed(ActionEvent e) {
		URI uri = null;

		try {
			uri = new URI(parent.getOwnerDocument().getBaseURI());
		} catch (URISyntaxException use) {
			use.printStackTrace();
		}
		
		if (uri != null && "file".equals(uri.getScheme())) {
			try {
				TransformerFactory factory = TransformerFactory.newInstance(); 
				Transformer transformer = factory.newTransformer(); 
				Result result = new StreamResult(new File(uri.getPath())); 
				Source source = new DOMSource(parent.getOwnerDocument()); 
				transformer.transform(source, result);
			} catch (TransformerException ex) {
				ex.printStackTrace();
			}
		}
		
		frame.dispose();
	}
}