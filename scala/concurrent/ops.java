// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ops.scala

package scala.concurrent;

import scala.*;
import scala.runtime.*;

// Referenced classes of package scala.concurrent:
//            ops$, TaskRunner, FutureTaskRunner, SyncVar

public final class ops
{

    public static TaskRunner par$default$3(Function0 function0, Function0 function0_1)
    {
        return ops$.MODULE$.par$default$3(function0, function0_1);
    }

    public static FutureTaskRunner future$default$2(Function0 function0)
    {
        return ops$.MODULE$.future$default$2(function0);
    }

    public static TaskRunner spawn$default$2(Function0 function0)
    {
        return ops$.MODULE$.spawn$default$2(function0);
    }

    public static Tuple2 par(Function0 function0, Function0 function0_1, TaskRunner taskrunner)
    {
        return ops$.MODULE$.par(function0, function0_1, taskrunner);
    }

    public static Function0 future(Function0 function0, FutureTaskRunner futuretaskrunner)
    {
        return ops$.MODULE$.future(function0, futuretaskrunner);
    }

    public static void spawn(Function0 function0, TaskRunner taskrunner)
    {
        ops$.MODULE$.spawn(function0, taskrunner);
    }

    public static FutureTaskRunner defaultRunner()
    {
        return ops$.MODULE$.defaultRunner();
    }

    // Unreferenced inner class scala/concurrent/ops$$anonfun$par$1

/* anonymous class */
    public static class .anonfun.par._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            y$1.set(ops$.MODULE$.scala$concurrent$ops$$tryCatch(yp$1));
        }

        public void apply$mcV$sp()
        {
            y$1.set(ops$.MODULE$.scala$concurrent$ops$$tryCatch(yp$1));
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final Function0 yp$1;
        public final SyncVar y$1;

            public 
            {
                this.yp$1 = yp$1;
                this.y$1 = y$1;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/ops$$anonfun$getOrThrow$1

/* anonymous class */
    public static class .anonfun.getOrThrow._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Nothing$ apply(Throwable x$1)
        {
            throw x$1;
        }

        public final volatile Object apply(Object v1)
        {
            throw apply((Throwable)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/concurrent/ops$$anonfun$getOrThrow$2

/* anonymous class */
    public static class .anonfun.getOrThrow._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object x)
        {
            return Predef$.MODULE$.identity(x);
        }

        public static final long serialVersionUID = 0L;

    }

}
