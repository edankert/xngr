/*
 * $Id: FindDialog.java,v 1.3 2007/06/28 13:14:10 edankert Exp $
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
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.EmptyBorder;

import org.bounce.FormLayout;

/**
 * The find dialog for the editor.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:10 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class FindDialog extends JDialog {
	private static final long serialVersionUID = -3878398684754740165L;

    private static final Dimension SIZE = new Dimension( 250, 150);

	private Editor editor = null;

	private JButton cancelButton	= null;
	private JButton findButton		= null;
	
	// The components that contain the values
	private JComboBox searchField		= null;

	private JCheckBox matchCaseButton	= null;
	private JRadioButton upButton		= null;
	private JRadioButton downButton		= null;

	/**
	 * The dialog that displays the properties for the document.
	 *
	 * @param frame the parent frame.
	 */
	public FindDialog( Editor editor) {
		super( editor, false);
		
		this.editor = editor;
		
		setResizable( false);
		setTitle( "Find");
		setSize( SIZE);
		
		JPanel main = new JPanel( new BorderLayout());
		main.setBorder( new EmptyBorder( 5, 5, 5, 5));

		JPanel searchPanel = new JPanel( new FormLayout( 10, 0));
	
		searchField = new JComboBox();
		searchField.getEditor().getEditorComponent().addKeyListener( new KeyAdapter() {
			public void keyPressed( KeyEvent e) {
				if ( e.getKeyCode() == KeyEvent.VK_ENTER) {
					findButtonPressed();
				}
			}
		});

		searchField.setFont( searchField.getFont().deriveFont( Font.PLAIN));
		searchField.setPreferredSize( new Dimension( 100, 19));
		searchField.setEditable(true);

		searchPanel.add( new JLabel("Find:"), FormLayout.LEFT);
		searchPanel.add( searchField, FormLayout.RIGHT_FILL);

		matchCaseButton = new JCheckBox( "Match case");
		matchCaseButton.setMnemonic( 'M');
		matchCaseButton.setFont( matchCaseButton.getFont().deriveFont( Font.PLAIN));

		JPanel matchCasePanel = new JPanel( new BorderLayout());
		matchCasePanel.setBorder( new EmptyBorder( 5, 0, 0, 0));
		matchCasePanel.add( matchCaseButton, BorderLayout.NORTH);

		upButton = new JRadioButton( "Up");
		upButton.setMnemonic( 'U');
		upButton.setFont( upButton.getFont().deriveFont( Font.PLAIN));
		downButton = new JRadioButton( "Down");
		downButton.setFont( upButton.getFont());
		downButton.setMnemonic( 'D');
		downButton.setSelected( true);

		ButtonGroup group = new ButtonGroup();
		group.add( upButton);
		group.add( downButton);
		
		JPanel directionPanel = new JPanel( new FormLayout( 10, 0));
	
		directionPanel.add( new JLabel("Direction:"), FormLayout.LEFT);
		directionPanel.add( upButton, FormLayout.RIGHT);
		directionPanel.add( new JLabel(), FormLayout.LEFT);
		directionPanel.add( downButton, FormLayout.RIGHT);
		directionPanel.setBorder( new EmptyBorder( 5, 0, 0, 0));

		cancelButton = new JButton( "Cancel");
		cancelButton.setMnemonic( 'C');
		cancelButton.setFont( cancelButton.getFont().deriveFont( Font.PLAIN));
		cancelButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				cancelButtonPressed();
			}
		});

		findButton = new JButton( "Find");
		findButton.setMnemonic( 'F');
		findButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				findButtonPressed();
			}
		});
		getRootPane().setDefaultButton( findButton);

		JPanel buttonPanel = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0));
		buttonPanel.setBorder( new EmptyBorder( 5, 0, 3, 0));
		buttonPanel.add( findButton);
		buttonPanel.add( cancelButton);

		main.add( searchPanel, BorderLayout.NORTH);
		main.add( matchCasePanel, BorderLayout.WEST);
		main.add( directionPanel, BorderLayout.EAST);
		main.add( buttonPanel, BorderLayout.SOUTH);

		setContentPane( main);
		
		setDefaultCloseOperation( HIDE_ON_CLOSE);

		setLocationRelativeTo( editor);
	}
	
	private void findButtonPressed() {
		Object item = searchField.getEditor().getItem();

		if ( item != null) {
			editor.search( item.toString(), matchCaseButton.isSelected(), downButton.isSelected());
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
		searchField.requestFocus();
		
		if ( searchField.getItemCount() > 0) {
			searchField.removeAllItems();
		}
		
		List<String> searches = editor.getProperties().getSearches();
		
		for ( int i = 0; i < searches.size(); i++) {
			searchField.addItem(searches.get(i));
		}

		if ( searchField.getItemCount() > 0) {
			searchField.setSelectedIndex( 0);
		}

		matchCaseButton.setSelected( editor.getProperties().isMatchCase());
		
		if ( editor.getProperties().isDirectionDown()) {
			downButton.setSelected( true);
		} else {
			upButton.setSelected( true);
		}

		searchField.getEditor().selectAll();
	}
} 
