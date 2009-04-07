/*
 * $Id: AddressTableModel.java,v 1.1.1.1 2002/02/16 16:08:49 edankert Exp $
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

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * A Table model that allows for adding and removing address elements.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:49 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class AddressTableModel extends AbstractTableModel {
	private static final long serialVersionUID = 6862450469795641491L;

	private static final String[] COLUMN_NAMES = {"First name", "Last name"};

	private List<Element> addresses = null;

	/**
	 * Constructs an empty address table model.
	 */
	public AddressTableModel() {
		addresses = new ArrayList<Element>();
	}

	/**
	 * Sets a new list of addresses in the table model.
	 * 
	 * @param list
	 *            the list of addresses.
	 */
	public void setAddresses(NodeList list) {
		addresses = new ArrayList<Element>();

		if (list != null) {
			for (int i = 0; i < list.getLength(); i++) {
				addresses.add((Element)list.item(i));
			}
		}

		fireTableDataChanged();
	}

	/**
	 * Adds a new address to the table.
	 * 
	 * @param element
	 *            the new address element.
	 */
	public void addAddress(Element element) {
		addresses.add(element);

		fireTableRowsInserted(addresses.size() - 1, addresses.size());
	}

	/**
	 * Returns the address for the row index.
	 * 
	 * @param row
	 *            the row index of the address.
	 * 
	 * @return the address element.
	 */
	public Element getAddress(int row) {
		return (Element) addresses.get(row);
	}

	/**
	 * Removes an address from the table.
	 * 
	 * @param element
	 *            the address element.
	 */
	public void removeAddress(Element element) {
		int index = addresses.indexOf(element);
		addresses.remove(element);

		fireTableRowsDeleted(index, index);
	}

	/**
	 * Returns the number of addresses in the table.
	 * 
	 * @return the number of addresses.
	 */
	public int getRowCount() {
		return addresses.size();
	}

	/**
	 * Returns the name for a column.
	 * 
	 * @param column
	 *            the column to return the name for.
	 * 
	 * @return the name for the column.
	 */
	public String getColumnName(int column) {
		return COLUMN_NAMES[column];
	}

	/**
	 * Returns the number of columns.
	 * 
	 * @return the number of columns.
	 */
	public int getColumnCount() {
		return COLUMN_NAMES.length;
	}

	/**
	 * Returns the value for a row and column in the table.
	 * 
	 * @param row
	 *            the row to return the value for.
	 * @param column
	 *            the column to return the value for.
	 * 
	 * @return the value for the row and the column.
	 */
	public Object getValueAt(int row, int column) {
		String result = null;
		Element element = (Element) addresses.get(row);

		switch (column) {
		case 0:
			result = get(element, "firstname");
			break;

		case 1:
			result = get(element, "lastname");
			break;

		default:
			result = "ERROR";
			break;
		}

		return result;
	}

	/**
	 * Returns the class type for the specified column.
	 * 
	 * @param column
	 *            the index of the column.
	 * 
	 * @return always of type String.
	 */
	
	@SuppressWarnings("unchecked")
	public Class getColumnClass(int column) {
		return String.class;
	}

	// Helper method to get the value out of an element.
	private String get(Element element, String name) {
		String result = "";

		NodeList list = element.getElementsByTagName(name);
		if (list.getLength() > 0) {
			result = list.item(0).getTextContent();
		}

		return result;
	}
}
