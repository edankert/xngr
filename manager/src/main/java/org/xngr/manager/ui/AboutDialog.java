/*
 * $Id: AboutDialog.java,v 1.6 2007/06/28 13:14:22 edankert Exp $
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
package org.xngr.manager.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import org.bounce.FormLayout;
import org.bounce.LinkButton;
import org.bounce.QPanel;

/**
 * The dialog that shows the eXchaNGeR identity.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:22 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class AboutDialog extends JDialog {
	private static final long serialVersionUID = 2352414337707668204L;

    private static final Dimension SIZE = new Dimension( 350, 200);
	private LinkButton referenceField  = null;

	/**
	 * The constructor for the about dialog.
	 *
	 * @param frame the parent frame.
	 */
	public AboutDialog( JFrame frame) {
		super( frame, false);
		
		setResizable( false);
		
		setSize( SIZE);
		
		setTitle( "About Xngr");
		
		QPanel formpanel = new QPanel( new FormLayout( 5, 3));
		formpanel.setBorder( 
					new CompoundBorder( 
						new LineBorder( Color.darkGray),
						new EmptyBorder( 5, 5, 5, 5)));

		formpanel.setGradientBackground( true);
		
		ImageIcon icon = new ImageIcon( getClass().getResource( "/org/xngr/manager/icons/XngrIcon.gif"));
//		ExchangerIdentity identity = ExchangerIdentity.getIdentity();
		
		JPanel contentPane = new JPanel( new BorderLayout());
		
//		JLabel titleField = new JLabel( identity.getTitle());
//		Font prevFont = titleField.getFont();
//		titleField.setFont( new Font( prevFont.getFontName(), Font.BOLD, prevFont.getSize() + 8));
//
//		JLabel descriptionField = new JLabel( identity.getDescription());
//		JLabel versionField = new JLabel( "Version: "+identity.getVersion());
//
//		referenceField = new LinkButton( identity.getReference());
//		referenceField.setHorizontalAlignment( SwingConstants.CENTER);
//		referenceField.setForeground( Color.blue);
//		referenceField.addActionListener( new ActionListener() {
//			public void actionPerformed( ActionEvent e) {
//				try {
//					BrowserLauncher.openURL( referenceField.getText());
//				} catch( Exception ex) {
//					ex.printStackTrace();
//				}
//			}
//		});
//
//		JLabel copyrightField = new JLabel( identity.getCopyright());
//		copyrightField.setHorizontalAlignment( SwingConstants.CENTER);
//
//		JLabel iconField = new JLabel( icon);
//		iconField.setBorder( new EmptyBorder( 0, 10, 0, 10));
//		
//		Box descriptionPanel = Box.createVerticalBox();
////		descriptionPanel.setOpaque( false);
//		descriptionPanel.add( titleField);
//		descriptionPanel.add( descriptionField);
//		descriptionPanel.add( versionField);
		
		JPanel productPanel = new JPanel( new BorderLayout());
	
		productPanel.setOpaque( false);
//		productPanel.add( descriptionPanel, BorderLayout.CENTER);
//		productPanel.add( iconField, BorderLayout.EAST);
		productPanel.setBorder( new EmptyBorder( 5, 5, 10, 5));

		JButton okButton = new JButton( "OK");
		
		okButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				okButtonPressed();
			}
		});
		
		contentPane.setBorder( new EmptyBorder( 2, 2, 2, 2));
		
//		copyrightField.setBorder( new EmptyBorder( 10, 0, 0, 0));
		
		JPanel buttonPanel = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0));
		buttonPanel.setBorder( new EmptyBorder( 5, 0, 3, 0));
		buttonPanel.add( okButton);

		formpanel.add( productPanel, FormLayout.FULL_FILL);
		formpanel.add( referenceField, FormLayout.FULL_FILL);
//		formpanel.add( copyrightField, FormLayout.FULL_FILL);

		contentPane.add( formpanel, BorderLayout.CENTER);
		contentPane.add( buttonPanel, BorderLayout.SOUTH);
		
		setContentPane( contentPane);
		
		getRootPane().setDefaultButton( okButton);
		setDefaultCloseOperation( HIDE_ON_CLOSE);
	}
	// Ok button handler
	private void okButtonPressed() {
		setVisible( false);
	}
} 
