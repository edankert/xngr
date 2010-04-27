/*
 * $Id: SOAPService.java,v 1.1.1.1 2002/06/23 18:19:06 edankert Exp $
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

package org.xngr.service.soap;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.SwingUtilities;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xngr.DocumentMarker;
import org.xngr.DocumentService;

/**
 * The SOAP Service, handles the sending and receiving of SOAP messages.
 * 
 * @version $Revision: 1.1.1.1 $, $Date: 2002/06/23 18:19:06 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class SOAPService implements DocumentService {
	private static final ImageIcon VIEWER_ICON = new ImageIcon(SOAPService.class.getResource("/org/xngr/service/soap/icons/SOAPViewerIcon.gif"));

	private List<SoapWindow> windows = null;
	private AccessedItems actions = null;
	private AccessedItems targets = null;

	/**
	 * The constructor creates the decorator for the SOAP Envelope
	 * element-types.
	 */
	public SOAPService() {
		windows = new ArrayList<SoapWindow>();

		actions = new AccessedItems(10);
	}

	@Override
	public List<DocumentMarker> getMarkers() {
		return Arrays.asList(new DocumentMarker[] {new SOAP2001DocumentMarker(), new SOAPDocumentMarker()});
	}

	private AccessedItems getActions() {
		if (actions == null) {
			actions = new AccessedItems(10);
//
//			for (int i = 10; i > 0; i--) {
//				String prop = getProperties().get(ACTION + (i - 1));
//
//				if (prop != null) {
//					actions.put(prop);
//				}
//			}
		}

		return actions;
	}

	private AccessedItems getTargets() {
		if (targets == null) {
			targets = new AccessedItems(10);
//
//			for (int i = 10; i > 0; i--) {
//				String prop = getProperties().get(TARGET + (i - 1));
//
//				if (prop != null) {
//					targets.put(prop);
//				}
//			}
		}

		return targets;
	}

	@Override
	public boolean close() {
//		Vector targetList = getTargets().get();
//		Vector actionList = getActions().get();
//
//		for (int i = 0; i < targetList.size(); i++) {
//			String element = (String) targetList.elementAt(i);
//
//			if (element != null) {
//				// getProperties().put( TARGET+i, element);
//			}
//		}
//
//		for (int i = 0; i < actionList.size(); i++) {
//			String element = (String) actionList.elementAt(i);
//
//			if (element != null) {
//				// getProperties().put( ACTION+i, element);
//			}
//		}

		for (int i = 0; i < windows.size(); i++) {
			((SoapWindow) windows.get(i)).close();
		}

		return true;
	}

	@Override
	public void open(URI uri, Map<String, String> arguments) {
		Document document = null;
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		factory.setValidating(false);
		factory.setNamespaceAware(true);

		try {
			DocumentBuilder builder = factory.newDocumentBuilder();
			document = builder.parse(new InputSource(uri.toString()));
		} catch (ParserConfigurationException e) {
			e.printStackTrace();
		} catch (SAXException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// getProperties().put( URL, element.getXUrl().getURL().toString());
		// getProperties().put( XPATH, element.getXUrl().getXPath());
		run(document);
	}

	private void run(final Document document) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				SoapWindow window = new SoapWindow(getTargets(), getActions());
				window.setDocument(document);
				window.setVisible(true);
				window.addWindowListener(new WindowAdapter() {
					public void windowClosing(WindowEvent e) {
						windows.remove(e.getSource());
					}
				});

				windows.add(window);
			}
		});
	}

	@Override
	public String getDescription() {
		return "SOAP Envelope";
	}

	@Override
	public Icon getIcon() {
		return VIEWER_ICON;
	}

	@Override
	public String getIdentifier() {
		return "org.xngr.service.soap";
	}

	@Override
	public String getName() {
		return "SOAP Service";
	}

	private class SOAP2001DocumentMarker implements DocumentMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.soap.SOAP2001DocumentMarker";
		}
		
		@Override
		public QName getRootElementName() {
			return new QName("http://www.w3.org/2001/12/soap-envelope", "Envelope");
		}

		@Override
		public String getDescription(URI uri) {
			return null;
		}

		@Override
		public Icon getIcon(URI uri) {
			return null;
		}

		@Override
		public String getName(URI uri) {
			return null;
		}

		@Override
		public Map<String, Object> getProperties(URI uri) {
			return null;
		}
	}

	private class SOAPDocumentMarker implements DocumentMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.soap.SOAPDocumentMarker";
		}
		
		@Override
		public QName getRootElementName() {
			return new QName("http://schemas.xmlsoap.org/soap/envelope/", "Envelope");
		}

		@Override
		public String getDescription(URI uri) {
			return null;
		}

		@Override
		public Icon getIcon(URI uri) {
			return null;
		}

		@Override
		public String getName(URI uri) {
			return null;
		}

		@Override
		public Map<String, Object> getProperties(URI uri) {
			return null;
		}
	}

	@Override
	public Map<String, Object> getProperties() {
		return null;
	}
}
