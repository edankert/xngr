/*
 * $Id: Service.java 51 2009-03-24 22:37:03Z edankert $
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

import java.util.List;

import javax.xml.namespace.QName;

/**
 * Identifies and presents a document in the system.
 * 
 * @version $Revision: 51 $, $Date: 2009-03-24 22:37:03 +0000 (Tue, 24 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface DocumentMarker extends URIPresentation {
	/**
	 * Return the document root element name, this is used to quickly identify
	 * XML documents which can potentially have nodes which can be used as input
	 * for this service, this method is allowed to return null in which case
	 * this service is associated with every node found using other service's
	 * XPathExpressions in every XML document. The XPathExpression for this
	 * service is ignored when this method returns null.
	 * 
	 * Note: only the namespace-URI and local name of the QName are used for
	 * comparison, the prefix is always ignored.
	 * 
	 * @return the document root element name.
	 */
	List<QName> getRootElementNames();
}
