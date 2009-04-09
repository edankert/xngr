package org.xngr.explorer.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JComponent;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;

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
import org.xngr.explorer.Explorer;
import org.xngr.explorer.action.ActionAction;
import org.xngr.explorer.action.ServiceAction;

public class MenuUtils {
	public static void fillPopup(Explorer explorer, JPopupMenu menu, DirectoryContext context) {
		fillPopup(explorer, menu, context, createOpenWithMenu(context));
	}

	public static void fillPopup(Explorer explorer, JPopupMenu menu, NodeContext context) {
		fillPopup(explorer, menu, context, createOpenWithMenu(context));
	}

	public static void fillPopup(Explorer explorer, JPopupMenu menu, DocumentContext context) {
		fillPopup(explorer, menu, context, createOpenWithMenu(context));
	}

	public static void fillPopup(Explorer explorer, JPopupMenu menu, FileContext context) {
		fillPopup(explorer, menu, context, createOpenWithMenu(context));
	}

	private static void fillPopup(Explorer explorer, JPopupMenu menu, ServiceContext context, JMenuItem openWithMenu) {
		List<Action> actions = new ArrayList<Action>(context.getActions());

		JMenuItem newMenu = createNewMenu(context, actions);
		JMenuItem propertiesMenu = createPropertiesMenu(context, actions);
		JMenuItem cutMenu = createCutMenu(context, actions);
		JMenuItem copyMenu = createCopyMenu(context, actions);
		JMenuItem pasteMenu = createPasteMenu(context, actions);
		JMenuItem deleteMenu = createDeleteMenu(context, actions);
		JMenuItem findMenu = createFindMenu(context, actions);

		menu.add(newMenu);
		menu.add(createOpenMenu(explorer));
		menu.add(openWithMenu);
		menu.addSeparator();

		for (List<Action> actionList : sortListsBySize(sortActions(actions))) {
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
		menu.add(explorer.getRefreshAction());
		menu.addSeparator();
		menu.add(findMenu);
		menu.addSeparator();
		menu.add(propertiesMenu);
	}

	public static JMenuItem createCutMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.cut", "Cut");
	}

	public static JMenuItem createCopyMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.copy", "Copy");
	}

	public static JMenuItem createPasteMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.paste", "Paste");
	}

	public static JMenuItem createDeleteMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.delete", "Delete");
	}

	// private JMenuItem createSelectAllMenu(ServiceContext context,
	// List<Action> actions) {
	// return createMenu(context, actions,
	// "org.xngr.explorer.action.category.edit.select-all", "Select All");
	// }

	public static JMenuItem createFindMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.edit.find", "Find");
	}

	public static JMenuItem createNewMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.file.new", "New");
	}

	public static JMenuItem createPropertiesMenu(ServiceContext context, List<Action> actions) {
		return createMenu(context, actions, "org.xngr.explorer.action.category.file.properties", "Properties");
	}

	public static JMenuItem createMenu(ServiceContext context, List<Action> actions, String category, String name) {
		List<Action> categoryActions = getActions(actions, category);
		actions.removeAll(categoryActions);

		return createMenu(context, categoryActions, name);
	}

	public static JMenuItem createOpenMenu(Explorer explorer) {
		return new JMenuItem(explorer.getDefaultServiceAction());
	}


	private static JMenuItem createMenu(ServiceContext context, List<Action> actions, String name) {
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

	private static List<JMenuItem> createMenuItems(ServiceContext context, List<Action> actions) {
		List<JMenuItem> menuItems = new ArrayList<JMenuItem>();

		for (Action action : actions) {
			menuItems.add(new JMenuItem(new ActionAction(context, action)));
		}

		return menuItems;
	}

	private static List<List<Action>> sortListsBySize(List<List<Action>> lists) {
		List<List<Action>> sortedLists = new ArrayList<List<Action>>();

		for (List<Action> list : lists) {
			sortedLists.add(getIndex(sortedLists, list.size()), list);
		}

		return sortedLists;
	}
	
	private static int getIndex(List<List<Action>> sortedLists, int size) {
		int index = 0;
		
		for (List<Action> sortedList : sortedLists) {
			if (sortedList.size() < size) {
				break;
			}
			
			index++;
		}
		
		return index;
	}

	private static List<List<Action>> sortActions(List<Action> actions) {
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

	private static List<Action> findActionList(List<List<Action>> actions, String category) {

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

	private static List<Action> getActions(List<Action> actions, String category) {
		List<Action> categoryActions = new ArrayList<Action>();
		for (Action action : actions) {
			if (category.equals(getProperties(action).get("org.xngr.explorer.action.category"))) {
				categoryActions.add(action);
			}
		}

		return categoryActions;
	}

	private static Map<String, Object> getProperties(Action action) {
		Map<String, Object> properties = action.getProperties();

		if (properties == null) {
			properties = new HashMap<String, Object>();
		}

		return properties;
	}

	public static JMenuItem createOpenWithMenu(ServiceContext context) {
		JMenu menu = new JMenu("Open with");
		List<JComponent> items = null;

		if (context instanceof NodeContext) {
			items = createOpenWithItems((NodeContext) context);
		} else if (context instanceof DirectoryContext) {
			items = createOpenWithItems((DirectoryContext) context);
		} else if (context instanceof DocumentContext) {
			items = createOpenWithItems((DocumentContext) context);
		} else if (context instanceof FileContext) {
			items = createOpenWithItems((FileContext) context);
		} else {
			items = createOpenWithItems((DocumentContext) null);
		}

		for (JComponent item : items) {
			menu.add(item);
		}

		if (menu.getMenuComponentCount() == 0) {
			menu.setEnabled(false);
		}

		return menu;
	}

	private static List<JComponent> createOpenWithItems(NodeContext context) {
		List<JComponent> items = new ArrayList<JComponent>();

		if (context != null) {
			for (NodeService service : context.getNodeServices()) {
				items.add(new JMenuItem(new ServiceAction(context, service)));
			}
		}

		return items;
	}

	private static List<JComponent> createOpenWithItems(DocumentContext context) {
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

	private static List<JComponent> createOpenWithItems(FileContext context) {
		List<JComponent> items = new ArrayList<JComponent>();

		if (context != null) {
			for (FileService service : context.getFileServices()) {
				items.add(new JMenuItem(new ServiceAction(context, service)));
			}
		}

		return items;
	}

	private static List<JComponent> createOpenWithItems(DirectoryContext context) {
		List<JComponent> items = new ArrayList<JComponent>();

		if (context != null) {
			for (DirectoryService service : context.getDirectoryServices()) {
				items.add(new JMenuItem(new ServiceAction(context, service)));
			}
		}

		return items;
	}
}
