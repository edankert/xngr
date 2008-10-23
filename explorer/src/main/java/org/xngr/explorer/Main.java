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

import java.awt.Color;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.ImageIcon;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.util.tracker.ServiceTracker;
import org.xngr.XService;
import org.xngr.explorer.document.DocumentCategory;
import org.xngr.explorer.properties.ConfigurationProperties;
import org.xngr.registry.ServiceManager;

/**
 * The main class, used to start the browser application.
 *
 * @version	$Revision: 1.8 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Main implements BundleActivator {
	
	private Explorer explorer = null;
	private ConfigurationProperties properties = null;
	private DocumentCategory documentCategory = null;
	private ServiceManager serviceManager = null;
	private BundleContext context = null;

	public void init() {
		properties			= new ConfigurationProperties();
		documentCategory 	= new DocumentCategory( null, properties.getRootCategory());
		serviceManager		= new ServiceManager(context);
	
		explorer = new Explorer( serviceManager, documentCategory, properties.getExplorer());

		// Start the splash screen...
		Splash splash = new Splash( explorer, ExchangerIdentity.getIdentity(), new ImageIcon(getClass().getResource("/org/xngr/explorer/icons/Icon32x32.gif")));
		splash.setForeground( new Color( 51, 102, 153));
		splash.setBackground( new Color( 255, 255, 255));
		splash.setSize( 350, 200);

		splash.start();

		splash.showStatus( "Loading documents...", 90);

		// Create main applications, desktop, explorer and process manager...
		new ExplorerController(explorer, serviceManager, properties);

		explorer.addWindowListener( new WindowAdapter() {
			public void windowClosing( WindowEvent e) {
				finish();
			}
		});
		
		explorer.setVisible( true);
		
		splash.showStatus( "Finished.", 100);
		splash.stop( 3000);
	}

	private void finish() {
		explorer.close();

		serviceManager.close();
		properties.save();
	}
	
	public static void main( String[] args) throws Exception {
		Main main = new Main();
		main.init();
	}

	public void start(BundleContext context) throws Exception {
		System.out.println("bundle started");
		this.context = context;

		init();
		
		ServiceTracker tracker = new ServiceTracker(context, XService.class.getName(), serviceManager);
		tracker.open();	
	}

	public void stop(BundleContext context) throws Exception {
		System.out.println("bundle stopped");
		finish();
	}
} 
