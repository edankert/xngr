/*
 * $Id: ServiceFactory.java,v 1.6 2007/06/28 19:51:50 edankert Exp $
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

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Properties;

import javax.xml.parsers.DocumentBuilderFactory;

import org.bounce.JarClassLoader;
import org.w3c.dom.Document;
import org.xngr.XService;
import org.xngr.registry.properties.ConfigurationProperties;
import org.xngr.registry.properties.ServiceProperties;

/**
 * Creates services and keeps a reference to them.
 * The factory does not allow 2 services with the same 
 * URL to be created.
 *
 * @version	$Revision: 1.6 $, $Date: 2007/06/28 19:51:50 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ServiceFactory {
	private static final boolean DEBUG = false;

	private static final String DOCUMENT = "service.xml";

	public static final ServiceFactory FACTORY = new ServiceFactory();

	private HashMap<URL, ExchangerService> services = null;
	private ExchangerManager manager = null;
	
	/**
	 * Private constructor for the service factory.
	 */
	private ServiceFactory() {
		if (DEBUG) System.out.println( "ServiceFactory()");

		services = new HashMap<URL, ExchangerService>();
	}
	
	/**
	 * Sets the XManager for the services...
	 *
	 * @param manager the XManager for the services.
	 */
	public void setManager( ExchangerManager manager) {
		this.manager = manager;
	}

	/**
	 * Create the service and properties for the service when the 
	 * service does not exist in the properties file yet.
	 *
	 * @param url the URL of the service.
	 *
	 * @return the Service object.
	 */
	public ExchangerService createService(ConfigurationProperties properties, URL url) throws InvalidServiceException {
		if (DEBUG) System.out.println( "ServiceFactory.createService( "+url+")");

		return load(url, properties, null);
	}

	/**
	 * Create the service for the properties.
	 *
	 * @param properties the properties of the service.
	 *
	 * @return the Service object.
	 */
	public ExchangerService createService(ServiceProperties properties) throws InvalidServiceException {
		if (DEBUG) System.out.println( "ServiceFactory.createService( "+properties+")");
		ExchangerService service = null;
		
		try {
			URL url = new URL( properties.getLocation());
			
			service = load(url, null, properties);
			
		} catch ( MalformedURLException mue) {
			throw new InvalidServiceException( "Not a valid URL: "+properties.getLocation(), mue);
		}
		
		return service;
	}

	/**
	 * Removes the service from the list of services for the specified URL.
	 *
	 * @param url the URL of the service.
	 */
	public void removeService( URL url) {
		if (DEBUG) System.out.println( "ServiceFactory.removeService( "+url+")");

		services.remove( url);
	}

	// loads the service for the url and properties supplied.
	private ExchangerService load( URL url, ConfigurationProperties config, ServiceProperties properties) throws InvalidServiceException { 
		if (DEBUG) System.out.println("ServiceLoader( "+url+", "+properties+")");

		XService service			= null;
		ServiceDocument document	= null;
		
		if (services.get( url) == null) {
			try {
				ServiceLoader loader = new ServiceLoader( url); // IOException

				URL documentUrl = loader.getResource(DOCUMENT);
                DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                factory.setNamespaceAware(true);
                factory.setCoalescing(true);
                
                Document doc = factory.newDocumentBuilder().parse(documentUrl.toExternalForm());
				
				document = new ServiceDocument( doc);
				URL[] extensions = convert( url, document.getExtensions());
				
				if ( extensions != null) {
					for ( int i = 0; i < extensions.length; i++) {
						loader.addExtension( new JarClassLoader( loader, extensions[i]));
					}
				}
					
				Class c = loader.loadClass( document.getService()); // ClassNotFoundException
				service = (XService) c.newInstance(); // InstantiationException, IllegalAccessException
			} catch ( IOException ioe) {
				throw new InvalidServiceException( "Could not open URL: "+url, ioe);
	//		} catch ( JDOMException jde) {
	//			throw new InvalidServiceException( "Could not find a valid XML document: "+documentUrl, jde);
			} catch ( ClassNotFoundException cnufe) {
				throw new InvalidServiceException( "Could not find class: "+document.getService(), cnufe);
			} catch ( InstantiationException ie) {
				throw new InvalidServiceException( "Could not instantiate class", ie);
			} catch ( IllegalAccessException iae) {
				throw new InvalidServiceException( "Could not access class", iae);
			} catch ( Exception e) {
				throw new InvalidServiceException( "Could not create service", e);
			}
		} else {
			throw new InvalidServiceException( "Service already loaded "+url);
		}
		
		// Create the properties...
		if (properties == null && config != null) {
			properties = new ServiceProperties(config.getDocument(), document.getTitle(), document.getDescription(), document.getIcon(), url.toExternalForm(), document.getArgument());
			ServiceDocument.ElementType[] types = document.getElementTypes();
			
			if ( types != null) {
				for ( int i = 0; i < types.length; i++) {
					properties.addElementType( false, types[i].getLocalname(), types[i].getNamespace());
				}
			}
		}
		
		// Set the manager and the properties...
		service.setManager( manager);
		Properties props = new Properties(properties.getProperties());
		File file = new File( url.getPath());

		props.put("service.home", file.getParent());
		props.put("service.version", document.getVersion());
		props.put("service.author", document.getAuthor());
		props.put("service.copyright", document.getCopyright());
		props.put("service.description", document.getDescription());
		props.put("service.reference", document.getReference());
		props.put("service.title", document.getTitle());
		
		service.setProperties( props);
		
		ExchangerService result = new ExchangerService(service, properties, document);

		services.put(url, result);

		return result;
	}

	// Converts the String value of an extension to a URL using the base URL 
	// as the base URL for the relative String value of the extension.
	private URL[] convert( URL base, String[] extensions) throws MalformedURLException {
		URL[] urls = null;

		if ( extensions != null) {
			urls = new URL[extensions.length];
			
			for ( int i = 0; i < extensions.length; i++) {
				urls[i] = new URL( base, extensions[i]);
			}
		}
		
		return urls;		
	} 
} 
