/*
 * $Id: PreferencesDialog.java,v 1.4 2007/06/28 13:14:09 edankert Exp $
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
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import org.bounce.FormConstraints;
import org.bounce.FormLayout;
import org.bounce.QLabel;
import org.xngr.service.editor.properties.EditorProperties;

/**
 * The preferences dialog for the editor.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:09 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class PreferencesDialog extends JDialog {
	private static final long serialVersionUID = 6750748173784679742L;

    private static final Dimension SIZE = new Dimension( 300, 300);
	
	private static final String[] SPACES =  { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};

	private Editor editor = null;

	private JButton cancelButton	= null;
	private JButton okButton		= null;
	
	// The components that contain the values
	private JCheckBox indentMixedContentField	= null;
	private JCheckBox tagCompletionField	= null;
	private JComboBox spacesField			= null;

	/**
	 * The dialog that displays the preferences for the editor.
	 *
	 * @param frame the parent frame.
	 */
	public PreferencesDialog( Editor editor) {
		super( editor, false);
		
		this.editor = editor;
		
		setResizable( false);
		setTitle( "Preferences");
		setSize( SIZE);
		
		JPanel main = new JPanel( new BorderLayout());
		main.setBorder( new EmptyBorder( 5, 5, 5, 5));

		JPanel prefPanel = new JPanel( new FormLayout( 10, 0));
		prefPanel.setBorder( new CompoundBorder( 
									new LineBorder( Color.gray, 1),
									new EmptyBorder( 5, 5, 5, 5)));
	
		tagCompletionField = new JCheckBox();
		tagCompletionField.setBorder( null);

		JLabel title = new JLabel("Tag completion:");
		title.setHorizontalAlignment( JLabel.LEFT);
		prefPanel.add( title, FormLayout.FULL_FILL);

		prefPanel.add( tagCompletionField, new FormConstraints( FormConstraints.LEFT, FormConstraints.RIGHT, FormConstraints.TOP));

		QLabel label = new QLabel( "Generate XML end-tags automatically after a start-tag has been entered.");
		label.setLines( 3);
		label.setFont( label.getFont().deriveFont( Font.PLAIN));
		label.setForeground( Color.black);
		label.setHorizontalAlignment( QLabel.LEFT);

		prefPanel.add( label, FormLayout.RIGHT_FILL);

		indentMixedContentField = new JCheckBox();
		indentMixedContentField.setBorder( null);

		title = new JLabel("Indent Mixed Content:");
		title.setHorizontalAlignment( JLabel.LEFT);
		prefPanel.add( title, FormLayout.FULL_FILL);

		prefPanel.add( indentMixedContentField, new FormConstraints( FormConstraints.LEFT, FormConstraints.RIGHT, FormConstraints.TOP));

		label = new QLabel( "Use indentation when formatting an Element with mixed content.");
		label.setLines( 3);
		label.setFont( label.getFont().deriveFont( Font.PLAIN));
		label.setForeground( Color.black);
		label.setHorizontalAlignment( QLabel.LEFT);

		prefPanel.add( label, FormLayout.RIGHT_FILL);


		JPanel panel = new JPanel();
		panel.setPreferredSize( new Dimension( 100, 10));
		
		prefPanel.add( panel, FormLayout.FULL);

		spacesField = new JComboBox( SPACES);
		spacesField.setPreferredSize( new Dimension( 50, 22));

		title = new JLabel("Tab size:");
		title.setHorizontalAlignment( JLabel.LEFT);
		prefPanel.add( title, FormLayout.FULL_FILL);

		prefPanel.add( spacesField, new FormConstraints( FormConstraints.LEFT, FormConstraints.RIGHT, FormConstraints.TOP));

		label = new QLabel("Please note that tabs are automatically substituted by spaces!");
		label.setLines( 3);
		label.setFont( label.getFont().deriveFont( Font.PLAIN));
		label.setForeground( Color.black);
		label.setHorizontalAlignment( QLabel.LEFT);

		prefPanel.add( label, FormLayout.RIGHT_FILL);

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

		main.add( prefPanel, BorderLayout.CENTER);
		main.add( buttonPanel, BorderLayout.SOUTH);

		setContentPane( main);
		
		setDefaultCloseOperation( HIDE_ON_CLOSE);

		setLocationRelativeTo( editor);
	}
	
	private void okButtonPressed() {
		EditorProperties props = editor.getProperties();
		int spaces = -1;
		
		try { 
			spaces = Integer.parseInt( spacesField.getSelectedItem().toString());
		} catch (Exception e) {}

		props.setSpaces( spaces);
		props.setTagCompletion( tagCompletionField.isSelected());
		props.setIndentMixedContent( indentMixedContentField.isSelected());

		setVisible( false);
	}

	private void cancelButtonPressed() {
		setVisible( false);
	}

	/**
	 * Initialises the values in the dialog.
	 */
	public void init() {
		EditorProperties props = editor.getProperties();
		
		tagCompletionField.setSelected( props.isTagCompletion());
		indentMixedContentField.setSelected( props.indentMixedContent());
		spacesField.setSelectedItem( ""+props.getSpaces());
	}
} 
