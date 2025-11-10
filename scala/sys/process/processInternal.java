// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.sys.process;

import java.io.IOException;
import scala.*;
import scala.collection.Seq;
import scala.runtime.AbstractPartialFunction;

// Referenced classes of package scala.sys.process:
//            processInternal$

public final class processInternal
{

    public static void dbg(Seq seq)
    {
        processInternal$.MODULE$.dbg(seq);
    }

    public static PartialFunction ioFailure(Function1 function1)
    {
        return processInternal$.MODULE$.ioFailure(function1);
    }

    public static PartialFunction onInterrupt(Function0 function0)
    {
        return processInternal$.MODULE$.onInterrupt(function0);
    }

    public static boolean processDebug()
    {
        return processInternal$.MODULE$.processDebug();
    }

    // Unreferenced inner class scala/sys/process/processInternal$$anonfun$ioFailure$1

/* anonymous class */
    public static class .anonfun.ioFailure._cls1 extends AbstractPartialFunction
        implements Serializable
    {

        public final Object applyOrElse(Throwable x2, Function1 default)
        {
            Object obj;
            if(x2 instanceof IOException)
            {
                IOException ioexception = (IOException)x2;
                obj = handler$2.apply(ioexception);
            } else
            {
                obj = default.apply(x2);
            }
            return obj;
        }

        public final boolean isDefinedAt(Throwable x2)
        {
            boolean flag;
            if(x2 instanceof IOException)
                flag = true;
            else
                flag = false;
            return flag;
        }

        public final volatile boolean isDefinedAt(Object x)
        {
            return isDefinedAt((Throwable)x);
        }

        public final volatile Object applyOrElse(Object x, Function1 default)
        {
            return applyOrElse((Throwable)x, default);
        }

        public static final long serialVersionUID = 0L;
        private final Function1 handler$2;

            public 
            {
                this.handler$2 = handler$2;
                super();
            }
    }


    // Unreferenced inner class scala/sys/process/processInternal$$anonfun$onInterrupt$1

/* anonymous class */
    public static class .anonfun.onInterrupt._cls1 extends AbstractPartialFunction
        implements Serializable
    {

        public final Object applyOrElse(Throwable x1, Function1 default)
        {
            Object obj;
            if(x1 instanceof InterruptedException)
                obj = handler$1.apply();
            else
                obj = default.apply(x1);
            return obj;
        }

        public final boolean isDefinedAt(Throwable x1)
        {
            boolean flag;
            if(x1 instanceof InterruptedException)
                flag = true;
            else
                flag = false;
            return flag;
        }

        public final volatile boolean isDefinedAt(Object x)
        {
            return isDefinedAt((Throwable)x);
        }

        public final volatile Object applyOrElse(Object x, Function1 default)
        {
            return applyOrElse((Throwable)x, default);
        }

        public static final long serialVersionUID = 0L;
        private final Function0 handler$1;

            public 
            {
                this.handler$1 = handler$1;
                super();
            }
    }

}
