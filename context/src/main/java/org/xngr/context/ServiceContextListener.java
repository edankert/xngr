/*
 * $Id$
 *
 * Copyright (c) 2002 - 2008, Edwin Dankert
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without 
 * modification, are permitted provided that the following conditions are met:
 * * Redistributions of source code must retain the above copyright notice, 
 *   this list of conditions and the following disclaimer.
 * * Redistributions in binary form must reproduce the above copyright 
 *   notice, this list of conditions and the following disclaimer in the 
 *   documentation and/or other materials provided with the distribution. 
 * * Neither the name of 'Edwin Dankert' nor the names of its contributors 
 *   may  be used to endorse or promote products derived from this software 
 *   without specific prior written permission. 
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
package org.xngr.context;

import java.util.EventListener;

/**
 * A listener interface for context specific events. An implementation of this
 * interface will be informed about changes to the service and action lists.
 * 
 * @version $Revision: 42 $, $Date: 2009-03-18 23:12:35 +0000 (Wed, 18 Mar 2009) $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public interface ServiceContextListener extends EventListener {
	/**
	 * Implementations of this method will be informed about changes to the
	 * marker list.
	 * 
	 * @param event
	 *            the event describing what has changed and the type of the
	 *            change.
	 * 
	 */
	void markersChanged(MarkersChangedEvent event);

	/**
	 * Implementations of this method will be informed about changes to the
	 * service list.
	 * 
	 * @param event
	 *            the event describing what has changed and the type of the
	 *            change.
	 * 
	 */
	void servicesChanged(ServicesChangedEvent event);

	/**
	 * Implementations of this method will be informed about changes to the
	 * action list.
	 * 
	 * @param event
	 *            the event describing what has changed and the type of the
	 *            change.
	 */
	void actionsChanged(ActionsChangedEvent event);
}
