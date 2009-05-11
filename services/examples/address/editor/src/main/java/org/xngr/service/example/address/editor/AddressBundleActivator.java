/*
 * $Id: EmailService.java,v 1.1.1.1 2002/02/16 16:08:59 edankert Exp $
 *
 * Copyright (c) 2002 - 2009, Edwin Dankert, All rights reserved.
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

package org.xngr.service.example.address.editor;

import java.util.Hashtable;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.xngr.Marker;
import org.xngr.Service;

/**
 * Implementation of the BundleActivator, creates and registers the services and
 * actions.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:59 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class AddressBundleActivator implements BundleActivator {
	public void start(BundleContext context) throws Exception {
		AddressService addressService = new AddressService();
		context.registerService(Marker.class.getName(), addressService.getMarkers().get(0), new Hashtable<Object, Object>());
		context.registerService(Service.class.getName(), addressService, new Hashtable<Object, Object>());

		AddressesService addressesService = new AddressesService();
		context.registerService(Marker.class.getName(), addressesService.getMarkers().get(0), new Hashtable<Object, Object>());
		context.registerService(Service.class.getName(), addressesService, new Hashtable<Object, Object>());
	}

	public void stop(BundleContext arg0) throws Exception {
	}

}
