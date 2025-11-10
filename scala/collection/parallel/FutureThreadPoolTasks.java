// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import java.util.concurrent.*;
import scala.Function0;
import scala.Serializable;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.parallel:
//            Tasks, Task

/**
 * @deprecated Interface FutureThreadPoolTasks is deprecated
 */

public interface FutureThreadPoolTasks
    extends Tasks
{
    public interface WrappedTask
        extends Runnable, Tasks.WrappedTask
    {

        public abstract Future future();

        public abstract void future_$eq(Future future1);

        public abstract void start();

        public abstract void sync();

        public abstract boolean tryCancel();

        public abstract void run();

        public abstract FutureThreadPoolTasks scala$collection$parallel$FutureThreadPoolTasks$WrappedTask$$$outer();
    }

    public abstract class WrappedTask.class
    {

        public static void start(WrappedTask $this)
        {
            synchronized($this.outer().executor())
            {
                $this.eq($this.outer().executor().submit($this));
            }
        }

        public static void sync(WrappedTask $this)
        {
            $this.future().get();
        }

        public static boolean tryCancel(WrappedTask $this)
        {
            return false;
        }

        public static void run(WrappedTask $this)
        {
            $this.compute();
        }

        public static void $init$(WrappedTask $this)
        {
            $this.eq(null);
        }
    }


    public abstract void scala$collection$parallel$FutureThreadPoolTasks$_setter_$environment_$eq(Object obj);

    public abstract WrappedTask newWrappedTask(Task task);

    public abstract Object environment();

    public abstract ThreadPoolExecutor executor();

    public abstract Function0 execute(Task task);

    public abstract Object executeAndWaitResult(Task task);

    public abstract int parallelismLevel();

    // Unreferenced inner class scala/collection/parallel/FutureThreadPoolTasks$$anonfun$execute$2

/* anonymous class */
    public class .anonfun.execute._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            t$2.sync();
            t$2.body().forwardThrowable();
            return t$2.body().result();
        }

        public static final long serialVersionUID = 0L;
        private final WrappedTask t$2;

            public 
            {
                this.t$2 = t$2;
                super();
            }
    }

}
