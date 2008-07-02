/*
 * $Id: Desktop.java,v 1.6 2007/06/28 13:14:21 edankert Exp $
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

import java.awt.BorderLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Enumeration;

import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;

import org.xngr.manager.properties.DesktopProperties;
import org.xngr.utils.ui.View;

/**
 * The desktop frame, displays the desktop services buttons and 
 * allows for adding, removing and opening services that are 
 * placed on the desktop.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 13:14:21 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Desktop extends View {
	private static final long serialVersionUID = 573726953843046564L;

    private static final boolean DEBUG = false;

	private DesktopPanel desktopPanel = null;
	private JScrollPane scrollPane = null;
	private ButtonGroup group = null;
	private JToolBar toolbar = null;
	
	/**
	 * Constructor for the desktop.
	 */
	public Desktop( DesktopProperties properties) {
		super();

		if (DEBUG) System.out.println( "Desktop()");
		
		setTitle("Desktop");
		setIconImage( new ImageIcon( getClass().getResource( "/org/xngr/browser/icons/DesktopIcon.gif")).getImage());

		group = new ButtonGroup();		
		JPanel mainPanel = new JPanel( new BorderLayout());
		
		desktopPanel = new DesktopPanel();
		toolbar = new JToolBar();
		toolbar.setFloatable( false);
		
		scrollPane = new JScrollPane(	desktopPanel,
										JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
										JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

//		scrollPane.setBorder( new LineBorder( Color.darkGray));

		/**
		 * Work around to make sure the scroll pane shows the vertical 
		 * scrollbar for the first time when resized to a size small enough.
		 * JDK 1.3.0-C 
		 *
		 * Got work around from Bug ID: 4243631 (It should be fixed...)
		 *
		 * ED: Check with JDK1.4
		 */
		scrollPane.getViewport().addComponentListener( new ComponentAdapter() {
			public void componentResized( ComponentEvent e) {
				scrollPane.doLayout();
			}
		});
			
		this.setContentPane( mainPanel); 
		mainPanel.add( toolbar, BorderLayout.NORTH);
		mainPanel.add( scrollPane, BorderLayout.CENTER);
		
		setDefaultCloseOperation( DO_NOTHING_ON_CLOSE);

		addWindowListener( new WindowAdapter() {
			public void windowClosing( WindowEvent e) {
				close();
			}
		});
	}
	
	/**
	 * Adds a shortcut button to the desktop.
	 *
	 * @param the shortcut button.
	 */
	public void addShortcut( Shortcut shortcut) {
		if (DEBUG) System.out.println( "Desktop.addShortcut( "+shortcut+")");
		int components = desktopPanel.getComponentCount();
		
		for ( int i = 0; i < components; i++) {
			Shortcut component = (Shortcut)desktopPanel.getComponent( i);
			
			if ( shortcut.getText().compareToIgnoreCase( component.getText()) <= 0) {
				group.add( shortcut);

				if ( i == 0) {
					shortcut.setSelected( true);
				}

				desktopPanel.add( shortcut, i);
				desktopPanel.revalidate();
				return;
			}
		}
		
		group.add( shortcut);

		if ( components == 0) {
			shortcut.setSelected( true);
		}

		desktopPanel.add( shortcut);
		desktopPanel.revalidate();

	}

	/**
	 * Removes a shortcut button from the desktop.
	 *
	 * @param the shortcut button.
	 */
	public void removeShortcut( Shortcut shortcut) {
		if (DEBUG) System.out.println( "Desktop.removeShortcut( "+shortcut+")");

		group.remove( shortcut);
		desktopPanel.remove( shortcut);
		desktopPanel.revalidate();
		desktopPanel.repaint();
	}

	/**
	 * Returns the toolbar.
	 *
	 * @param the toolbar.
	 */
	public JToolBar getToolBar() {
		return toolbar;
	}

	/**
	 * Returns the currently selected shortcut.
	 *
	 * @retun the selected shortcut button.
	 */
	public Shortcut getSelectedShortcut() {
		Enumeration<AbstractButton> e = group.getElements();
		
		while (e.hasMoreElements()) {
			Shortcut shortcut = (Shortcut)e.nextElement();
			
			if ( shortcut.isSelected()) {
				return shortcut;
			}
		}

		return null;
	}
} 
