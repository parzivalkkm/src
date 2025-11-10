// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
import scala.Serializable;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.parallel:
//            ThreadPoolTasks, Task

public final class ThreadPoolTasks$
{

    public int numCores()
    {
        return numCores;
    }

    public AtomicLong tcount()
    {
        return tcount;
    }

    public ThreadPoolExecutor defaultThreadPool()
    {
        return defaultThreadPool;
    }

    private ThreadPoolTasks$()
    {
        defaultThreadPool = new ThreadPoolExecutor(numCores(), 0x7fffffff, 60L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new anon._cls1(), new java.util.concurrent.ThreadPoolExecutor.CallerRunsPolicy());
    }

    public static final ThreadPoolTasks$ MODULE$ = this;
    private final int numCores = Runtime.getRuntime().availableProcessors();
    private final AtomicLong tcount = new AtomicLong(0L);
    private final ThreadPoolExecutor defaultThreadPool;

    static 
    {
        new ThreadPoolTasks$();
    }

    // Unreferenced inner class scala/collection/parallel/ThreadPoolTasks$$anonfun$execute$1

/* anonymous class */
    public class anonfun.execute._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            t$1.sync();
            t$1.body().forwardThrowable();
            return t$1.body().result();
        }

        public static final long serialVersionUID = 0L;
        private final ThreadPoolTasks.WrappedTask t$1;

            public 
            {
                this.t$1 = t$1;
                super();
            }
    }

}
