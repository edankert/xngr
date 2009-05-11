@echo off

rem
rem Set XNGR_HOME to be able to call the application from other directories.
rem
rem Make sure JAVA_HOME is set
rem
set XNGR_JAR=bin/felix.jar

if not "%XNGR_HOME%" == "" goto CHECKJAVAHOME

rem Try to locate XNGR_HOME
set XNGR_HOME=%~dp0
if exist %XNGR_HOME%\%XNGR_JAR% goto CHECKJAVAHOME

rem Place quotes around XNGR_HOME
set XNGR_HOME="%XNGR_HOME:~0,-1%"
if exist %XNGR_HOME%\%XNGR_JAR% goto CHECKJAVAHOME

rem Use current working-directory instead
set XNGR_HOME=.
if exist %XNGR_HOME%\%XNGR_JAR% goto CHECKJAVAHOME

rem Unable to find it
echo XNGR_HOME must be set before running this script from another directory
goto END

:CHECKJAVAHOME
if not "%JAVA_HOME%" == "" goto USE_JAVA_HOME

set JAVA=javaw
goto LAUNCHXNGR

:USE_JAVA_HOME
set JAVA="%JAVA_HOME%\bin\java"
goto LAUNCHXNGR

:LAUNCHXNGR
%JAVA% -jar %XNGR_HOME%/%XNGR_JAR% %*

:END
%COMSPEC% /C exit %ERRORLEVEL%
