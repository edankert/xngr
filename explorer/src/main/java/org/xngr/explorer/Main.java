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
import javax.xml.namespace.QName;
import javax.xml.xpath.XPathExpression;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.util.tracker.ServiceTracker;
import org.w3c.dom.Node;
import org.xngr.Service;
import org.xngr.explorer.dialog.Splash;
import org.xngr.registry.ServiceManager;

/**
 * The main class, used to start the browser application.
 *
 * @version	$Revision: 1.8 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Main implements BundleActivator {
	
	private Explorer explorer = null;
	private ServiceManager serviceManager = null;
	private BundleContext context = null;

	public void init() {
		if (context != null) {
			serviceManager = new ServiceManager(context);
		} else {
			serviceManager = new ServiceManager();
		}
	
		explorer = new Explorer(serviceManager);

		// Start the splash screen...
		Splash splash = new Splash(explorer, ExchangerIdentity.getIdentity(), new ImageIcon(getClass().getResource("/org/xngr/explorer/icons/Icon32x32.gif")));
		splash.setForeground(new Color( 51, 102, 153));
		splash.setBackground(new Color( 255, 255, 255));
		splash.setSize(350, 200);

		splash.start();

		splash.showStatus("Loading documents...", 90);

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
	}
	
	public static void main( String[] args) throws Exception {
		Main main = new Main();
		main.init();
		
		main.serviceManager.add(new ServiceImpl());
	}

	public void start(BundleContext context) throws Exception {
		System.out.println("bundle started");
		this.context = context;

		init();
		
		ServiceTracker tracker = new ServiceTracker(context, Service.class.getName(), serviceManager);
		tracker.open();	
	}

	public void stop(BundleContext context) throws Exception {
		System.out.println("bundle stopped");
		finish();
	}
	
	private static class ServiceImpl implements Service {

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
			// TODO Auto-generated method stub
		}

		public QName getRootElementName() {
			return null;
		}

		public XPathExpression getXPathExpression() {
			return null;
		}
	}

} 
