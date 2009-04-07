/*
 * $Id: SVGViewerIdentity.java,v 1.1 2003/10/14 08:20:28 edankert Exp $
 *
 * Copyright (c) 2002-2003, Cladonia Ltd., All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without 
 * modification, are permitted provided that the following conditions are met:
 * * Redistributions of source code must retain the above copyright notice, 
 *	 this list of conditions and the following disclaimer.
 * * Redistributions in binary form must reproduce the above copyright 
 * 	 notice, this list of conditions and the following disclaimer in the 
 *	 documentation and/or other materials provided with the distribution. 
 * * Neither the name of 'Edwin Dankert' nor the names of its contributors 
 *	 may  be used to endorse or promote products derived from this software 
 *	 without specific prior written permission. 
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" 
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE 
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE 
 * ARE DISCLAIMED. IN NO EVENT SHALL THE REGENTS OR CONTRIBUTORS BE LIABLE FOR 
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL 
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR 
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER 
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, 
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE 
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.xngr.service.svg;

/**
 * The version and name of the Schema Viewer browser service.
 *
 * @version	$Revision: 1.1 $, $Date: 2003/10/14 08:20:28 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class SVGViewerIdentity {
	
	/**
	 * Gets the product's title.
	 */
	public String getTitle()  {
		return "SVG Viewer";
	}

	/**
	 * Gets the product's title.
	 */
	public String getVersion()  {
		return "0.3";
	}

	/**
	 * Gets the vendor's name.
	 */
	public String getVendor() {
		return "Cladonia Ltd";
	}

	/**
	 * Gets a reference, ie. the products home page.
	 */
	public String getReference() {
		return "http://www.cladonia.com/";
	}
	
	/**
	 * Gets a description for the product.
	 */
	public String getDescription() {
		return "SVG Viewer Service";
	}

	/**
	 * Gets the copyright information for the product.
	 */
	public String getCopyright() {
		return "Copyright 2002-2003 (C) Cladonia Ltd.";
	}
} 
