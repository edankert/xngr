/*
 * $Id: SelectFontDialog.java,v 1.2 2007/06/28 13:14:23 edankert Exp $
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
package org.xngr.explorer.dialog;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.text.PlainDocument;

import org.bounce.text.ScrollableEditorPanel;
import org.bounce.text.xml.XMLEditorKit;

/**
 * The goto dialog for the editor.
 *
 * @version	$Revision: 1.2 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class SelectFontDialog extends JDialog {
	private static final long serialVersionUID = -5075124902307869540L;

    private static final String[] FONT_SIZES =  { "8", "9", "10", "11", "12", "14", "16", "18", "20", "22", "24", "26", "28", "36", "48", "72"};
	private static final Dimension SIZE = new Dimension( 450, 380);

	private Font font = null;
	private Font[] fonts = null;

	private boolean cancelled = false;

	private JButton cancelButton	= null;
	private JButton okButton		= null;
	
	private JEditorPane xmlEditor	= null;

	// The components that contain the values
	private JComboBox fontSelectionBox	= null;
	private JComboBox sizeSelectionBox	= null;

	/**
	 * The dialog that displays the properties for the document.
	 *
	 * @param frame the parent frame.
	 */
	public SelectFontDialog(JFrame frame) {
		super(frame, true);
		
		setResizable( false);
		setTitle( "Select Font");
		setSize( SIZE);
		
		JPanel main = new JPanel( new BorderLayout());
		main.setBorder( new EmptyBorder( 10, 5, 5, 5));

		JPanel fontPanel = new JPanel( new BorderLayout());
		fontPanel.setBorder( new EmptyBorder( 0, 5, 10, 5));

		fontPanel.add( createSelectionPanel(), BorderLayout.NORTH);
		fontPanel.add( createPreviewPanel(), BorderLayout.CENTER);
			
		cancelButton = new JButton( "Cancel");
		cancelButton.setMnemonic( 'C');
		cancelButton.setFont( cancelButton.getFont().deriveFont( Font.PLAIN));
		cancelButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				cancelButtonPressed();
			}
		});

		okButton = new JButton( "OK");
		okButton.addActionListener( new ActionListener() {
			public void actionPerformed( ActionEvent e) {
				okButtonPressed();
			}
		});

		getRootPane().setDefaultButton( okButton);

		JPanel buttonPanel = new JPanel( new FlowLayout( FlowLayout.CENTER, 0, 0));
		buttonPanel.setBorder( new EmptyBorder( 5, 0, 3, 0));
		buttonPanel.add( okButton);
		buttonPanel.add( cancelButton);

		main.add( fontPanel, BorderLayout.CENTER);
		main.add( buttonPanel, BorderLayout.SOUTH);

		setContentPane( main);
		
		addWindowListener( new WindowAdapter() {
			public void windowClosing( WindowEvent e) {
				cancelled = true;
				setVisible(false);
			}
		});

		setDefaultCloseOperation( HIDE_ON_CLOSE);

		setLocationRelativeTo( frame);
	}
	
	private JComponent createPreviewPanel() {

		xmlEditor = new JEditorPane();
		XMLEditorKit kit = new XMLEditorKit(true);

         // Set the wrapping style.
        kit.setWrapStyleWord(true);
         
        xmlEditor.setEditorKit(kit);

        xmlEditor.setText( 
		"<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"+
		"<xml:element xmlns:xml=\"namespaceuri\" xml:attribute=\"value\">\n"+
		"\t<child>\n"+
		"\t\t<!-- I can eat glass and it doesn't hurt me -->\n"+
		"\t\t<arabic>\u0623\u0646\u0627\u0642\u0627\u062f\u0631\u0639\u0644\u0649\u0623\u0643\u0644\u0627\u0644\u0632\u062c\u0627\u062c\u0648\u0647\u0630\u0627\u0644\u0627\u064a\u0624\u0644\u0645\u0646\u064a</arabic>\n"+
		"\t\t<chinese>\u6211\u80fd\u541e\u4e0b\u73bb\u7483\u800c\u4e0d\u4f24\u8eab\u4f53\u3002</chinese>\n"+
		"\t\t<greek>\u039c\u03c0\u03bf\u03c1\u03ce\u03bd\u03b1\u03c6\u03ac\u03c9\u03c3\u03c0\u03b1\u03c3\u03bc\u03ad\u03bd\u03b1\u03b3\u03c5\u03b1\u03bb\u03b9\u03ac\u03c7\u03c9\u03c1\u03af\u03c2\u03bd\u03b1\u03c0\u03ac\u03b8\u03c9\u03c4\u03af\u03c0\u03bf\u03c4\u03b1</greek>\n"+
		"\t\t<hebrew>\u05d0\u05e0\u05d9\u05d9\u05db\u05d5\u05dc\u05dc\u05d0\u05db\u05d5\u05dc\u05d6\u05db\u05d5\u05db\u05d9\u05ea\u05d5\u05d6\u05d4\u05dc\u05d0\u05de\u05d6\u05d9\u05e7\u05dc\u05d9</hebrew>\n"+
		"\t\t<japanese>\u79c1\u306f\u30ac\u30e9\u30b9\u3092\u98df\u3079\u3089\u308c\u307e\u3059\u3002\u305d\u308c\u306f\u79c1\u3092\u50b7\u3064\u3051\u307e\u305b\u3093\u3002</japanese>\n"+
		"\t\t<korean>\ub098\ub294\uc720\ub9ac\ub97c\uba39\uc744\uc218\uc788\uc5b4\uc694\uadf8\ub798\ub3c4\uc544\ud504\uc9c0\uc54a\uc544\uc694</korean>\n"+
		"\t\t<russian>\u042f\u043c\u043e\u0433\u0443\u0435\u0441\u0442\u044c\u0441\u0442\u0435\u043a\u043b\u043e\u043e\u043d\u043e\u043c\u043d\u0435\u043d\u0435\u0432\u0440\u0435\u0434\u0438\u0442</russian>\n"+
		"\t\t<thai>\u0e09\u0e31\u0e19\u0e01\u0e34\u0e19\u0e01\u0e23\u0e30\u0e08\u0e01\u0e44\u0e14\u0e49\u0e41\u0e15\u0e48\u0e21\u0e31\u0e19\u0e44\u0e21\u0e48\u0e17\u0e33\u0e43\u0e2b\u0e49\u0e09\u0e31\u0e19\u0e40\u0e08\u0e47\u0e1a</thai>\n"+
		"\t</child>\n"+
		"</xml:element>");
		xmlEditor.setEditable( false);
		xmlEditor.setCaretPosition( 0);
		xmlEditor.getDocument().putProperty(PlainDocument.tabSizeAttribute, new Integer(4));

		ScrollableEditorPanel editorPanel = new ScrollableEditorPanel(xmlEditor);
        JScrollPane scroller = new JScrollPane( editorPanel);

        return scroller;
	}

	private void updateEditor() {
		int index = fontSelectionBox.getSelectedIndex();
		int size = Integer.parseInt( (String)sizeSelectionBox.getSelectedItem());
		
		if ( index != -1) {
			font = fonts[index];
			font = font.deriveFont( (float)size);

			xmlEditor.setFont( font);
		}
	}

	private JComponent createSelectionPanel() {
		GraphicsEnvironment env = GraphicsEnvironment.getLocalGraphicsEnvironment();
		fonts = env.getAllFonts();

		List<String> names = new ArrayList<String>();
		for ( int i = 0; i < fonts.length; i++) {
			names.add(fonts[i].getName());
		}
			
		fontSelectionBox = new JComboBox(names.toArray());
		fontSelectionBox.addItemListener( new ItemListener() {
			public void itemStateChanged( ItemEvent e) {
				updateEditor();
			}
		});
		sizeSelectionBox = new JComboBox( FONT_SIZES);
		sizeSelectionBox.addItemListener( new ItemListener() {
			public void itemStateChanged( ItemEvent e) {
				updateEditor();
			}
		});

		JPanel fontSpecificationPanel = new JPanel( new BorderLayout());
		fontSpecificationPanel.setBorder( new EmptyBorder( 5, 0, 10, 0));
		JPanel fontSelectionPanel = new JPanel( new BorderLayout());
		JPanel fontSizePanel = new JPanel( new FlowLayout( FlowLayout.RIGHT, 5, 0));
		JLabel fontSizeLabel = new JLabel( "Size:");
		JLabel fontSelectionLabel = new JLabel( "Font:");
		fontSelectionLabel.setBorder( new EmptyBorder( 0, 0, 0, 5));
		fontSelectionPanel.add( fontSelectionLabel, BorderLayout.WEST);
		fontSelectionPanel.add( fontSelectionBox, BorderLayout.CENTER);
	
		fontSizePanel.add( fontSizeLabel);
		fontSizePanel.add( sizeSelectionBox);

		fontSpecificationPanel.add( fontSelectionPanel, BorderLayout.CENTER);
		fontSpecificationPanel.add( fontSizePanel, BorderLayout.EAST);
		
		return fontSpecificationPanel;
	}

	public void setSelectedFont( Font font) {
//		System.out.println( "SelectFontDialog.setSelectedFont( "+font+")");
		this.font = font;
		fontSelectionBox.setSelectedItem( font.getName());
		sizeSelectionBox.setSelectedItem( ""+font.getSize());
		xmlEditor.setFont( font);
	}
	
	public Font getSelectedFont() {
//		System.out.println( "SelectFontDialog.getSelectedFont() ["+font+"]");
		return font;
	}
	
	/**
	 * When the dialog is cancelled and no selection has been made, 
	 * this method returns true.
	 *
	 * @return true when the dialog has been cancelled.
	 */
	public boolean isCancelled() {
		return cancelled;
	}

	private void okButtonPressed() {
		cancelled = false;
		setVisible(false);
	}

	private void cancelButtonPressed() {
		cancelled = true;
        setVisible(false);
	}

	public static void main( String[] args) {
		JFrame frame = new JFrame();
		
		SelectFontDialog dialog = new SelectFontDialog( frame);
        dialog.setVisible(true);
	}
} 
