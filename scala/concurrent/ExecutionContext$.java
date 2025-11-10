// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExecutionContext.scala

package scala.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import scala.Function1;
import scala.Serializable;
import scala.concurrent.impl.ExecutionContextImpl;
import scala.concurrent.impl.ExecutionContextImpl$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.concurrent:
//            ExecutionContextExecutorService, ExecutionContext, ExecutionContextExecutor

public final class ExecutionContext$
{

    public ExecutionContextExecutor global()
    {
        return ExecutionContext.Implicits..MODULE$.global();
    }

    public ExecutionContextExecutorService fromExecutorService(ExecutorService e, Function1 reporter)
    {
        ExecutionContextImpl$ executioncontextimpl$ = ExecutionContextImpl$.MODULE$;
        return (ExecutionContextExecutorService)new scala.concurrent.impl.ExecutionContextImpl..anon._cls1(e, reporter);
    }

    public ExecutionContextExecutorService fromExecutorService(ExecutorService e)
    {
        return fromExecutorService(e, defaultReporter());
    }

    public ExecutionContextExecutor fromExecutor(Executor e, Function1 reporter)
    {
        ExecutionContextImpl$ executioncontextimpl$ = ExecutionContextImpl$.MODULE$;
        return new ExecutionContextImpl(e, reporter);
    }

    public ExecutionContextExecutor fromExecutor(Executor e)
    {
        return fromExecutor(e, defaultReporter());
    }

    public Function1 defaultReporter()
    {
        return new Serializable() {

            public final void apply(Throwable t)
            {
                t.printStackTrace();
            }

            public final volatile Object apply(Object v1)
            {
                apply((Throwable)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;

        }
;
    }

    private ExecutionContext$()
    {
    }

    public static final ExecutionContext$ MODULE$ = this;

    static 
    {
        new ExecutionContext$();
    }
}
