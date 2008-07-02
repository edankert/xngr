/*
 * $Id: MenuFactory.java,v 1.6 2007/06/28 13:14:23 edankert Exp $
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

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.List;

import javax.swing.Action;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;

import org.w3c.dom.Element;
import org.xngr.XAction;
import org.xngr.explorer.document.AddCategoryAction;
import org.xngr.explorer.document.AddDocumentAction;
import org.xngr.explorer.document.AddRemoteDocumentAction;
import org.xngr.explorer.document.CreateDocumentAction;
import org.xngr.explorer.document.DeleteCategoryAction;
import org.xngr.explorer.document.DeleteDocumentAction;
import org.xngr.explorer.document.DocumentCategory;
import org.xngr.explorer.document.DocumentPropertiesAction;
import org.xngr.explorer.document.ElementPropertiesAction;
import org.xngr.explorer.document.MoveDocumentAction;
import org.xngr.explorer.document.OpenElementAction;
import org.xngr.explorer.document.OpenElementWithAction;
import org.xngr.explorer.document.RefreshDocumentAction;
import org.xngr.explorer.document.RenameCategoryAction;
import org.xngr.explorer.properties.ConfigurationProperties;
import org.xngr.explorer.ui.CheckForUpdateAction;
import org.xngr.explorer.ui.ShowAboutDialogAction;
import org.xngr.registry.ElementTypeHandler;
import org.xngr.registry.ExchangerAction;
import org.xngr.registry.ExchangerService;

/**
 * Creates and handles the element menu items and actions.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class MenuFactory {
	private static OpenElementAction openAction = null;
	private static ElementPropertiesAction elementPropertiesAction = null;

	private static RefreshDocumentAction refreshDocumentAction = null;
	private static DeleteDocumentAction deleteDocumentAction = null;
	private static DocumentPropertiesAction documentPropertiesAction = null;

	private static RenameCategoryAction renameCategoryAction = null;
	private static AddCategoryAction addCategoryAction = null;
	private static DeleteCategoryAction deleteCategoryAction = null;
	private static AddDocumentAction addDocumentAction = null;
	private static MoveDocumentAction moveDocumentAction = null;
	private static AddRemoteDocumentAction addRemoteDocumentAction = null;
	private static CreateDocumentAction createDocumentAction = null;

	private static ExplorerHelpAction explorerHelpAction = null;
	private static ShowAboutDialogAction showAboutDialogAction = null;
	private static CheckForUpdateAction checkForUpdateAction = null;

	private static SelectFontAction selectFontAction = null;

	/**
	 * Initialises the actions.
	 *
	 * @param explorer the parent explorer frame.
	 * @param properties the Configuration properties.
	 */
	public static void init(Explorer explorer, ConfigurationProperties properties) {
		elementPropertiesAction 	= new ElementPropertiesAction( explorer);
		openAction 					= new OpenElementAction();

		refreshDocumentAction 		= new RefreshDocumentAction( explorer);
		deleteDocumentAction 		= new DeleteDocumentAction( explorer);
		documentPropertiesAction 	= new DocumentPropertiesAction( explorer);
		
		renameCategoryAction 		= new RenameCategoryAction( explorer);
		addCategoryAction 			= new AddCategoryAction( explorer);
		deleteCategoryAction 		= new DeleteCategoryAction( explorer);
		addDocumentAction 			= new AddDocumentAction( explorer);
		moveDocumentAction 			= new MoveDocumentAction( explorer);
		createDocumentAction 		= new CreateDocumentAction( explorer);

		addRemoteDocumentAction 	= new AddRemoteDocumentAction( explorer);
		
		explorerHelpAction = new ExplorerHelpAction();
		showAboutDialogAction = new ShowAboutDialogAction( explorer);
		checkForUpdateAction = new CheckForUpdateAction( explorer);

		selectFontAction = new SelectFontAction( explorer);

		// >>> Keymap...
		explorer.getDocumentsPanel().getActionMap().put( "deleteDocumentAction", deleteDocumentAction);
		InputMap input = explorer.getDocumentsPanel().getInputMap( JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
		input.put( (KeyStroke)deleteDocumentAction.getValue( DeleteDocumentAction.ACCELERATOR_KEY), "deleteDocumentAction");

		explorer.getCategoriesPanel().getActionMap().put( "deleteCategoryAction", deleteCategoryAction);
		input = explorer.getCategoriesPanel().getInputMap( JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
		input.put( (KeyStroke)deleteCategoryAction.getValue( DeleteCategoryAction.ACCELERATOR_KEY), "deleteCategoryAction");
	}
	
	/**
	 * Fills a popupmenu with all element specific actions.
	 *
	 * @param menu the popup menu.
	 * @param node the element node.
	 */
	public static void setSelectedCategory( DocumentCategory category) {
		deleteDocumentAction.setCategory( category);
		renameCategoryAction.setCategory( category);
		deleteCategoryAction.setCategory( category);
		addCategoryAction.setCategory( category);
		addDocumentAction.setCategory( category);
		moveDocumentAction.setCategory( category);
		addRemoteDocumentAction.setCategory( category);
		createDocumentAction.setCategory( category);
	}

	/**
	 * Fills a popupmenu with all element specific actions.
	 *
	 * @param menu the popup menu.
	 * @param node the element node.
	 */
	public static void setSelectedDocument( ExchangerDocument document) {
		refreshDocumentAction.setDocument( document);
		deleteDocumentAction.setDocument( document);
		moveDocumentAction.setDocument( document);
		documentPropertiesAction.setDocument( document);
	}

	/**
	 * Fills a popupmenu with all element specific actions.
	 *
	 * @param menu the popup menu.
	 * @param node the element node.
	 */
	public static void setSelectedElement(ElementNode node) {
		ElementTypeHandler handler = null;
		Element element = null;

		if (node != null) {
			handler = node.getHandler();
			element = node.getElement();
		}

		openAction.setProperties( handler, element);
	}

	/**
	 * Fills a popupmenu with all element specific actions.
	 *
	 * @param menu the popup menu.
	 * @param node the element node.
	 */
	public static void fillElementPopup( JPopupMenu menu, ElementNode node) {
		ElementTypeHandler handler = node.getHandler();
		Element element = node.getElement();
		
		menu.add(createOpenMenu( handler, element));
		menu.add(createOpenWithMenu( handler.getServices(), element));
		menu.add(createActionMenu( handler.getActions(), element));
		menu.addSeparator();
		menu.add(createElementPropertiesMenu( handler, element));
	}

	/**
	 * Fills a menu with all element specific actions.
	 *
	 * @param menu the menu.
	 * @param category the selected category.
	 * @param node the element node.
	 */
	public static void fillElementMenu( JMenu menu, DocumentCategory category, ElementNode node) {
		Element element = null;
		ElementTypeHandler handler = null;
		
		if (node != null) {
			handler = node.getHandler();
			element = node.getElement();
		}
		
		menu.add(createOpenMenu(handler, element));
		
		if (handler != null) {
			menu.add(createOpenWithMenu(handler.getServices(), element));
			menu.add(createActionMenu(handler.getActions(), element));
		} else {
			menu.add(createOpenWithMenu(null, element));
			menu.add(createActionMenu(null, element));
		}
		
		menu.addSeparator();
		menu.add(createElementPropertiesMenu(handler, element));

		menu.addSeparator();

//		fillCategoryMenu(menu, category);
	}

	/**
	 * Fills a popupmenu with all document specific actions.
	 *
	 * @param menu the popup menu.
	 * @param category the category for the document.
	 * @param document the selected document.
	 */
	public static void fillDocumentPopup( JPopupMenu menu, DocumentCategory category, ExchangerDocument document) {
		refreshDocumentAction.setDocument( document);
		deleteDocumentAction.setDocument( document);
		deleteDocumentAction.setCategory( category);

		menu.add( refreshDocumentAction);
		menu.add( moveDocumentAction);
		menu.add( deleteDocumentAction);

		menu.addSeparator();
		
		documentPropertiesAction.setDocument( document);
		menu.add( documentPropertiesAction);
	}

	/**
	 * Fills a menu with all document specific actions.
	 *
	 * @param menu the menu.
	 * @param category the category for the document.
	 * @param document the selected document.
	 */
	public static void fillDocumentMenu( JMenu menu, DocumentCategory category, ExchangerDocument document) {
		refreshDocumentAction.setDocument( document);
		deleteDocumentAction.setDocument( document);
		deleteDocumentAction.setCategory( category);

		menu.add( refreshDocumentAction);
		menu.add( moveDocumentAction);
		menu.add( deleteDocumentAction);

		menu.addSeparator();
		
		documentPropertiesAction.setDocument( document);
		menu.add( documentPropertiesAction);

		menu.addSeparator();
		
//		fillCategoryMenu( menu, category);
	}

	/**
	 * Fills a popupmenu with all category specific actions.
	 *
	 * @param menu the popup menu.
	 * @param category the selected category.
	 */
	public static void fillCategoryPopup( JPopupMenu menu, DocumentCategory category) {
//		renameCategoryAction.setCategory( category);
		deleteCategoryAction.setCategory( category);
//		addCategoryAction.setCategory( category);
		addDocumentAction.setCategory( category);
		addRemoteDocumentAction.setCategory( category);
		createDocumentAction.setCategory( category);

		menu.add( createDefaultMenu( renameCategoryAction));
		menu.add( addCategoryAction);
		menu.add( deleteCategoryAction);
		menu.addSeparator();
		menu.add( createDocumentAction);
		menu.add( addDocumentAction);
		menu.add( addRemoteDocumentAction);
	}

	/**
	 * Fills a toolbar with all actions.
	 *
	 * @param toolbar the tool bar.
	 */
	public static void fillToolBar( JToolBar toolbar) {
		toolbar.add( addCategoryAction);
		toolbar.add( deleteCategoryAction);
		toolbar.add( renameCategoryAction);
		toolbar.addSeparator();
		toolbar.add( createDocumentAction);
		toolbar.add( addDocumentAction);
		toolbar.add( addRemoteDocumentAction);
		toolbar.addSeparator();
		toolbar.add( deleteDocumentAction);
		toolbar.add( moveDocumentAction);
		toolbar.add( refreshDocumentAction);
		toolbar.add( documentPropertiesAction);
		toolbar.addSeparator();
		toolbar.add( openAction);
		toolbar.addSeparator();
		toolbar.add( explorerHelpAction);
		toolbar.add( checkForUpdateAction);
		toolbar.add( showAboutDialogAction);
	}

	/**
	 * Fills a menu with all category specific actions.
	 *
	 * @param menu the menu.
	 * @param category the selected category.
	 */
	public static void fillCategoryMenu( JMenu menu, DocumentCategory category) {
//		renameCategoryAction.setCategory( category);
//		addCategoryAction.setCategory( category);
		deleteCategoryAction.setCategory( category);
		addRemoteDocumentAction.setCategory( category);
		addDocumentAction.setCategory( category);
		createDocumentAction.setCategory( category);

		menu.add( createDocumentAction);
		menu.add( addDocumentAction);
		menu.add( addRemoteDocumentAction);
		menu.addSeparator();
		menu.add( renameCategoryAction);
		menu.add( addCategoryAction);
		menu.add( deleteCategoryAction);
	}

	/**
	 * Performs the default action on the element.
	 *
	 * @param node the element node.
	 */
	public static void performDefaultElementAction( ElementNode node) {
		openAction.setProperties( node.getHandler(), node.getElement());
		openAction.actionPerformed( new ActionEvent( node, 0, "Double Clicked"));
	}

	/**
	 * Performs the default action on the document.
	 *
	 * @param document the exchanger node.
	 */
	public static void performDefaultDocumentAction( ExchangerDocument document) {
	}

	/**
	 * Performs the default action on the category.
	 *
	 * @param category the selected category.
	 */
	public static void performDefaultCategoryAction( DocumentCategory category) {}

	private static JMenuItem createOpenMenu( ElementTypeHandler handler, Element element) {
		openAction.setProperties( handler, element);
		
		return createDefaultMenu( openAction);
	}

	private static JMenuItem createElementPropertiesMenu(ElementTypeHandler handler, Element element) {
		elementPropertiesAction.setProperties( handler, element);
		
		return new JMenuItem( elementPropertiesAction);
	}

	private static JMenuItem createOpenWithMenu(List<ExchangerService> services, Element element) {
		JMenu menu = new JMenu( "Open with");

		if ( services != null && services.size() > 0) {

			for ( int i = 0; i < services.size(); i++) {
				// ED: Cache the actions and the menu items!
				JMenuItem item = new JMenuItem( new OpenElementWithAction(services.get(i), element ));
				menu.add( item);
			}
		} else {
			menu.setEnabled( false);
		}

		return menu;
	}

	private static JMenuItem createActionMenu(List<XAction> actions, Element element) {
		JMenu menu = new JMenu( "Action");

		if ( actions != null && actions.size() > 0) {
		
			for ( int i = 0; i < actions.size(); i++) {
				// ED: Cache the actions and the menu items!
				JMenuItem item = new JMenuItem( new ExchangerAction(actions.get(i), element));
				menu.add( item);
			}
		} else {
			menu.setEnabled( false);
		}

		return menu;
	}
	
	private static JMenuItem createDefaultMenu( Action action) {
		JMenuItem menu = new JMenuItem( action);
		menu.setFont( menu.getFont().deriveFont( Font.BOLD));
	
		return menu;
	}
	
	public static SelectFontAction getSelectFontAction() {
		return selectFontAction;
	}
} 
