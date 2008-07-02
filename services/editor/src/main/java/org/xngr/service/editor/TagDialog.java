/*
 * $Id: TagDialog.java,v 1.3 2007/06/28 13:14:10 edankert Exp $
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

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import org.bounce.FormLayout;

/**
 * The tag dialog for the editor.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:10 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class TagDialog extends JDialog {
	private static final long serialVersionUID = 1116874588441653772L;

    private static final Dimension SIZE = new Dimension( 200, 100);

	private Editor editor = null;

	private JButton cancelButton	= null;
	private JButton okButton		= null;
	
	// The components that contain the values
	private JTextField tagNameField	= null;

	/**
	 * The dialog that allows the user provide 
	 * the name for the tag.
	 *
	 * @param editor the XML editor.
	 */
	public TagDialog( Editor editor) {
		super( editor, false);
		
		this.editor = editor;
		
		setResizable( false);
		setTitle( "Tag");
		setSize( SIZE);
		
		JPanel main = new JPanel( new BorderLayout());
		main.setBorder( new EmptyBorder( 10, 5, 5, 5));

		JPanel tagPanel = new JPanel( new FormLayout( 10, 0));
		tagPanel.setBorder( new EmptyBorder( 0, 5, 0, 5));
	
		tagNameField = new JTextField();
		tagNameField.addKeyListener( new KeyAdapter() {
			public void keyPressed( KeyEvent e) {
				if ( e.getKeyCode() == KeyEvent.VK_ENTER) {
					okButtonPressed();
				}
			}
		});

		tagPanel.add( new JLabel("Name:"), FormLayout.LEFT);
		tagPanel.add( tagNameField, FormLayout.RIGHT_FILL);

		cancelButton = new JButton( "Cancel");
		cancelButton.setMnemonic( 'C');
		cancelButton.setFont( cancelButton.getFont().deriveFont( Font.PLAIN));
		cancelButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				cancelButtonPressed();
			}
		});

		okButton = new JButton( "OK");
		okButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				okButtonPressed();
			}
		});

		getRootPane().setDefaultButton( okButton);

		JPanel buttonPanel = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0));
		buttonPanel.setBorder( new EmptyBorder( 5, 0, 3, 0));
		buttonPanel.add( okButton);
		buttonPanel.add( cancelButton);

		main.add( tagPanel, BorderLayout.NORTH);
		main.add( buttonPanel, BorderLayout.SOUTH);

		setContentPane( main);
		
		setDefaultCloseOperation( HIDE_ON_CLOSE);

		setLocationRelativeTo( editor);
	}
	
	private void okButtonPressed() {
		String tagName = tagNameField.getText();
		
		if ( tagName != null && tagName.length() > 0) {
			editor.tagSelectedText( tagName);
			setVisible( false);
		}
	}

	private void cancelButtonPressed() {
		setVisible( false);
	}

	/**
	 * Initialises the values in the dialog.
	 */
	public void init() {
		tagNameField.setText("");
		tagNameField.requestFocus();
	}
} 
