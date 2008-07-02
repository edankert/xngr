/*
 * $Id: SelectCategoryDialog.java,v 1.3 2007/06/28 13:14:19 edankert Exp $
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

package org.xngr.explorer.document;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;

import org.xngr.explorer.CategoryNode;
import org.xngr.explorer.ExplorerNode;
import org.xngr.explorer.TreePanel;
import org.xngr.explorer.TreePanelListener;

/**
 * A dialog that allows for selecting a category.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:19 $ 
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class SelectCategoryDialog extends JDialog {
	private static final long serialVersionUID = -223797856009620041L;

    private static final CompoundBorder BEVEL_BORDER = new CompoundBorder( 
														new BevelBorder( BevelBorder.LOWERED, Color.white, new Color( 204, 204, 204), new Color( 204, 204, 204), new Color( 102, 102, 102)), 
														new EmptyBorder( 0, 2, 0, 0));

	private static final Dimension SIZE = new Dimension( 325, 275);
	private static CategoryNode selectedNode = null;

	private CategoryNode root = null;
	private TreePanel tree = null;

	private JLabel categoryField = null;

	private JButton okayButton = null;
	private JButton cancelButton = null;
	private boolean cancelled = false;
	
	/**
	 * Creates a modal dialog that allows for selecting 
	 * the category.
	 *
	 * @param parent the parent frame.
	 */
	public SelectCategoryDialog( JFrame parent, DocumentCategory root) {
		super( parent);
		
		setModal( true);
		setTitle( "Move Document");
		setResizable( true);
		
		this.root = new CategoryNode( root);
		
		tree = new TreePanel( this.root);
		tree.addTreePanelListener( new TreePanelListener() {
			public void popupTriggered( MouseEvent event, ExplorerNode node) {}
		
			public void doubleClicked( MouseEvent event, ExplorerNode node) {
				if ( node.getChildCount() == 0) {
					selectedNode = (CategoryNode)tree.getSelectedNode();
					cancelled = false;

					setVisible(false);
				}
			}
	
			public void selectionChanged( ExplorerNode node) {
				if ( node != null) {
					categoryField.setText( ((CategoryNode)node).getName());
					categoryField.setIcon( ((CategoryNode)node).getIcon());
					okayButton.setEnabled( true);
				} else {
					categoryField.setText( "");
					categoryField.setIcon( null);
					okayButton.setEnabled( false);
				}
			}
		});
		tree.setBorder( new EtchedBorder());
		
		JLabel descriptionLabel = new JLabel( "Move the selected document to the category:");
		descriptionLabel.setFont( descriptionLabel.getFont().deriveFont( Font.PLAIN));
		descriptionLabel.setForeground( Color.black);
		descriptionLabel.setBorder( new EmptyBorder( 0, 0, 5, 0));
		descriptionLabel.setHorizontalAlignment( JLabel.LEFT);

		JLabel categoryLabel = new JLabel( "Category:");
		categoryField = new JLabel();
		categoryField.setBorder( new CompoundBorder( 
									new EmptyBorder( 3, 2, 3, 2),
									BEVEL_BORDER));
		categoryField.setForeground( Color.black);
		categoryField.setPreferredSize( new Dimension( 100, 22));
		
		okayButton = new JButton("OK");
		cancelButton = new JButton("Cancel");
		okayButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				cancelled = false;
				selectedNode = (CategoryNode)tree.getSelectedNode();

				setVisible(false);
			}
		});
		
		cancelButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				cancelled = true;
                setVisible(false);
			}
		});

		addWindowListener( new WindowAdapter() {
			public void windowClosing( WindowEvent e) {
				cancelled = true;
                setVisible(false);
			}
		});

		JPanel buttonPanel = new JPanel( new FlowLayout( FlowLayout.RIGHT, 0, 0));
		buttonPanel.setBorder( new EmptyBorder( 0, 5, 0, 0));

		buttonPanel.add( cancelButton);
		buttonPanel.add( okayButton);
		cancelButton.setFont( cancelButton.getFont().deriveFont( Font.PLAIN));
	
		getRootPane().setDefaultButton( okayButton);
		
		JPanel selectionPanel = new JPanel( new BorderLayout());
		selectionPanel.add( categoryLabel, BorderLayout.WEST);
		selectionPanel.add( categoryField, BorderLayout.CENTER);
		selectionPanel.add( buttonPanel, BorderLayout.EAST);
		selectionPanel.setBorder( new EmptyBorder( 5, 0, 0, 0));

		JPanel main = new JPanel( new BorderLayout());
		main.setBorder( new EmptyBorder( 5, 5, 5, 5));
		main.add( descriptionLabel, BorderLayout.NORTH);
		main.add( tree, BorderLayout.CENTER);
		main.add( selectionPanel, BorderLayout.SOUTH);
		
		getRootPane().setContentPane( main);

		setSize( SIZE);
	}
	
	/**
	 * Refreshes the information and selects the 
	 * previously selected node.
	 */
	public void init() {
		DocumentCategory category = root.getCategory();
		root.removeAllChildren();
		
		DocumentCategory[] categories = category.getCategories();
		
		if ( categories != null) {
			for ( int i = 0; i < categories.length; i++) {
				root.add( new CategoryNode( categories[i]));
			}
		}
		
		tree.nodeChanged( root);

		if ( selectedNode != null) {
			CategoryNode node = root.getNode( selectedNode.getCategory());
			
			if ( node != null) {
				tree.setSelectedNode( node);
		
				categoryField.setText( selectedNode.getName());
				categoryField.setIcon( selectedNode.getIcon());
				okayButton.setEnabled( true);
			} else {
				categoryField.setText( "");
				categoryField.setIcon( null);
				okayButton.setEnabled( false);
			}
		} else {
			categoryField.setText( "");
			categoryField.setIcon( null);
			okayButton.setEnabled( false);
		}
	}

	/**
	 * Returns the selected category.
	 *
	 * @return the selected category
	 */
	public DocumentCategory getSelectedCategory() {
		return ((CategoryNode)tree.getSelectedNode()).getCategory();
	}
	
	/**
	 * When the dialog is cancelled this method returns true.
	 *
	 * @return true when the editing  is cancelled.
	 */
	public boolean isCancelled() {
		return cancelled;
	}
} 
