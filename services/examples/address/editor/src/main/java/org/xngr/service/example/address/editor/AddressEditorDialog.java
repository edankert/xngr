/*
 * $Id: AddressEditorDialog.java,v 1.1.1.1 2002/02/16 16:08:48 edankert Exp $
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

package org.xngr.service.example.address.editor;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * This dialog pops up when the user wants to edit an example-address.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:48 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class AddressEditorDialog extends JDialog {
	private static final long serialVersionUID = 5542434517236998641L;

	private static final Dimension SIZE = new Dimension(280, 340);

	private AddressEditorPanel panel = null;
	private Element element = null;
	private JButton okayButton = null;
	private JButton cancelButton = null;
	private boolean cancelled = false;

	/**
	 * Creates the editor dialog with a parent frame.
	 * 
	 * @param parent
	 *            the parent frame.
	 */
	public AddressEditorDialog(JFrame parent) {
		super(parent);

		setModal(true);
		setResizable(false);

		panel = new AddressEditorPanel();
		JPanel temp = new JPanel(new BorderLayout());
		temp.add(panel, BorderLayout.CENTER);
		JScrollPane scrollPane = new JScrollPane(temp, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

		JPanel mainPanel = new JPanel(new BorderLayout());
		this.setContentPane(mainPanel);
		mainPanel.add(scrollPane, BorderLayout.CENTER);
		mainPanel.setBorder(new EmptyBorder(2, 2, 2, 2));

		okayButton = new JButton("OK");
		cancelButton = new JButton("Cancel");
		okayButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.commit();
				cancelled = false;
				dispose();
			}
		});

		cancelButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelled = true;
				dispose();
			}
		});

		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				cancelled = true;
				dispose();
			}
		});

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));

		buttonPanel.setBorder(new EmptyBorder(5, 0, 3, 0));
		buttonPanel.add(cancelButton);
		buttonPanel.add(okayButton);
		cancelButton.setFont(cancelButton.getFont().deriveFont(Font.PLAIN));

		getRootPane().setDefaultButton(okayButton);

		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		Toolkit kit = Toolkit.getDefaultToolkit();
		Dimension screenSize = kit.getScreenSize();

		Point location = new Point();
		location.x = (screenSize.width - SIZE.width) / 2;
		location.y = (screenSize.height - SIZE.height) / 2;

		setLocation(location);
		setSize(SIZE);
	}

	/**
	 * Sets the to be edited element.
	 * 
	 * @param element
	 *            the to be edited element.
	 */
	public void setElement(Element element) {
		this.element = element;

		String title = getValue(element, "firstname") + " " + getValue(element, "lastname");

		if (title.equals("  ")) {
			title = "Address Properties";
		} else {
			title = "Address Properties: " + title;
		}

		setTitle(title);

		panel.setElement(element);
	}

	/**
	 * Returns the edited element.
	 * 
	 * @return the edited element.
	 */
	public Element getElement() {
		return element;
	}

	/**
	 * Returns true if the user cancelled the editing action.
	 * 
	 * @return true if the user cancelled the editing action.
	 */
	public boolean isCancelled() {
		return cancelled;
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
