/*
 * $Id: SVGService.java,v 1.2 2003/10/14 08:21:43 edankert Exp $
 *
 * Copyright (c) 2002-2003, Edwin Dankert, All rights reserved.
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
 * The SVG Service, handles the viewing of SVG Images.
 * 
 * @version $Revision: 1.2 $, $Date: 2003/10/14 08:21:43 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class SVGService implements DocumentService {
	private static final ImageIcon VIEWER_ICON = new ImageIcon(SVGService.class.getResource("/org/xngr/service/svg/icons/SVGViewerIcon.gif"));

	private List<SVGViewer> viewers = null;

	/**
	 * The constructor creates the decorator for the SVG Envelope element-types.
	 */
	public SVGService() {
		viewers = new ArrayList<SVGViewer>();
	}

	/**
	 * Closes all open windows.
	 */
	public boolean close() {
		for (int i = 0; i < viewers.size(); i++) {
			((SVGViewer) viewers.get(i)).close();
		}

		return true;
	}

	@Override
	public List<DocumentMarker> getMarkers() {
		return Arrays.asList(new DocumentMarker[] {new SVGDocumentMarker()});
	}

	// private void setLocation( Point location) {
	// putProperty( "xpos", ""+location.x);
	// putProperty( "ypos", ""+location.y);
	// }

	// private Point getLocation() {
	// return new Point( getInteger( "xpos", 200), getInteger( "ypos", 200));
	// }
	//	
	// private void putProperty( String property, String value) {
	// XProperties properties = getProperties();
	// properties.put( property, value);
	// }

	// private int getInteger( String property, int defaultValue) {
	// XProperties properties = getProperties();
	// int value = 0;
	//		 
	// try {
	// value = Integer.parseInt( properties.get( property));
	// } catch ( Exception e) {
	// value = defaultValue;
	// }
	//		
	// return value;
	// }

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
				SVGViewer viewer = new SVGViewer();
				viewer.showSVGDocument(document);

				viewer.addWindowListener(new WindowAdapter() {
					public void windowClosing(WindowEvent e) {
						SVGViewer viewer = (SVGViewer) e.getSource();
						viewers.remove(viewer);
						// setLocation( viewer.getLocation());
					}
				});

				viewers.add(viewer);

				viewer.setVisible(true);
			}
		});
	}

	@Override
	public String getDescription() {
		return "Shows SVG Files";
	}

	@Override
	public Icon getIcon() {
		return VIEWER_ICON;
	}

	@Override
	public String getIdentifier() {
		return "org.xngr.service.svg";
	}

	@Override
	public String getName() {
		return "SVG Viewer";
	}
	
	private class SVGDocumentMarker implements DocumentMarker {
		@Override
		public String getIdentifier() {
			return "org.xngr.service.svg.SVGDocumentMarker";
		}
		
		@Override
		public QName getRootElementName() {
			return new QName("http://www.w3.org/2000/svg", "svg");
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
