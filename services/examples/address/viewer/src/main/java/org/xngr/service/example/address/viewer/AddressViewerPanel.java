/*
 * $Id: AddressViewerPanel.java,v 1.1.1.1 2002/02/16 16:08:38 edankert Exp $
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
import java.awt.Font;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * A panel that shows the Address element.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:38 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class AddressViewerPanel extends JPanel {
	private static final long serialVersionUID = 1668871355839094113L;

	private JLabel titleField = null;

	private JLabel streetField = null;
	private JLabel cityField = null;
	private JLabel countryField = null;

	private JLabel phoneField = null;
	private JLabel mobileField = null;
	private JLabel emailField = null;
	private JLabel faxField = null;

	/**
	 * Constructs and lays out the panel.
	 */
	public AddressViewerPanel() {
		super(new BorderLayout());

		Box box = new Box(BoxLayout.Y_AXIS);
		// Create the fields to the panel...
		titleField = getTitleField();

		emailField = getNormalField();
		phoneField = getNormalField();
		mobileField = getNormalField();
		faxField = getNormalField();

		streetField = getNormalField();
		cityField = getNormalField();
		countryField = getNormalField();

		// Add the fields to the panel...
		box.add(titleField);
		box.add(getSeparator());
		box.add(streetField);
		box.add(cityField);
		box.add(countryField);
		box.add(getSeparator());
		box.add(phoneField);
		box.add(mobileField);
		box.add(emailField);
		box.add(faxField);

		box.setBackground(Color.white);
		setBorder(new EmptyBorder(0, 2, 2, 2));

		add(box, BorderLayout.CENTER);
	}

	/**
	 * Sets the current element values on the components on the panel.
	 * 
	 * @param element
	 *            the address element.
	 */
	public void setElement(Element element) {
		// Set the title field text..
		titleField.setText(getValue(element, "firstname") + " " + getValue(element, "lastname"));

		setText(streetField, getValue(element, "street"));
		setText(cityField, getValue(element, "city") + " " + getValue(element, "zip"));
		setText(countryField, getValue(element, "country"));

		setText(phoneField, getValue(element, "phone"));
		setText(mobileField, getValue(element, "mobile"));
		setText(emailField, getValue(element, "email"));
		setText(faxField, getValue(element, "fax"));
	}

	// Helper method to set the text on a label and will set
	// the label to not visible if the value is empty...
	private void setText(JLabel label, String value) {
		if (value.equals("")) {
			label.setVisible(false);
		} else {
			label.setVisible(true);
			label.setText(value);
		}
	}

	// Helper method to create a title field...
	private JLabel getTitleField() {
		JLabel label = new JLabel();
		label.setBorder(null);
		label.setForeground(Color.black);
		label.setFont(label.getFont().deriveFont((float) 18));

		return label;
	}

	// Helper method to create a normal field...
	private JLabel getNormalField() {
		JLabel label = new JLabel();
		label.setBorder(null);
		label.setForeground(Color.black);
		label.setFont(label.getFont().deriveFont(Font.PLAIN));

		return label;
	}

	// Helper method to create a seperator...
	private JPanel getSeparator() {
		JPanel separator = new JPanel();
		separator.setPreferredSize(new Dimension(100, 10));
		separator.setOpaque(false);
		return separator;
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
