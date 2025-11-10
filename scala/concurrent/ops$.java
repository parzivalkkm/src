// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ops.scala

package scala.concurrent;

import scala.*;
import scala.runtime.*;
import scala.util.Either;
import scala.util.control.Exception;
import scala.util.control.Exception$;

// Referenced classes of package scala.concurrent:
//            TaskRunner, FutureTaskRunner, SyncVar, TaskRunners$

/**
 * @deprecated Class ops$ is deprecated
 */

public final class ops$
{

    public FutureTaskRunner defaultRunner()
    {
        return defaultRunner;
    }

    public Either scala$concurrent$ops$$tryCatch(Function0 body)
    {
        return Exception$.MODULE$.allCatch().either(body);
    }

    private Object getOrThrow(Either x)
    {
        return x.fold(new Serializable() {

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
, new Serializable() {

            public final Object apply(Object x)
            {
                return Predef$.MODULE$.identity(x);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public void spawn(Function0 p, TaskRunner runner)
    {
        runner.execute(runner.functionAsTask(p));
    }

    public TaskRunner spawn$default$2(Function0 p)
    {
        return defaultRunner();
    }

    public Function0 future(Function0 p, FutureTaskRunner runner)
    {
        return runner.futureAsFunction(runner.submit(runner.functionAsTask(p)));
    }

    public FutureTaskRunner future$default$2(Function0 p)
    {
        return defaultRunner();
    }

    public Tuple2 par(Function0 xp, Function0 yp, TaskRunner runner)
    {
        SyncVar y = new SyncVar();
        Serializable serializable = new Serializable(yp, y) {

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
;
        runner.execute(runner.functionAsTask(serializable));
        return new Tuple2(xp.apply(), ((Either)y.get()).fold(new anonfun.getOrThrow._cls1(), new anonfun.getOrThrow._cls2()));
    }

    public TaskRunner par$default$3(Function0 xp, Function0 yp)
    {
        return defaultRunner();
    }

    private ops$()
    {
        defaultRunner = TaskRunners$.MODULE$.threadRunner();
    }

    public static final ops$ MODULE$ = this;
    private final FutureTaskRunner defaultRunner;

    static 
    {
        new ops$();
    }
}
