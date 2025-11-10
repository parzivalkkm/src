// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReaderWriterLock.java

package org.jfree.threads;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;

public class ReaderWriterLock
{
    private static class ReaderWriterNode
    {

        protected static final int READER = 0;
        protected static final int WRITER = 1;
        protected Thread t;
        protected int state;
        protected int nAcquires;

        private ReaderWriterNode(Thread t, int state)
        {
            this.t = t;
            this.state = state;
            nAcquires = 0;
        }

    }


    public ReaderWriterLock()
    {
        waiters = new ArrayList();
    }

    public synchronized void lockRead()
    {
        Thread me = Thread.currentThread();
        int index = getIndex(me);
        ReaderWriterNode node;
        if(index == -1)
        {
            node = new ReaderWriterNode(me, 0);
            waiters.add(node);
        } else
        {
            node = (ReaderWriterNode)waiters.get(index);
        }
        while(getIndex(me) > firstWriter()) 
            try
            {
                wait();
            }
            catch(Exception e)
            {
                System.err.println("ReaderWriterLock.lockRead(): exception.");
                System.err.print(e.getMessage());
            }
        node.nAcquires++;
    }

    public synchronized void lockWrite()
    {
        Thread me = Thread.currentThread();
        int index = getIndex(me);
        ReaderWriterNode node;
        if(index == -1)
        {
            node = new ReaderWriterNode(me, 1);
            waiters.add(node);
        } else
        {
            node = (ReaderWriterNode)waiters.get(index);
            if(node.state == 0)
                throw new IllegalArgumentException("Upgrade lock");
            node.state = 1;
        }
        while(getIndex(me) != 0) 
            try
            {
                wait();
            }
            catch(Exception e)
            {
                System.err.println("ReaderWriterLock.lockWrite(): exception.");
                System.err.print(e.getMessage());
            }
        node.nAcquires++;
    }

    public synchronized void unlock()
    {
        Thread me = Thread.currentThread();
        int index = getIndex(me);
        if(index > firstWriter())
            throw new IllegalArgumentException("Lock not held");
        ReaderWriterNode node = (ReaderWriterNode)waiters.get(index);
        node.nAcquires--;
        if(node.nAcquires == 0)
            waiters.remove(index);
        notifyAll();
    }

    private int firstWriter()
    {
        Iterator e = waiters.iterator();
        for(int index = 0; e.hasNext(); index++)
        {
            ReaderWriterNode node = (ReaderWriterNode)e.next();
            if(node.state == 1)
                return index;
        }

        return 0x7fffffff;
    }

    private int getIndex(Thread t)
    {
        Iterator e = waiters.iterator();
        for(int index = 0; e.hasNext(); index++)
        {
            ReaderWriterNode node = (ReaderWriterNode)e.next();
            if(node.t == t)
                return index;
        }

        return -1;
    }

    private ArrayList waiters;
}
