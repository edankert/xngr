/*
 * $Id: DocumentEvent.java,v 1.3 2007/06/28 13:14:19 edankert Exp $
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

import java.util.EventObject;

import org.xngr.explorer.ExchangerDocument;

/**
 * A DocumentManager event that will be fired when a document 
 * in the document manager has been added/removed or changed.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentEvent extends EventObject {
	private static final long serialVersionUID = 4130903917678880598L;
    
    private ExchangerDocument document = null;

	/**
	 * Constructs a document event.
	 *
	 * @param the document added/removed or changed.
	 */
	public DocumentEvent( ExchangerDocument document) {
		super( document);

		this.document = document;
	}
	
	/**
	 * Returns the document that has been added/removed or changed.
	 *
	 * @return the documents.
	 */
	public ExchangerDocument getDocument() {
		return document;
	}
} 
