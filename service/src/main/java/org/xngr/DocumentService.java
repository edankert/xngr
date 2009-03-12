/*
 * $Id: XService.java,v 1.7 2007/06/28 19:51:56 edankert Exp $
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
 * The Original Code is eXchaNGeR code. (org.xngr.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr;

import javax.swing.ImageIcon;
import javax.xml.namespace.QName;

import org.w3c.dom.Document;

/**
 * The representation of a service which is associated with a DOM document.
 * 
 * @version $Revision: 1.7 $, $Date: 2007/06/28 19:51:56 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface DocumentService extends Service {

	/**
	 * Return the document root element name, this is used to quickly identify
	 * XML documents which can be used as input for this service, this method is
	 * allowed to return null, in which case the service/action is not
	 * associated with an element but with all XML documents.
	 * 
	 * Note: only the namespace-URI and local name of the QName are used for
	 * comparison, the prefix is always ignored.
	 * 
	 * @return the document root element name.
	 */
	QName getRootElementName();

	/**
	 * @return the icon for the service.
	 */
	public ImageIcon getIcon();

	/**
	 * @return the description for the service.
	 */
	public String getDescription();

	/**
	 * Opens a process using a DOM document. Only documents that have the
	 * correct root element name will be passed onto this method. This document is
	 * guaranteed to be a newly created 'once-off' document and can be changed by
	 * the process.
	 * 
	 * @param document
	 *            the document to open the process with, this document is a newly
	 *            created document and can be changed.
	 */
	public void open(Document document);
}
