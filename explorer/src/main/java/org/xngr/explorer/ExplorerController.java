/*
 * $Id: ExplorerController.java,v 1.11 2007/06/28 13:14:23 edankert Exp $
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
 * The Original Code is eXchaNGeR Core code. (org.xngr.browser.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer.
 * All Rights Reserved.
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.explorer;

import java.awt.Component;
import java.awt.event.MouseEvent;

import javax.swing.JPopupMenu;

import org.xngr.explorer.document.DocumentCategory;
import org.xngr.explorer.properties.ConfigurationProperties;
import org.xngr.registry.ElementTypeListener;
import org.xngr.registry.ServiceManager;

/**
 * The controller for the explorer, allows for addition and removal
 * of documents.
 *
 * @version	$Revision: 1.11 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExplorerController implements ElementTypeListener {
	private JPopupMenu popup = null;
	private DocumentCategory selectedCategory = null;

	private ServiceManager serviceManager = null;
	private Explorer explorer = null;
	private ExplorerMenuBar menubar = null;
	
	/**
	 * Constructs the controller and adds listeners to the document 
	 * manager and the explorer.
	 *
	 * @param explorer the document explorer.
	 * @param desktop the services desktop.
	 * @param category the root document category.
	 * @param manager the service manager.
	 */
	public ExplorerController(Explorer expl, ServiceManager manager, ConfigurationProperties properties) {
		this.serviceManager = manager;
		this.explorer		= expl;
		
		MenuFactory.init(explorer, properties);
		MenuFactory.fillToolBar( explorer.getToolBar());
		
		explorer.getCategoriesPanel().addTreePanelListener( new TreePanelListener() {
			public void popupTriggered( MouseEvent event, ExplorerNode node) {
				ExplorerController.this.popupTriggered( event, node);
			}
		
			public void doubleClicked( MouseEvent event, ExplorerNode node) {}
	
			public void selectionChanged( ExplorerNode node) {
				if ( node != null) {
					selectedCategory = ((CategoryNode)node).getCategory();
//					explorer.setStatus( node.getDescription());
				} else {
					selectedCategory = null;
				}

				explorer.getDocumentsPanel().setCategory( selectedCategory);
				MenuFactory.setSelectedCategory( selectedCategory);
			}
		});
		
		explorer.getDocumentsPanel().addTreePanelListener( new TreePanelListener() {
			public void popupTriggered( MouseEvent event, ExplorerNode node) {
				ExplorerController.this.popupTriggered( event, node);
			}
		
			public void doubleClicked( MouseEvent event, ExplorerNode node) {
				ExplorerController.this.doubleClicked( node);
			}
	
			public void selectionChanged( ExplorerNode node) {
				ExchangerDocument doc = null;
				ElementNode elementNode = null;
				
				if ( node != null ) {
					if ( node instanceof DocumentNode) {
						doc = ((DocumentNode)node).getDocument();
					}
					
					if ( node instanceof ElementNode) {
						elementNode = (ElementNode)node;
					}
				} 

				MenuFactory.setSelectedDocument( doc);
				MenuFactory.setSelectedElement( elementNode);
			}
		});

		serviceManager.addElementTypeListener( this);
		
		popup = new JPopupMenu();
		
		menubar = new ExplorerMenuBar(explorer, serviceManager);

		explorer.setJMenuBar( menubar);
	}
	
	/**
	 * Returns the menu bar for the explorer.
	 *
	 * @return the menu bar.
	 */
	public ExplorerMenuBar getMenubar() {
		return menubar;
	}

// ElementTypeListener implementation!
	public void elementTypeAdded(String name, String namespaceURI) {
		explorer.getDocumentsPanel().setCategory( selectedCategory);
	}

	public void elementTypeRemoved(String name, String namespaceURI) {
		explorer.getDocumentsPanel().setCategory( selectedCategory);
	}

// ExplorerListener Implementation
	public void popupTriggered( MouseEvent event, ExplorerNode node) {
		if ( node != null) {
			popup.removeAll();

			if ( node instanceof ElementNode) {
				MenuFactory.fillElementPopup( popup, (ElementNode)node);
	
			} else if ( node instanceof DocumentNode) {
				MenuFactory.fillDocumentPopup( popup, selectedCategory, ((DocumentNode)node).getDocument());

			} else if ( node instanceof CategoryNode) {
				MenuFactory.fillCategoryPopup( popup, selectedCategory);
			}

			// Show the popup for the specific node.
			popup.show( (Component)event.getSource(), event.getX(), event.getY());
		} 
	}

	public void doubleClicked( ExplorerNode node) {
		if ( node.getChildCount() == 0) {
			if ( node instanceof ElementNode) {
				MenuFactory.performDefaultElementAction( (ElementNode)node);
			} else if ( node instanceof DocumentNode) {
				MenuFactory.performDefaultDocumentAction( ((DocumentNode)node).getDocument());
			}
		}
	}
} 
