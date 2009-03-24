/*
 * $Id: Service.java 43 2009-03-19 21:42:46Z edankert $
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
 * The Original Code is eXchaNGeR code. (org.xngr.*)
 *
 * The Initial Developer of the Original Code is Edwin Dankert. Portions created 
 * by the Initial Developer are Copyright (C) 2002 - 2008 the Initial Developer. 
 * All Rights Reserved. 
 *
 * Contributor(s): Edwin Dankert <edankert@gmail.com>
 */
package org.xngr;

import java.util.Map;

import javax.swing.Icon;

/**
 * The representation of an action in the system. Action implementations should
 * extend this class and implement the relevant methods for this class.
 * 
 * @version $Revision: 43 $, $Date: 2009-03-19 21:42:46 +0000 (Thu, 19 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface Action {
	/**
	 * @return a unique identifier for the action.
	 */
	public String getIdentifier();

	/**
	 * The icon is used to visually identify the action.
	 * 
	 * @return the icon for the action.
	 */
	public Icon getIcon();

	/**
	 * The name is normally used to identify the action.
	 * 
	 * @return a name for the action.
	 */
	public String getName();

	/**
	 * The description is normally used to provide more information for the
	 * action or the nature of the action, this information is generally not
	 * readily available but will appear after a user-action, like moving the
	 * mouse over a representation of the document, for instance as a tool-tip
	 * 
	 * @return the description for the action.
	 */
	public String getDescription();

	/**
	 * @return the service this action is supposed to invoke.
	 */
	public Service getService();

	/**
	 * @return the arguments to invoke the service with.
	 */
	public Map<String, String> getArguments();

//	/**
//	 * 
//	 * @return a list of groups, where the first group specifies the super group
//	 *         and any other specify sub-groups.
//	 */
//	public Group getGroup();
//	
//	public interface Group { 
//		/**
//		 * @return the identifier for the group.
//		 */
//		public String getIdentifier();
//	}
//
//	public interface SubGroup extends Group { 
//		/**
//		 * The name is normally used to identify the group.
//		 * 
//		 * @return a name for the group.
//		 */
//		public String getName();
//
//		/**
//		 * The description is normally used to provide more information for the
//		 * action or the nature of the action, this information is generally not
//		 * readily available but will appear after a user-action, like moving the
//		 * mouse over a representation of the document, for instance as a tool-tip
//		 * 
//		 * @return the description for the action.
//		 */
//		public String getDescription();
//	}
}
