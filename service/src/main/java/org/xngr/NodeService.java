/*
 * $Id$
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
import java.util.Map;

import javax.swing.Icon;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPathExpression;

import org.w3c.dom.Node;

/**
 * The representation of a service which is associated with a DOM node.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface NodeService extends Service {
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

	/**
	 * The icon is normally used to identify the object type and state.
	 * 
	 * @param object
	 *            the object to return the icon for. Note: the provided object
	 *            should not be modified.
	 * 
	 * @return the icon for the object.
	 */
	public Icon getIcon(Node node);

	/**
	 * The name is normally used to (uniquely) identify the object in a view.
	 * 
	 * @param object
	 *            the object to return the name for. Note: the provided object
	 *            should not be modified.
	 * 
	 * @return the name for the object.
	 */
	public String getName(Node node);

	/**
	 * The description is normally used to provide more information for the
	 * object or the nature of the object, this information is generally not
	 * readily available but will appear after a user-action, like moving the
	 * mouse over a representation of the object, for instance as a tool-tip
	 * 
	 * @param object
	 *            the object to return the description for. Note: the provided
	 *            object should not be modified.
	 * 
	 * @return the description for the object.
	 */
	public String getDescription(Node node);

	/**
	 * Opens a process using the object provided. Only objects which have been
	 * filtered using the filtering methods are passed onto this method. It is
	 * recommended to 'open' all services initially in a new thread.
	 * 
	 * @param object
	 *            the object to be opened.
	 * @param arguments
	 *            a list of arguments name/value pairs which can provide extra
	 *            information for the service.
	 */
	public void open(Node node, Map<String, String> arguments);

	/**
	 * Return a XPath expression which associates the Service with the specific
	 * XML Node(s). This method is allowed to return null, in which case the
	 * service is associated with every node found using other service's
	 * XPathExpressions for any XML Document with a root-element-name that
	 * matches the values returned by the getRootElementNames method.
	 * 
	 * Note: the return-type for the XPath Expression is always considered to be
	 * of type XPathConstants.NODESET.
	 * 
	 * @return an XPath expression.
	 */
	XPathExpression getXPathExpression();
}
