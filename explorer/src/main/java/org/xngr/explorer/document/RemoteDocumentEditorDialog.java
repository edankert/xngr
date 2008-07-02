/*
 * $Id: RemoteDocumentEditorDialog.java,v 1.3 2007/06/28 13:14:19 edankert Exp $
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

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import org.bounce.FormLayout;

/**
 * A dialog that allows for changing the remote documents URL.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:19 $ 
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class RemoteDocumentEditorDialog extends JDialog {
	private static final long serialVersionUID = 2316907346324912997L;

    private static final Dimension SIZE = new Dimension( 380, 160);
	private JTextField urlField = null;
	private JTextField nameField = null;
	private JButton okayButton = null;
	private JButton cancelButton = null;
	private JCheckBox validateField = null;
	private boolean cancelled = false;
	
	/**
	 * Creates a modal dialog that allows for editing the 
	 * category's name.
	 *
	 * @param parent the parent frame.
	 */
	public RemoteDocumentEditorDialog( JFrame parent) {
		super( parent);
		
		setModal( true);
		setTitle( "Document Properties");
		setResizable( false);
		
		urlField = new JTextField();
		nameField = new JTextField();
		validateField = new JCheckBox( "Validate");
		validateField.setBorder( null);
		
		JLabel urlLabel = new JLabel( "URL:");
		JLabel nameLabel = new JLabel( "Name:");

		JPanel panel = new JPanel( new FormLayout( 3, 5));
		panel.add( nameLabel, FormLayout.LEFT);
		panel.add( nameField, FormLayout.RIGHT_FILL);
		panel.add( urlLabel, FormLayout.LEFT);
		panel.add( urlField, FormLayout.RIGHT_FILL);
		panel.add( validateField, FormLayout.RIGHT);
		panel.setBorder( new EmptyBorder( 5, 5, 5, 5));

		JPanel mainPanel = new JPanel( new BorderLayout());
		this.setContentPane( mainPanel); 
		mainPanel.add( panel, BorderLayout.CENTER);
		mainPanel.setBorder( new EmptyBorder( 5, 5, 5, 5));
		
		okayButton = new JButton("OK");
		cancelButton = new JButton("Cancel");
		okayButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				cancelled = false;
				setVisible(false);
			}
		});
		
		cancelButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				cancelled = true;
                setVisible(false);
			}
		});

		addWindowListener( new WindowAdapter() {
			public void windowClosing( WindowEvent e) {
				cancelled = true;
                setVisible(false);
			}
		});

		JPanel buttonPanel = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0));
		
		buttonPanel.setBorder( new EmptyBorder( 5, 0, 3, 0));
		buttonPanel.add( cancelButton);
		buttonPanel.add( okayButton);
		cancelButton.setFont( cancelButton.getFont().deriveFont( Font.PLAIN));
//		cancelButton.setMargin( new Insets( 1, 10, 1, 10));
//		okayButton.setMargin( new Insets( 1, 10, 1, 10));
				
		getRootPane().setDefaultButton( okayButton);
		
		mainPanel.add( buttonPanel, BorderLayout.SOUTH);

		setSize( SIZE);
	}
	
	/**
	 * Set the properties of the document.
	 *
	 * @param name the name of the document
	 * @param url the URL of the document
	 */
	public void setProperties( String name, String url, boolean validate) {
		urlField.setText( url);
		nameField.setText( name);
		urlField.setCaretPosition( 0);
		nameField.setCaretPosition( 0);
		validateField.setSelected( validate);
	}

	/**
	 * Returns the URL of the document.
	 *
	 * @return the URL of the document
	 */
	public String getURL() {
		return urlField.getText();
	}
	
	/**
	 * Returns the Name of the document.
	 *
	 * @return the name of the document
	 */
	public String getName() {
		return nameField.getText();
	}

	/**
	 * Returns wether to validate the document.
	 *
	 * @return true when valdiation is enabled.
	 */
	public boolean isValidate() {
		return validateField.isSelected();
	}

	/**
	 * When the dialog is cancelled this method returns true.
	 *
	 * @return true when the editing  is cancelled.
	 */
	public boolean isCancelled() {
		return cancelled;
	}
} 
