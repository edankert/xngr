/*
 * $Id$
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
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.MouseAdapter;
import java.io.File;
import java.net.URI;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JSplitPane;
import javax.swing.JToolBar;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;

import org.xngr.explorer.action.ExitAction;
import org.xngr.explorer.action.ShowAboutDialogAction;
import org.xngr.registry.ServiceManager;
import org.xngr.utils.ui.View;

/**
 * The explorer of documents in the system.
 * 
 * @version $Revision$, $Date$
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class Explorer extends View {
	private static final long serialVersionUID = 4922442949901711133L;

	protected static final FileSystemView FILE_SYSTEM_VIEW = FileSystemView.getFileSystemView();

	private DirectoryPanel folders = null;
	private DocumentsPanel documents = null;
	private JLabel status = null;
	private JProgressBar progress = null;
	private WaitGlassPane waitPane = null;
	private ServiceManager manager = null;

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

		folders = new DirectoryPanel(this);
		documents = new DocumentsPanel(this);

		JPanel main = new JPanel(new BorderLayout());

		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, folders, documents);
		// splitPane.setDividerLocation( properties.getDividerLocation());

		JPanel statusBar = new JPanel(new BorderLayout(2, 0));

		status = new JLabel();
		statusBar.add(status, BorderLayout.CENTER);
		
		progress = new JProgressBar();
		progress.setStringPainted(true);
		progress.setBorderPainted(true);

		JPanel progressPanel = new JPanel(new BorderLayout());
		progressPanel.setBorder(new EmptyBorder(1, 1, 1, 1));
		progressPanel.add(progress, BorderLayout.CENTER);

		statusBar.add(progressPanel, BorderLayout.EAST);
		
		statusBar.setBorder(new EmptyBorder(0, 2, 0, 0));

		setJMenuBar(createMenuBar());

		main.add(createToolBar(), BorderLayout.NORTH);
		main.add(splitPane, BorderLayout.CENTER);
		main.add(statusBar, BorderLayout.SOUTH);

		setContentPane(main);
		// Init a Glass Pane for the wait cursor
		waitPane = new WaitGlassPane();
		setGlassPane(waitPane);

		setSize(600, 400);
		Toolkit toolkit = Toolkit.getDefaultToolkit();
		Dimension screenSize = toolkit.getScreenSize();

		// Set the new frame location
		setLocation((screenSize.width - getWidth()) / 2, (screenSize.height - getHeight()) / 2);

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
	public DirectoryPanel getFolderPanel() {
		return folders;
	}

	public void setSelectedURI(URI uri) {
		System.out.println("setSelectedURI("+uri+")");
		if (uri != null) {
			setTitle("Explorer - " + FILE_SYSTEM_VIEW.getSystemDisplayName(new File(uri)));
		} else {
			setTitle("Explorer");
		}
	}

	/**
	 * Closes the Explorer frame and the editors.
	 * 
	 * @return true when the close was successfull
	 */
	public void close() {
		setVisible(false);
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
	 * @return the service manager.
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
		progress.setMaximum(max);
		progress.setValue(current);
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

	private JMenuBar createMenuBar() {
		JMenuBar bar = new JMenuBar();

		bar.add(createFileMenu());
		bar.add(createHelpMenu());

		return bar;
	}

	private JMenu createHelpMenu() {
		JMenu help = new JMenu("Help");
		help.setMnemonic('H');

		help.add(new ShowAboutDialogAction(this));

		return help;
	}

	private JMenu createFileMenu() {
		JMenu fileMenu = new JMenu("File");
		fileMenu.setMnemonic('F');

		fileMenu.add(new JMenuItem(new ExitAction(this)));

		return fileMenu;
	}

	private JToolBar createToolBar() {
		JToolBar toolbar = new JToolBar();
		toolbar.setFloatable(false);

		toolbar.add(documents.getDefaultServiceAction());
		toolbar.addSeparator();
		toolbar.add(new ShowAboutDialogAction(this));

		return toolbar;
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
