/*
 * $Id: SVGService.java,v 1.2 2003/10/14 08:21:43 edankert Exp $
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

package org.xngr.service.system;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.util.List;
import java.util.Map;

import javax.swing.Icon;

import org.xngr.FileService;

/**
 * The System Service, handles opening of URIs using System Default
 * Applications.
 * 
 * @version $Revision: 1.2 $, $Date: 2003/10/14 08:21:43 $
 * @author Edwin Dankert <edankert@gmail.com>
 */
public class SystemService implements FileService {

	@Override
	public List<String> getExtensions() {
		// for all extensions
		return null;
	}

	@Override
	public String getDescription(URI uri) {
		// leave to system description
		return null;
	}

	@Override
	public Icon getIcon(URI uri) {
		// leave for system icon
		return null;
	}

	@Override
	public String getName(URI uri) {
		// leave for system name
		return null;
	}

	@Override
	public void open(URI uri, Map<String, String> arguments) {
		String command = "";

		String os = System.getProperty("os.name").toLowerCase();

		if (os.indexOf("windows") > -1) {
			if ((os.indexOf("nt") > -1) || (os.indexOf("2000") > -1) || (os.indexOf("xp") > -1) || (os.indexOf("vista") > -1)) {
				command = "cmd.exe /c";
			} else {
				command = "command.com /c";
			}
		}
		
		if (uri.getScheme() == null || "file".equals(uri.getScheme())) {
			command = command + " \"" + new File(uri).toString() + "\"";
		} else {
			command = command + " \"" + uri.toString() + "\"";
		}

		try {
			Process process = Runtime.getRuntime().exec(command);

			StreamReader errorReader = new StreamReader(process.getErrorStream(), System.err);
			StreamReader outputReader = new StreamReader(process.getInputStream(), System.out);

			// kick them off
			errorReader.start();
			outputReader.start();
		} catch (MalformedURLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean close() {
		// doesn't do anything
		return true;
	}

	@Override
	public String getDescription() {
		return "Open with Default System Application";
	}

	@Override
	public Icon getIcon() {
		// no icon specified
		return null;
	}

	@Override
	public String getIdentifier() {
		return "org.xngr.service.system";
	}

	@Override
	public String getName() {
		return "Default System Application";
	}

	class StreamReader extends Thread {
		InputStream input = null;
		PrintStream printer = null;

		public StreamReader(InputStream input, PrintStream printer) {
			this.input = input;
			this.printer = printer;
		}

		public void run() {
			try {
				BufferedReader reader = new BufferedReader(new InputStreamReader(input));
				String line = reader.readLine();

				while (line != null) {
					printer.println(line);
					line = reader.readLine();
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}
