/*
 * $Id: DocumentCategory.java,v 1.3 2007/06/28 13:14:19 edankert Exp $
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
package org.xngr.explorer.document;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.swing.event.EventListenerList;

import org.xngr.explorer.properties.CategoryProperties;
import org.xngr.explorer.properties.DocumentProperties;
import org.xngr.explorer.ExchangerDocument;

/**
 * Manages the documents and categories for this category, 
 * allows for adding and removing of documents and categories.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class DocumentCategory {
	private static final boolean DEBUG = false;
	protected EventListenerList listeners = null;

	private List<DocumentCategory> categories = null;
	private CategoryProperties properties = null;
	private DocumentCategory parent = null;
	private List<ExchangerDocument> documents = null;
	
	/** 
	 * Constructs the category, by initialising the vector
	 * of categories... 
	 */
	public DocumentCategory( DocumentCategory parent, CategoryProperties props) {
		listeners = new EventListenerList();

		this.parent = parent;
		properties = props;

		categories = new ArrayList<DocumentCategory>();
		documents = new ArrayList<ExchangerDocument>();
		
		initCategories();
		initDocuments();
	}
	
	/**
	 * Returns true when the category does not have any child
	 * documents or categories.
	 *
	 * @return true when the category is empty. 	
	 */
	public boolean isEmpty() {
		return ((categories.size() == 0) && (documents.size() == 0));
	}

	/**
	 * Returns true when this category is the root category.
	 *
	 * @return true when the category does not have a parent. 	
	 */
	public boolean isRoot() {
		return (parent == null);
	}

	// Init the child categories
	private void initCategories() {
		List<CategoryProperties> cats = properties.getCategories();
		
		for ( int i = 0; i < cats.size(); i++) {
			CategoryProperties props = cats.get(i);
			
			categories.add(new DocumentCategory( this, props));
		}
	}

	// Init the documents
	private void initDocuments() {
		List<DocumentProperties> docs = properties.getDocuments();
		
		for ( int i = 0; i < docs.size(); i++) {
			documents.add(new ExchangerDocument(docs.get(i)));
		}
	}
	
	/** 
	 * Returns an array of all the available documents.
	 *
	 * @return the documents.
	 */
	public ExchangerDocument[] getDocuments() {
		ExchangerDocument[] result = new ExchangerDocument[ documents.size()];
		
		for (int i = 0;  i < documents.size(); i++) {
			result[i] = documents.get(i);
		}
		
		return result;
	}
	
	/** 
	 * Adds a document and informs the listeners of the addition.
	 *
	 * @param the document.
	 */
	public void add(ExchangerDocument document) {
		documents.add(document);
		properties.addDocument(document.getProperties());
		
		fireDocumentAdded(document);
	}

	/** 
	 * Removes a document and informs the listeners of the removal.
	 *
	 * @param the document.
	 */
	public void remove(ExchangerDocument document) {
		documents.remove(document);
		properties.removeDocument( document.getProperties());

		fireDocumentRemoved( document);
	}
	
	/** 
	 * Returns a document for the given location, found in the tree.
	 *
	 * @param location the URL of the document.
	 *
	 * @return the document.
	 */
	public ExchangerDocument find( URL location) {
		// Check all documents in the category
		for ( int i = 0; i < documents.size(); i++) {
			ExchangerDocument doc = documents.get( i);

			if (doc.getURL().equals( location)) {
				return doc;
			}
		}
		
		// Check all categories
		for ( int i = 0; i < categories.size(); i++) {
			DocumentCategory cat = categories.get(i);
			
			ExchangerDocument doc = cat.find( location);

			if ( doc != null) {
				return doc;
			}
		}
		
		return null;
	}

	/** 
	 * Returns the name for this category.
	 *
	 * @return the category name.
	 */
	public String getName() {
		return properties.getName();
	}

	/** 
	 * Returns the parent category.
	 *
	 * @return the parent category.
	 */
	public DocumentCategory getParent() {
		return parent;
	}

	/** 
	 * Changes the name for this category.
	 *
	 * @param name set the category name.
	 */
	public void setName( String name) {
		properties.setName( name);
	}

	/** 
	 * Returns the properties for this category.
	 *
	 * @return the properties.
	 */
	public CategoryProperties getProperties() {
		return properties;
	}

	/** 
	 * Returns an array of all the available categories.
	 *
	 * @return the categories.
	 */
	public DocumentCategory[] getCategories() {
		DocumentCategory[] result = new DocumentCategory[ categories.size()];
		
		for ( int i = 0;  i < categories.size(); i++) {
			result[i] = categories.get(i);
		}
		
		return result;
	}
	
	/** 
	 * Adds a category and informs the listeners of the addition.
	 *
	 * @param category the document category.
	 */
	public void add(DocumentCategory category) {
		categories.add( category);
		properties.addCategory(category.getProperties());
		
		fireCategoryAdded(category);
	}

	/** 
	 * Removes a category and informs the listeners of the removal.
	 *
	 * @param category the document category.
	 */
	public void remove( DocumentCategory category) {
		categories.remove( category);
		properties.removeCategory( category.getProperties());

		fireCategoryRemoved( category);
	}
	
	/** 
	 * Adds a Category listener to the list of listeners.
	 *
	 * @param listener the category listener.
	 */
	public void addCategoryListener( CategoryListener listener) {
		listeners.add( CategoryListener.class, listener);
	}

	/** 
	 * Removes a Category listener from the list of listeners.
	 *
	 * @param listener the category listener.
	 */
	public void removeCategoryListener( CategoryListener listener) {
		listeners.remove( CategoryListener.class, listener);
	}

	/** 
	 * Adds a Document listener to the list of listeners.
	 *
	 * @param the document listener.
	 */
	public void addDocumentListener( DocumentListener listener) {
		if (DEBUG) System.out.println( "DocumentManager.addDocumentListener( "+listener+")");

		listeners.add( DocumentListener.class, listener);
	}

	/** 
	 * Removes a Document listener from the list of listeners.
	 *
	 * @param the document listener.
	 */
	public void removeDocumentListener( DocumentListener listener) {
		if (DEBUG) System.out.println( "DocumentManager.removeDocumentListener( "+listener+")");

		listeners.remove( DocumentListener.class, listener);
	}

	/** 
	 * Notifies the listeners about a removal of a document.
	 *
	 * @param the document.
	 */
	protected void fireDocumentRemoved( ExchangerDocument document) {
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == DocumentListener.class) {
				((DocumentListener)list[i+1]).documentRemoved( document);
		    }
		}
	}

	/** 
	 * Notifies the listeners about an addition of a document.
	 *
	 * @param the document.
	 */
	 protected void fireDocumentAdded( ExchangerDocument document) {
	 	// Guaranteed to return a non-null array
	 	Object[] list = listeners.getListenerList();
	 	
	 	// Process the listeners last to first, notifying
	 	// those that are interested in this event
	 	for ( int i = list.length-2; i >= 0; i -= 2) {
	 	    if ( list[i] == DocumentListener.class) {
	 			((DocumentListener)list[i+1]).documentAdded( document);
	 	    }
	 	}
	 }

	/** 
	 * Notifies the listeners about a removal of a category.
	 *
	 * @param category the document category.
	 */
	protected void fireCategoryRemoved( DocumentCategory category) {
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == CategoryListener.class) {
				((CategoryListener)list[i+1]).categoryRemoved( category);
		    }
		}
	}

	/** 
	 * Notifies the listeners about an addition of a category.
	 *
	 * @param category the document category.
	 */
	 protected void fireCategoryAdded( DocumentCategory category) {
	 	// Guaranteed to return a non-null array
	 	Object[] list = listeners.getListenerList();
	 	
	 	// Process the listeners last to first, notifying
	 	// those that are interested in this event
	 	for ( int i = list.length-2; i >= 0; i -= 2) {
	 	    if ( list[i] == CategoryListener.class) {
	 			((CategoryListener)list[i+1]).categoryAdded( category);
	 	    }
	 	}
	 }
} 
