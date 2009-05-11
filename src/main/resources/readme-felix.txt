eXchaNGeR (www.xngr.org), the XML browser-framework.

Specifies a 'browser' framework based on a set of services, 
markers and actions, implementations of these services are 
distributed as OSGI bundles and can be used to create 
associations between the services, actions and directories, 
files, XML documents and XML Nodes.

The eXchaNGeR browser-framework consists of multiple parts:

* API
  A simple API which allows to easily implement new markers, 
  services and actions.

* CONTEXT
  Manages the starting and stopping of service, marker and 
  action implementations.

* EXPLORER
  A Browser implementation, which allows to explore the 
  file-system identifying specific nodes and files using the 
  markers and make it possible to quickly invoke the associated 
  services and actions.

* DEFAULT SERVICES
  A simple XML editor, XML viewer and a service which allows to 
  open the associated system application have been included.

* EXAMPLE SERVICES, MARKERS AND ACTIONS
  Example services and data which can be used as a starting 
  point for new XNGR Browser services, markers and actions.

INSTALLATION
------------
The eXchaNGeR Browser application is a 100% java application and 
is currently developed with Java 2 SDK V6. This means it needs a 
Java Runtime Environment to run, this Runtime Environment can be 
found in the full Java 2 Software Development Kit V6 or can be
downloaded on its own as the Java 2 Runtime Environment V6.

To install any of these packages, go to the following site: 
Java 2 JRE/SDK: http://java.sun.com/javase/downloads/

When the Java Runtime Environment has been installed ...

Unzip the '${project.build.finalName}-felix-bin.zip' file for windows users 
or untar/gzip the '${project.build.finalName}-felix-bin.tar.gz' file for 
Unix/Linux users to a preferred directory.

The application has now been installed!

Running the eXchaNGeR Browser application:

Run the application by executing the 'xngr.bat' file for Windows 
users or the 'xngr.sh' file for Unix/Linux users. To run the 
application directly from the command-line type: 
'java -jar bin/felix.jar'

UPGRADE
-------
Download a new version from: http://xngr.org/downloads.html 

Un-Zip the new version in the directory where the current version 
is installed, make sure to override the files!

UNINSTALL
---------
To uninstall the eXchaNGeR application, just remove the directory 
for the application and remove any associated 'bundles'.

SOURCEFORGE
-----------
This project is hosted by SourceForge and can be found at:
http://www.xngr.org/

and for development:
http://sourceforge.net/projects/xngr/

The subversion repository can be found at:
http://xngr.svn.sourceforge.net/viewvc/xngr/

EXTERNAL PACKAGES
-----------------
See license.txt for licenses information for the 
used packages.

This project makes use of the following packages:

Felix
-----
Felix is a community effort to implement the OSGi R4 Service Platform, 
which includes the OSGi framework and standard services, as well as 
providing and supporting other interesting OSGi-related technologies.

http://felix.apache.org/site/index.html

Bounce
------
Bounce, a set of Java and Swing extensions, including ... layout 
managers like a FormLayout and CenterLayout, image filters, a 
comprehensive messaging mechanism, a XMLEditorKit with syntax 
highlighting and automatic indentation and more.   

http://bounce.sourceforge.net/

INFORMATION
-----------
To contribute to the development of the eXchaNGeR Browser application 
please write to:

edankert@gmail.com

To submit a bug or feature request or to follow the mailing lists 
please go to:

http://sourceforge.net/projects/xngr/

For more information about the eXchaNGeR application go to: 

http://www.xngr.org/

or write to: 

edankert@gmail.com
