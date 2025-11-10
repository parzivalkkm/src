// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubstituteServiceProvider.java

package org.slf4j.helpers;

import org.slf4j.ILoggerFactory;
import org.slf4j.IMarkerFactory;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

// Referenced classes of package org.slf4j.helpers:
//            SubstituteLoggerFactory, BasicMarkerFactory, BasicMDCAdapter

public class SubstituteServiceProvider
    implements SLF4JServiceProvider
{

    public SubstituteServiceProvider()
    {
    }

    public ILoggerFactory getLoggerFactory()
    {
        return loggerFactory;
    }

    public SubstituteLoggerFactory getSubstituteLoggerFactory()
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
        throw new UnsupportedOperationException();
    }

    public void initialize()
    {
    }

    private final SubstituteLoggerFactory loggerFactory = new SubstituteLoggerFactory();
    private final IMarkerFactory markerFactory = new BasicMarkerFactory();
    private final MDCAdapter mdcAdapter = new BasicMDCAdapter();
}
