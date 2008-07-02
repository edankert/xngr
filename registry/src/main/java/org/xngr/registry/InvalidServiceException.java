/*
 * $Id: InvalidServiceException.java,v 1.3 2007/06/28 13:14:14 edankert Exp $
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

/**
 * An exception that is thrown to indicates an invalid service.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class InvalidServiceException extends Exception {
	private static final long serialVersionUID = -4243648435636307108L;

    private Exception original = null;
	
	/**
	 * Constructs the exception with a message.
	 *
	 * @param message the message for this exception.
	 */
	public InvalidServiceException( String message) {
		super( message);
	}

	/**
	 * Constructs the exception with a message and the original exception.
	 *
	 * @param message the message for this exception.
	 * @param original the original exception.
	 */
	public InvalidServiceException( String message, Exception original) {
		super( message);
	
		this.original = original;
	}
	
	/**
	 * Gets the original exception.
	 *
	 * @return the original exception.
	 */
	public Exception getOriginal() {
		return original;
	}
} 
