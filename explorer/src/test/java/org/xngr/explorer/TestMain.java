/*
 * $Id: Main.java,v 1.8 2007/06/28 13:14:22 edankert Exp $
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

package org.xngr.explorer;

import javax.swing.ImageIcon;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.bounce.xml.NamespaceContextMap;
import org.w3c.dom.Node;
import org.xngr.Service;

/**
 * The main class, used to start the browser application.
 *
 * @version	$Revision: 1.8 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class TestMain {
	
	public static void main( String[] args) throws Exception {
		Main main = new Main();
		main.init();
		
		main.serviceManager.add(new DocumentServiceImpl());
		main.serviceManager.add(new SchemaDocumentServiceImpl());
		main.serviceManager.add(new SchemaElementServiceImpl());
		main.serviceManager.add(new SchemaAttributeServiceImpl());
	}

	private static class DocumentServiceImpl implements Service {

		public boolean close() {
			// TODO Auto-generated method stub
			return false;
		}

		public String getDescription(Node node) {
			return "XML Document Editor";
		}

		public ImageIcon getIcon(Node node) {
			// TODO Auto-generated method stub
			return null;
		}

		public String getIdentifier() {
			return "org.xngr.service.editor.Editor";
		}

		public String getName(Node node) {
			return "Editor";
		}

		public void open(Node node) {
			System.out.println("DocumentServiceImpl.open("+node+")");
		}

		public QName getRootElementName() {
			return null;
		}

		public XPathExpression getXPathExpression() {
			return null;
		}
	}

	private static class SchemaDocumentServiceImpl implements Service {

		public boolean close() {
			// TODO Auto-generated method stub
			return false;
		}

		public String getDescription(Node node) {
			return "Schema Document Viewer";
		}

		public ImageIcon getIcon(Node node) {
			// TODO Auto-generated method stub
			return null;
		}

		public String getIdentifier() {
			return "org.xngr.service.SchemaDocumentViewer";
		}

		public String getName(Node node) {
			return "Schema Document Viewer";
		}

		public void open(Node node) {
			System.out.println("SchemaDocumentServiceImpl.open("+node+")");
		}

		public QName getRootElementName() {
			return new QName("http://www.w3.org/2001/XMLSchema", "schema");
		}

		public XPathExpression getXPathExpression() {
			return null;
		}
	}

	private static class SchemaElementServiceImpl implements Service {

		public boolean close() {
			// TODO Auto-generated method stub
			return false;
		}

		public String getDescription(Node node) {
			return "Schema Element Viewer";
		}

		public ImageIcon getIcon(Node node) {
			// TODO Auto-generated method stub
			return null;
		}

		public String getIdentifier() {
			return "org.xngr.service.SchemaElementViewer";
		}

		public String getName(Node node) {
			Node attribute = node.getAttributes().getNamedItem("name");

			if (attribute != null) {
				return "Element: name = "+attribute.getTextContent();
			}

			attribute = node.getAttributes().getNamedItem("ref");
 			
			return "Element: ref = "+attribute.getTextContent();
		}

		public void open(Node node) {
			System.out.println("SchemaElementServiceImpl.open("+node+")");
		}

		public QName getRootElementName() {
			return new QName("http://www.w3.org/2001/XMLSchema", "schema");
		}

		public XPathExpression getXPathExpression() {
			XPathExpression expression = null;

			XPath path = XPathFactory.newInstance().newXPath();
			
			NamespaceContextMap context = new NamespaceContextMap();
			context.put("xs", "http://www.w3.org/2001/XMLSchema");
			path.setNamespaceContext(context);

			try {
				expression = path.compile("xs:element");
			} catch (XPathExpressionException e) {
				e.printStackTrace();
			}
			
			return expression;
		}
	}

	private static class SchemaAttributeServiceImpl implements Service {

		public boolean close() {
			// TODO Auto-generated method stub
			return false;
		}

		public String getDescription(Node node) {
			return "Schema Attribute Viewer";
		}

		public ImageIcon getIcon(Node node) {
			// TODO Auto-generated method stub
			return null;
		}

		public String getIdentifier() {
			return "org.xngr.service.SchemaAttributeViewer";
		}

		public String getName(Node node) {
			Node attribute = node.getAttributes().getNamedItem("name");

			if (attribute != null) {
				return "Attribute: name = "+attribute.getTextContent();
			}

			attribute = node.getAttributes().getNamedItem("ref");
 			
			return "Attribute: ref = "+attribute.getTextContent();
		}

		public void open(Node node) {
			System.out.println("SchemaAttributeServiceImpl.open("+node+")");
		}

		public QName getRootElementName() {
			return new QName("http://www.w3.org/2001/XMLSchema", "schema");
		}

		public XPathExpression getXPathExpression() {
			XPathExpression expression = null;

			XPath path = XPathFactory.newInstance().newXPath();
			
			NamespaceContextMap context = new NamespaceContextMap();
			context.put("xs", "http://www.w3.org/2001/XMLSchema");
			path.setNamespaceContext(context);

			try {
				expression = path.compile("xs:attribute");
			} catch (XPathExpressionException e) {
				e.printStackTrace();
			}
			
			return expression;
		}
	}
} 
