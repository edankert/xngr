/*
 * $Id: Viewer.java,v 1.11 2007/06/28 13:14:23 edankert Exp $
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
package org.xngr.service.viewer;

import java.util.Hashtable;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.xngr.DocumentService;
import org.xngr.NodeService;

/**
 * The activator for the viewer, registrates the services.
 * 
 * @version $Revision: 1.11 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Activator implements BundleActivator {

	@Override
	public void start(BundleContext context) throws Exception {
		System.out.println(context.getBundle().getHeaders().get(org.osgi.framework.Constants.BUNDLE_NAME) + " starting...");

		DocumentService service = new ViewerDocumentService();
		context.registerService(DocumentService.class.getName(), service, new Hashtable<Object, Object>());
		
		NodeService nodeService = new ViewerNodeService();
		context.registerService(NodeService.class.getName(), nodeService, new Hashtable<Object, Object>());
		
		System.out.println("Service registered: Viewer Service");
	}

	@Override
	public void stop(BundleContext arg0) throws Exception {
	}
}
