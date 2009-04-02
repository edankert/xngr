/*
 * $Id: SaveAsAction.java,v 1.3 2007/06/28 13:14:09 edankert Exp $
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
 * The Initial Developer of the Original Code is Cladonia Ltd.. Portions created 
 * by the Initial Developer are Copyright (C) 2002 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@cladonia.com>
 */
package org.xngr.service.editor;

import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.net.URI;

import javax.swing.AbstractAction;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import org.bounce.DefaultFileFilter;
import org.bounce.util.URIUtils;

/**
 * An action that can be used to create a new document and add 
 * the document to the application.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:09 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
 public class SaveAsAction extends AbstractAction {
 	private static final long serialVersionUID = -6294355748248409917L;

 	private static JFileChooser chooser = null;
 	private Editor editor = null;
 	private File file = null;
	
 	/**
	 * The constructor for the action which allows addition of 
	 * documents to the application.
	 *
	 * @param frame the parent frame.
	 */
 	public SaveAsAction( Editor editor) {
 		super( "Save As...");

		putValue( MNEMONIC_KEY, new Integer( 'A'));
		putValue( SMALL_ICON, new ImageIcon( getClass().getResource( "/org/xngr/service/editor/icons/SaveAs16.gif")));
		putValue( SHORT_DESCRIPTION, "Save Document As...");

		this.editor = editor;

    	URI uri = URIUtils.createURI(editor.getDocument().getDocumentURI());
    	file = URIUtils.toFile(uri);
    	
 	}
 	
	// The creation of the file chooser causes an inspection of all 
	// the drives, this can take some time so only do this when necessary.
	private static JFileChooser getFileChooser( File file) {
		if ( chooser == null) {
			chooser = new JFileChooser();
			chooser.setFileFilter( new DefaultFileFilter( "xml", "XML Document"));
		}
		
		if ( file != null) {
			chooser.setSelectedFile( file);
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
		JFileChooser chooser = getFileChooser( file);
		int value = chooser.showDialog( editor, "Save");
		
		if ( value == JFileChooser.APPROVE_OPTION) {
			try {
				File file = chooser.getSelectedFile();
				
				if ( file.exists()) {
					// show a dialog asking if it is okay to overwrite the existing file
					int result = JOptionPane.showConfirmDialog( 
											editor, 
					    					"The document \""+file.getName()+"\" already exists,\n do you want to replace the existing document?",
											"Please Confirm",
					    					JOptionPane.YES_NO_OPTION);
				
					if ( result == JOptionPane.YES_OPTION) {
						editor.saveAs( file);
					}
				} else {
					editor.saveAs( file);
				}

			} catch ( IOException ie) {
				JOptionPane.showMessageDialog(	editor,
											    "Could not save the document to: "+chooser.getSelectedFile()+"\n"+
												ie.getMessage(),
											    "Document Error",
											    JOptionPane.ERROR_MESSAGE);
			}
					
 		}
 	}
 }
