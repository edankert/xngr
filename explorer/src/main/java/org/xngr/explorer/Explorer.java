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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JProgressBar;
import javax.swing.JSeparator;
import javax.swing.JSplitPane;
import javax.swing.JToolBar;
import javax.swing.border.EmptyBorder;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.filechooser.FileSystemView;

import org.bounce.MenuUtilities;
import org.xngr.Action;
import org.xngr.DirectoryService;
import org.xngr.DocumentService;
import org.xngr.FileService;
import org.xngr.NodeService;
import org.xngr.context.DirectoryContext;
import org.xngr.context.DocumentContext;
import org.xngr.context.FileContext;
import org.xngr.context.NodeContext;
import org.xngr.context.ServiceContext;
import org.xngr.context.ServiceContextManager;
import org.xngr.explorer.action.ActionAction;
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

	private ExitAction exitAction = null;
	private JMenu fileMenu = null;
	private JMenu editMenu = null;
	private JMenu toolsMenu = null;
	private JMenu helpMenu = null;

	private DirectoryPanel folders = null;
	private DocumentsPanel documents = null;
	private JLabel status = null;
	private JProgressBar progress = null;
	private WaitGlassPane waitPane = null;
	private ServiceContextManager manager = null;
	private DefaultAction defaultServiceAction = null;
	private ServiceContext context = null;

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
		bar.add(getEditMenu());
		bar.add(getToolsMenu());
		bar.add(getHelpMenu());

		return bar;
	}

	private JMenu getHelpMenu() {
		if (helpMenu == null) {
			helpMenu = new JMenu("Help");
			helpMenu.setMnemonic('H');

			helpMenu.add(new ShowAboutDialogAction(this));

			MenuUtilities.alignMenu(helpMenu);
		}

		return helpMenu;
	}

	private JMenu createFileMenu() {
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

	void setContext(ServiceContext context) {
		this.context = context;
		
		if (context instanceof DocumentContext) {
			getDefaultServiceAction().setProperties((DocumentContext)context, DefaultAction.getService((DocumentContext)context));
		} else if (context instanceof NodeContext) {
			getDefaultServiceAction().setProperties((NodeContext)context, DefaultAction.getService((NodeContext)context));
		} else if (context instanceof DirectoryContext) {
			getDefaultServiceAction().setProperties((DirectoryContext)context, DefaultAction.getService((DirectoryContext)context));
		} else if (context instanceof FileContext){
			getDefaultServiceAction().setProperties((FileContext)context, DefaultAction.getService((FileContext)context));
		} else {
			getDefaultServiceAction().setProperties((FileContext)null, null);
		}
	}
		
	private void updateFileMenu() {
		if (fileMenu.getItemCount() > 0) {
			fileMenu.removeAll();
		}

		JMenu newMenu = new JMenu("New");
		newMenu.setMnemonic('N');
		List<Action> actions = null;
		
		if (context != null) {
			actions = context.getActions();
		} else {
			actions = new ArrayList<Action>();
		}

		if (context != null) {
			List<JMenuItem> newMenuItems = 
				createMenuItems(context, getActions(actions, "org.xngr.explorer.action.category.file.new"));
			for (JMenuItem item : newMenuItems) {
				newMenu.add(item);
			}
		} 
		
		if (newMenu.getMenuComponentCount() == 0) {
			newMenu.setEnabled(false);
		}
		
		fileMenu.add(newMenu);
		fileMenu.add(createOpenMenu());
		fileMenu.add(createOpenWithMenu(context));
		fileMenu.addSeparator();
		fileMenu.add(createPropertiesMenu(context, actions));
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
			actions = context.getActions();
		} else {
			actions = new ArrayList<Action>();
		}

		editMenu.add(createCutMenu(context, actions));
		editMenu.add(createCopyMenu(context, actions));
		editMenu.add(createPasteMenu(context, actions));
		editMenu.add(createDeleteMenu(context, actions));
		editMenu.addSeparator();
		editMenu.add(createFindMenu(context, actions));

		MenuUtilities.alignMenu(editMenu);
	}

	private JToolBar createToolBar() {
		JToolBar toolbar = new JToolBar();
		toolbar.setFloatable(false);

		toolbar.add(getDefaultServiceAction());
		toolbar.addSeparator();
		toolbar.add(new ShowAboutDialogAction(this));

		return toolbar;
	}

	void fillPopup(JPopupMenu menu, DirectoryTreeNode node) {
		DirectoryContext context = node.getDirectoryContext();

		fillPopup(menu, context, createOpenWithMenu(context));
	}

	void fillPopup(JPopupMenu menu, NodeTreeNode node) {
		NodeContext context = node.getNodeContext();

		fillPopup(menu, context, createOpenWithMenu(context));
	}

	void fillPopup(JPopupMenu menu, DocumentTreeNode node) {
		DocumentContext context = node.getDocumentContext();

		fillPopup(menu, context, createOpenWithMenu(context));
	}

	void fillPopup(JPopupMenu menu, FileTreeNode node) {
		FileContext context = node.getFileContext();

		fillPopup(menu, context, createOpenWithMenu(context));
	}

	private  void fillPopup(JPopupMenu menu, ServiceContext context, JMenuItem openWithMenu) {
		List<Action> actions = context.getActions();

		JMenuItem newMenu = createNewMenu(context, actions);
		JMenuItem propertiesMenu = createPropertiesMenu(context, actions);
		JMenuItem cutMenu = createCutMenu(context, actions);
		JMenuItem copyMenu = createCopyMenu(context, actions);
		JMenuItem pasteMenu = createPasteMenu(context, actions);
		JMenuItem deleteMenu = createDeleteMenu(context, actions);
		JMenuItem findMenu = createFindMenu(context, actions);

		menu.add(newMenu);
		menu.add(createOpenMenu());
		menu.add(openWithMenu);
		menu.addSeparator();

		for (List<Action> actionList : sortLists(sortActions(actions))) {
			for (Action action : actionList) {
				menu.add(new ActionAction(context, action));
			}

			menu.addSeparator();
		}

		menu.add(cutMenu);
		menu.add(copyMenu);
		menu.add(pasteMenu);
		menu.add(deleteMenu);
		menu.addSeparator();
		menu.add(findMenu);
		menu.addSeparator();
		menu.add(propertiesMenu);
	}

	private JMenuItem createOpenMenu() {
		return new JMenuItem(getDefaultServiceAction());
	}

	private JMenuItem createCutMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.cut", "Cut");
	}

	private JMenuItem createCopyMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.copy", "Copy");
	}

	private JMenuItem createPasteMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.paste", "Paste");
	}

	private JMenuItem createDeleteMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.delete", "Delete");
	}

