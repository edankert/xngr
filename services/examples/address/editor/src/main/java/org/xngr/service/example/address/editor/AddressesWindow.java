/*
 * $Id: AddressesWindow.java,v 1.1.1.1 2002/02/16 16:08:51 edankert Exp $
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
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;

import org.w3c.dom.Element;
import org.xngr.service.example.address.editor.action.AddAddressAction;
import org.xngr.service.example.address.editor.action.ChangeAddressAction;
import org.xngr.service.example.address.editor.action.ExitAddressesWindowAction;
import org.xngr.service.example.address.editor.action.RemoveAddressAction;

/**
 * Shows the window for the addresses table.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:51 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class AddressesWindow extends JFrame {
	private static final long serialVersionUID = -1154614040909996106L;

	private AddAddressAction addAddress = null;
	private RemoveAddressAction removeAddress = null;
	private ChangeAddressAction changeAddress = null;
	private ExitAddressesWindowAction exitAddressesWindow = null;

	private JPopupMenu addressPopup = null;

	private JTable addressTable = null;
	private AddressTableModel addressModel = null;

	private JPanel main = null;

	/**
	 * Creates a window that shows all addresses for a example-addresses element
	 * in a table.
	 * 
	 * @param element
	 *            the example-addresses element.
	 */
	public AddressesWindow(Element element) {
		super();

		setIconImage(new ImageIcon(this.getClass().getResource("/org/xngr/service/example/address/editor/icons/AddressesIcon.gif")).getImage());
		setTitle("Example Addresses");

		// Create the table and the model...
		addressModel = new AddressTableModel();
		addressTable = new JTable(addressModel);
		JScrollPane scrollpane = new JScrollPane(addressTable);

		// Add the listeners to the table.
		addressTable.addMouseListener(new MouseAdapter() {
			public void mouseReleased(MouseEvent e) {
				int row = addressTable.getSelectedRow();

				if (row != -1) { // A row is selected...
					Element address = addressModel.getAddress(row);

					if (address != null) { // There is an element at the row.
						if (e.isPopupTrigger()) {
							popupTriggered(e, address);
						}
						if (e.getClickCount() == 2) {
							doubleClicked(e, address);
						}
					}
				}
			}
		});

		main = new JPanel(new BorderLayout());
		main.add(scrollpane, BorderLayout.CENTER);

		// Create the actions...
		addAddress = new AddAddressAction(this, addressModel, element);
		removeAddress = new RemoveAddressAction(addressModel, element);
		changeAddress = new ChangeAddressAction(this);
		exitAddressesWindow = new ExitAddressesWindowAction(this, element);

		addressPopup = createAddressPopup();

		setJMenuBar(createMenuBar());

		setSize(new Dimension(300, 300));

		Toolkit kit = Toolkit.getDefaultToolkit();
		Dimension screenSize = kit.getScreenSize();
		Point location = new Point();

		location.x = (screenSize.width - 300) / 2;
		location.y = (screenSize.height - 300) / 2;

		setLocation(location);

		setContentPane(main);

		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				exitAddressesWindow.actionPerformed(new ActionEvent(this, 0, ""));
			}
		});

		addressModel.setAddresses(element.getElementsByTagName("address"));
	}

	private JPopupMenu createAddressPopup() {
		JPopupMenu popup = null;

		popup = new JPopupMenu();
		JMenuItem defaultMenu = new JMenuItem(changeAddress);
		defaultMenu.setFont(defaultMenu.getFont().deriveFont(Font.BOLD));
		popup.add(defaultMenu);
		popup.add(removeAddress);

		return popup;
	}

	private JMenuBar createMenuBar() {
		JMenuBar menubar = new JMenuBar();
		JMenu filemenu = new JMenu("File");

		menubar.add(filemenu);

		filemenu.add(addAddress);
		filemenu.add(changeAddress);
		filemenu.add(removeAddress);

		filemenu.addSeparator();

		filemenu.add(exitAddressesWindow);

		filemenu.addMenuListener(new MenuListener() {
			public void menuDeselected(MenuEvent e) {
			}

			public void menuCanceled(MenuEvent e) {
			}

			public void menuSelected(MenuEvent e) {
				int selectedIndex = addressTable.getSelectedRow();

				if (selectedIndex != -1) {
					Element address = addressModel.getAddress(selectedIndex);

					changeAddress.setEnabled(true);
					removeAddress.setEnabled(true);
					changeAddress.setAddress(address);
					removeAddress.setAddress(address);
				} else {
					changeAddress.setEnabled(false);
					removeAddress.setEnabled(false);
				}
			}
		});

		return menubar;
	}

	// Only happens when an address has been selected...
	private void doubleClicked(MouseEvent e, Element address) {
		changeAddress.setAddress(address);
		changeAddress.actionPerformed(new ActionEvent(this, 0, ""));
	}

	// Only happens when an address has been selected...
	private void popupTriggered(MouseEvent e, Element address) {
		changeAddress.setEnabled(true);
		removeAddress.setEnabled(true);

		changeAddress.setAddress(address);
		removeAddress.setAddress(address);
		addressPopup.show((Component) e.getSource(), e.getX(), e.getY());
	}
}
