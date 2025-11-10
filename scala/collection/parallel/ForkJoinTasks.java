// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import scala.Function0;
import scala.Serializable;
import scala.concurrent.forkjoin.ForkJoinPool;
import scala.concurrent.forkjoin.ForkJoinTask;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.parallel:
//            Tasks, HavingForkJoinPool, Task

public interface ForkJoinTasks
    extends Tasks, HavingForkJoinPool
{
    public interface WrappedTask
        extends Tasks.WrappedTask
    {

        public abstract void start();

        public abstract void sync();

        public abstract boolean tryCancel();

        public abstract ForkJoinTasks scala$collection$parallel$ForkJoinTasks$WrappedTask$$$outer();
    }

    public abstract class WrappedTask.class
    {

        public static void start(WrappedTask $this)
        {
            ((ForkJoinTask)$this).fork();
        }

        public static void sync(WrappedTask $this)
        {
            ((ForkJoinTask)$this).join();
        }

        public static boolean tryCancel(WrappedTask $this)
        {
            return ((ForkJoinTask)$this).tryUnfork();
        }

        public static void $init$(WrappedTask wrappedtask)
        {
        }
    }


    public abstract WrappedTask newWrappedTask(Task task);

    public abstract ForkJoinPool forkJoinPool();

    public abstract ForkJoinPool environment();

    public abstract Function0 execute(Task task);

    public abstract Object executeAndWaitResult(Task task);

    public abstract int parallelismLevel();

    // Unreferenced inner class scala/collection/parallel/ForkJoinTasks$$anonfun$execute$3

/* anonymous class */
    public class .anonfun.execute._cls3 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            fjtask$1.sync();
            fjtask$1.body().forwardThrowable();
            return fjtask$1.body().result();
        }

        public static final long serialVersionUID = 0L;
        private final WrappedTask fjtask$1;

            public 
            {
                this.fjtask$1 = fjtask$1;
                super();
            }
    }

}
