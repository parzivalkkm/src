// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SiftingAppender.java

package ch.qos.logback.classic.sift;

import ch.qos.logback.classic.ClassicConstants;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.sift.Discriminator;
import ch.qos.logback.core.sift.SiftingAppenderBase;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Marker;

public class SiftingAppender extends SiftingAppenderBase
{

    public SiftingAppender()
    {
    }

    protected long getTimestamp(ILoggingEvent event)
    {
        return event.getTimeStamp();
    }

    public void setDiscriminator(Discriminator discriminator)
    {
        super.setDiscriminator(discriminator);
    }

    protected boolean eventMarksEndOfLife(ILoggingEvent event)
    {
        List markers = event.getMarkerList();
        if(markers == null)
            return false;
        for(Iterator iterator = markers.iterator(); iterator.hasNext();)
        {
            Marker m = (Marker)iterator.next();
            if(m.contains(ClassicConstants.FINALIZE_SESSION_MARKER))
                return true;
        }

        return false;
    }

    protected volatile boolean eventMarksEndOfLife(Object obj)
    {
        return eventMarksEndOfLife((ILoggingEvent)obj);
    }

    protected volatile long getTimestamp(Object obj)
    {
        return getTimestamp((ILoggingEvent)obj);
    }
}
