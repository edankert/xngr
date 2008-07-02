/*
 * $Id: Shortcut.java,v 1.6 2007/06/28 13:14:21 edankert Exp $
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

package org.xngr.manager;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;

import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

import org.bounce.QButton;
import org.bounce.event.DoubleClickListener;
import org.bounce.event.PopupListener;
import org.bounce.image.ImageUtilities;
import org.xngr.registry.ExchangerService;

/**
 * Represents a shortcut to a service in the system.
 * 
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:21 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Shortcut extends QButton {
	private static final long serialVersionUID = -4453022125453133191L;
    
    private static final boolean DEBUG = false;
	private static final Font FONT = new Font( "Dialog", Font.PLAIN, 11);

	private static final Border BORDER = new EmptyBorder( 2, 2, 2, 2);
	private static final Dimension SIZE = new Dimension( 60, 80);

	private ExchangerService service = null;

	private JPopupMenu popup = null;
	private JMenuItem deleteMenuItem = null;
	private JMenuItem propertiesMenuItem = null;

	/**
	 * Constructor for the shortcut that is displayed on the desktop.
	 *
	 * @param text the text for the button.
	 * @param icon the button icon.
	 */
	public Shortcut( ExchangerService service) {
		super();
		
		setModel( new JToggleButton.ToggleButtonModel());

		if (DEBUG) System.out.println( "Shortcut("+service+")");
		
		this.service = service;
		
		ImageIcon image = service.getIcon();
		setToolTipText( service.getDescription());
		ImageIcon darkerImage = ImageUtilities.createDarkerImage( image);
		setIcon( image);
		setPressedIcon( darkerImage);
		setSelectedIcon( darkerImage);
		setFocusedSelectedIcon( darkerImage);
//		setSelectedFont( getFont().deriveFont( Font.BOLD));
//		setFocusedIcon( darkerImage);
		setLines( 2);

		setText( service.getName());
		setVerticalTextPosition( SwingConstants.BOTTOM);
		setHorizontalTextPosition( SwingConstants.CENTER);
		setFont( FONT);
//		setFont( getFont().deriveFont( Font.PLAIN));
		setPressedBackground( null);
		setFocusedRectangleMode( FOCUS_AROUND_TEXT);
	
		setBorder( BORDER);
		setPreferredSize( SIZE);
		
//		setDoubleClick( true);
		setOpaque( false);
		popup = new JPopupMenu();

		addMouseListener( new PopupListener() {
			public void popupTriggered( MouseEvent e) {
				popup.show( Shortcut.this, e.getX(), e.getY());
			}
		});
		
		addMouseListener( new DoubleClickListener() {
			public void doubleClicked( MouseEvent e) {
				propertiesMenuItem.getAction().actionPerformed( new ActionEvent( this, ActionEvent.ACTION_PERFORMED, "double.click"));
			}
		});

		deleteMenuItem = new JMenuItem( "Delete");
		deleteMenuItem.setEnabled( false);

		propertiesMenuItem = new JMenuItem( "Properties");
		propertiesMenuItem.setEnabled( false);
		propertiesMenuItem.setFont( propertiesMenuItem.getFont().deriveFont( Font.BOLD));

		popup.add( propertiesMenuItem);
		popup.addSeparator();
		popup.add( deleteMenuItem);
	}
	
	public void setDeleteAction( Action a) {
		deleteMenuItem.setAction( a);
	}

	public Action getDeleteAction() {
		return deleteMenuItem.getAction();
	}

	public void setPropertiesAction( Action a) {
		propertiesMenuItem.setAction( a);
	}

	public Action getPropertiesAction() {
		return propertiesMenuItem.getAction();
	}

	public ExchangerService getService() {
		return service;
	}
} 
