// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExecutionContextImpl.scala

package scala.concurrent.impl;

import java.io.PrintStream;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.*;
import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.concurrent.*;
import scala.concurrent.forkjoin.*;
import scala.math.package$;
import scala.runtime.*;
import scala.util.control.NonFatal$;

// Referenced classes of package scala.concurrent.impl:
//            ExecutionContextImpl$

public class ExecutionContextImpl
    implements ExecutionContextExecutor
{
    public class DefaultThreadFactory
        implements ThreadFactory, scala.concurrent.forkjoin.ForkJoinPool.ForkJoinWorkerThreadFactory
    {

        public Thread wire(Thread thread)
        {
            thread.setDaemon(daemonic);
            thread.setUncaughtExceptionHandler(scala$concurrent$impl$ExecutionContextImpl$DefaultThreadFactory$$$outer().scala$concurrent$impl$ExecutionContextImpl$$uncaughtExceptionHandler);
            return thread;
        }

        public Thread newThread(Runnable runnable)
        {
            return wire(new Thread(runnable));
        }

        public ForkJoinWorkerThread newThread(ForkJoinPool fjp)
        {
            return (ForkJoinWorkerThread)wire(new BlockContext(fjp) {

                public Object blockOn(Function0 thunk, CanAwait permission)
                {
                    ObjectRef result = new ObjectRef(null);
                    ForkJoinPool.managedBlock(new scala.concurrent.forkjoin.ForkJoinPool.ManagedBlocker(thunk, result) {

                        private boolean isdone()
                        {
                            return isdone;
                        }

                        private void isdone_$eq(boolean x$1)
                        {
                            isdone = x$1;
                        }

                        public boolean block()
                        {
                            result$1;
                            thunk$1.apply();
                            isdone_$eq(true);
                            elem;
                            return true;
                            Exception exception;
                            exception;
                            isdone_$eq(true);
                            throw exception;
                        }

                        public boolean isReleasable()
                        {
                            return isdone();
                        }

                        private volatile boolean isdone;
                        private final Function0 thunk$1;
                        private final ObjectRef result$1;

                        public 
                        {
                            this.thunk$1 = thunk$1;
                            this.result$1 = result$1;
                            super();
                            isdone = false;
                        }
                    }
);
                    return result.elem;
                }

            }
);
        }

        public ExecutionContextImpl scala$concurrent$impl$ExecutionContextImpl$DefaultThreadFactory$$$outer()
        {
            return $outer;
        }

        private final boolean daemonic;
        public final ExecutionContextImpl $outer;

        public DefaultThreadFactory(boolean daemonic)
        {
            this.daemonic = daemonic;
            if(ExecutionContextImpl.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ExecutionContextImpl.this;
                super();
                return;
            }
        }
    }


    public static Function1 fromExecutorService$default$2()
    {
        return ExecutionContextImpl$.MODULE$.fromExecutorService$default$2();
    }

    public static Function1 fromExecutor$default$2()
    {
        return ExecutionContextImpl$.MODULE$.fromExecutor$default$2();
    }

    public static ExecutionContextImpl fromExecutorService(ExecutorService executorservice, Function1 function1)
    {
        return ExecutionContextImpl$.MODULE$.fromExecutorService(executorservice, function1);
    }

    public static ExecutionContextImpl fromExecutor(Executor executor1, Function1 function1)
    {
        return ExecutionContextImpl$.MODULE$.fromExecutor(executor1, function1);
    }

    public ExecutionContext prepare()
    {
        return scala.concurrent.ExecutionContext.class.prepare(this);
    }

    public Executor executor()
    {
        return executor;
    }

    public ExecutorService createExecutorService()
    {
        int desiredParallelism;
        DefaultThreadFactory threadFactory;
        desiredParallelism = range$1(getInt$1("scala.concurrent.context.minThreads", new Serializable() {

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
), getInt$1("scala.concurrent.context.numThreads", new Serializable() {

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
), getInt$1("scala.concurrent.context.maxThreads", new Serializable() {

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
));
        threadFactory = new DefaultThreadFactory(true);
        new ForkJoinPool(desiredParallelism, threadFactory, scala$concurrent$impl$ExecutionContextImpl$$uncaughtExceptionHandler, true);
          goto _L1
        Exception exception;
        exception;
        ThreadPoolExecutor exec;
        Option option = NonFatal$.MODULE$.unapply(exception);
        if(option.isEmpty())
            throw exception;
        System.err.println("Failed to create ForkJoinPool for the default ExecutionContext, falling back to ThreadPoolExecutor");
        ((Throwable)option.get()).printStackTrace(System.err);
        exec = new ThreadPoolExecutor(desiredParallelism, desiredParallelism, 5L, TimeUnit.MINUTES, new LinkedBlockingQueue(), threadFactory);
        exec.allowCoreThreadTimeOut(true);
        exec;
_L1:
        return;
    }

    public void execute(Runnable runnable)
    {
label0:
        {
            Executor executor1 = executor();
            if(executor1 instanceof ForkJoinPool)
            {
                ForkJoinPool forkjoinpool = (ForkJoinPool)executor1;
                Object obj;
                if(runnable instanceof ForkJoinTask)
                {
                    ForkJoinTask forkjointask = (ForkJoinTask)runnable;
                    obj = forkjointask;
                } else
                {
                    obj = new ForkJoinTask(runnable) {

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
;
                }
                Thread thread = Thread.currentThread();
                if(thread instanceof ForkJoinWorkerThread)
                {
                    ForkJoinWorkerThread forkjoinworkerthread = (ForkJoinWorkerThread)thread;
                    if(forkjoinworkerthread.getPool() == forkjoinpool)
                    {
                        ((ForkJoinTask) (obj)).fork();
                        break label0;
                    }
                }
                forkjoinpool.execute(((ForkJoinTask) (obj)));
            } else
            {
                executor1.execute(runnable);
            }
        }
    }

    public void reportFailure(Throwable t)
    {
        scala$concurrent$impl$ExecutionContextImpl$$reporter.apply(t);
    }

    private final int getInt$1(String name, Function1 f)
    {
        BoxesRunTime.unboxToInt(f.apply(System.getProperty(name)));
          goto _L1
        JVM INSTR pop ;
        Runtime.getRuntime().availableProcessors();
_L1:
        return;
    }

    private final int range$1(int floor, int desired, int ceiling)
    {
        for(; ceiling < floor; floor = ceiling)
            ceiling = floor;

        return package$.MODULE$.min(package$.MODULE$.max(desired, floor), ceiling);
    }

    public ExecutionContextImpl(Executor es, Function1 reporter)
    {
        scala$concurrent$impl$ExecutionContextImpl$$reporter = reporter;
        super();
        scala.concurrent.ExecutionContext.class.$init$(this);
        Object obj;
        if(es == null)
            obj = createExecutorService();
        else
            obj = es;
        executor = ((Executor) (obj));
    }

    public final Function1 scala$concurrent$impl$ExecutionContextImpl$$reporter;
    public final Thread.UncaughtExceptionHandler scala$concurrent$impl$ExecutionContextImpl$$uncaughtExceptionHandler = new Thread.UncaughtExceptionHandler() {

        public void uncaughtException(Thread thread, Throwable cause)
        {
            $outer.scala$concurrent$impl$ExecutionContextImpl$$reporter.apply(cause);
        }

        private final ExecutionContextImpl $outer;

            public 
            {
                if(ExecutionContextImpl.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ExecutionContextImpl.this;
                    super();
                    return;
                }
            }
    }
;
    private final Executor executor;

    // Unreferenced inner class scala/concurrent/impl/ExecutionContextImpl$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends ExecutionContextImpl
        implements ExecutionContextExecutorService
    {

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

}
