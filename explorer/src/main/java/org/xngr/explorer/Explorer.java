/*
 * $Id: Explorer.java,v 1.9 2007/06/28 13:14:23 edankert Exp $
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
 * The Original Code is eXchaNGeR Skeleton code. (org.xngr.skeleton.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr.explorer;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.MouseAdapter;
import java.net.URI;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JSplitPane;
import javax.swing.JToolBar;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;

import org.xngr.explorer.action.CheckForUpdateAction;
import org.xngr.explorer.action.DocumentPropertiesAction;
import org.xngr.explorer.action.ElementPropertiesAction;
import org.xngr.explorer.action.ExplorerHelpAction;
import org.xngr.explorer.action.OpenElementAction;
import org.xngr.explorer.action.SelectFontAction;
import org.xngr.explorer.action.ShowAboutDialogAction;
import org.xngr.registry.ServiceManager;
import org.xngr.utils.ui.View;

/**
 * The explorer of documents in the system.
 * 
 * @version $Revision: 1.9 $, $Date: 2007/06/28 13:14:23 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Explorer extends View {
	private static final long serialVersionUID = 4922442949901711133L;

	private static final boolean DEBUG = false;

	private static final Border BEVEL_BORDER = new CompoundBorder(
			new EmptyBorder(1, 0, 0, 0), new BevelBorder(BevelBorder.LOWERED,
					new Color(204, 204, 204), Color.white, new Color(102, 102,
							102), new Color(204, 204, 204)));

	private static OpenElementAction openAction = null;
	private static ElementPropertiesAction elementPropertiesAction = null;
	private static DocumentPropertiesAction documentPropertiesAction = null;
	private static ExplorerHelpAction explorerHelpAction = null;
	private static ShowAboutDialogAction showAboutDialogAction = null;
	private static CheckForUpdateAction checkForUpdateAction = null;
	private static SelectFontAction selectFontAction = null;

	private FolderPanel folders = null;
	private DocumentsPanel documents = null;
	private JPanel main = null;
	private JLabel status = null;
	private JProgressBar progress = null;
	private JSplitPane splitPane = null;
	private JToolBar toolbar = null;
	private WaitGlassPane waitPane = null;
	private ServiceManager manager = null;
	private ExplorerMenuBar menubar = null;

	/**
	 * Constructs an explorer view with the ExplorerProperties supplied.
	 * 
	 * @param manager
	 *            the service manager.
	 * @param categoryProperties
	 *            the category properties.
	 * @param properties
	 *            the explorer properties.
	 */
	public Explorer(ServiceManager manager) {
		super();

		setTitle("Explorer");
		setIconImage(new ImageIcon(getClass().getResource("/org/xngr/explorer/icons/ExplorerIcon.gif")).getImage());

		this.manager = manager;

		folders = new FolderPanel(this);
		documents = new DocumentsPanel(this);

		main = new JPanel(new BorderLayout());

		splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, folders, documents);
		// splitPane.setDividerLocation( properties.getDividerLocation());

		JPanel statusBar = new JPanel(new BorderLayout(2, 0));
		status = new JLabel();
		status.setFont(status.getFont().deriveFont(Font.PLAIN));
		status.setForeground(Color.black);
		status.setPreferredSize(new Dimension(100, 16));

		progress = new JProgressBar(0, 100);
		progress.setPreferredSize(new Dimension(100, 10));
		progress.setBorderPainted(false);
		// progress.setBorder( null);

		JPanel progressPanel = new JPanel(new BorderLayout());
		progressPanel.setBorder(new CompoundBorder(BEVEL_BORDER, new EmptyBorder(1, 1, 1, 1)));
		progressPanel.setBorder(BEVEL_BORDER);
		progressPanel.add(progress, BorderLayout.CENTER);

		statusBar.add(status, BorderLayout.CENTER);
		statusBar.add(progressPanel, BorderLayout.EAST);
		statusBar.setBorder(new EmptyBorder(0, 2, 0, 0));

		elementPropertiesAction = new ElementPropertiesAction(this);
		openAction = new OpenElementAction();

		documentPropertiesAction = new DocumentPropertiesAction(this);
		
		explorerHelpAction = new ExplorerHelpAction();
		showAboutDialogAction = new ShowAboutDialogAction(this);
		checkForUpdateAction = new CheckForUpdateAction(this);

		selectFontAction = new SelectFontAction(this);

		toolbar = getToolBar();
		
		menubar = new ExplorerMenuBar(this, manager);
		setJMenuBar(menubar);

		main.add(toolbar, BorderLayout.NORTH);
		main.add(splitPane, BorderLayout.CENTER);
		main.add(statusBar, BorderLayout.SOUTH);

		setContentPane(main);
		// Init a Glass Pane for the wait cursor
		waitPane = new WaitGlassPane();
		setGlassPane(waitPane);

		setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
	}

	/**
	 * Returns the panel that handles document nodes.
	 * 
	 * @return the documents panel
	 */
	public DocumentsPanel getDocumentsPanel() {
		return documents;
	}

	/**
	 * Returns the panel that handles category nodes.
	 * 
	 * @return the categories panel
	 */
	public FolderPanel getFolderPanel() {
		return folders;
	}

	public ElementPropertiesAction getElementPropertiesAction() {
		return elementPropertiesAction;
	}
	
	/**
	 * Returns the panel that handles category nodes.
	 * 
	 * @return the categories panel
	 */
	public OpenElementAction getOpenAction() {
		return openAction;
	}

	/**
	 * Returns the tool bar.
	 * 
	 * @return the tool bar
	 */
	private JToolBar getToolBar() {
		toolbar = new JToolBar();
		toolbar.setFloatable(false);

		toolbar.add( documentPropertiesAction);
		toolbar.addSeparator();
		toolbar.add( openAction);
		toolbar.addSeparator();
		toolbar.add( explorerHelpAction);
		toolbar.add( checkForUpdateAction);
		toolbar.add( showAboutDialogAction);

		return toolbar;
	}

	public void setSelectedURI(URI uri) {
		documentPropertiesAction.setURI(uri);
	}

	/**
	 * Closes the Explorer frame and the editors.
	 * 
	 * @return true when the close was successfull
	 */
	public void close() {
		if (DEBUG)
			System.out.println("Explorer.close()");

		setVisible(false);
		// properties.setDividerLocation( splitPane.getDividerLocation());

		dispose();
	}

	/**
	 * Sets the current status.
	 * 
	 * @param text
	 *            the status text.
	 */
	public void setStatus(String text) {
		status.setText(text);
	}

	/**
	 * Returns the current status
	 * 
	 * @return the status text.
	 */
	public String getStatus() {
		return status.getText();
	}

	/**
	 * Returns the current status
	 * 
	 * @return the status text.
	 */
	public ServiceManager getServiceManager() {
		return manager;
	}

	/**
	 * Resets the current progress status.
	 */
	public void clearProgress() {
		progress.setValue(0);
	}

	/**
	 * Sets the current progress status.
	 * 
	 * @param max
	 *            the maximum amount (100)
	 * @param current
	 *            the current value.
	 */
	public void setProgress(int max, int current) {
		if ((current < max) && (max > 0)) {
			int val = 100 / max;

			progress.setValue(val * current);
		} else {
			progress.setValue(100);
		}
	}

	public SelectFontAction getSelectFontAction() {
		return selectFontAction;
	}

	/**
	 * Sets the wait cursor on the explorer frame.
	 * 
	 * @param enabled
	 *            true when wait is enabled.
	 */
	public void setWait(boolean enabled) {
		waitPane.setVisible(enabled);
	}

	private class WaitGlassPane extends JPanel {

		private static final long serialVersionUID = -6196162488464880752L;

		public WaitGlassPane() {
			setOpaque(false);
			addKeyListener(new KeyAdapter() {
			});
			addMouseListener(new MouseAdapter() {
			});
			super.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
		}
	}
}
