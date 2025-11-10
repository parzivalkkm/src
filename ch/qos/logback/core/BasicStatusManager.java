// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicStatusManager.java

package ch.qos.logback.core;

import ch.qos.logback.core.helpers.CyclicBuffer;
import ch.qos.logback.core.spi.LogbackLock;
import ch.qos.logback.core.status.OnConsoleStatusListener;
import ch.qos.logback.core.status.Status;
import ch.qos.logback.core.status.StatusListener;
import ch.qos.logback.core.status.StatusManager;
import java.util.*;

public class BasicStatusManager
    implements StatusManager
{

    public BasicStatusManager()
    {
        count = 0;
        level = 0;
    }

    public void add(Status newStatus)
    {
        fireStatusAddEvent(newStatus);
        count++;
        if(newStatus.getLevel() > level)
            level = newStatus.getLevel();
        synchronized(statusListLock)
        {
            if(statusList.size() < 150)
                statusList.add(newStatus);
            else
                tailBuffer.add(newStatus);
        }
    }

    public List getCopyOfStatusList()
    {
        LogbackLock logbacklock = statusListLock;
        JVM INSTR monitorenter ;
        List tList = new ArrayList(statusList);
        tList.addAll(tailBuffer.asList());
        return tList;
        Exception exception;
        exception;
        throw exception;
    }

    private void fireStatusAddEvent(Status status)
    {
        synchronized(statusListenerListLock)
        {
            StatusListener sl;
            for(Iterator iterator = statusListenerList.iterator(); iterator.hasNext(); sl.addStatusEvent(status))
                sl = (StatusListener)iterator.next();

        }
    }

    public void clear()
    {
        synchronized(statusListLock)
        {
            count = 0;
            statusList.clear();
            tailBuffer.clear();
        }
    }

    public int getLevel()
    {
        return level;
    }

    public int getCount()
    {
        return count;
    }

    public boolean add(StatusListener listener)
    {
        LogbackLock logbacklock = statusListenerListLock;
        JVM INSTR monitorenter ;
        if(listener instanceof OnConsoleStatusListener)
        {
            boolean alreadyPresent = checkForPresence(statusListenerList, listener.getClass());
            if(alreadyPresent)
                return false;
        }
        statusListenerList.add(listener);
        logbacklock;
        JVM INSTR monitorexit ;
          goto _L1
        Exception exception;
        exception;
        throw exception;
_L1:
        return true;
    }

    private boolean checkForPresence(List statusListenerList, Class aClass)
    {
        for(Iterator iterator = statusListenerList.iterator(); iterator.hasNext();)
        {
            StatusListener e = (StatusListener)iterator.next();
            if(e.getClass() == aClass)
                return true;
        }

        return false;
    }

    public void remove(StatusListener listener)
    {
        synchronized(statusListenerListLock)
        {
            statusListenerList.remove(listener);
        }
    }

    public List getCopyOfStatusListenerList()
    {
        LogbackLock logbacklock = statusListenerListLock;
        JVM INSTR monitorenter ;
        return new ArrayList(statusListenerList);
        Exception exception;
        exception;
        throw exception;
    }

    public static final int MAX_HEADER_COUNT = 150;
    public static final int TAIL_SIZE = 150;
    int count;
    protected final List statusList = new ArrayList();
    protected final CyclicBuffer tailBuffer = new CyclicBuffer(150);
    protected final LogbackLock statusListLock = new LogbackLock();
    int level;
    protected final List statusListenerList = new ArrayList();
    protected final LogbackLock statusListenerListLock = new LogbackLock();
}
