// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FailOnTimeout.java

package org.junit.internal.runners.statements;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.Arrays;
import java.util.concurrent.*;
import org.junit.runners.model.*;

public class FailOnTimeout extends Statement
{
    private class CallableStatement
        implements Callable
    {

        public Throwable call()
            throws Exception
        {
            try
            {
                startLatch.countDown();
                originalStatement.evaluate();
            }
            catch(Exception e)
            {
                throw e;
            }
            catch(Throwable e)
            {
                return e;
            }
            return null;
        }

        public void awaitStarted()
            throws InterruptedException
        {
            startLatch.await();
        }

        public volatile Object call()
            throws Exception
        {
            return call();
        }

        private final CountDownLatch startLatch;
        final FailOnTimeout this$0;

        private CallableStatement()
        {
            this$0 = FailOnTimeout.this;
            super();
            startLatch = new CountDownLatch(1);
        }

    }

    public static class Builder
    {

        public Builder withTimeout(long timeout, TimeUnit unit)
        {
            if(timeout < 0L)
                throw new IllegalArgumentException("timeout must be non-negative");
            if(unit == null)
            {
                throw new NullPointerException("TimeUnit cannot be null");
            } else
            {
                this.timeout = timeout;
                this.unit = unit;
                return this;
            }
        }

        public Builder withLookingForStuckThread(boolean enable)
        {
            lookForStuckThread = enable;
            return this;
        }

        public FailOnTimeout build(Statement statement)
        {
            if(statement == null)
                throw new NullPointerException("statement cannot be null");
            else
                return new FailOnTimeout(this, statement);
        }

        private boolean lookForStuckThread;
        private long timeout;
        private TimeUnit unit;




        private Builder()
        {
            lookForStuckThread = false;
            timeout = 0L;
            unit = TimeUnit.SECONDS;
        }

    }


    public static Builder builder()
    {
        return new Builder();
    }

    /**
     * @deprecated Method FailOnTimeout is deprecated
     */

    public FailOnTimeout(Statement statement, long timeoutMillis)
    {
        this(builder().withTimeout(timeoutMillis, TimeUnit.MILLISECONDS), statement);
    }

    private FailOnTimeout(Builder builder, Statement statement)
    {
        threadGroup = null;
        originalStatement = statement;
        timeout = builder.timeout;
        timeUnit = builder.unit;
        lookForStuckThread = builder.lookForStuckThread;
    }

    public void evaluate()
        throws Throwable
    {
        CallableStatement callable = new CallableStatement();
        FutureTask task = new FutureTask(callable);
        threadGroup = new ThreadGroup("FailOnTimeoutGroup");
        Thread thread = new Thread(threadGroup, task, "Time-limited test");
        thread.setDaemon(true);
        thread.start();
        callable.awaitStarted();
        Throwable throwable = getResult(task, thread);
        if(throwable != null)
            throw throwable;
        else
            return;
    }

    private Throwable getResult(FutureTask task, Thread thread)
    {
        try
        {
            if(timeout > 0L)
                return (Throwable)task.get(timeout, timeUnit);
        }
        catch(InterruptedException e)
        {
            return e;
        }
        catch(ExecutionException e)
        {
            return e.getCause();
        }
        catch(TimeoutException e)
        {
            return createTimeoutException(thread);
        }
        return (Throwable)task.get();
    }

    private Exception createTimeoutException(Thread thread)
    {
        StackTraceElement stackTrace[] = thread.getStackTrace();
        Thread stuckThread = lookForStuckThread ? getStuckThread(thread) : null;
        Exception currThreadException = new TestTimedOutException(timeout, timeUnit);
        if(stackTrace != null)
        {
            currThreadException.setStackTrace(stackTrace);
            thread.interrupt();
        }
        if(stuckThread != null)
        {
            Exception stuckThreadException = new Exception((new StringBuilder()).append("Appears to be stuck in thread ").append(stuckThread.getName()).toString());
            stuckThreadException.setStackTrace(getStackTrace(stuckThread));
            return new MultipleFailureException(Arrays.asList(new Throwable[] {
                currThreadException, stuckThreadException
            }));
        } else
        {
            return currThreadException;
        }
    }

    private StackTraceElement[] getStackTrace(Thread thread)
    {
        try
        {
            return thread.getStackTrace();
        }
        catch(SecurityException e)
        {
            return new StackTraceElement[0];
        }
    }

    private Thread getStuckThread(Thread mainThread)
    {
        if(threadGroup == null)
            return null;
        Thread threadsInGroup[] = getThreadArray(threadGroup);
        if(threadsInGroup == null)
            return null;
        Thread stuckThread = null;
        long maxCpuTime = 0L;
        Thread arr$[] = threadsInGroup;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Thread thread = arr$[i$];
            if(thread.getState() != Thread.State.RUNNABLE)
                continue;
            long threadCpuTime = cpuTime(thread);
            if(stuckThread == null || threadCpuTime > maxCpuTime)
            {
                stuckThread = thread;
                maxCpuTime = threadCpuTime;
            }
        }

        return stuckThread != mainThread ? stuckThread : null;
    }

    private Thread[] getThreadArray(ThreadGroup group)
    {
        int count = group.activeCount();
        int enumSize = Math.max(count * 2, 100);
        int loopCount = 0;
        do
        {
            Thread threads[] = new Thread[enumSize];
            int enumCount = group.enumerate(threads);
            if(enumCount >= enumSize)
            {
                enumSize += 100;
                if(++loopCount >= 5)
                    return null;
            } else
            {
                return copyThreads(threads, enumCount);
            }
        } while(true);
    }

    private Thread[] copyThreads(Thread threads[], int count)
    {
        int length = Math.min(count, threads.length);
        Thread result[] = new Thread[length];
        for(int i = 0; i < length; i++)
            result[i] = threads[i];

        return result;
    }

    private long cpuTime(Thread thr)
    {
        ThreadMXBean mxBean = ManagementFactory.getThreadMXBean();
        if(mxBean.isThreadCpuTimeSupported())
            try
            {
                return mxBean.getThreadCpuTime(thr.getId());
            }
            catch(UnsupportedOperationException e) { }
        return 0L;
    }


    private final Statement originalStatement;
    private final TimeUnit timeUnit;
    private final long timeout;
    private final boolean lookForStuckThread;
    private volatile ThreadGroup threadGroup;

}
