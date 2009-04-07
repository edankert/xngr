/*
 * $Id: SimpleService.java,v 1.1.1.1 2002/02/16 16:08:32 edankert Exp $
 *
 * Copyright (c) 2002-2009, Edwin Dankert, All rights reserved.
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

package org.xngr.service.example.simple;

import java.util.List;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPathExpression;

import org.w3c.dom.Node;
import org.xngr.NodeService;

/**
 * A Simple test service. This service associates itself with any node and only
 * prints out the arguments for the service when called.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/02/16 16:08:32 $
 * @author Edwin Dankert <edankert@cladonia.com>
 */
public class SimpleService implements NodeService {
	private static final Icon ICON = new ImageIcon(SimpleService.class.getResource("/org/xngr/service/example/simple/icons/SimpleIcon.gif"));

	@Override
	public boolean close() {
		return true;
	}

	@Override
	public String getDescription(Node node) {
		return null;
	}

	@Override
	public Icon getIcon(Node node) {
		return null;
	}

	@Override
	public String getName(Node node) {
		return null;
	}

	@Override
	public List<QName> getRootElementNames() {
		return null;
	}

	@Override
	public XPathExpression getXPathExpression() {
		return null;
	}

	@Override
	public void open(Node node, Map<String, String> arguments) {
		System.out.println("SimpleService.open( " + arguments + ")");
	}

	@Override
	public String getDescription() {
		return "The Simple Service Description";
	}

	@Override
	public Icon getIcon() {
		return ICON;
	}

	@Override
	public String getIdentifier() {
		return "org.xngr.service.example.simle.SimpleService";
	}

	@Override
	public String getName() {
		return "Simple Service";
	}
}
