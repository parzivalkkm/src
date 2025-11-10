// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import scala.Serializable;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.parallel:
//            FutureThreadPoolTasks, Task

/**
 * @deprecated Class FutureThreadPoolTasks$ is deprecated
 */

public final class FutureThreadPoolTasks$
{

    public int numCores()
    {
        return numCores;
    }

    public AtomicLong tcount()
    {
        return tcount;
    }

    public ExecutorService defaultThreadPool()
    {
        return defaultThreadPool;
    }

    private FutureThreadPoolTasks$()
    {
    }

    public static final FutureThreadPoolTasks$ MODULE$ = this;
    private final int numCores = Runtime.getRuntime().availableProcessors();
    private final AtomicLong tcount = new AtomicLong(0L);
    private final ExecutorService defaultThreadPool = Executors.newCachedThreadPool();

    static 
    {
        new FutureThreadPoolTasks$();
    }

    // Unreferenced inner class scala/collection/parallel/FutureThreadPoolTasks$$anonfun$execute$2

/* anonymous class */
    public class anonfun.execute._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            t$2.sync();
            t$2.body().forwardThrowable();
            return t$2.body().result();
        }

        public static final long serialVersionUID = 0L;
        private final FutureThreadPoolTasks.WrappedTask t$2;

            public 
            {
                this.t$2 = t$2;
                super();
            }
    }

}
