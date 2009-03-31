/*
 * $Id: ServiceAction.java 38 2009-03-17 21:41:26Z edankert $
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
package org.xngr.explorer.action;

import javax.swing.ImageIcon;

import org.xngr.DirectoryService;
import org.xngr.DocumentService;
import org.xngr.FileService;
import org.xngr.NodeService;
import org.xngr.Service;
import org.xngr.URIService;
import org.xngr.context.DirectoryContext;
import org.xngr.context.DocumentContext;
import org.xngr.context.FileContext;
import org.xngr.context.NodeContext;
import org.xngr.context.ServiceContext;

/**
 * The wrapper that transforms an XAction into a real swing action.
 *
 * @version	$Revision: 38 $, $Date: 2009-03-17 21:41:26 +0000 (Tue, 17 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DefaultAction extends ServiceAction {
	private static final long serialVersionUID = -6798337236560792902L;
    
	/**
 	 * Constructs the action for the XAction. 
 	 *
 	 * @param the XAction implementation.
 	 * @param the element.
 	 */
 	public DefaultAction() {
		super("Open");

		putValue(MNEMONIC_KEY, new Integer('O'));
		putValue(SMALL_ICON, new ImageIcon(getClass().getResource("/org/xngr/explorer/icons/Open16.gif")));
		putValue(SHORT_DESCRIPTION, "Open");

		setEnabled(false);
 	}

	public void setProperties(ServiceContext context, Service service) {
		this.context = context;
		this.service = service;
		
		setEnabled(context != null && service != null);
	}

	public void setProperties(DocumentContext context, DocumentService service) {
		setProperties((ServiceContext)context, (Service)service);
	}

	public void setProperties(NodeContext context, NodeService service) {
		setProperties((ServiceContext)context, (Service)service);
	}

	public void setProperties(FileContext context, FileService service) {
		setProperties((ServiceContext)context, (Service)service);
	}

	public void setProperties(DirectoryContext context, DirectoryService service) {
		setProperties((ServiceContext)context, (Service)service);
	}
	
	/**
	 * Temporary way of getting the default service ...
	 */
	public static NodeService getService(NodeContext context) {
		if (context != null && context.getNodeServices().size() > 0) {
			return context.getNodeServices().get(0);
		}
		
		return null;
	}

	public static URIService getService(DocumentContext context) {
		if (context != null) {
			if (context.getDocumentServices().size() > 0) {
				return context.getDocumentServices().get(0);
			} else if (context.getFileServices().size() > 0) {
				return context.getFileServices().get(0);
			}
		}
		
		return null;
	}

	public static FileService getService(FileContext context) {
		if (context != null && context.getFileServices().size() > 0) {
			return context.getFileServices().get(0);
		}
		
		return null;
	}

	public static DirectoryService getService(DirectoryContext context) {
		if (context != null && context.getDirectoryServices().size() > 0) {
			return context.getDirectoryServices().get(0);
		}
		
		return null;
	}
}