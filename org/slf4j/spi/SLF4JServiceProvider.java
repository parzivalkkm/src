// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SLF4JServiceProvider.java

package org.slf4j.spi;

import org.slf4j.ILoggerFactory;
import org.slf4j.IMarkerFactory;

// Referenced classes of package org.slf4j.spi:
//            MDCAdapter

public interface SLF4JServiceProvider
{

    public abstract ILoggerFactory getLoggerFactory();

    public abstract IMarkerFactory getMarkerFactory();

    public abstract MDCAdapter getMDCAdapter();

    public abstract String getRequestedApiVersion();

    public abstract void initialize();
}
