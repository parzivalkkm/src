// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExecutionContext.scala

package scala.concurrent;

import scala.Serializable;
import scala.concurrent.impl.ExecutionContextImpl;
import scala.concurrent.impl.ExecutionContextImpl$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.concurrent:
//            ExecutionContext$, ExecutionContextExecutor

public interface ExecutionContext
{
    public static class Implicits.
    {

        private ExecutionContextExecutor global$lzycompute()
        {
            Implicits. 1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                ExecutionContextImpl$ executioncontextimpl$ = ExecutionContextImpl$.MODULE$;
                ExecutionContext$ executioncontext$ = ExecutionContext$.MODULE$;
                Serializable serializable = new Serializable() {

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
                ExecutionContextImpl$ executioncontextimpl$1 = ExecutionContextImpl$.MODULE$;
                global = new ExecutionContextImpl(null, serializable);
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return global;
            1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ExecutionContextExecutor global()
        {
            return bitmap$0 ? global : global$lzycompute();
        }

        public static final Implicits. MODULE$ = this;
        private ExecutionContextExecutor global;
        private volatile boolean bitmap$0;

        static 
        {
            new Implicits.();
        }

        public Implicits.()
        {
        }
    }


    public abstract void execute(Runnable runnable);

    public abstract void reportFailure(Throwable throwable);

    public abstract ExecutionContext prepare();
}
