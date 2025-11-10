// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CountingThreadPoolExecutor.java

package heros.solver;

import heros.util.SootThreadGroup;
import java.util.concurrent.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package heros.solver:
//            CountLatch

public class CountingThreadPoolExecutor extends ThreadPoolExecutor
{

    public CountingThreadPoolExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue workQueue)
    {
        super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, new ThreadFactory() {

            public Thread newThread(Runnable r)
            {
                return new Thread(new SootThreadGroup(), r);
            }

        }
);
        exception = null;
    }

    public void execute(Runnable command)
    {
        try
        {
            numRunningTasks.increment();
            super.execute(command);
        }
        catch(RejectedExecutionException ex)
        {
            numRunningTasks.decrement();
            throw ex;
        }
    }

    protected void afterExecute(Runnable r, Throwable t)
    {
        if(t != null)
        {
            exception = t;
            logger.error((new StringBuilder()).append("Worker thread execution failed: ").append(t.getMessage()).toString(), t);
            shutdownNow();
            numRunningTasks.resetAndInterrupt();
        } else
        {
            numRunningTasks.decrement();
        }
        super.afterExecute(r, t);
    }

    public void awaitCompletion()
        throws InterruptedException
    {
        numRunningTasks.awaitZero();
    }

    public void awaitCompletion(long timeout, TimeUnit unit)
        throws InterruptedException
    {
        numRunningTasks.awaitZero(timeout, unit);
    }

    public Throwable getException()
    {
        return exception;
    }

    protected static final Logger logger = LoggerFactory.getLogger(heros/solver/CountingThreadPoolExecutor);
    protected final CountLatch numRunningTasks = new CountLatch(0);
    protected volatile Throwable exception;

}
