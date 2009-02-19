/*
 * $Id: ExplorerMenuBar.java,v 1.12 2007/06/28 13:14:23 edankert Exp $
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

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;

import org.xngr.explorer.action.CheckForUpdateAction;
import org.xngr.explorer.action.ExitAction;
import org.xngr.explorer.action.ExplorerHelpAction;
import org.xngr.explorer.action.HelpAction;
import org.xngr.explorer.action.ShowAboutDialogAction;
import org.xngr.registry.ServiceManager;

/**
 * The menu bar for the explorer frame.
 *
 * @version	$Revision: 1.12 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExplorerMenuBar extends JMenuBar {
	private static final long serialVersionUID = 542681665765089851L;

    private static final boolean DEBUG = false;

	private Explorer explorer = null;

	private JMenuItem exitMenuItem = null;

	private JMenu fileMenu = null;

	/**
	 * Constructor for the desktop menu bar.
	 *
	 * @param explorer the parent frame.
	 * @param serviceManager the manager for the services.
	 * @param properties the properties for the xngr application.
	 */
	public ExplorerMenuBar( Explorer explorer, ServiceManager serviceManager) {
		if (DEBUG) System.out.println( "ExplorerMenuBar()");
		
		this.explorer = explorer;

		add( createFileMenu());
		add( createOptionsMenu());
		add( createHelpMenu());
	}
	
	/*
	 * Creates the help menu for the desktop.
	 */
	private JMenu createOptionsMenu() {
		JMenu menu = new JMenu( "Options");
		menu.setMnemonic( 'O');
		menu.add(explorer.getSelectFontAction());
		
		return menu;
	}

	/*
	 * Creates the help menu for the desktop.
	 */
	private JMenu createHelpMenu() {
		JMenu help = new JMenu( "Help");
		help.setMnemonic( 'H');
		
		ExplorerHelpAction helpAction = new ExplorerHelpAction();
		JMenuItem helpItem = new JMenuItem( helpAction);
		helpItem.setAccelerator( (KeyStroke)helpAction.getValue( HelpAction.ACCELERATOR_KEY));
		help.add( helpItem);

		help.add( new HelpAction());
		help.addSeparator();
		help.add( new CheckForUpdateAction( explorer));
		help.add( new ShowAboutDialogAction( explorer));
		
		return help;
	}

	/*
	 * Creates the help menu for the desktop.
	 */
	private JMenu createFileMenu() {
		fileMenu = new JMenu( "File");
		fileMenu.setMnemonic( 'F');
		
		exitMenuItem = new JMenuItem( new ExitAction( explorer));

		fileMenu.addMenuListener( new MenuListener() {
			public void menuDeselected( MenuEvent e) {}
			public void menuCanceled( MenuEvent e) {}
			public void menuSelected( MenuEvent e) {
				buildFileMenu();
			}
		});

		return fileMenu;
	}

	// Builds the file menu with the available information.
	private void buildFileMenu() {
		fileMenu.removeAll();

		// Get the focussed nodes...
//		ExplorerNode node = (ExplorerNode)explorer.getDocumentsPanel().getSelectedNode();
//		FolderNode category = (FolderNode)explorer.getFolderPanel().getSelectedNode();
		
//		if (node instanceof ElementNode) {
//			MenuFactory.fillElementMenu(fileMenu, category.getCategory(), (ElementNode)node);
//			MenuFactory.fillDocumentMenu(fileMenu, category.getCategory(), null);
//			MenuFactory.fillCategoryMenu(fileMenu, category.getCategory());
//
//			fileMenu.addSeparator();
//		} else if (node instanceof DocumentNode) {
//			MenuFactory.fillElementMenu(fileMenu, category.getCategory(), null);
//			MenuFactory.fillDocumentMenu(fileMenu, category.getCategory(), ((DocumentNode)node).getDocument());
//			MenuFactory.fillCategoryMenu(fileMenu, category.getCategory());
//
//			fileMenu.addSeparator();
//		} else {
//			MenuFactory.fillElementMenu(fileMenu, category.getCategory(), null);
//			MenuFactory.fillDocumentMenu(fileMenu, category.getCategory(), null);
//			MenuFactory.fillCategoryMenu(fileMenu, category.getCategory());
//
//			fileMenu.addSeparator();
//		}

		fileMenu.add(exitMenuItem);
	}
} 
