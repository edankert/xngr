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
import java.awt.event.KeyAdapter;
import java.awt.event.MouseAdapter;
import java.io.File;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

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
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.filechooser.FileSystemView;

import org.bounce.MenuUtilities;
import org.xngr.Action;
import org.xngr.context.DirectoryContext;
import org.xngr.context.DocumentContext;
import org.xngr.context.FileContext;
import org.xngr.context.NodeContext;
import org.xngr.context.ServiceContext;
import org.xngr.context.ServiceContextManager;
import org.xngr.explorer.action.DefaultAction;
import org.xngr.explorer.action.ExitAction;
import org.xngr.explorer.action.RefreshAction;
import org.xngr.explorer.action.ShowAboutDialogAction;
import org.xngr.explorer.utils.MenuUtils;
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

	private RefreshAction refreshAction = null;
	private DefaultAction defaultServiceAction = null;
	private ExitAction exitAction = null;
	private ShowAboutDialogAction aboutAction = null;
	
	private JMenu fileMenu = null;
	private JMenu editMenu = null;
	private JMenu viewMenu = null;
	private JMenu toolsMenu = null;
	private JMenu helpMenu = null;

	private Properties properties = null;
	private DirectoryPanel directories = null;
	private DocumentsPanel documents = null;
	private JLabel status = null;
	private JProgressBar progress = null;
	private WaitGlassPane waitPane = null;
	private ServiceContextManager manager = null;
	private ServiceContext context = null;
	
	private File selectedFile = null;
	private JSplitPane splitPane = null;
	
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
	public Explorer(ServiceContextManager manager, Properties properties) {
		super();

		setTitle("Explorer");
		setIconImage(new ImageIcon(getClass().getResource("/org/xngr/explorer/icons/ExplorerIcon.gif")).getImage());

		this.manager = manager;
		this.properties = properties;

		directories = new DirectoryPanel(this);
		documents = new DocumentsPanel(this);

		JPanel main = new JPanel(new BorderLayout());

		splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, directories, documents);
		splitPane.setDividerLocation(properties.getDividerLocation());

		JPanel statusBar = new JPanel(new BorderLayout(2, 0));

		status = new JLabel();
		statusBar.add(status, BorderLayout.CENTER);

		progress = new JProgressBar();
