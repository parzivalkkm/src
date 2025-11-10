// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaConversions.scala

package scala.concurrent;

import java.util.concurrent.*;
import scala.Function0;

// Referenced classes of package scala.concurrent:
//            JavaConversions$, ExecutionContextExecutor, ExecutionContextExecutorService, TaskRunner, 
//            FutureTaskRunner, ThreadPoolRunner, ManagedBlocker

public final class JavaConversions
{

    public static ExecutionContextExecutor asExecutionContext(Executor executor)
    {
        return JavaConversions$.MODULE$.asExecutionContext(executor);
    }

    public static ExecutionContextExecutorService asExecutionContext(ExecutorService executorservice)
    {
        return JavaConversions$.MODULE$.asExecutionContext(executorservice);
    }

    public static TaskRunner asTaskRunner(Executor executor)
    {
        return JavaConversions$.MODULE$.asTaskRunner(executor);
    }

    public static FutureTaskRunner asTaskRunner(ExecutorService executorservice)
    {
        return JavaConversions$.MODULE$.asTaskRunner(executorservice);
    }

    // Unreferenced inner class scala/concurrent/JavaConversions$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements ThreadPoolRunner
    {

        public Callable functionAsTask(Function0 fun)
        {
            return ThreadPoolRunner.class.functionAsTask(this, fun);
        }

        public Function0 futureAsFunction(Future x)
        {
            return ThreadPoolRunner.class.futureAsFunction(this, x);
        }

        public Future submit(Callable task)
        {
            return ThreadPoolRunner.class.submit(this, task);
        }

        public void execute(Callable task)
        {
            ThreadPoolRunner.class.execute(this, task);
        }

        /**
         * @deprecated Method managedBlock is deprecated
         */

        public void managedBlock(ManagedBlocker blocker)
        {
            ThreadPoolRunner.class.managedBlock(this, blocker);
        }

        public ExecutorService executor()
        {
            return exec$1;
        }

        public void shutdown()
        {
            exec$1.shutdown();
        }

        public volatile void execute(Object task)
        {
            execute((Callable)task);
        }

        public volatile Object submit(Object task)
        {
            return submit((Callable)task);
        }

        public volatile Function0 futureAsFunction(Object x)
        {
            return futureAsFunction((Future)x);
        }

        public volatile Object functionAsTask(Function0 fun)
        {
            return functionAsTask(fun);
        }

        private final ExecutorService exec$1;

            public 
            {
                this.exec$1 = exec$1;
                super();
                ThreadPoolRunner.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/concurrent/JavaConversions$$anon$2

/* anonymous class */
    public static class .anon._cls2
        implements TaskRunner
    {

        public Runnable functionAsTask(Function0 fun)
        {
            return new Runnable(fun) {

                public void run()
                {
                    fun$1.apply();
                }

                private final Function0 fun$1;

                    public 
                    {
                        this.fun$1 = fun$1;
                        super();
                    }
            }
;
        }

        public void execute(Runnable task)
        {
            exec$2.execute(task);
        }

        private void managedBlock(ManagedBlocker blocker)
        {
            blocker.block();
        }

        public void shutdown()
        {
        }

        public volatile void execute(Object task)
        {
            execute((Runnable)task);
        }

        public volatile Object functionAsTask(Function0 fun)
        {
            return functionAsTask(fun);
        }

        private final Executor exec$2;

            public 
            {
                this.exec$2 = exec$2;
                super();
            }
    }

}
