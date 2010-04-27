/*
 * $Id: AddressService.java,v 1.1.1.1 2002/02/16 16:08:52 edankert Exp $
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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.SwingUtilities;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.bounce.xml.NamespaceContextMap;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xngr.NodeMarker;
import org.xngr.NodeService;

/**
 * An example service of how a service can be used. This is the start point for
 * the service.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:52 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class AddressService implements NodeService {
	private static final ImageIcon NODE_ICON = new ImageIcon(AddressService.class.getResource("/org/xngr/service/example/address/editor/icons/AddressIcon.gif"));
	private static final ImageIcon SERVICE_ICON = new ImageIcon(AddressService.class.getResource("/org/xngr/service/example/address/editor/icons/AddressEditorIcon.gif"));

	private XPathExpression expression = null;
	private List<NodeMarker> markers = null;
	
	public AddressService() {
		markers = new ArrayList<NodeMarker>();
		markers.add(new AddressNodeMarker());
	}

	@Override
	public List<NodeMarker> getMarkers() {
		return markers;
	}

	/**
	 * This should close all open address windows...
	 * 
	 * @return true when the windows were closed succesfully.
	 */
	public boolean close() {
		System.out.println("Closing the Address service...");
		// Close all open windows...
		return true;
	}


	@Override
	public void open(Node node, Map<String, String> arguments) {
		if (node instanceof Element) {
			run((Element) node);
		}
	}

	private void run(final Element element) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				AddressEditorWindow window = new AddressEditorWindow();
				window.setElement(element);
				window.setVisible(true);
			}
		});
	}

	@Override
	public String getDescription() {
		return "Example editor for addresses";
	}

	@Override
	public Icon getIcon() {
		return SERVICE_ICON;
	}

	@Override
	public String getIdentifier() {
		return "org.xngr.service.example.address.editor.AddressService";
	}

	@Override
	public String getName() {
		return "Address Editor";
	}

	private String getValue(Element parent, String name) {
		String result = "";

		NodeList list = parent.getElementsByTagName(name);
		if (list.getLength() > 0) {
			result = list.item(0).getTextContent();
		}

		return result;
	}
	private class AddressNodeMarker implements NodeMarker {
		public String getIdentifier() {
			return "org.xngr.service.example.address.editor.AddressNodeMarker";
		}
		
		@Override
		public List<QName> getRootElementNames() {
			return Arrays.asList(new QName[] {new QName("urn:xngr.org:example.address.v01", "example-addresses")});
		}

		@Override
		public XPathExpression getXPathExpression() {
			if (expression == null) {
				XPath path = XPathFactory.newInstance().newXPath();

				NamespaceContextMap context = new NamespaceContextMap();
				context.put("addr", "urn:xngr.org:example.address.v01");
				path.setNamespaceContext(context);

				try {
					expression = path.compile("//addr:address");
				} catch (XPathExpressionException e) {
					e.printStackTrace();
				}
			}

			return expression;
		}

		@Override
		public String getDescription(Node node) {
			return "Address Editor";
		}

		@Override
		public Icon getIcon(Node node) {
			return NODE_ICON;
		}

		@Override
		public String getName(Node node) {
			if (node instanceof Element) {
				return getValue((Element) node, "firstname") + " " + getValue((Element) node, "lastname");
			}

			return null;
		}

		@Override
		public Map<String, Object> getProperties(Node node) {
			return null;
		}
	}
	@Override
	public Map<String, Object> getProperties() {
		return null;
	}
}
