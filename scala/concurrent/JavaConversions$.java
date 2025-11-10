// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaConversions.scala

package scala.concurrent;

import java.util.concurrent.*;
import scala.Function0;

// Referenced classes of package scala.concurrent:
//            ExecutionContext$, FutureTaskRunner, TaskRunner, ExecutionContextExecutorService, 
//            ExecutionContextExecutor, ThreadPoolRunner, ManagedBlocker

public final class JavaConversions$
{

    /**
     * @deprecated Method asTaskRunner is deprecated
     */

    public FutureTaskRunner asTaskRunner(ExecutorService exec)
    {
        return new ThreadPoolRunner(exec) {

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
;
    }

    /**
     * @deprecated Method asTaskRunner is deprecated
     */

    public TaskRunner asTaskRunner(Executor exec)
    {
        return new TaskRunner(exec) {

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
;
    }

    public ExecutionContextExecutorService asExecutionContext(ExecutorService exec)
    {
        return ExecutionContext$.MODULE$.fromExecutorService(exec);
    }

    public ExecutionContextExecutor asExecutionContext(Executor exec)
    {
        return ExecutionContext$.MODULE$.fromExecutor(exec);
    }

    private JavaConversions$()
    {
    }

    public static final JavaConversions$ MODULE$ = this;

    static 
    {
        new JavaConversions$();
    }
}
