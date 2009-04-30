/*
 * $Id: EmailWindow.java,v 1.1.1.1 2002/02/16 16:09:02 edankert Exp $
 *
 * Copyright (c) 2002, Edwin Dankert, All rights reserved.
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

package org.xngr.service.example.email;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * This window shows an email editor.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:09:02 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class EmailWindow extends JFrame implements ActionListener {
	private static final long serialVersionUID = -6696344182756231698L;

	private static final Dimension SIZE = new Dimension(370, 250);

	private static Point lastPosition = null;

	/**
	 * Creates the window to edit an email.
	 */
	public EmailWindow(Element element) {

		setResizable(false);

		setIconImage(new ImageIcon(this.getClass().getResource("/org/xngr/service/example/email/icons/EmailIcon.gif")).getImage());

		JPanel northPanel = new JPanel(new GridBagLayout());
		northPanel.setBorder(new EmptyBorder(0, 0, 5, 0));
		GridBagConstraints gbc = new GridBagConstraints();

		gbc.gridx = 0;
		gbc.gridy = GridBagConstraints.RELATIVE;
		gbc.gridheight = 1;
		gbc.gridwidth = 1;
		gbc.weightx = 0;
		gbc.insets = new Insets(2, 5, 0, 0);
		gbc.anchor = GridBagConstraints.EAST;

		// The to field...
		JTextField toField = new JTextField(getValue(element, "firstname") + " " + getValue(element, "lastname") + " (" + getValue(element, "email") + ")");
		toField.setEditable(false);
		toField.setPreferredSize(new Dimension(300, 21));

		gbc.anchor = GridBagConstraints.WEST;
		gbc.gridx = 0;
		gbc.fill = GridBagConstraints.NONE;
		northPanel.add(new JLabel("To:"), gbc);

		gbc.anchor = GridBagConstraints.WEST;
		gbc.gridx = 1;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		northPanel.add(toField, gbc);

		// The subject field...
		JTextField subjectField = new JTextField();

		gbc.anchor = GridBagConstraints.WEST;
		gbc.gridx = 0;
		gbc.fill = GridBagConstraints.NONE;
		northPanel.add(new JLabel("Subject:"), gbc);

		gbc.anchor = GridBagConstraints.WEST;
		gbc.gridx = 1;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		northPanel.add(subjectField, gbc);

		JScrollPane scrollPane = new JScrollPane(new JTextArea(), JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

		JPanel mainPanel = new JPanel(new BorderLayout());
		this.setContentPane(mainPanel);
		mainPanel.add(northPanel, BorderLayout.NORTH);
		mainPanel.add(scrollPane, BorderLayout.CENTER);
		mainPanel.setBorder(new EmptyBorder(2, 2, 2, 2));

		JButton sendButton = new JButton("Send");
		sendButton.addActionListener(this);

		JButton cancelButton = new JButton("Cancel");
		cancelButton.addActionListener(this);

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
		buttonPanel.setBorder(new EmptyBorder(5, 0, 3, 0));
		buttonPanel.add(sendButton);
		buttonPanel.add(cancelButton);

		getRootPane().setDefaultButton(sendButton);

		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		if (lastPosition == null) {
			Toolkit kit = Toolkit.getDefaultToolkit();
			Dimension screenSize = kit.getScreenSize();
	
			Point location = new Point();
			location.x = (screenSize.width - SIZE.width) / 2;
			location.y = (screenSize.height - SIZE.height) / 2;
	
			lastPosition = location;
		}

		setLocation(lastPosition);
		setSize(SIZE);

		setTitle(getValue(element, "firstname") + " " + getValue(element, "lastname"));

		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				lastPosition = getLocationOnScreen();
				setVisible(false);
			}
		});
	}

	private String getValue(Element parent, String name) {
		String result = "";

		NodeList list = parent.getElementsByTagName(name);
		if (list.getLength() > 0) {
			result = list.item(0).getTextContent();
		}

		return result;
	}

	/**
	 * The change button has been pressed, show the editor dialog!
	 * 
	 * @param e
	 *            the event from the change button.
	 */
	public void actionPerformed(ActionEvent e) {
		lastPosition = getLocationOnScreen();
		setVisible(false);
	}
}
