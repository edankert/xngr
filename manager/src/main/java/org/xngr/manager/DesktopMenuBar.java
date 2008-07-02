/*
 * $Id: DesktopMenuBar.java,v 1.8 2007/06/28 13:14:21 edankert Exp $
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

package org.xngr.manager;

import java.awt.Font;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;

import org.xngr.manager.service.AddServiceAction;
import org.xngr.manager.service.DeleteServiceAction;
import org.xngr.manager.service.ServicePropertiesAction;
import org.xngr.manager.ui.CheckForUpdateAction;
import org.xngr.manager.ui.HelpAction;
import org.xngr.manager.ui.ShowAboutDialogAction;

/**
 * The desktop menu bar displays the menu items for the
 * selected service and displays the general view and 
 * close/exit menu items.
 *
 * @version	$Revision: 1.8 $, $Date: 2007/06/28 13:14:21 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DesktopMenuBar extends JMenuBar {
	private static final long serialVersionUID = 8998360177826220758L;
    private static final boolean DEBUG = false;
	private Desktop desktop = null;

	private JMenu fileMenu = null;

	private JMenuItem defaultMenuItem = null;

	/**
	 * Constructor for the desktop menu bar.
	 *
	 * @param desktop the desktop frame.
	 * @param properties the configuration properties.
	 * @param manager the service manager.
	 */
	public DesktopMenuBar( Desktop desktop, AddServiceAction addServiceAction, DeleteServiceAction deleteServiceAction, ServicePropertiesAction servicePropertiesAction) {
		if (DEBUG) System.out.println( "DesktopMenuBar()");
		
		this.desktop = desktop;

		add(createFileMenu( addServiceAction, deleteServiceAction, servicePropertiesAction));
		add(createHelpMenu());
	}
	
	/*
	 * Creates the help menu for the desktop.
	 */
	private JMenu createHelpMenu() {
		JMenu help = new JMenu( "Help");
		help.setMnemonic( 'H');
		
		DesktopHelpAction action = new DesktopHelpAction();
		JMenuItem helpItem = new JMenuItem( action);
		helpItem.setAccelerator( (KeyStroke)action.getValue( HelpAction.ACCELERATOR_KEY));
		help.add( helpItem);

		help.add( new HelpAction());
		help.addSeparator();
		help.add( new CheckForUpdateAction( desktop));
		help.add( new ShowAboutDialogAction( desktop));
		
		return help;
	}

	/*
	 * Creates the file menu for the desktop.
	 */
	private JMenu createFileMenu( AddServiceAction addServiceAction, DeleteServiceAction deleteServiceAction, ServicePropertiesAction servicePropertiesAction) {
		fileMenu = new JMenu( "File");
		fileMenu.setMnemonic( 'F');
		
		defaultMenuItem = new JMenuItem( servicePropertiesAction);
		defaultMenuItem.setFont( defaultMenuItem.getFont().deriveFont( Font.BOLD));
		fileMenu.add( defaultMenuItem);

		JMenuItem deleteItem = new JMenuItem( deleteServiceAction);
		deleteItem.setAccelerator( (KeyStroke)deleteServiceAction.getValue(DeleteServiceAction.ACCELERATOR_KEY));

		fileMenu.add( deleteItem);
		fileMenu.addSeparator();

		JMenuItem addItem = new JMenuItem( addServiceAction);
		addItem.setAccelerator( (KeyStroke)addServiceAction.getValue(AddServiceAction.ACCELERATOR_KEY));

		fileMenu.add( addItem);
		fileMenu.addSeparator();
		fileMenu.add( new CloseDesktopAction( desktop));

		return fileMenu;
	}
} 
