// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DelayedLazyVal.scala

package scala.concurrent;

import scala.Function0;

// Referenced classes of package scala.concurrent:
//            ExecutionContext

public class DelayedLazyVal
{

    private Object complete$lzycompute()
    {
        DelayedLazyVal delayedlazyval = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            complete = f.apply();
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return complete;
        delayedlazyval;
        JVM INSTR monitorexit ;
        throw ;
    }

    private Object complete()
    {
        return bitmap$0 ? complete : complete$lzycompute();
    }

    public boolean isDone()
    {
        return scala$concurrent$DelayedLazyVal$$_isDone;
    }

    public Object apply()
    {
        return isDone() ? complete() : f.apply();
    }

    public DelayedLazyVal(Function0 f, Function0 body, ExecutionContext exec)
    {
        this.f = f;
        scala$concurrent$DelayedLazyVal$$body = body;
        super();
        scala$concurrent$DelayedLazyVal$$_isDone = false;
        exec.execute(new Runnable() {

            public void run()
            {
                $outer.scala$concurrent$DelayedLazyVal$$body.apply$mcV$sp();
                $outer.scala$concurrent$DelayedLazyVal$$_isDone = true;
            }

            private final DelayedLazyVal $outer;

            public 
            {
                if(DelayedLazyVal.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = DelayedLazyVal.this;
                    super();
                    return;
                }
            }
        }
);
    }

    private final Function0 f;
    public final Function0 scala$concurrent$DelayedLazyVal$$body;
    public volatile boolean scala$concurrent$DelayedLazyVal$$_isDone;
    private Object complete;
    private volatile boolean bitmap$0;
}
