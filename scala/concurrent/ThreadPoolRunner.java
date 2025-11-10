// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreadPoolRunner.scala

package scala.concurrent;

import java.util.concurrent.*;
import scala.Function0;
import scala.Serializable;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.concurrent:
//            FutureTaskRunner, ManagedBlocker

/**
 * @deprecated Interface ThreadPoolRunner is deprecated
 */

public interface ThreadPoolRunner
    extends FutureTaskRunner
{
    public class RunCallable
        implements Runnable, Callable
    {

        public void run()
        {
            fun.apply();
        }

        public Object call()
        {
            return fun.apply();
        }

        public ThreadPoolRunner scala$concurrent$ThreadPoolRunner$RunCallable$$$outer()
        {
            return $outer;
        }

        private final Function0 fun;
        public final ThreadPoolRunner $outer;

        public RunCallable(Function0 fun)
        {
            this.fun = fun;
            if(ThreadPoolRunner.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ThreadPoolRunner.this;
                super();
                return;
            }
        }
    }


    public abstract Callable functionAsTask(Function0 function0);

    public abstract Function0 futureAsFunction(Future future);

    public abstract ExecutorService executor();

    public abstract Future submit(Callable callable);

    public abstract void execute(Callable callable);

    /**
     * @deprecated Method managedBlock is deprecated
     */

    public abstract void managedBlock(ManagedBlocker managedblocker);

    // Unreferenced inner class scala/concurrent/ThreadPoolRunner$$anonfun$futureAsFunction$1

/* anonymous class */
    public class .anonfun.futureAsFunction._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            return x$1.get();
        }

        public static final long serialVersionUID = 0L;
        private final Future x$1;

            public 
            {
                this.x$1 = x$1;
                super();
            }
    }

}
