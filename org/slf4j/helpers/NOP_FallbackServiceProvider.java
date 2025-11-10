// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NOP_FallbackServiceProvider.java

package org.slf4j.helpers;

import org.slf4j.ILoggerFactory;
import org.slf4j.IMarkerFactory;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

// Referenced classes of package org.slf4j.helpers:
//            NOPLoggerFactory, BasicMarkerFactory, NOPMDCAdapter

public class NOP_FallbackServiceProvider
    implements SLF4JServiceProvider
{

    public NOP_FallbackServiceProvider()
    {
    }

    public ILoggerFactory getLoggerFactory()
    {
        return loggerFactory;
    }

    public IMarkerFactory getMarkerFactory()
    {
        return markerFactory;
    }

    public MDCAdapter getMDCAdapter()
    {
        return mdcAdapter;
    }

    public String getRequestedApiVersion()
    {
        return REQUESTED_API_VERSION;
    }

    public void initialize()
    {
    }

    public static String REQUESTED_API_VERSION = "2.0.99";
    private final ILoggerFactory loggerFactory = new NOPLoggerFactory();
    private final IMarkerFactory markerFactory = new BasicMarkerFactory();
    private final MDCAdapter mdcAdapter = new NOPMDCAdapter();

}
