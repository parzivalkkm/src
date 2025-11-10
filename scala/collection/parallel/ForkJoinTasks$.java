// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import scala.Serializable;
import scala.concurrent.forkjoin.ForkJoinPool;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.parallel:
//            ForkJoinTasks, Task

public final class ForkJoinTasks$
{

    public ForkJoinPool defaultForkJoinPool()
    {
        return defaultForkJoinPool;
    }

    private ForkJoinTasks$()
    {
    }

    public static final ForkJoinTasks$ MODULE$ = this;
    private final ForkJoinPool defaultForkJoinPool = new ForkJoinPool();

    static 
    {
        new ForkJoinTasks$();
    }

    // Unreferenced inner class scala/collection/parallel/ForkJoinTasks$$anonfun$execute$3

/* anonymous class */
    public class anonfun.execute._cls3 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            fjtask$1.sync();
            fjtask$1.body().forwardThrowable();
            return fjtask$1.body().result();
        }

        public static final long serialVersionUID = 0L;
        private final ForkJoinTasks.WrappedTask fjtask$1;

            public 
            {
                this.fjtask$1 = fjtask$1;
                super();
            }
    }

}
