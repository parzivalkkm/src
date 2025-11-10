// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HardenedLoggingEventInputStream.java

package ch.qos.logback.classic.net.server;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.*;
import ch.qos.logback.core.net.HardenedObjectInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.helpers.BasicMarker;

public class HardenedLoggingEventInputStream extends HardenedObjectInputStream
{

    public static List getWhilelist()
    {
        List whitelist = new ArrayList();
        whitelist.add(ch/qos/logback/classic/spi/LoggingEventVO.getName());
        whitelist.add(ch/qos/logback/classic/spi/LoggerContextVO.getName());
        whitelist.add(ch/qos/logback/classic/spi/LoggerRemoteView.getName());
        whitelist.add(ch/qos/logback/classic/spi/ThrowableProxyVO.getName());
        whitelist.add(org/slf4j/helpers/BasicMarker.getName());
        whitelist.add(ch/qos/logback/classic/Level.getName());
        whitelist.add(ch/qos/logback/classic/Logger.getName());
        whitelist.add(java/lang/StackTraceElement.getName());
        whitelist.add([Ljava/lang/StackTraceElement;.getName());
        whitelist.add(ch/qos/logback/classic/spi/ThrowableProxy.getName());
        whitelist.add([Lch/qos/logback/classic/spi/ThrowableProxy;.getName());
        whitelist.add(ch/qos/logback/classic/spi/IThrowableProxy.getName());
        whitelist.add([Lch/qos/logback/classic/spi/IThrowableProxy;.getName());
        whitelist.add(ch/qos/logback/classic/spi/StackTraceElementProxy.getName());
        whitelist.add([Lch/qos/logback/classic/spi/StackTraceElementProxy;.getName());
        whitelist.add(ch/qos/logback/classic/spi/ClassPackagingData.getName());
        return whitelist;
    }

    public HardenedLoggingEventInputStream(InputStream is)
        throws IOException
    {
        super(is, getWhilelist());
    }

    public HardenedLoggingEventInputStream(InputStream is, List additionalAuthorizedClasses)
        throws IOException
    {
        this(is);
        super.addToWhitelist(additionalAuthorizedClasses);
    }

    static final String ARRAY_PREFIX = "[L";
}
