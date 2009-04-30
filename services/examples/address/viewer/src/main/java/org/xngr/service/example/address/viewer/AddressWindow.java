/*
 * $Id: AddressWindow.java,v 1.1.1.1 2002/02/16 16:08:38 edankert Exp $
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

package org.xngr.service.example.address.viewer;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * This window is able to show one Address element and has a button allowing for
 * a change of the element.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:38 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class AddressWindow extends JFrame implements ActionListener {
	private static final long serialVersionUID = -6114361093967075710L;

	private static final Dimension SIZE = new Dimension(275, 240);

	private static Point lastPosition = null;

	private AddressViewerPanel panel = null;
	private Element element = null;
	private JButton okButton = null;

	/**
	 * Creates the window to show the Address element.
	 */
	public AddressWindow() {

		setResizable(false);

		setIconImage(new ImageIcon(this.getClass().getResource("/org/xngr/service/example/address/viewer/icons/AddressIcon.gif")).getImage());

		panel = new AddressViewerPanel();
		JScrollPane scrollPane = new JScrollPane(panel, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

		scrollPane.setBorder(new LineBorder(Color.darkGray));

		JPanel mainPanel = new JPanel(new BorderLayout());
		this.setContentPane(mainPanel);
		mainPanel.add(scrollPane, BorderLayout.CENTER);
		mainPanel.setBorder(new EmptyBorder(2, 2, 2, 2));

		okButton = new JButton("OK");
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));

		buttonPanel.setBorder(new EmptyBorder(5, 0, 3, 0));
		buttonPanel.add(okButton);
		okButton.addActionListener(this);
		getRootPane().setDefaultButton(okButton);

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

		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				lastPosition = getLocationOnScreen();
				setVisible(false);
			}
		});
	}

	/**
	 * Sets the address element in the display panel and sets the window title.
	 * 
	 * @param element
	 *            the Address element.
	 */
	public void setElement(Element element) {
		this.element = element;
		panel.setElement(element);

		setTitle(getTitleValue());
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

	// Returns the title for this window
	private String getTitleValue() {
		String result = "Address";

		if (element != null) {
			result = getValue(element, "firstname") + " " + getValue(element, "lastname");
		}

		return result;
	}

	private String getValue(Element parent, String name) {
		String result = "";

		NodeList list = parent.getElementsByTagName(name);
		if (list.getLength() > 0) {
			result = list.item(0).getTextContent();
		}

		return result;
	}
}
