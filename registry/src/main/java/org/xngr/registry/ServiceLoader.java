/*
 * $Id: ServiceLoader.java,v 1.3 2007/06/28 13:14:14 edankert Exp $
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
package org.xngr.registry;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import org.bounce.JarClassLoader;

/**
 * The class loader for the service which allows for 
 * adding extension modules to it.
 *
 * @version	$Revision: 1.3 $, $Date: 2007/06/28 13:14:14 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceLoader extends JarClassLoader {
	private List<ClassLoader> extensions = null;
	
	/**
	 * Constructs the service module loader.
	 *
	 * @param url the url to the service.
	 */
	public ServiceLoader( URL url) throws IOException {
		super( url);
		
		extensions = new ArrayList<ClassLoader>();
	}
	
	/**
	 * Adds an extension to the list of extension modules.
	 *
	 * @param extension the classloader for the extension module.
	 */
	public void addExtension( ClassLoader extension) {
		this.extensions.add( extension);
	}

	/**
	 * Removes an extension from the list of extension modules.
	 *
	 * @param extension the classloader for the extension module.
	 */
	public void removeExtension( ClassLoader extension) {
		this.extensions.remove( extension);
	}

    /**
     * Checks the service loader for an occurence of the class,
	 * if the class is not found, the extensions are searched, 
	 * until the class is found or all the extensions have been
	 * searched.
     *
     * @param the name of the class.
	 *
     * @return the class found for the name.
	 *
     * @exception ClassNotFoundException the jar file did not contain
     *            the class.
     */
    public Class<?> findClass( String name) throws ClassNotFoundException {
		Class<?> result = null;

		try {
			// Finds the class in the service .jar file.
			result = super.findClass( name);
		} catch( ClassNotFoundException e) {
			// do nothing, try the extensions...
			result = null;
		}

		// Finds the class in the extension .jar files, 
		// if the class has not been found already.
		for ( int i = 0;  (i < extensions.size()) && (result == null); i++) {
			try { 
				result = ((JarClassLoader)extensions.get(i)).findClass( name);
			} catch( ClassNotFoundException e2) {
				// do nothing, just loop again!
				result = null;
			}
		}
		
		if ( result == null) {
			// The class has not been found!
			throw new ClassNotFoundException( name);
		}
		
		return result;
    }

	/**
	 * Checks the contents table for an occurence of the resource file.
	 *
	 * @param the name of the resource.
	 *
	 * @return The url of the resource or null if not found.
	 */
	public URL findResource( String name) {
		URL resource = null;

		// Finds the class in the service .jar file.
		resource = super.findResource( name);

		// Finds the resource in the extension .jar files,
		// if the resource has not been found already.
		for ( int i = 0;  (i < extensions.size()) && (resource == null); i++) {
			resource = ((JarClassLoader)extensions.get( i)).findResource( name);
		}
		
		return resource;
    }
} 
