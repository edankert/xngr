/*
 * $Id: Service.java 51 2009-03-24 22:37:03Z edankert $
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

import java.util.List;

/**
 * The presentation of a node in the system.
 * 
 * @version $Revision: 51 $, $Date: 2009-03-24 22:37:03 +0000 (Tue, 24 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface FilePresentation extends URIPresentation {
	/**
	 * Return the file extensions, these extensions are used to 'quickly'
	 * identify files which can be used as input for this service, this method
	 * is allowed to return null, in which case the service/action is not
	 * associated with a specific file but with all files. An empty list will
	 * however simply not identify any files.
	 * 
	 * @return a list of extensions.
	 */
	List<String> getExtensions();
}
