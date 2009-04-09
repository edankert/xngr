/*
 * $Id: ServiceAction.java 60 2009-03-26 14:12:52Z edankert $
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
import org.xngr.Action;
import org.xngr.context.DirectoryContext;
import org.xngr.context.DocumentContext;
import org.xngr.context.FileContext;
import org.xngr.context.NodeContext;
import org.xngr.context.ServiceContext;

/**
 * The wrapper that transforms an XAction into a real swing action.
 *
 * @version	$Revision: 60 $, $Date: 2009-03-26 14:12:52 +0000 (Thu, 26 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ActionAction extends AbstractAction {
	private static final long serialVersionUID = -6798337236560792902L;
    
    protected Action action = null;
    protected ServiceContext context = null;

    /**
 	 * Constructs the action for the XAction. 
 	 *
 	 * @param the XAction implementation.
 	 * @param the element.
 	 */
 	public ActionAction(ServiceContext context, Action action) {
 		this.context = context;
		this.action = action;
		
		putValue(NAME, action.getName());
	 	putValue(SMALL_ICON, ImageUtilities.resize(action.getIcon(), -1, 16));
	 	putValue(SHORT_DESCRIPTION, action.getDescription());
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
		 				((DocumentContext)context).open(action);
			 		} else if (context instanceof NodeContext) {
			 	 		((NodeContext)context).open(action);
			 		} else if (context instanceof FileContext) {
			 	 		((FileContext)context).open(action);
			 		} else if (context instanceof DirectoryContext) {
			 	 		((DirectoryContext)context).open(action);
			 		}
				}
			};

			Thread thread = new Thread(runner);
	 		thread.start();
 		}
 	}
} 
