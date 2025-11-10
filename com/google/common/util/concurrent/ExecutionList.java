// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExecutionList.java

package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class ExecutionList
{
    private static final class RunnableExecutorPair
    {

        final Runnable runnable;
        final Executor executor;
        RunnableExecutorPair next;

        RunnableExecutorPair(Runnable runnable, Executor executor, RunnableExecutorPair next)
        {
            this.runnable = runnable;
            this.executor = executor;
            this.next = next;
        }
    }


    public ExecutionList()
    {
    }

    public void add(Runnable runnable, Executor executor)
    {
label0:
        {
            Preconditions.checkNotNull(runnable, "Runnable was null.");
            Preconditions.checkNotNull(executor, "Executor was null.");
            synchronized(this)
            {
                if(executed)
                    break label0;
                runnables = new RunnableExecutorPair(runnable, executor, runnables);
            }
            return;
        }
        executionlist;
        JVM INSTR monitorexit ;
          goto _L1
        exception;
        throw exception;
_L1:
        executeListener(runnable, executor);
        return;
    }

    public void execute()
    {
label0:
        {
            synchronized(this)
            {
                if(!executed)
                    break label0;
            }
            return;
        }
        RunnableExecutorPair list;
        executed = true;
        list = runnables;
        runnables = null;
        executionlist;
        JVM INSTR monitorexit ;
          goto _L1
        exception;
        throw exception;
_L1:
        RunnableExecutorPair reversedList;
        RunnableExecutorPair tmp;
        for(reversedList = null; list != null; reversedList = tmp)
        {
            tmp = list;
            list = list.next;
            tmp.next = reversedList;
        }

        for(; reversedList != null; reversedList = reversedList.next)
            executeListener(reversedList.runnable, reversedList.executor);

        return;
    }

    private static void executeListener(Runnable runnable, Executor executor)
    {
        try
        {
            executor.execute(runnable);
        }
        catch(RuntimeException e)
        {
            log.log(Level.SEVERE, (new StringBuilder()).append("RuntimeException while executing runnable ").append(runnable).append(" with executor ").append(executor).toString(), e);
        }
    }

    private static final Logger log = Logger.getLogger(com/google/common/util/concurrent/ExecutionList.getName());
    private RunnableExecutorPair runnables;
    private boolean executed;

}
