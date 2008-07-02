/*
 * $Id: DocumentListener.java,v 1.3 2002/10/22 14:13:11 edankert Exp $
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

import java.util.EventListener;

import org.xngr.explorer.ExchangerDocument;

/**
 * Allows for listening to DocumentManager events.
 *
 * @version	$Revision: 1.3 $, $Date: 2002/10/22 14:13:11 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface DocumentListener extends EventListener {
	/** 
	 * Called when a document has been added.
	 *
	 * @param document the added document.
	 */
	public void documentAdded( ExchangerDocument document);
	
	/** 
	 * Called when a document has been removed.
	 *
	 * @param document the removed document.
	 */
	public void documentRemoved( ExchangerDocument document);

	/** 
	 * Called when a document has been changed.
	 *
	 * @param document the changed document.
	 */
//	public void documentChanged( ExchangerDocument document);
} 
