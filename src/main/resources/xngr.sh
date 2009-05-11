#!/bin/sh

#
# Make sure that XNGR_HOME and JAVA_HOME are set
#
if [ -z "$XNGR_HOME" ]
then
    # search the installation directory
    
    PRG=$0
    progname=`basename $0`
    saveddir=`pwd`
    
    cd `dirname $PRG`
    
    while [ -h "$PRG" ] ; do
        ls=`ls -ld "$PRG"`
        link=`expr "$ls" : '.*-> \(.*\)$'`
        if expr "$link" : '.*/.*' > /dev/null; then
            PRG="$link"
        else
            PRG="`dirname $PRG`/$link"
        fi
    done

    XNGR_HOME=`dirname "$PRG"`
    
    # make it fully qualified
    cd "$saveddir"
    XNGR_HOME=`cd "$XNGR_HOME" && pwd`
    
    cd $saveddir
fi

[ `expr \`uname\` : 'CYGWIN'` -eq 6 ] &&
{
    XNGR_HOME=`cygpath -w "$XNGR_HOME"`
}

if [ -n "$JAVA_HOME" ]
then
    JAVA="$JAVA_HOME/bin/java"
else
    JAVA=java
fi

exec "$JAVA" -jar "$XNGR_HOME/bin/felix.jar" "$@"
