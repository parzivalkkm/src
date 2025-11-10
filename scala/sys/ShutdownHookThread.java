// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShutdownHookThread.scala

package scala.sys;

import scala.Function0;

// Referenced classes of package scala.sys:
//            ShutdownHookThread$, package$

public class ShutdownHookThread extends Thread
{

    public static ShutdownHookThread apply(Function0 function0)
    {
        return ShutdownHookThread$.MODULE$.apply(function0);
    }

    public boolean remove()
    {
        return package$.MODULE$.runtime().removeShutdownHook(this);
    }

    public ShutdownHookThread(String name)
    {
        super(name);
    }

    // Unreferenced inner class scala/sys/ShutdownHookThread$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends ShutdownHookThread
    {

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

}
