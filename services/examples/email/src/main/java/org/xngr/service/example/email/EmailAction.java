/*
 * $Id: EmailAction.java,v 1.1.1.1 2002/02/16 16:09:00 edankert Exp $
 *
 * Copyright (c) 2002, Edwin Dankert, All rights reserved.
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

package org.xngr.service.example.email;

import java.util.Map;

import javax.swing.ImageIcon;

import org.xngr.Action;
import org.xngr.Service;

/**
 * The action for the email service.
 *
 * @version	$Revision: 1.1.1.1 $, $Date: 2002/02/16 16:09:00 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class EmailAction implements Action {
	private static final ImageIcon ICON = new ImageIcon(EmailAction.class.getResource( "/org/xngr/service/example/email/icons/EmailIcon.gif"));
	private Service service = null;
	
	public EmailAction(Service service) {
		this.service = service;
	}

	/**
	 * Returns the name for the action as displayed to the user.
	 * 
	 * @return the name for this action.
	 */	
	@Override
	public String getName() {
		return "Send Mail";
	}

	/**
	 * Returns the description for the action as can be 
	 * displayed to the user.
	 * - This can for example be used as tool-tip text.
	 * 
	 * @return the description for this action.
	 */	
	@Override
	public String getDescription() {
		return "Send mail to this address.";
	}

	/**
	 * Returns the icon for the action as could be used to 
	 * display to the user.
	 * - This can for example be used as an icon for a button.
	 * 
	 * @return the icon for this action.
	 */	
	@Override
	public ImageIcon getIcon() {
		return ICON;
	}

	@Override
	public String getIdentifier() {
		return "org.xngr.service.example.email.EmailAction";
	}

	@Override
	public Service getService() {
		return service;
	}

	@Override
	public Map<String, String> getArguments() {
		return null;
	}

	@Override
	public Map<String, Object> getProperties() {
		return null;
	}
} 
