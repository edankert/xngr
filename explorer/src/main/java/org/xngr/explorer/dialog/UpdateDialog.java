/*
 * $Id: UpdateDialog.java,v 1.3 2007/06/28 13:14:22 edankert Exp $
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
package org.xngr.explorer.dialog;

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
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import org.bounce.FormLayout;
import org.bounce.LinkButton;
import org.bounce.QPanel;
import org.bounce.util.BrowserLauncher;

/**
 * The dialog that indicates wether there is an update available.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class UpdateDialog extends JDialog {
	private static final long serialVersionUID = 6560691517667997276L;

    private static final Dimension SIZE = new Dimension( 300, 200);
	private LinkButton referenceField  = null;

	/**
	 * The constructor for the about dialog.
	 *
	 * @param frame the parent frame.
	 */
	public UpdateDialog( JFrame frame, String version, String features, String url) {
		super( frame, false);
		
		setResizable( false);
		
		setSize( SIZE);
		
		setTitle( "Version "+version+" Available");
		
		QPanel formpanel = new QPanel( new BorderLayout( 0, 5));
		formpanel.setBorder( 
					new CompoundBorder( 
						new LineBorder( Color.darkGray),
						new EmptyBorder( 5, 5, 5, 5)));

		formpanel.setGradientBackground( true);
		
		JLabel titleField = new JLabel( "eXchaNGeR version "+version+"");
		Font prevFont = titleField.getFont();
		titleField.setFont( new Font( prevFont.getFontName(), Font.BOLD, prevFont.getSize() + 8));
		titleField.setHorizontalAlignment( SwingConstants.CENTER);
		titleField.setPreferredSize( new Dimension( 280, titleField.getPreferredSize().height));
		
		JLabel titleDescField = new JLabel( "is available for download");
		prevFont = titleDescField.getFont();
		titleDescField.setFont( new Font( prevFont.getFontName(), Font.BOLD, prevFont.getSize() + 4));
		titleDescField.setHorizontalAlignment( SwingConstants.CENTER);

		JPanel titlePanel = new JPanel( new FormLayout( 3, 5));
		titlePanel.setOpaque( false);
		titlePanel.add( titleField, FormLayout.FULL);
		titlePanel.add( titleDescField, FormLayout.FULL_FILL);

		JTextArea descriptionField = new JTextArea( features);
		descriptionField.setEditable( false);
		descriptionField.setOpaque( false);

		referenceField = new LinkButton( url);
		referenceField.setBorder( new EmptyBorder( 20, 0, 0, 0));
		referenceField.setHorizontalAlignment( SwingConstants.CENTER);
		referenceField.setForeground( Color.blue);
		referenceField.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				try {
					BrowserLauncher.openURL( referenceField.getText());
				} catch( Exception ex) {
					ex.printStackTrace();
				}
			}
		});

		JButton okButton = new JButton( "OK");
		
		okButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				okButtonPressed();
			}
		});
		
		JPanel contentPane = new JPanel( new BorderLayout());
		contentPane.setBorder( new EmptyBorder( 2, 2, 2, 2));
		
		JPanel buttonPanel = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0));
		buttonPanel.setBorder( new EmptyBorder( 5, 0, 3, 0));
		buttonPanel.add( okButton);

		formpanel.add( titlePanel, BorderLayout.NORTH);
		formpanel.add( descriptionField, BorderLayout.CENTER);
		formpanel.add( referenceField, BorderLayout.SOUTH);

		contentPane.add( formpanel, BorderLayout.CENTER);
		contentPane.add( buttonPanel, BorderLayout.SOUTH);
		
		setContentPane( contentPane);
		
		getRootPane().setDefaultButton( okButton);
		setDefaultCloseOperation( HIDE_ON_CLOSE);
		
		pack();
	}

	// Ok button handler
	private void okButtonPressed() {
		setVisible( false);
	}
} 
