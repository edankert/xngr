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
 * The Original Code is eXchaNGeR browser code. (org.xngr.browser.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.explorer.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import org.bounce.image.ImageUtilities;
import org.xngr.DirectoryService;
import org.xngr.DocumentService;
import org.xngr.FileService;
import org.xngr.NodeService;
import org.xngr.Service;
import org.xngr.context.DirectoryContext;
import org.xngr.context.DocumentContext;
import org.xngr.context.FileContext;
import org.xngr.context.NodeContext;
import org.xngr.context.ServiceContext;

/**
 * The wrapper that transforms an XAction into a real swing action.
 *
 * @version	$Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceAction extends AbstractAction {
	private static final long serialVersionUID = -6798337236560792902L;
    
    protected Service service = null;
    protected ServiceContext context = null;

 	protected ServiceAction(String name) {
 		super(name);
 	}

    /**
 	 * Constructs the action for the XAction. 
 	 *
 	 * @param the XAction implementation.
 	 * @param the element.
 	 */
 	private ServiceAction(ServiceContext context, Service service) {
 		this.context = context;
		this.service = service;
		
		putValue(NAME, service.getName());
	 	putValue(SMALL_ICON, ImageUtilities.resize(service.getIcon(), -1, 16));
	 	putValue(SHORT_DESCRIPTION, service.getDescription());
 	}

 	public ServiceAction(DocumentContext context, DocumentService service) {
 		this((ServiceContext)context, (Service)service);
 	}

 	public ServiceAction(DocumentContext context, FileService service) {
 		this((ServiceContext)context, (Service)service);
 	}

 	public ServiceAction(NodeContext context, NodeService service) {
 		this((ServiceContext)context, (Service)service);
 	}

 	public ServiceAction(FileContext context, FileService service) {
 		this((ServiceContext)context, (Service)service);
 	}

 	public ServiceAction(DirectoryContext context, DirectoryService service) {
 		this((ServiceContext)context, (Service)service);
 	}

 	/**
 	 * The implementation of action, called after a user action.
 	 *
 	 * @param the action event.
 	 */
 	public void actionPerformed(ActionEvent e) {
 		if (isEnabled()) {
 			Runnable runner = new Runnable() {
				public void run() {
			 		if (context instanceof DocumentContext) {
			 			if (service instanceof FileService) {
			 				((DocumentContext)context).open((FileService)service);
			 			} else {
			 				((DocumentContext)context).open((DocumentService)service);
			 			}
			 		} else if (context instanceof NodeContext) {
			 	 		((NodeContext)context).open((NodeService)service);
			 		} else if (context instanceof FileContext) {
			 	 		((FileContext)context).open((FileService)service);
			 		} else if (context instanceof DirectoryContext) {
			 	 		((DirectoryContext)context).open((DirectoryService)service);
			 		}
				}
			};

			Thread thread = new Thread(runner);
	 		thread.start();
 		}
 	}
} 
