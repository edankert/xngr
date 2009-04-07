/*
 * $Id: AboutDialog.java,v 1.1 2003/10/14 08:20:28 edankert Exp $
 *
 * Copyright (c) 2002-2003, Cladonia Ltd., All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without 
 * modification, are permitted provided that the following conditions are met:
 * * Redistributions of source code must retain the above copyright notice, 
 *	 this list of conditions and the following disclaimer.
 * * Redistributions in binary form must reproduce the above copyright 
 * 	 notice, this list of conditions and the following disclaimer in the 
 *	 documentation and/or other materials provided with the distribution. 
 * * Neither the name of 'Edwin Dankert' nor the names of its contributors 
 *	 may  be used to endorse or promote products derived from this software 
 *	 without specific prior written permission. 
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" 
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE 
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE 
 * ARE DISCLAIMED. IN NO EVENT SHALL THE REGENTS OR CONTRIBUTORS BE LIABLE FOR 
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL 
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR 
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER 
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, 
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE 
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.xngr.service.svg;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import org.bounce.FormLayout;
import org.bounce.LinkButton;
import org.bounce.QPanel;
import org.bounce.util.BrowserLauncher;

/**
 * The dialog that shows the SVG viewers identity.
 *
 * @version	$Revision: 1.1 $, $Date: 2003/10/14 08:20:28 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class AboutDialog extends JDialog {
	private static final long serialVersionUID = 5749012563989808415L;

	private static final Dimension SIZE = new Dimension( 300, 200);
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
		
		setTitle( "About SVG Viewer");
		
		QPanel formpanel = new QPanel( new FormLayout( 5, 3));
		formpanel.setBorder( 
					new CompoundBorder( 
						new LineBorder( Color.darkGray),
						new EmptyBorder( 5, 5, 5, 5)));

		formpanel.setGradientBackground( true);
		
		ImageIcon icon = new ImageIcon( getClass().getResource( "/org/xngr/service/svg/icons/SVGViewerIcon.gif"));
		SVGViewerIdentity identity = new SVGViewerIdentity();
		
		JPanel contentPane = new JPanel( new BorderLayout());
		
		JLabel titleField = new JLabel( identity.getTitle());
		Font prevFont = titleField.getFont();
		titleField.setFont( new Font( prevFont.getFontName(), Font.BOLD, prevFont.getSize() + 8));

		JLabel descriptionField = new JLabel( identity.getDescription());
		JLabel versionField = new JLabel( "Version: "+identity.getVersion());

		referenceField = new LinkButton( identity.getReference());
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

		JLabel copyrightField = new JLabel( identity.getCopyright());
		copyrightField.setHorizontalAlignment( SwingConstants.CENTER);

		JLabel iconField = new JLabel( icon);
		iconField.setBorder( new EmptyBorder( 0, 10, 0, 10));
		
		Box descriptionPanel = Box.createVerticalBox();
//		descriptionPanel.setOpaque( false);
		descriptionPanel.add( titleField);
		descriptionPanel.add( descriptionField);
		descriptionPanel.add( versionField);
		
		JPanel productPanel = new JPanel( new BorderLayout());
	
		productPanel.setOpaque( false);
		productPanel.add( descriptionPanel, BorderLayout.CENTER);
		productPanel.add( iconField, BorderLayout.EAST);
		productPanel.setBorder( new EmptyBorder( 5, 5, 10, 5));

		JButton okButton = new JButton( "OK");
		
		okButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				okButtonPressed();
			}
		});
		
		contentPane.setBorder( new EmptyBorder( 2, 2, 2, 2));
		
		copyrightField.setBorder( new EmptyBorder( 10, 0, 0, 0));
		
		JPanel buttonPanel = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0));
		buttonPanel.setBorder( new EmptyBorder( 5, 0, 3, 0));
		buttonPanel.add( okButton);

		formpanel.add( productPanel, FormLayout.FULL_FILL);
		formpanel.add( referenceField, FormLayout.FULL_FILL);
		formpanel.add( copyrightField, FormLayout.FULL_FILL);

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
