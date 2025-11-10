// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lock.java

package soot.dava.toolkits.base.DavaMonitor;

import java.util.LinkedList;

class Lock
{

    Lock()
    {
        level = 0;
        owner = null;
    }

    public Thread nextThread()
    {
        return (Thread)q.getFirst();
    }

    public Thread deQ(Thread t)
        throws IllegalMonitorStateException
    {
        if(t != q.getFirst())
            throw new IllegalMonitorStateException();
        else
            return (Thread)q.removeFirst();
    }

    public void enQ(Thread t)
    {
        q.add(t);
    }

    public Thread owner;
    public int level;
    private final LinkedList q = new LinkedList();
}
