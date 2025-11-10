// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection;

import scala.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            DebugUtils$

public final class DebugUtils
{

    public static String arrayString(Object obj, int i, int j)
    {
        return DebugUtils$.MODULE$.arrayString(obj, i, j);
    }

    public static String buildString(Function1 function1)
    {
        return DebugUtils$.MODULE$.buildString(function1);
    }

    public static Nothing$ illegalArgument(String s)
    {
        return DebugUtils$.MODULE$.illegalArgument(s);
    }

    public static Nothing$ indexOutOfBounds(int i)
    {
        return DebugUtils$.MODULE$.indexOutOfBounds(i);
    }

    public static Nothing$ noSuchElement(String s)
    {
        return DebugUtils$.MODULE$.noSuchElement(s);
    }

    public static Nothing$ unsupported(String s)
    {
        return DebugUtils$.MODULE$.unsupported(s);
    }

    // Unreferenced inner class scala/collection/DebugUtils$$anonfun$buildString$1

/* anonymous class */
    public static class .anonfun.buildString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object x$1)
        {
            output$1.elem = (new StringBuilder()).append((String)output$1.elem).append(StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd(x$1), "\n")).toString();
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ObjectRef output$1;

            public 
            {
                this.output$1 = output$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/DebugUtils$$anonfun$arrayString$1

/* anonymous class */
    public static class .anonfun.arrayString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Object x0$1)
        {
            String s;
            if(x0$1 == null)
                s = "n/a";
            else
                s = String.valueOf(x0$1);
            return s;
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
