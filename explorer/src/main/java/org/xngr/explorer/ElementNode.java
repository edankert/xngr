/*
 * $Id: ElementNode.java,v 1.4 2007/06/28 13:14:23 edankert Exp $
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
 * The Original Code is eXchaNGeR Core code. (org.xngr.browser.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.explorer;

import java.util.List;

import javax.swing.ImageIcon;

import org.bounce.image.ImageUtilities;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xngr.XService;
import org.xngr.registry.ServiceManager;
import org.xngr.utils.DocumentUtilities;

/**
 * The default node for an element in a document.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ElementNode extends ExplorerNode {
	private static final long serialVersionUID = -3783139821436856654L;

    private Element element = null;
	private List<XService> services = null;
	private XService defaultService = null;
	private ServiceManager manager = null;

	/**
	 * The constructor for the element node.
	 *
	 * @param element the element for the node.
	 * @param handler the handler for the element for the node.
	 */
	public ElementNode(Element element, ServiceManager manager) {
		super(DocumentUtilities.getName(element));
		this.element = element;
		this.manager = manager;
		
		services = manager.getServices(element);
		defaultService = manager.getDefaultService(element);
		
		read(element);
	}
	
	/**
	 * The element represented by this node.
	 *
	 * @return the element.
	 */
	public Element getElement() {
		return element;
	}

	/**
	 * The handler for the element type of this node.
	 *
	 * @return the element handler.
	 */
	public List<XService> getServices() {
		return services;
	}

	/**
	 * The handler for the element type of this node.
	 *
	 * @return the element handler.
	 */
	public XService getDefaultService() {
		return defaultService;
	}

	/**
	 * The name for this node.
	 *
	 * @return the name for the element.
	 */
	public String getName() {
		return getDefaultService().getName( element);
	}

	/**
	 * The description for this node.
	 *
	 * @return the description for the element.
	 */
	public String getDescription() {
		return getDefaultService().getDescription( element);
	}

	/**
	 * Returns the icon that is shown when the node is selected.
	 *
	 * @return the selected icon.
	 */
	public ImageIcon getSelectedIcon() {
		ImageIcon icon = getIcon();

		if ( icon != null) {
			icon = ImageUtilities.createDarkerImage( icon);
		}
		
		return icon;
	}

	/**
	 * The icon for this node.
	 *
	 * @return the icon for the element.
	 */
	public ImageIcon getIcon() {
		return getDefaultService().getIcon( element);
	}
	
	/**
	 * Returns a string version of this node.
	 *
	 * @return the name for the element.
	 */
	public String toString() {
		return getName();
	}
	
	// Parses the document and adds all the elements to the document node.
	private void read(Element parent) {

		NodeList list = parent.getChildNodes();
        
        for (int i = 0; i < list.getLength(); i++) {
            Node node = list.item(i);

            if (node instanceof Element) {
                Element element = (Element)node;

                if (manager.getServices(element).size() > 0) {
                    this.add(new ElementNode(element, manager));
                } else {
                    read(element);
                }
            }
        }
	}
} 
