// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SinkTime.java

package org.graphstream.stream.sync;

import java.security.AccessControlException;
import java.util.HashMap;

public class SinkTime
{

    public SinkTime()
    {
        times = new HashMap();
    }

    protected boolean setTimeFor(String sourceId, long timeId)
    {
        Long knownTimeId = (Long)times.get(sourceId);
        if(knownTimeId == null)
        {
            times.put(sourceId, Long.valueOf(timeId));
            return true;
        }
        if(timeId > knownTimeId.longValue())
        {
            times.put(sourceId, Long.valueOf(timeId));
            return true;
        } else
        {
            return false;
        }
    }

    public boolean isNewEvent(String sourceId, long timeId)
    {
        return disableSync || setTimeFor(sourceId, timeId);
    }

    public static final String SYNC_DISABLE_KEY = "org.graphstream.stream.sync.disable";
    protected static final boolean disableSync;
    protected HashMap times;

    static 
    {
        boolean off;
        try
        {
            off = System.getProperty("org.graphstream.stream.sync.disable") != null;
        }
        catch(AccessControlException ex)
        {
            off = false;
        }
        disableSync = off;
    }
}
