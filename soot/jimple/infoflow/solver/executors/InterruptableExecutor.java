// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InterruptableExecutor.java

package soot.jimple.infoflow.solver.executors;

import heros.solver.CountLatch;
import heros.solver.CountingThreadPoolExecutor;
import java.util.concurrent.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.infoflow.collect.BlackHoleCollection;

public class InterruptableExecutor extends CountingThreadPoolExecutor
{

    public InterruptableExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue workQueue)
    {
        super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue);
        interrupted = false;
        terminated = false;
    }

    public void interrupt()
    {
        interrupted = true;
        getQueue().clear();
        getQueue().drainTo(new BlackHoleCollection());
        purge();
        numRunningTasks.resetAndInterrupt();
    }

    public void reset()
    {
        terminated = false;
        interrupted = false;
    }

    public void execute(Runnable command)
    {
        if(terminated)
        {
            logger.warn("Executor has terminated. Call reset() before submitting new tasks.");
            return;
        }
        try
        {
            if(!interrupted)
                super.execute(command);
        }
        catch(RejectedExecutionException ex)
        {
            interrupted = true;
        }
    }

    public void awaitCompletion()
        throws InterruptedException
    {
        if(terminated)
        {
            return;
        } else
        {
            super.awaitCompletion();
            terminated = true;
            return;
        }
    }

    public void awaitCompletion(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        if(terminated)
        {
            return;
        } else
        {
            super.awaitCompletion(timeout, unit);
            terminated = true;
            return;
        }
    }

    public boolean isFinished()
    {
        return terminated || numRunningTasks.isAtZero();
    }

    public boolean isTerminated()
    {
        return terminated || super.isTerminated();
    }

    protected static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/solver/executors/InterruptableExecutor);
    private boolean interrupted;
    private boolean terminated;

}
