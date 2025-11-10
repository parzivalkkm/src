// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExecutionContextImpl.scala

package scala.concurrent.impl;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.*;
import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.concurrent.ExecutionContext$;
import scala.concurrent.ExecutionContextExecutorService;
import scala.concurrent.forkjoin.ForkJoinTask;
import scala.runtime.*;

// Referenced classes of package scala.concurrent.impl:
//            ExecutionContextImpl

public final class ExecutionContextImpl$
{

    public ExecutionContextImpl fromExecutor(Executor e, Function1 reporter)
    {
        return new ExecutionContextImpl(e, reporter);
    }

    public Function1 fromExecutor$default$2()
    {
        return ExecutionContext$.MODULE$.defaultReporter();
    }

    public ExecutionContextImpl fromExecutorService(ExecutorService es, Function1 reporter)
    {
        return new ExecutionContextExecutorService(es, reporter) {

            private final ExecutorService asExecutorService()
            {
                return (ExecutorService)executor();
            }

            public void execute(Runnable command)
            {
                executor().execute(command);
            }

            public void shutdown()
            {
                asExecutorService().shutdown();
            }

            public List shutdownNow()
            {
                return asExecutorService().shutdownNow();
            }

            public boolean isShutdown()
            {
                return asExecutorService().isShutdown();
            }

            public boolean isTerminated()
            {
                return asExecutorService().isTerminated();
            }

            public boolean awaitTermination(long l, TimeUnit timeUnit)
            {
                return asExecutorService().awaitTermination(l, timeUnit);
            }

            public Future submit(Callable callable)
            {
                return asExecutorService().submit(callable);
            }

            public Future submit(Runnable runnable, Object t)
            {
                return asExecutorService().submit(runnable, t);
            }

            public Future submit(Runnable runnable)
            {
                return asExecutorService().submit(runnable);
            }

            public List invokeAll(Collection callables)
            {
                return asExecutorService().invokeAll(callables);
            }

            public List invokeAll(Collection callables, long l, TimeUnit timeUnit)
            {
                return asExecutorService().invokeAll(callables, l, timeUnit);
            }

            public Object invokeAny(Collection callables)
            {
                return asExecutorService().invokeAny(callables);
            }

            public Object invokeAny(Collection callables, long l, TimeUnit timeUnit)
            {
                return asExecutorService().invokeAny(callables, l, timeUnit);
            }

        }
;
    }

    public Function1 fromExecutorService$default$2()
    {
        return ExecutionContext$.MODULE$.defaultReporter();
    }

    private ExecutionContextImpl$()
    {
    }

    public static final ExecutionContextImpl$ MODULE$ = this;

    static 
    {
        new ExecutionContextImpl$();
    }

    // Unreferenced inner class scala/concurrent/impl/ExecutionContextImpl$$anon$3

/* anonymous class */
    public class anon._cls3 extends ForkJoinTask
    {

        public final void setRawResult(BoxedUnit boxedunit)
        {
        }

        public final void getRawResult()
        {
        }

        public final boolean exec()
        {
            x1$1.run();
            return true;
            Exception exception;
            exception;
            Thread t = Thread.currentThread();
            Thread.UncaughtExceptionHandler uncaughtexceptionhandler = t.getUncaughtExceptionHandler();
            if(uncaughtexceptionhandler != null)
                uncaughtexceptionhandler.uncaughtException(t, exception);
            throw exception;
        }

        public final volatile Object getRawResult()
        {
            getRawResult();
            return BoxedUnit.UNIT;
        }

        public final volatile void setRawResult(Object x$1)
        {
            setRawResult((BoxedUnit)x$1);
        }

        private final Runnable x1$1;

            public 
            {
                this.x1$1 = x1$1;
                super();
            }
    }


    // Unreferenced inner class scala/concurrent/impl/ExecutionContextImpl$$anonfun$1

/* anonymous class */
    public class anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final int apply(String x$1)
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringOps(x$1)).toInt();
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToInteger(apply((String)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/concurrent/impl/ExecutionContextImpl$$anonfun$2

/* anonymous class */
    public class anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final int apply(String x0$1)
        {
            boolean flag;
            if(x0$1 == null)
            {
                flag = true;
                break MISSING_BLOCK_LABEL_37;
            }
            "";
            if("" != null)
                break MISSING_BLOCK_LABEL_23;
            JVM INSTR pop ;
            if(x0$1 != null)
                break MISSING_BLOCK_LABEL_35;
            break MISSING_BLOCK_LABEL_30;
            x0$1;
            equals();
            JVM INSTR ifeq 35;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_30;
_L2:
            break MISSING_BLOCK_LABEL_35;
            flag = true;
            break MISSING_BLOCK_LABEL_37;
            flag = false;
            int i;
            if(flag)
                i = Runtime.getRuntime().availableProcessors();
            else
            if(x0$1.charAt(0) == 'x')
            {
                String s = x0$1.substring(1);
                Predef$ predef$ = Predef$.MODULE$;
                double d = (double)Runtime.getRuntime().availableProcessors() * (new StringOps(s)).toDouble();
                Predef$ predef$1 = Predef$.MODULE$;
                i = (int)RichDouble$.MODULE$.ceil$extension(d);
            } else
            {
                Predef$ predef$2 = Predef$.MODULE$;
                i = (new StringOps(x0$1)).toInt();
            }
            return i;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToInteger(apply((String)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/concurrent/impl/ExecutionContextImpl$$anonfun$3

/* anonymous class */
    public class anonfun._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final int apply(String x$2)
        {
            Predef$ predef$ = Predef$.MODULE$;
            return (new StringOps(x$2)).toInt();
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToInteger(apply((String)v1));
        }

        public static final long serialVersionUID = 0L;

    }

}
