// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DavaMonitor.java

package soot.dava.toolkits.base.DavaMonitor;

import java.util.HashMap;

// Referenced classes of package soot.dava.toolkits.base.DavaMonitor:
//            Lock

public class DavaMonitor
{

    private DavaMonitor()
    {
    }

    public static DavaMonitor v()
    {
        return instance;
    }

    public synchronized void enter(Object o)
        throws NullPointerException
    {
        Thread currentThread = Thread.currentThread();
        if(o == null)
            throw new NullPointerException();
        Lock lock = (Lock)ref.get(o);
        if(lock == null)
        {
            lock = new Lock();
            ref.put(o, lock);
        }
        if(lock.level == 0)
        {
            lock.level = 1;
            lock.owner = currentThread;
            return;
        }
        if(lock.owner == currentThread)
        {
            lock.level++;
            return;
        }
        lockTable.put(currentThread, lock);
        lock.enQ(currentThread);
        for(; lock.level > 0 || lock.nextThread() != currentThread; lock = (Lock)lockTable.get(currentThread))
        {
            try
            {
                wait();
            }
            catch(InterruptedException e)
            {
                throw new RuntimeException(e);
            }
            currentThread = Thread.currentThread();
        }

        lock.deQ(currentThread);
        lock.level = 1;
        lock.owner = currentThread;
    }

    public synchronized void exit(Object o)
        throws NullPointerException, IllegalMonitorStateException
    {
        if(o == null)
            throw new NullPointerException();
        Lock lock = (Lock)ref.get(o);
        if(lock == null || lock.level == 0 || lock.owner != Thread.currentThread())
            throw new IllegalMonitorStateException();
        lock.level--;
        if(lock.level == 0)
            notifyAll();
    }

    private static final DavaMonitor instance = new DavaMonitor();
    private final HashMap ref = new HashMap(1, 0.7F);
    private final HashMap lockTable = new HashMap(1, 0.7F);

}
