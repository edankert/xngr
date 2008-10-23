/*
 * $Id: XAction.java,v 1.3 2007/06/28 13:14:19 edankert Exp $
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

import javax.xml.namespace.QName;

import javax.xml.xpath.XPathExpression;

/**
 * 
 * 
 * @version $Revision: 1.3 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
interface Filter {
	/**
	 * Return the document root element name, this is used to quickly 
	 * identify XML documents which can potentially be used as input 
	 * for this service, this method is allowed to return null, in 
	 * which case the service/action is not associated with an element 
	 * but with all XML documents, in this case the XPathExpression 
	 * will be ignored.
	 * 
	 * Note: only the namespace-URI and local name of the QName are used 
	 * for comparison, the prefix is always ignored.
	 * 
	 * @return the document root element name.
	 */
	QName getRootElementName();

	/**
	 * Return a XPath expression which associates the Service/Action 
	 * with a specific XML Node(s). A null object can be returned when 
	 * no XPathExpression is associated with the service/action, this 
	 * means that the service/action will be associated with the 
	 * document instead.
	 * 
	 * Note: the return-type for the XPath Expression is always a 
	 * NODE_LIST.
	 * 
	 * @return an XPath expression or null when the service/action is 
	 * not associated with an XML Node.
	 */
	XPathExpression getXPathExpression();
}