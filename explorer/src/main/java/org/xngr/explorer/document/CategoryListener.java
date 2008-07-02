/*
 * $Id: CategoryListener.java,v 1.2 2002/10/22 14:13:12 edankert Exp $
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

import java.util.EventListener;

/**
 * Allows for listening to DocumentCategory events.
 *
 * @version	$Revision: 1.2 $, $Date: 2002/10/22 14:13:12 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface CategoryListener extends EventListener {
	/** 
	 * Called when a category has been added.
	 *
	 * @param category the added category.
	 */
	public void categoryAdded( DocumentCategory category);
	
	/** 
	 * Called when a category has been removed.
	 *
	 * @param category the removed category.
	 */
	public void categoryRemoved( DocumentCategory category);

	/** 
	 * Called when a category has been changed.
	 *
	 * @param category the changed category.
	 */
	public void categoryChanged( DocumentCategory category);
} 