//	private JMenuItem createSelectAllMenu(ServiceContext context, List<Action> actions) {
//		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.select-all", "Select All");
//	}

	private JMenuItem createFindMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.find", "Find");
	}

	private JMenuItem createNewMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.file.new", "New");
	}

	private JMenuItem createPropertiesMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.file.properties", "Properties");
	}

	private JMenuItem createMenu(ServiceContext context, List<Action> actions, String category, String name) {
		List<Action> categoryActions = getActions(actions, category);
		actions.removeAll(categoryActions);

		return createMenu(context, categoryActions, name);
	}

	private JMenuItem createMenu(ServiceContext context, List<Action> actions, String name) {
		JMenuItem menu = null;

		List<JMenuItem> items = createMenuItems(context, actions);
		
		if (items.size() > 1) {
			menu = new JMenu(name);

			for (JMenuItem item : items) {
				menu.add(item);
			}
		} else if (actions.size() == 1) {
			menu = items.get(0);
			menu.setName(name);
		} else {
			menu = new JMenuItem(name);
			menu.setEnabled(false);
		}

		return menu;
	}

	private List<JMenuItem> createMenuItems(ServiceContext context, List<Action> actions) {
		List<JMenuItem> menuItems = new ArrayList<JMenuItem>();

		for (Action action : actions) {
			menuItems.add(new JMenuItem(new ActionAction(context, action)));
		}

		return menuItems;
	}

	private List<List<Action>> sortLists(List<List<Action>> lists) {
		List<List<Action>> sortedLists = new ArrayList<List<Action>>();

		for (List<Action> list : lists) {
			list.size();

			for (List<Action> sortedList : sortedLists) {
				if (sortedList.size() < list.size()) {
					sortedLists.add(sortedLists.indexOf(sortedList), list);
					break;
				}

				if (sortedLists.indexOf(sortedList) == sortedList.size() - 1) {
					sortedLists.add(list);
				}
			}
		}

		return sortedLists;
	}

	private List<List<Action>> sortActions(List<Action> actions) {
		List<List<Action>> sortedActions = new ArrayList<List<Action>>();

		for (Action action : actions) {
			List<Action> list = findActionList(sortedActions, (String) getProperties(action).get("org.xngr.explorer.action.category"));

			if (list == null) {
				list = new ArrayList<Action>();
				sortedActions.add(list);
			}

			list.add(action);
		}

		return sortedActions;
	}

	private List<Action> findActionList(List<List<Action>> actions, String category) {

		for (List<Action> list : actions) {
			if (category == null) {
				if (getProperties(list.get(0)).get("org.xngr.explorer.action.category") == null) {
					return list;
				}
			} else if (category.equals(getProperties(list.get(0)).get("org.xngr.explorer.action.category"))) {
				return list;
			}
		}

		return null;
	}

	private List<Action> getActions(List<Action> actions, String category) {
		List<Action> categoryActions = new ArrayList<Action>();
		for (Action action : actions) {
			if (category.equals(getProperties(action).get("org.xngr.explorer.action.category"))) {
				categoryActions.add(action);
			}
		}

		return categoryActions;
	}

	private Map<String, Object> getProperties(Action action) {
		Map<String, Object> properties = action.getProperties();

		if (properties == null) {
			properties = new HashMap<String, Object>();
		}

		return properties;
	}

	JMenuItem createOpenWithMenu(ServiceContext context) {
		JMenu menu = new JMenu("Open with");
		List<JComponent> items = null;

		if (context instanceof NodeContext) {
			items = createOpenWithItems((NodeContext)context);
		} else if (context instanceof DirectoryContext) {
			items = createOpenWithItems((DirectoryContext)context);
		} else if (context instanceof DocumentContext) {
			items = createOpenWithItems((DocumentContext)context);
		} else if (context instanceof FileContext) {
			items = createOpenWithItems((FileContext)context);
		} else {
			items = createOpenWithItems((DocumentContext)null);
		}
		
		for (JComponent item : items) {
			menu.add(item);
		}
		
		if (menu.getMenuComponentCount() == 0) {
			menu.setEnabled(false);
		}
		
		return menu;
	}

	private List<JComponent> createOpenWithItems(NodeContext context) {
		List<JComponent> items = new ArrayList<JComponent>();
		
		if (context != null) {
			for (NodeService service : context.getNodeServices()) {
				items.add(new JMenuItem(new ServiceAction(context, service)));
			}
		}

		return items;
	}

	private List<JComponent> createOpenWithItems(DocumentContext context) {
		List<JComponent> items = new ArrayList<JComponent>();

		if (context != null) {
			for (DocumentService service : context.getDocumentServices()) {
				items.add(new JMenuItem(new ServiceAction(context, service)));
			}

			if (context.getFileServices().size() > 0 && context.getDocumentServices().size() > 0) {
				items.add(new JSeparator());
			}

			for (FileService service : context.getFileServices()) {
				items.add(new JMenuItem(new ServiceAction(context, service)));
			}
		}

		return items;
	}
	
	private List<JComponent> createOpenWithItems(FileContext context) {
		List<JComponent> items = new ArrayList<JComponent>();

		if (context != null) {
			for (FileService service : context.getFileServices()) {
				items.add(new JMenuItem(new ServiceAction(context, service)));
			}
		}

		return items;
	}

	private List<JComponent> createOpenWithItems(DirectoryContext context) {
		List<JComponent> items = new ArrayList<JComponent>();

		if (context != null) {
			for (DirectoryService service : context.getDirectoryServices()) {
				items.add(new JMenuItem(new ServiceAction(context, service)));
			}
		}

		return items;
	}

	private ExitAction getExitAction() {
		if (exitAction == null) {
			exitAction = new ExitAction(this);
		}
		
		return exitAction;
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
