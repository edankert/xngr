/*
 * $Id: ElementPropertiesDialog.java,v 1.4 2007/06/28 13:14:19 edankert Exp $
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
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import org.bounce.FormLayout;
import org.w3c.dom.Element;
import org.xngr.XDecorator;
import org.xngr.utils.DocumentUtilities;
import org.xngr.registry.ElementTypeHandler;
import org.xngr.registry.ExchangerService;

/**
 * The properties dialog for an element.
 *
 * @version	$Revision: 1.4 $, $Date: 2007/06/28 13:14:19 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ElementPropertiesDialog extends JDialog {
	private static final long serialVersionUID = 3799624567146660489L;

    private static final Dimension SIZE = new Dimension( 300, 330);

	private ElementTypeHandler handler = null;

	private JPanel panel			= null;
	private JPanel formPanel		= null;
	private JPanel buttonPanel		= null;

	private JButton cancelButton	= null;
	private JButton okButton		= null;
	
	private JScrollPane scrollpane	= null;
	
	// The components that contain the values
	private JLabel iconField			= null;
	private JTextField titleField		= null;
	private JTextField descriptionField = null;

	private JTextField nameField		= null;
	private JTextField namespaceField	= null;

	private JComboBox defaultServiceField	= null;
	private JTextArea sourceField		= null;

//	private JTextField versionField		= null;
//	private JLabel copyrightField	= null;

	/**
	 * The dialog that displays the properties for an element.
	 *
	 * @param frame the parent frame.
	 */
	public ElementPropertiesDialog( JFrame frame) {
		super( frame, true);
		
		setResizable( false);
		
		setSize( SIZE);
		
		formPanel = new JPanel( new FormLayout( 5, 3));
//		formPanel.setBorder( new EmptyBorder( 5, 5, 5, 5));

//		formPanel.setGradientBackground( true);
//		formPanel.setBackground( Color.white);
		
		iconField = new JLabel();
		iconField.setBorder( new EmptyBorder( 0, 0, 0, 5));

		JPanel titlePanel = new JPanel( new BorderLayout());
		titleField = new JTextField();
		titleField.setBorder( null);
		titleField.setEditable(false);
		titleField.setFont( titleField.getFont().deriveFont( Font.BOLD, 15));
		titleField.setOpaque( false);
		titlePanel.setOpaque( false);
		
		titlePanel.add( titleField, BorderLayout.CENTER);
		titlePanel.add( iconField, BorderLayout.WEST);

		formPanel.add( titlePanel, FormLayout.FULL_FILL);

		formPanel.add( new JLabel("Description:"), FormLayout.LEFT);
		descriptionField = new JTextField();
		descriptionField.setBorder(null);
		descriptionField.setEditable(false);
		descriptionField.setOpaque(false);
		descriptionField.setPreferredSize( titleField.getPreferredSize());
		formPanel.add( descriptionField, FormLayout.RIGHT_FILL);

		JPanel separator1 = new JPanel();
		separator1.setPreferredSize( new Dimension( 100, 5));
		separator1.setOpaque( false);
		formPanel.add( separator1, FormLayout.FULL);

		formPanel.add( new JLabel("Name:"), FormLayout.LEFT);
		nameField = new JTextField();
		nameField.setBorder(null);
		nameField.setPreferredSize( titleField.getPreferredSize());
		nameField.setOpaque(false);
		nameField.setEditable(false);
		formPanel.add( nameField, FormLayout.RIGHT_FILL);

		formPanel.add( new JLabel("Namespace:"), FormLayout.LEFT);
		namespaceField = new JTextField();
		namespaceField.setBorder(null);
		namespaceField.setPreferredSize( titleField.getPreferredSize());
		namespaceField.setOpaque(false);
		namespaceField.setEditable(false);
		formPanel.add( namespaceField, FormLayout.RIGHT_FILL);

		formPanel.add( new JLabel("Default Service:"), FormLayout.LEFT);
		defaultServiceField = new JComboBox();
		defaultServiceField.setPreferredSize( new Dimension( 100, 22));
		formPanel.add( defaultServiceField, FormLayout.RIGHT_FILL);

		JPanel separator2 = new JPanel();
		separator2.setPreferredSize( new Dimension( 100, 5));
		separator2.setOpaque( false);
		formPanel.add( separator2, FormLayout.FULL);

		buttonPanel = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0));
		buttonPanel.setBorder( new EmptyBorder( 5, 0, 0, 0));
		cancelButton = new JButton( "Cancel");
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

		buttonPanel.add( okButton);
		buttonPanel.add( cancelButton);

		sourceField = new JTextArea();
//		sourceField.setOpaque( false);
		sourceField.setEditable( false);
		sourceField.setBackground( buttonPanel.getBackground());
		scrollpane = new JScrollPane( sourceField);
		scrollpane.setVerticalScrollBarPolicy( JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollpane.setHorizontalScrollBarPolicy( JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scrollpane.setPreferredSize( new Dimension( 100, 100));
		JPanel scrollpanel = new JPanel( new BorderLayout());
//		scrollpanel.setBorder( new EmptyBorder( 0, 5, 0, 5));
		scrollpanel.add( new JLabel("Source:"), BorderLayout.NORTH);
		scrollpanel.add( scrollpane, BorderLayout.CENTER);

		panel = new JPanel( new BorderLayout());
		panel.setBorder( new EmptyBorder( 5, 5, 5, 5));
		panel.add( formPanel, BorderLayout.NORTH);
		panel.add( scrollpanel, BorderLayout.CENTER);
		panel.add( buttonPanel, BorderLayout.SOUTH);

		setContentPane( panel);
		
		setDefaultCloseOperation( HIDE_ON_CLOSE);
	}
	
	private void okButtonPressed() {
//		properties.setName( titleField.getText());
//		properties.setArgument( argumentsField.getText());
		handler.setDefaultService( (ExchangerService)defaultServiceField.getSelectedItem());
		setVisible( false);
	}

	private void cancelButtonPressed() {
		setVisible( false);
	}

	/**
	 * Sets the properties for the dialog.
	 *
	 * @param handler the handler for this type of element.
	 * @param element the element to show the properties for.
	 */
	public void setProperties( ElementTypeHandler handler, Element element) {
		XDecorator decorator = handler.getDecorator();

		this.handler = handler;

		setTitle( decorator.getName( element)+" Properties");

		titleField.setText( decorator.getName( element));
		titleField.setCaretPosition(0);
		iconField.setIcon( decorator.getIcon( element));
		descriptionField.setText( decorator.getDescription( element));
		descriptionField.setCaretPosition(0);
		
		nameField.setText(DocumentUtilities.getName(element));
		nameField.setCaretPosition(0);
		namespaceField.setText( element.getNamespaceURI());
		namespaceField.setCaretPosition(0);

		defaultServiceField.removeAllItems();
		List<ExchangerService> services = handler.getServices();
		if ( services != null) {
			for ( int i = 0; i < services.size(); i++) {
				defaultServiceField.addItem(services.get(i));
			}
	
			defaultServiceField.setSelectedItem( handler.getDefaultService());
		}  
		
		sourceField.setText( element.toString());
		sourceField.setCaretPosition(0);

		scrollpane.doLayout();
		scrollpane.revalidate();
		panel.revalidate();
	}
} 
