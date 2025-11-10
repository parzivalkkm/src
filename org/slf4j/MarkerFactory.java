// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MarkerFactory.java

package org.slf4j;

import org.slf4j.helpers.BasicMarkerFactory;
import org.slf4j.helpers.Util;
import org.slf4j.spi.SLF4JServiceProvider;

// Referenced classes of package org.slf4j:
//            IMarkerFactory, LoggerFactory, Marker

public class MarkerFactory
{

    private MarkerFactory()
    {
    }

    public static Marker getMarker(String name)
    {
        return MARKER_FACTORY.getMarker(name);
    }

    public static Marker getDetachedMarker(String name)
    {
        return MARKER_FACTORY.getDetachedMarker(name);
    }

    public static IMarkerFactory getIMarkerFactory()
    {
        return MARKER_FACTORY;
    }

    static IMarkerFactory MARKER_FACTORY;

    static 
    {
        SLF4JServiceProvider provider = LoggerFactory.getProvider();
        if(provider != null)
        {
            MARKER_FACTORY = provider.getMarkerFactory();
        } else
        {
            Util.report("Failed to find provider");
            Util.report("Defaulting to BasicMarkerFactory.");
            MARKER_FACTORY = new BasicMarkerFactory();
        }
    }
}