//		progress.setStringPainted(true);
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

		setSize(properties.getSize());

		// Set the new frame location
		setLocation(properties.getLocation());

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
		return directories;
	}

	/**
	 * Set the current selected file.
	 * 
	 * @param file
	 *            the current selected file.
	 */
	public void setSelectedFile(File file) {
		selectedFile = file;
		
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
		properties.setSize(getSize());
		properties.setLocation(getLocation());
		properties.setDividerLocation(splitPane.getDividerLocation());
		
		try {
			if (selectedFile != null) {
				properties.setURI(selectedFile.toURI());
			}
		} catch (URISyntaxException e) {
			e.printStackTrace();
		}
		
		properties.flush();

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

	/**
	 * @return the action for the default-service, normally used as the default
	 *         open action.
	 */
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

	/**
	 * Sets the current selected context and updates the default-service-action.
	 * 
	 * @param context
	 *            the current selected-context.
	 */
	public void setContext(ServiceContext context) {
		this.context = context;

		if (context instanceof DocumentContext) {
			getDefaultServiceAction().setProperties((DocumentContext) context, DefaultAction.getService((DocumentContext) context));
		} else if (context instanceof NodeContext) {
			getDefaultServiceAction().setProperties((NodeContext) context, DefaultAction.getService((NodeContext) context));
		} else if (context instanceof DirectoryContext) {
			getDefaultServiceAction().setProperties((DirectoryContext) context, DefaultAction.getService((DirectoryContext) context));
		} else if (context instanceof FileContext) {
			getDefaultServiceAction().setProperties((FileContext) context, DefaultAction.getService((FileContext) context));
		} else {
			getDefaultServiceAction().setProperties((FileContext) null, null);
		}
	}

	private JMenuBar createMenuBar() {
		JMenuBar bar = new JMenuBar();

		bar.add(getFileMenu());
		bar.add(getEditMenu());
		bar.add(getViewMenu());
		bar.add(getToolsMenu());
		bar.add(getHelpMenu());

		return bar;
	}

	private JMenu getHelpMenu() {
		if (helpMenu == null) {
			helpMenu = new JMenu("Help");
			helpMenu.setMnemonic('H');

			helpMenu.add(getAboutAction());

			MenuUtilities.alignMenu(helpMenu);
		}

		return helpMenu;
	}

	private JMenu getFileMenu() {
		if (fileMenu == null) {
			fileMenu = new JMenu("File");
			fileMenu.setMnemonic('F');

			fileMenu.addMenuListener(new MenuListener() {
				public void menuCanceled(MenuEvent e) {
				}

				public void menuSelected(MenuEvent e) {
					updateFileMenu();
				}

				public void menuDeselected(MenuEvent e) {
				}
			});
		}

		return fileMenu;
	}

	private JMenu getEditMenu() {
		if (editMenu == null) {
			editMenu = new JMenu("Edit");
			editMenu.setMnemonic('E');

			editMenu.addMenuListener(new MenuListener() {
				public void menuCanceled(MenuEvent e) {
				}

				public void menuSelected(MenuEvent e) {
					updateEditMenu();
				}

				public void menuDeselected(MenuEvent e) {
				}
			});
		}

		return editMenu;
	}

	private JMenu getViewMenu() {
		if (viewMenu == null) {
			viewMenu = new JMenu("View");
			viewMenu.setMnemonic('V');

			viewMenu.add(getRefreshAction());

			MenuUtilities.alignMenu(viewMenu);
		}

		return viewMenu;
	}

	private JMenu getToolsMenu() {
		if (toolsMenu == null) {
			toolsMenu = new JMenu("Tools");
			toolsMenu.setMnemonic('T');

			JMenuItem item = new JMenuItem("Preferences", 'P');
			item.setEnabled(false);

			toolsMenu.add(item);

			MenuUtilities.alignMenu(toolsMenu);
		}

		return toolsMenu;
	}

	private void updateFileMenu() {
		if (fileMenu.getItemCount() > 0) {
			fileMenu.removeAll();
		}

		List<Action> actions = null;

		if (context != null) {
			actions = new ArrayList<Action>(context.getActions());
		} else {
			actions = new ArrayList<Action>();
		}

		JMenuItem newMenu = MenuUtils.createNewMenu(context, actions);
		newMenu.setMnemonic('N');

		fileMenu.add(newMenu);
		fileMenu.add(MenuUtils.createOpenMenu(this));
		fileMenu.add(MenuUtils.createOpenWithMenu(context));
		fileMenu.addSeparator();
		fileMenu.add(MenuUtils.createPropertiesMenu(context, actions));
		fileMenu.addSeparator();
		fileMenu.add(getExitAction());

		MenuUtilities.alignMenu(fileMenu);
	}

	private void updateEditMenu() {
		if (editMenu.getItemCount() > 0) {
			editMenu.removeAll();
		}

		List<Action> actions = null;

		if (context != null) {
			actions = new ArrayList<Action>(context.getActions());
		} else {
			actions = new ArrayList<Action>();
		}

		editMenu.add(MenuUtils.createCutMenu(context, actions));
		editMenu.add(MenuUtils.createCopyMenu(context, actions));
		editMenu.add(MenuUtils.createPasteMenu(context, actions));
		editMenu.add(MenuUtils.createDeleteMenu(context, actions));
		editMenu.addSeparator();
		editMenu.add(MenuUtils.createFindMenu(context, actions));

		MenuUtilities.alignMenu(editMenu);
	}

	void focusGained() {
		System.out.println("Focus Gained !!!");
	}

	private JToolBar createToolBar() {
		JToolBar toolbar = new JToolBar();
		toolbar.setFloatable(false);

		toolbar.add(getDefaultServiceAction());
		toolbar.addSeparator();
		toolbar.add(new ShowAboutDialogAction(this));

		return toolbar;
	}

	public RefreshAction getRefreshAction() {
		if (refreshAction == null) {
			refreshAction = new RefreshAction();
		}

		return refreshAction;
	}

	private ExitAction getExitAction() {
		if (exitAction == null) {
			exitAction = new ExitAction(this);
		}

		return exitAction;
	}

	private ShowAboutDialogAction getAboutAction() {
		if (aboutAction == null) {
			aboutAction = new ShowAboutDialogAction(this);
		}

		return aboutAction;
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
	/**
	 * Update Events:
	 * [1] User generated refresh on a specific node:
	 *     Results in:
	 *     - checking if node changed, if so reloading the contents:
	 *       - changed from file to document
	 *       - changed from document to file
	 *       - file changed
	 *       - document changed
	 *         - update the nodes
	 *           - update changed nodes,
	 *           - remove removed nodes,
	 *           - add added nodes.
	 * [2] Document or File Marker added
	 *     - update document or file node
	 * [2] Document or File Marker removed
	 *     - update document or file node
	 * [5] Node Marker added
	 *     - re-build node tree.
     *     - update the nodes
     *       - update changed nodes (nodes should be the same ==),
     *       - add added nodes.
	 * [6] Node Marker removed
	 *     - re-build node tree.
     *     - update the nodes
     *       - update changed nodes (nodes should be the same ==),
     *       - remove removed nodes.
	 */
}
