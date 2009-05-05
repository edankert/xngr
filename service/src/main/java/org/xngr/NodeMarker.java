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
import javax.xml.xpath.XPathExpression;

/**
 * Identifies and presents a node in the system.
 * 
 * @version $Revision: 51 $, $Date: 2009-03-24 22:37:03 +0000 (Tue, 24 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface NodeMarker extends Marker, NodePresentation {
	/**
	 * Return the document root element names, since it is deemed too
	 * 'expensive' to execute an XPath for every document these
	 * root-element-names are used to 'quickly' identify the XML documents the
	 * XPathExpression should be executed on, this method is not allowed to
	 * return null.
	 * 
	 * Note: only the namespace-URI and local name of the QName are used for
	 * comparison, the prefix is always ignored.
	 * 
	 * @return the names of the document root element.
	 */
	List<QName> getRootElementNames();

	/**
	 * Return a XPath expression which associates the Service with the specific
	 * XML Node(s). This method is not allowed to return null.
	 * 
	 * Note: the return-type for the XPath Expression is always considered to be
	 * of type XPathConstants.NODESET.
	 * 
	 * @return an XPath expression.
	 */
	XPathExpression getXPathExpression();
}
