/*
 * $Id: ExchangerDocument.java,v 1.13 2007/06/28 13:14:22 edankert Exp $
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

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.EventListenerList;
import javax.xml.namespace.NamespaceContext;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathFactory;

import org.bounce.viewer.xml.ScannerUtils;
import org.bounce.xml.NamespaceContextMap;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXParseException;
import org.xngr.explorer.properties.DocumentProperties;
import org.xngr.utils.DocumentUtilities;

/**
 * The default implementation of the Exchanger document.
 * This implementation is completely thread safe, the events
 * are always fired on the Swing event thread.
 *
 * @version	$Revision: 1.13 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExchangerDocument {
	private static final int UPDATE_TIME = 2000;
	
	private EventListenerList listeners = null;

	private DocumentProperties properties = null;
	private Document document = null;
	private Exception exception = null;
	private boolean readOnly = false;
	private URL url = null;
	private boolean updated = false;
	private long modified = 0;
	
	private Timer timer = null;


    /**
     * Constructs an exchanger document for the url and 
     * dom4j document supplied.
     *
     * @param properties the properties describing the document.
     */
    public ExchangerDocument(DocumentProperties properties) {
        this(null, properties);
    }

    /**
 	 * Constructs an exchanger document for the url and 
	 * dom4j document supplied.
	 *
 	 * @param properties the properties describing the document.
 	 */
	public ExchangerDocument(Document document, DocumentProperties properties) {
        listeners = new EventListenerList();

        this.document = document;
        
		this.properties = properties;
		
		this.url = properties.getURL();

		File file = new File( url.getPath());
		modified = file.lastModified();
	}
	
 	/**
 	 * Gets a list of elements from this document for the 
	 * specified xpath. Returns Null, if no elements can 
	 * be found.
 	 *
 	 * @param the xpath expression to the elements.
 	 *
 	 * @return the elements.
 	 */	
 	public List<Node> getNodes(String path) throws Exception {
        List<Node> nodes = new ArrayList<Node>();
        
 		if ( exception != null) {
 			throw exception;
 		}

        XPathFactory xpathFactory = XPathFactory.newInstance("http://java.sun.com/jaxp/xpath/dom");

        XPath xpath = xpathFactory.newXPath();
        xpath.setNamespaceContext(getNamespaceContext(document.getDocumentElement()));

        XPathExpression expression = xpath.compile(path);

        Object list = expression.evaluate(document, XPathConstants.NODESET);

        for (int i = 0; i < ((NodeList)list).getLength(); i++) {
            nodes.add(((NodeList)list).item(i));
        }
        
        return nodes;
 	}

 	/**
 	 * Returns the URL for this document. 
 	 *
 	 * @return the URL for this document.
 	 */	
 	public URL getURL() {
		return url;
 	}
	
	/**
	 * Sets the Properties for this remote document,
	 * Resets the document value and the fires an event...
	 * Note: This is only used for remote documents. 
	 *
	 * @param url the URL for this document.
	 */	
	public void setProperties( URL url, String name) {
		if ( name == null || name.length() == 0) {
			name = url.getFile();
		}

		if ( !getName().equals( name)) {
			properties.setName( name);
		}

		if ( !url.sameFile( this.url)) {
			this.url = url;
			properties.setURL( url);

			document = null;
		
			modified = (new Date()).getTime();
			updated = false;
			readOnly = true;
			exception = null;
		}

		// Make sure the event is always fired on the GUI thread!
		SwingUtilities.invokeLater( new Runnable() {
		    public void run() {
				fireDocumentUpdated( null);
		    }
		});
	}

	/**
	 * Returns the name for this document. 
	 *
	 * @return the name for this document.
	 */	
	public String getName() {
		return properties.getName();
	}

	/**
	 * Returns the root element for this document. 
	 *
	 * @return the root element.
	 */	
	public Element getRoot() throws Exception {
		if ( exception != null) {
			throw exception;
		}

		return document.getDocumentElement();
	}

	/**
	 * Check to see if the document has been loaded in a DOM
	 * structure. 
	 *
	 * @return the true when the document has been loaded.
	 */	
	public boolean isLoaded() {
		return (document != null);
	}

	/**
	 * Check to see if the document is a remote document.
	 *
	 * @return true when the document is not a local file.
	 */	
	public boolean isRemote() {
		return url.getProtocol().equalsIgnoreCase( "http");
	}

	/**
	 * Check to see if previously loading the document
	 * resulted in an error.
	 *
	 * @return true when loading the document generated an error.
	 */	
	public boolean isError() {
		return (exception != null);
	}

	/**
	 * Fired from the updated element!
	 */	
	public void fireUpdate() {
		updated = true;
	}

	/**
	 * Check to see if the document has been updated.
	 *
	 * @return true when the document has been updated.
	 */	
	public boolean isUpdated() {
		return updated;
	}

	/**
	 * Check to see if the document is set to read only.
	 *
	 * @return true when the document cannot be changed.
	 */	
	public boolean isReadOnly() {
		return isRemote() ? true : readOnly;
	}

	/**
	 * Returns the error generated when previously loading 
	 * the document resulted in an error.
	 *
	 * @return the error.
	 */	
	public Exception getError() {
		return exception;
	}

	/**
	 * Saves the document to disc and informs the 
	 * listeners that the document has been changed.
	 */	
	public void save() {
		stopTimer();

        try {
    		DocumentUtilities.writeDocument(document, url);

			File file = new File( url.getPath());
			modified = file.lastModified();
			updated = false;
			
			startTimer();
		} finally {

			// Make sure the event is always fired on the GUI thread!
			SwingUtilities.invokeLater( new Runnable() {
			    public void run() {
					try {
						fireDocumentUpdated( getRoot());
					} catch (Exception e) {
						// should not happen
					}
			    }
			});
		}
	}

	/**
	 * Loads the document from disc and informs the 
	 * listeners that the document has been changed.
	 * <p>
	 * <b>Note:</b> The update event is always fired on the GUI thread! 
	 * This makes it easier to run this method in a thread.
	 */	
	public synchronized void load() throws IOException, SAXParseException {
		exception = null;
		document = null;

		try {
			if ( isRemote()) {
				readOnly = true;
				modified = (new Date()).getTime();
				updated = false;

				document = DocumentUtilities.readRemoteDocument(url, properties.validate());
			} else {
				File file = new File( url.getPath());
				readOnly = !file.canWrite();
				modified = file.lastModified();

				startTimer();

				document = DocumentUtilities.readDocument(url, properties.validate());
				updated = false;
			}
		} catch ( IOException e) {
			exception = e;
			throw e;
		} catch ( SAXParseException e) {
			exception = e;
			throw e;
		} finally {
			// Make sure the event is always fired on the GUI thread!
			SwingUtilities.invokeLater( new Runnable() {
			    public void run() {
					fireDocumentUpdated(document == null ? null : document.getDocumentElement());
			    }
			});
		}
	}
	

	/**
	 * Checks to find out if this version of the document is consistent 
	 * with the one saved on disk. Tries to find out if the document has 
	 * been changed or deleted by an external process.<p>
	 * When the document has been changed or deleted by an external 
	 * process the correct event is fired to the document listener.
	 */	
	 private void consistent() {
	 	if ( isLoaded() || isError()) {
			File file = new File( url.getPath());

			if ( file.exists()) {
				if ( modified != file.lastModified()) {
                    // System.out.println("Document updated!");
 					// stop the timer now and start it again when the document has been loaded!
 					stopTimer();

					try {
						load();
					} catch ( Exception e) {
						e.printStackTrace();
					}

					startTimer();
				}
			} else {
				stopTimer();
			}
	 	}
	 }

	/**
	 * Adds a document listener to the document. 
	 */	
	public void addListener(ExchangerDocumentListener listener) {
		listeners.add(ExchangerDocumentListener.class, listener);
	}

	/**
	 * Removes a document listener from the document.
	 */	
	public void removeListener(ExchangerDocumentListener listener) {
		listeners.remove(ExchangerDocumentListener.class, listener);
	}

	/**
	 * This is not an XDocument method!
	 * This method returns the properties for this document.
	 *
	 * @return the properties for this document.
	 */	
	public DocumentProperties getProperties() {
		return properties;
	}

	/**
	 * This is not an XDocument method!
	 * This method returns the dom4j document.
	 *
	 * @return the properties for this document.
	 */	
	public Document getDocument() {
		return document;
	}

	/**
	 * This is not an XDocument method!
	 * This method returns true if an element of the type supplied 
	 * exists in the document.
	 *
	 * @param the type of the element.
	 *
	 * @return true if an element for the element-type exists.
	 */	
	public boolean hasElement(String name, String namespaceURI) {
		boolean result = false;
		
		if ( hasElement(document.getDocumentElement(), name, namespaceURI)) {
			result = true;
		}

		return result;
	}
	
	private boolean hasElement(Element element, String name, String namespaceURI) {
		boolean result = false;
		
		if ((name != null && name.equals(DocumentUtilities.getName(element))) && (namespaceURI == null && element.getNamespaceURI() == null) || (namespaceURI != null && namespaceURI.equals(element.getNamespaceURI()))) {
			result = true;
		} else {
			NodeList nodes = element.getChildNodes();
			
			for (int i = 0; i < nodes.getLength(); i++) {
                Node node = nodes.item(i);
                if (node instanceof Element) {
    				result = hasElement((Element)node, name, namespaceURI);
    
                    if (result) {
                        break;
                    }
                }
			}
		}
		
		return result;
	}

	private void startTimer() {
		if ( timer == null) {
			timer = new Timer( UPDATE_TIME, new ActionListener() {
				public void actionPerformed( ActionEvent e) {
					try {
						consistent();
					} catch (Exception x) {
						x.printStackTrace();
					}
				}
			});
		}
		
		if ( !timer.isRunning()) {
			timer.start();
		}
	}
	
	private void stopTimer() {
		if ( timer != null && timer.isRunning()) {
			timer.stop();
		}
	}
	
	/** 
	 * Notifies the listeners about a change in the document.
	 */
	protected void fireDocumentUpdated(Element element) {
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == ExchangerDocumentListener.class) {
				((ExchangerDocumentListener)list[i+1]).documentUpdated(new ExchangerDocumentEvent(this, element));
		    }
		}
	}

	/** 
	 * Notifies the listeners about the deletion of this document.
	 */
	protected void fireDocumentDeleted() {
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		// Process the listeners last to first, notifying
		// those that are interested in this event
		for ( int i = list.length-2; i >= 0; i -= 2) {
		    if ( list[i] == ExchangerDocumentListener.class) {
				try {
					((ExchangerDocumentListener)list[i+1]).documentDeleted(new ExchangerDocumentEvent( this, getRoot()));
			    } catch (Exception e) {
			    	// should not happen
			    }
		    }
		}
	}

	/** 
	 * Removes all the listeners from this document.
	 */
	protected void removeAllListeners() {
		// Guaranteed to return a non-null array
		Object[] list = listeners.getListenerList();
		
		for ( int i = list.length-2; i >= 0; i -= 2) {
			listeners.remove(ExchangerDocumentListener.class, (ExchangerDocumentListener)list[i+1]);
		}
	}
	
	private static NamespaceContext getNamespaceContext(Element element) {
		NamedNodeMap attributes = element.getAttributes();
		NamespaceContextMap map = new NamespaceContextMap(); 

		for (int i = 0; i < attributes.getLength(); i++) {
			Attr attribute = (Attr)attributes.item(i);
			String prefix = attribute.getPrefix();

			if (prefix != null && prefix.length() > 0 && "xmlns".equals(prefix)) {
				System.out.println("adding: "+ScannerUtils.getName(attribute) + ", "+attribute.getValue());
				map.put(ScannerUtils.getName(attribute), attribute.getValue());
			}
		}
		
		return map;
	}
} 
