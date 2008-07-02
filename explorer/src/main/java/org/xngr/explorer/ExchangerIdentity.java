/*
 * $Id: ExchangerIdentity.java,v 1.13 2003/10/02 13:40:26 edankert Exp $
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

package org.xngr.explorer;

/**
 * The version and name of the Xngr browser application.
 *
 * Sets 6 System-properties for general use:<br/>
 * <code>xngr.title</code><br/>
 * <code>xngr.vendor</code><br/>
 * <code>xngr.reference</code><br/>
 * <code>xngr.version</code><br/>
 * <code>xngr.description</code><br/>
 * <code>xngr.copyright</code><br/>
 *
 * @version	$Revision: 1.13 $, $Date: 2003/10/02 13:40:26 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class ExchangerIdentity {
	private static ExchangerIdentity identity = null;
	
	public static final String XNGR_TITLE_PROPERTY 			= "xngr.title";
	public static final String XNGR_VENDOR_PROPERTY			= "xngr.vendor";
	public static final String XNGR_REFERENCE_PROPERTY		= "xngr.reference";
	public static final String XNGR_VERSION_PROPERTY		= "xngr.version";
	public static final String XNGR_DESCRIPTION_PROPERTY	= "xngr.description";
	public static final String XNGR_COPYRIGHT_PROPERTY		= "xngr.copyright";
	
	/**
	 * Gets the one version of the identity.
	 */
	public static ExchangerIdentity getIdentity() {
		if ( identity == null) {
			identity = new ExchangerIdentity();
		}
		
		return identity;
	}
	
	/**
	 * Sets the identity of the application as System properties...
	 */
	private ExchangerIdentity() {
		System.setProperty( XNGR_TITLE_PROPERTY, "Exchanger XML Browser");
		System.setProperty( XNGR_VENDOR_PROPERTY, "Edwin Dankert");
		System.setProperty( XNGR_REFERENCE_PROPERTY, "http://www.xngr.org/");
		System.setProperty( XNGR_VERSION_PROPERTY, "1.1");
		System.setProperty( XNGR_DESCRIPTION_PROPERTY, "Simplifying XML Development.");
		System.setProperty( XNGR_COPYRIGHT_PROPERTY, "Copyright 2002-2008 (C) Edwin Dankert");
	}

	/**
	 * Gets the product's title.
	 */
	public String getTitle()  {
		return System.getProperty( XNGR_TITLE_PROPERTY);
	}

	/**
	 * Gets the vendor's name.
	 */
	public String getVendor() {
		return System.getProperty( XNGR_VENDOR_PROPERTY);
	}

	/**
	 * Gets a reference, ie. the products home page.
	 */
	public String getReference() {
		return System.getProperty( XNGR_REFERENCE_PROPERTY);
	}
	
	
	/**
	 * Gets the version number for the product.
	 */
	public String getVersion() {
		return System.getProperty( XNGR_VERSION_PROPERTY);
	}

	/**
	 * Gets a description for the product.
	 */
	public String getDescription() {
		return System.getProperty( XNGR_DESCRIPTION_PROPERTY);
	}

	/**
	 * Gets the copyright information for the product.
	 */
	public String getCopyright() {
		return System.getProperty( XNGR_COPYRIGHT_PROPERTY);
	}
} 
