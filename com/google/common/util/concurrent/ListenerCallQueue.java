// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListenerCallQueue.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.Queues;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

final class ListenerCallQueue
{
    private static final class PerListenerQueue
        implements Runnable
    {

        synchronized void add(Event event, Object label)
        {
            waitQueue.add(event);
            labelQueue.add(label);
        }

        void dispatch()
        {
            boolean scheduleEventRunner = false;
            synchronized(this)
            {
                if(!isThreadScheduled)
                {
                    isThreadScheduled = true;
                    scheduleEventRunner = true;
                }
            }
            if(scheduleEventRunner)
                try
                {
                    executor.execute(this);
                }
                catch(RuntimeException e)
                {
                    synchronized(this)
                    {
                        isThreadScheduled = false;
                    }
                    ListenerCallQueue.logger.log(Level.SEVERE, (new StringBuilder()).append("Exception while running callbacks for ").append(listener).append(" on ").append(executor).toString(), e);
                    throw e;
                }
        }

        public void run()
        {
            boolean stillRunning = true;
_L2:
            Event nextToRun;
            Object nextLabel;
label0:
            {
                synchronized(this)
                {
                    Preconditions.checkState(isThreadScheduled);
                    nextToRun = (Event)waitQueue.poll();
                    nextLabel = labelQueue.poll();
                    if(nextToRun != null)
                        break label0;
                    isThreadScheduled = false;
                    stillRunning = false;
                }
                break; /* Loop/switch isn't completed */
            }
            perlistenerqueue1;
            JVM INSTR monitorexit ;
            try
            {
                nextToRun.call(listener);
            }
            catch(RuntimeException e)
            {
                ListenerCallQueue.logger.log(Level.SEVERE, (new StringBuilder()).append("Exception while executing callback: ").append(listener).append(" ").append(nextLabel).toString(), e);
            }
            if(true) goto _L2; else goto _L1
_L1:
            if(stillRunning)
                synchronized(this)
                {
                    isThreadScheduled = false;
                }
            break MISSING_BLOCK_LABEL_189;
            Exception exception2;
            exception2;
            if(stillRunning)
                synchronized(this)
                {
                    isThreadScheduled = false;
                }
            throw exception2;
        }

        final Object listener;
        final Executor executor;
        final Queue waitQueue = Queues.newArrayDeque();
        final Queue labelQueue = Queues.newArrayDeque();
        boolean isThreadScheduled;

        PerListenerQueue(Object listener, Executor executor)
        {
            this.listener = Preconditions.checkNotNull(listener);
            this.executor = (Executor)Preconditions.checkNotNull(executor);
        }
    }

    static interface Event
    {

        public abstract void call(Object obj);
    }


    ListenerCallQueue()
    {
    }

    public void addListener(Object listener, Executor executor)
    {
        Preconditions.checkNotNull(listener, "listener");
        Preconditions.checkNotNull(executor, "executor");
        listeners.add(new PerListenerQueue(listener, executor));
    }

    public void enqueue(Event event)
    {
        enqueueHelper(event, event);
    }

    public void enqueue(Event event, String label)
    {
        enqueueHelper(event, label);
    }

    private void enqueueHelper(Event event, Object label)
    {
        Preconditions.checkNotNull(event, "event");
        Preconditions.checkNotNull(label, "label");
        synchronized(listeners)
        {
            PerListenerQueue queue;
            for(Iterator iterator = listeners.iterator(); iterator.hasNext(); queue.add(event, label))
                queue = (PerListenerQueue)iterator.next();

        }
    }

    public void dispatch()
    {
        for(int i = 0; i < listeners.size(); i++)
            ((PerListenerQueue)listeners.get(i)).dispatch();

    }

    private static final Logger logger = Logger.getLogger(com/google/common/util/concurrent/ListenerCallQueue.getName());
    private final List listeners = Collections.synchronizedList(new ArrayList());


}
