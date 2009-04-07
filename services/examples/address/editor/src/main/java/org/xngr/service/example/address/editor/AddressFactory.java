/*
 * $Id: AddressFactory.java,v 1.1.1.1 2002/02/16 16:08:44 edankert Exp $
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

package org.xngr.service.example.address.editor;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * The address factory creates new, empty address elements.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:44 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class AddressFactory {
	/**
	 * Creates the address element and all its sub-elements.
	 * 
	 * @return the empty and newly created address element.
	 */
	public static Element createAddress(Document document) {
		Element element = create(document, "address");

		element.appendChild(create(document, "firstname"));
		element.appendChild(create(document, "lastname"));
		element.appendChild(create(document, "street"));
		element.appendChild(create(document, "city"));
		element.appendChild(create(document, "zip"));
		element.appendChild(create(document, "country"));

		element.appendChild(create(document, "email"));
		element.appendChild(create(document, "phone"));
		element.appendChild(create(document, "mobile"));
		element.appendChild(create(document, "fax"));

		return element;
	}

	// Help method for creating an element with a specific name.
	private static Element create(Document document, String name) {
		return document.createElementNS("urn:xngr.org:example.address.v01", name);
	}
}
