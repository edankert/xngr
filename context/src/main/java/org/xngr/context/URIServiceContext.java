/*
 * $Id: DocumentContext.java 40 2009-03-17 21:44:32Z edankert $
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
package org.xngr.context;

import java.net.URI;

/**
 * The context for a URI object, containing all the associated services and
 * actions.
 * 
 * @version $Revision: 40 $, $Date: 2009-03-17 21:44:32 +0000 (Tue, 17 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public abstract class URIServiceContext extends ServiceContext {
	private URI uri = null;

	URIServiceContext(ServiceContextManager manager, URI uri) {
		super(manager);

		this.uri = uri;

		manager.addContext(this);
	}

	/**
	 * @return the associated URI.
	 */
	public URI getURI() {
		return uri;
	}

	/**
	 * Removes all listeners and the reference to the manager, also removes the
	 * context from the list of contexts maintained by the context-manager.
	 */
	public void dispose() {
		getServiceContextManager().removeContext(this);
		
		super.dispose();
	}
}
