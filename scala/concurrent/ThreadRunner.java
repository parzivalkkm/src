// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreadRunner.scala

package scala.concurrent;

import scala.*;
import scala.runtime.*;
import scala.util.*;

// Referenced classes of package scala.concurrent:
//            FutureTaskRunner, SyncVar, ManagedBlocker

/**
 * @deprecated Class ThreadRunner is deprecated
 */

public class ThreadRunner
    implements FutureTaskRunner
{

    public Function0 functionAsTask(Function0 fun)
    {
        return fun;
    }

    public Function0 futureAsFunction(Function0 x)
    {
        return x;
    }

    public Either scala$concurrent$ThreadRunner$$tryCatch(Function0 body)
    {
        package$.MODULE$.Right().apply(body.apply());
          goto _L1
        Exception exception;
        exception;
        package$.MODULE$.Left().apply(exception);
_L1:
        return;
    }

    public void execute(Function0 task)
    {
        Runnable runnable = new Runnable(task) {

            public void run()
            {
                $outer.scala$concurrent$ThreadRunner$$tryCatch(task$1);
            }

            private final ThreadRunner $outer;
            private final Function0 task$1;

            public 
            {
                if(ThreadRunner.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ThreadRunner.this;
                    this.task$1 = task$1;
                    super();
                    return;
                }
            }
        }
;
        (new Thread(runnable)).start();
    }

    public Function0 submit(Function0 task)
    {
        SyncVar result = new SyncVar();
        Runnable runnable = new Runnable(task, result) {

            public void run()
            {
                result$1.set($outer.scala$concurrent$ThreadRunner$$tryCatch(task$2));
            }

            private final ThreadRunner $outer;
            private final Function0 task$2;
            private final SyncVar result$1;

            public 
            {
                if(ThreadRunner.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ThreadRunner.this;
                    this.task$2 = task$2;
                    this.result$1 = result$1;
                    super();
                    return;
                }
            }
        }
;
        (new Thread(runnable)).start();
        return new Serializable(result) {

            public final Object apply()
            {
                return ((Either)result$1.get()).fold(new Serializable() {

                    public final Nothing$ apply(Exception x$1)
                    {
                        throw x$1;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        throw apply((Exception)v1);
                    }

                    public static final long serialVersionUID = 0L;

                }
, new Serializable() {

                    public final Object apply(Object x)
                    {
                        return Predef$.MODULE$.identity(x);
                    }

                    public static final long serialVersionUID = 0L;

                }
);
            }

            public static final long serialVersionUID = 0L;
            private final SyncVar result$1;

            public 
            {
                this.result$1 = result$1;
                super();
            }
        }
;
    }

    /**
     * @deprecated Method managedBlock is deprecated
     */

    public void managedBlock(ManagedBlocker blocker)
    {
        blocker.block();
    }

    public void shutdown()
    {
    }

    public volatile Object submit(Object task)
    {
        return submit((Function0)task);
    }

    public volatile void execute(Object task)
    {
        execute((Function0)task);
    }

    public volatile Function0 futureAsFunction(Object x)
    {
        return futureAsFunction((Function0)x);
    }

    public volatile Object functionAsTask(Function0 fun)
    {
        return functionAsTask(fun);
    }

    public ThreadRunner()
    {
    }
}
