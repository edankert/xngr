eXchaNGeR (www.xngr.org), the XML browser (and Editor). 

Is a simple and flexible browser and editor framework for 
XML elements, it allows for association of 'pluggable' services 
with specific XML element-types and allows the services to 
manage the identified XML elements.

The eXchaNGeR browser consists of 2 parts, the 'Desktop' part 
which allows for associating services with the application and 
the 'Explorer' part which gives the possibility to associate, 
browse and to edit XML documents.

- eXchaNGeR Desktop:
  The 'Desktop' for the eXchaNGeR application allows for 
  adding and removing 'Services'. A 'Service' can associate 
  itself with an element-type* which makes that the XML element 
  of that type is identified and made visible in the 
  'Explorer' window and can be 'opened' with the associated 
  'Service'. The 'Service' can also associate an 'Action' with 
  the element-type*, the 'Action' mechanism can be used to 
  perform an action on the selected XML element.

- eXchaNGeR Explorer:
  The 'Explorer' for the eXchaNGeR application allows for 
  adding, removing and editing XML documents, browsing 
  all the elements in the XML-document for an associated element-type* 
  and opening an identified element with the associated service.

* An element-type is identified by the name and the namespace of 
  an XML Element.
  
- eXchaNGeR XML Editor:
  The XML Editor is a text editor that colorizes XML elements, attributes
  and namespaces in the document. It allows for editing with automatic 
  indentation and for validation with or without using the associated DTD.
  Besides that it allows for most of the normal editor actions, find, 
  goto, undo, cut, copy and paste.

- eXchaNGeR XML Viewer:
  The XML Viewer visualises the XML file as a tree. The user can change 
  the visibility of the element values, namespaces and attributes. When 
  an element in the tree is selected, the 'universal name' for this element 
  will be displayed at the statusbar.

INSTALLATION:
The eXchaNGeR application is a 100% java application and is 
currently developed with Java 2 SDK V1.4. This means it needs a 
Java Runtime Environment to run, this Runtime Environment can be 
found in the full Java 2 Software Development Kit V1.4 or can be
downloaded on its own as the Java 2 Runtime Environment V1.4.

To install any of these packages, go to the following site: 
Java 2 JRE/SDK: http://java.sun.com/j2se/1.4/

When the Java Runtime Environment has been installed...
Unzip the 'xngr-setup-@VERSION@.zip' file for windows users or 
untar/gzip the 'xngr-setup-@VERSION@.tar.gz' file for Unix/Linux 
users to a preferred directory.

The application has now been installed!

Running the eXchaNGeR application:
Run the application by executing the 'xngr.bat' file for Windows 
users or the 'xngr.sh' file for Unix/Linux users. To run the 
application directly from the command-line type: 
'java -Djava.security.policy=policy -jar xngr-browser.jar'

UPGRADE:
Download a new version from: http://xngr.org/downloads.htm 

Un-Zip the new version in the directory where the current version 
is installed, make sure to override the files!

UNINSTALL:
To uninstall the eXchaNGeR application, just remove the directory 
for the application and remove any associated 'services'.

INFORMATION:
Please see the help pages in the 'help' directory for more information
about the eXchaNGeR application.

SOURCEFORGE:
This project is hosted by SourceForge and can be found at:
http://www.xngr.org/

and for development:
http://sourceforge.net/projects/xngr/

The cvs repository can be found at:
http://cvs.sourceforge.net/cgi-bin/viewcvs.cgi/xngr/

EXTERNAL PACKAGES:

See license.txt for licenses information for the 
used packages.

This project makes use of the following packages:
- DOM4J 1.3
  The flexible XML framework for Java

  DOM4J is an open source framework for processing XML 
  which is integrated with XPath and fully supports DOM, 
  SAX, JAXP and the Java platform such as Java 2 
  Collections.

  http://www.dom4j.org/

- Bounce 0.5
  A Swing extension for the Enterprise.
  
  http://bounce.sourceforge.net/

The Dom4J package depends heavily on the JAXP package 
that is why the following package is also included in 
this release:

- JAXP
  The Java API for XML Processing (JAXP) enables applications 
  to parse and transform XML documents using an API that is 
  independent of a particular XML processor implementation. 
  
  http://java.sun.com/xml/jaxp/

- Xerces 2.3.0
  The Xerces Java Parser supports the XML 1.0 recommendation 
  and contains advanced parser functionality, such as support 
  for the W3C's XML Schema recommendation version 1.0, 
  DOM Level 2 version 1.0, and SAX Version 2, in addition to 
  supporting the industry-standard DOM Level 1 and SAX 
  version 1 APIs.
  
  http://xml.apache.org/xerces2-j/
  
INFO:
To contribute to the development of the eXchaNGeR 
application please write to:
development@xngr.org

To submit a bug or feature request or to follow the 
mailing lists please go to:
http://sourceforge.net/projects/xngr/

For more information about the eXchaNGeR application
go to: http://www.xngr.org/
or write to: info@xngr.org
