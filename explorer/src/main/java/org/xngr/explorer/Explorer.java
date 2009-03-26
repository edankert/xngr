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

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JProgressBar;
import javax.swing.JSplitPane;
import javax.swing.JToolBar;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;

import org.xngr.DirectoryService;
import org.xngr.DocumentService;
import org.xngr.FileService;
import org.xngr.NodeService;
import org.xngr.context.DirectoryContext;
import org.xngr.context.DocumentContext;
import org.xngr.context.FileContext;
import org.xngr.context.NodeContext;
import org.xngr.context.ServiceContextManager;
import org.xngr.explorer.action.DefaultAction;
import org.xngr.explorer.action.ExitAction;
import org.xngr.explorer.action.ServiceAction;
import org.xngr.explorer.action.ShowAboutDialogAction;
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
	private ServiceContextManager manager = null;
	private DefaultAction defaultServiceAction = null;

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
	public Explorer(ServiceContextManager manager) {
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

	public void setSelectedFile(File file) {
		if (file != null) {
			setTitle("Explorer - " + file);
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
	public ServiceContextManager getServiceManager() {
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

	public DefaultAction getDefaultServiceAction() {
		if (defaultServiceAction == null) {
			defaultServiceAction = new DefaultAction();
		}

		return defaultServiceAction;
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

		toolbar.add(getDefaultServiceAction());
		toolbar.addSeparator();
		toolbar.add(new ShowAboutDialogAction(this));

		return toolbar;
	}

	void fillPopup(JPopupMenu menu, DirectoryTreeNode document) {
		menu.add(createOpenMenu());
		menu.add(createOpenWithMenu(document.getDirectoryContext()));
	}

	/**
	 * Fills a popupmenu with all element specific actions.
	 * 
	 * @param documentsPanel TODO
	 * @param menu
	 *            the popup menu.
	 * @param node
	 *            the element node.
	 */
	void fillPopup(JPopupMenu menu, NodeTreeNode node) {
		NodeContext context = node.getNodeContext();
	
		menu.add(createOpenMenu());
		menu.add(createOpenWithMenu(context));
	}

	void fillPopup(JPopupMenu menu, DocumentTreeNode document) {
		menu.add(createOpenMenu());
		menu.add(createOpenWithMenu(document.getDocumentContext()));
	}

	void fillPopup(JPopupMenu menu, FileTreeNode document) {
		menu.add(createOpenMenu());
		menu.add(createOpenWithMenu(document.getFileContext()));
	}

	JMenuItem createOpenMenu() {
		return new JMenuItem(getDefaultServiceAction());
	}

	JMenuItem createOpenWithMenu(NodeContext context) {
		JMenu menu = new JMenu("Open with");
	
		if (context != null) {
			for (NodeService service : context.getNodeServices()) {
				// ED: Cache the actions and the menu items!
				JMenuItem item = new JMenuItem(new ServiceAction(context, service));
				menu.add(item);
			}
		}
	
		return menu;
	}

	JMenuItem createOpenWithMenu(DocumentContext context) {
		JMenu menu = new JMenu("Open with");
	
		if (context != null) {
			for (DocumentService service : context.getDocumentServices()) {
				JMenuItem item = new JMenuItem(new ServiceAction(context, service));
				menu.add(item);
			}
			
			if (context.getFileServices().size() > 0 && context.getDocumentServices().size() > 0) {
				menu.addSeparator();
			}
			
			for (FileService service : context.getFileServices()) {
				JMenuItem item = new JMenuItem(new ServiceAction(context, service));
				menu.add(item);
			}
		}
	
		return menu;
	}

	JMenuItem createOpenWithMenu(FileContext context) {
		JMenu menu = new JMenu("Open with");
	
		if (context != null) {
			for (FileService service : context.getFileServices()) {
				// ED: Cache the actions and the menu items!
				JMenuItem item = new JMenuItem(new ServiceAction(context, service));
				menu.add(item);
			}
		}
	
		return menu;
	}

	JMenuItem createOpenWithMenu(DirectoryContext context) {
		JMenu menu = new JMenu("Open with");
	
		if (context != null) {
			for (DirectoryService service : context.getDirectoryServices()) {
				// ED: Cache the actions and the menu items!
				JMenuItem item = new JMenuItem(new ServiceAction(context, service));
				menu.add(item);
			}
		}
	
		return menu;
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
