/*
 * $Id: DocumentsPanel.java,v 1.5 2007/06/28 13:14:23 edankert Exp $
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
 * The Original Code is eXchaNGeR Skeleton code. (org.xngr.skeleton.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.registry;

import java.util.ArrayList;
import java.util.List;

import javax.xml.namespace.QName;

import org.xngr.XService;

/**
 * The context for a node object, containing all the services.
 * 
 * @author Edwin
 */
public class DocumentContext {
	private QName name = null;
	private List<XService> services = null;
	
	/**
	 * Create a node-context object with a node.
	 * 
	 * @param node the associated node.
	 */
	public DocumentContext(QName name) {
		this.name = name;
		
		services = new ArrayList<XService>();
	}
	
	/**
	 * @return the associated node.
	 */
	public QName getName() {
		return name;
	}

	/**
	 * @return a live-list of services, modifications to the list will modify the list of services.
	 */
	public List<XService> getServices() {
		return services;
	}
}
