// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShutdownHookThread.scala

package scala.sys;

import scala.Function0;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.sys:
//            package$, ShutdownHookThread

public final class ShutdownHookThread$
{

    private int hookNameCount()
    {
        return hookNameCount;
    }

    private void hookNameCount_$eq(int x$1)
    {
        hookNameCount = x$1;
    }

    public synchronized String scala$sys$ShutdownHookThread$$hookName()
    {
        hookNameCount_$eq(hookNameCount() + 1);
        return (new StringBuilder()).append("shutdownHook").append(BoxesRunTime.boxToInteger(hookNameCount())).toString();
    }

    public ShutdownHookThread apply(Function0 body)
    {
        ShutdownHookThread t = new ShutdownHookThread(body) {

            public void run()
            {
                body$1.apply$mcV$sp();
            }

            private final Function0 body$1;

            public 
            {
                this.body$1 = body$1;
                super(ShutdownHookThread$.MODULE$.scala$sys$ShutdownHookThread$$hookName());
            }
        }
;
        package$.MODULE$.runtime().addShutdownHook(t);
        return t;
    }

    private ShutdownHookThread$()
    {
        hookNameCount = 0;
    }

    public static final ShutdownHookThread$ MODULE$ = this;
    private int hookNameCount;

    static 
    {
        new ShutdownHookThread$();
    }
}
