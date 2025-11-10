// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubstituteLoggerFactory.java

package org.slf4j.helpers;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

// Referenced classes of package org.slf4j.helpers:
//            SubstituteLogger

public class SubstituteLoggerFactory
    implements ILoggerFactory
{

    public SubstituteLoggerFactory()
    {
        postInitialization = false;
    }

    public synchronized Logger getLogger(String name)
    {
        SubstituteLogger logger = (SubstituteLogger)loggers.get(name);
        if(logger == null)
        {
            logger = new SubstituteLogger(name, eventQueue, postInitialization);
            loggers.put(name, logger);
        }
        return logger;
    }

    public List getLoggerNames()
    {
        return new ArrayList(loggers.keySet());
    }

    public List getLoggers()
    {
        return new ArrayList(loggers.values());
    }

    public LinkedBlockingQueue getEventQueue()
    {
        return eventQueue;
    }

    public void postInitialization()
    {
        postInitialization = true;
    }

    public void clear()
    {
        loggers.clear();
        eventQueue.clear();
    }

    volatile boolean postInitialization;
    final Map loggers = new ConcurrentHashMap();
    final LinkedBlockingQueue eventQueue = new LinkedBlockingQueue();
}
