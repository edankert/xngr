/*
 * $Id: ServicePropertiesDialog.java,v 1.6 2007/06/28 13:14:14 edankert Exp $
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
package org.xngr.manager.service;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import org.bounce.CenterLayout;
import org.bounce.FormLayout;
import org.bounce.LinkButton;
import org.bounce.QPanel;
import org.bounce.util.BrowserLauncher;
import org.xngr.registry.ExchangerService;
import org.xngr.registry.ServiceDocument;
import org.xngr.registry.properties.ServiceProperties;

/**
 * A dialog that displays the properties for a service.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServicePropertiesDialog extends JDialog {
	private static final long serialVersionUID = 1680141943717781027L;

    private static final Dimension SIZE = new Dimension( 350, 300);

	private ServiceProperties properties = null;

	private JPanel panel			= null;
	private QPanel formPanel		= null;
	private JPanel buttonPanel		= null;

	private JButton cancelButton	= null;
	private JButton okButton		= null;
	
	// The components that contain the values
	private JLabel iconField			= null;
	private JTextField titleField		= null;
	private JTextField descriptionField = null;
	private JTextField locationField	= null;

	private JTextField authorField		= null;
	private LinkButton referenceField	= null;
	private JTextField versionField		= null;
	private JLabel copyrightField	= null;

	/**
	 * Constructs the dialog that shows the properties for 
	 * a service.
	 *
	 * @param frame the parent frame.
	 */
	public ServicePropertiesDialog( JFrame frame) {
		super( frame, true);
		
		setResizable( false);
		
		setSize( SIZE);
		
		formPanel = new QPanel( new FormLayout( 5, 3));
		formPanel.setBorder( 
					new CompoundBorder( 
						new LineBorder( Color.darkGray),
						new EmptyBorder( 5, 5, 5, 5)));

		formPanel.setGradientBackground( true);
//		formPanel.setBackground( Color.white);
		
		iconField = new JLabel();
		iconField.setBorder( new EmptyBorder( 5, 10, 5, 5));

		JPanel titlePanel = new JPanel( new CenterLayout( CenterLayout.VERTICAL));
		titleField = new JTextField();
		titlePanel.setOpaque( false);
		titlePanel.add( titleField, CenterLayout.CENTER);

		JPanel iconTitlePanel = new JPanel( new BorderLayout());
		iconTitlePanel.setOpaque( false);
		iconTitlePanel.add( iconField, BorderLayout.EAST);
		iconTitlePanel.add( titlePanel, BorderLayout.CENTER);
	
		formPanel.add( iconTitlePanel, FormLayout.FULL_FILL);

		formPanel.add( new JLabel("Description:"), FormLayout.LEFT);
		descriptionField = new JTextField();
		descriptionField.setBorder(null);
		descriptionField.setEditable(false);
		descriptionField.setOpaque(false);
		descriptionField.setPreferredSize( titleField.getPreferredSize());
		formPanel.add( descriptionField, FormLayout.RIGHT_FILL);

		formPanel.add( new JLabel("Location:"), FormLayout.LEFT);
		locationField = new JTextField();
		locationField.setBorder(null);
		locationField.setPreferredSize( titleField.getPreferredSize());
		locationField.setOpaque(false);
		locationField.setEditable(false);
		formPanel.add( locationField, FormLayout.RIGHT_FILL);

		JPanel separator1 = new JPanel();
		separator1.setPreferredSize( new Dimension( 100, 10));
		separator1.setOpaque( false);
		formPanel.add( separator1, FormLayout.FULL);

		formPanel.add( new JLabel("Version:"), FormLayout.LEFT);
		versionField = new JTextField();
		versionField.setBorder(null);
		versionField.setEditable(false);
		versionField.setPreferredSize( titleField.getPreferredSize());
		versionField.setOpaque(false);
		formPanel.add( versionField, FormLayout.RIGHT_FILL);

		formPanel.add( new JLabel("Author:"), FormLayout.LEFT);
		authorField = new JTextField();
		authorField.setBorder(null);
		authorField.setEditable(false);
		authorField.setPreferredSize( titleField.getPreferredSize());
		authorField.setOpaque(false);
		formPanel.add( authorField, FormLayout.RIGHT_FILL);

		formPanel.add( new JLabel( "Reference:"), FormLayout.LEFT);
		referenceField = new LinkButton();
		referenceField.setHorizontalAlignment( SwingConstants.LEFT);
		referenceField.setPreferredSize( titleField.getPreferredSize());
		referenceField.setForeground( Color.blue);
		referenceField.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				try {
					String url = referenceField.getText();

//					if ( !url.startsWith( "http://")) {
//						url = "http://"+url;
//					}
					
					BrowserLauncher.openURL( url);
				} catch( Exception ex) {
					ex.printStackTrace();
				}
			}
		});

		formPanel.add( referenceField, FormLayout.RIGHT_FILL);

		copyrightField = new JLabel("", JLabel.CENTER);
		copyrightField.setFont( titleField.getFont());
		copyrightField.setForeground( titleField.getForeground());
		copyrightField.setPreferredSize( titleField.getPreferredSize());
		formPanel.add( copyrightField, FormLayout.FULL_FILL);

		buttonPanel = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0));
		buttonPanel.setBorder( new EmptyBorder( 5, 0, 5, 0));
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

		panel = new JPanel( new BorderLayout());
		panel.setBorder( new EmptyBorder( 2, 2, 2, 2));
		panel.add( formPanel, BorderLayout.CENTER);
		panel.add( buttonPanel, BorderLayout.SOUTH);
		setContentPane( panel);
		
		setDefaultCloseOperation( HIDE_ON_CLOSE);
	}

	/**
	 * Sets the properties for the dialog. 
	 *
	 * @param service the service to show the properties for.
	 */
	public void setProperties( ExchangerService service) {
		setTitle( service.getName()+" Properties");
		this.properties = service.getServiceProperties();
		ServiceDocument document = service.getServiceDocument();

		iconField.setIcon( service.getIcon());
		titleField.setText( properties.getName());
		titleField.setCaretPosition( 0);
		descriptionField.setText( properties.getDescription());
		descriptionField.setCaretPosition( 0);
		locationField.setText( properties.getLocation());
		locationField.setCaretPosition( 0);
		versionField.setText( document.getVersion());
		authorField.setText( document.getAuthor());
		authorField.setCaretPosition( 0);
		referenceField.setText( document.getReference());
		copyrightField.setText( document.getCopyright());
	}

	// The ok button is pressed.	
	private void okButtonPressed() {
		properties.setName( titleField.getText());
		setVisible( false);
	}

	// The cancel button is pressed.
	private void cancelButtonPressed() {
		setVisible( false);
	}
} 
