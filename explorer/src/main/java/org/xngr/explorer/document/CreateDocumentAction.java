/*
 * $Id: CreateDocumentAction.java,v 1.5 2007/06/28 13:14:19 edankert Exp $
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

import java.awt.event.ActionEvent;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.bounce.DefaultFileFilter;
import org.xngr.explorer.ExchangerDocument;
import org.xngr.explorer.properties.DocumentProperties;

/**
 * An action that can be used to create a new document and add 
 * the document to the application.
 *
 * @version	$Revision: 1.5 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
 public class CreateDocumentAction extends AbstractAction {
 	private static final long serialVersionUID = 5398108752225204721L;

    private DocumentCategory category = null;
 	private JFileChooser chooser = null;
 	private JFrame frame = null;
	
 	/**
	 * The constructor for the action which allows addition of 
	 * documents to the application.
	 *
	 * @param frame the parent frame.
	 */
 	public CreateDocumentAction( JFrame frame) {
 		super( "New Document");

		putValue( MNEMONIC_KEY, new Integer( 'w'));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/explorer/icons/CreateDocumentIcon.gif")));
		putValue( SHORT_DESCRIPTION, "New Document");

		this.frame = frame;

	 	setEnabled( false);
 	}
 	
	/**
	 * Set the document category for the action.
	 *
	 * @param category the document category.
	 */
	public void setCategory( DocumentCategory category) {
		this.category = category;
		
		setEnabled( category != null);
	}

	// The creation of the file chooser causes an inspection of all 
	// the drives, this can take some time so only do this when necessary.
	private JFileChooser getFileChooser() {
		if ( chooser == null) {
			chooser = new JFileChooser();
			chooser.setFileFilter( new DefaultFileFilter( "xml", "XML Document"));
		}
		
		return chooser;
	}
	
	/**
	 * The implementation of the add document action, called 
	 * after a user action.
	 *
	 * @param the action event.
	 */
 	public void actionPerformed( ActionEvent e) {
		int value = getFileChooser().showDialog( frame, "Create");
		
		if ( value == JFileChooser.APPROVE_OPTION) {
			File file = getFileChooser().getSelectedFile();
			
			if ( file.exists()) {
				// show a dialog asking if it is okay to overwrite the existing file
				int result = JOptionPane.showConfirmDialog( 
										frame, 
				    					"The document \""+file.getName()+"\" already exists,\n do you want to replace the existing document?",
										"Please Confirm",
				    					JOptionPane.YES_NO_OPTION);
			
				if ( result == JOptionPane.YES_OPTION) {
					saveFile( file);
				}
			} else {
				saveFile( file);
			}
 		}
 	}
	
	private void saveFile( File file) {
		URL url = null;
		
		try {

			url = file.toURL();
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            factory.setCoalescing(true);

            DocumentProperties properties = new DocumentProperties(category.getProperties().getElement().getOwnerDocument(), url, false);
			ExchangerDocument document = new ExchangerDocument(factory.newDocumentBuilder().newDocument(), properties);
			document.save();
				
			category.add(document);
		} catch (MalformedURLException e) {
			// This should never happen, just report and continue				
			e.printStackTrace();
		} catch (ParserConfigurationException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
	}
 }
