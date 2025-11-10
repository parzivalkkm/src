// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sorting.scala

package scala.util;

import scala.*;
import scala.collection.Seq;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util:
//            Sorting$

public final class Sorting
{

    public static Object stableSort(Seq seq, Function1 function1, ClassTag classtag, Ordering ordering)
    {
        return Sorting$.MODULE$.stableSort(seq, function1, classtag, ordering);
    }

    public static Object stableSort(Seq seq, ClassTag classtag, Ordering ordering)
    {
        return Sorting$.MODULE$.stableSort(seq, classtag, ordering);
    }

    public static Object stableSort(Seq seq, Function2 function2, ClassTag classtag)
    {
        return Sorting$.MODULE$.stableSort(seq, function2, classtag);
    }

    public static void stableSort(Object obj, Function2 function2, ClassTag classtag)
    {
        Sorting$.MODULE$.stableSort(obj, function2, classtag);
    }

    public static void stableSort(Object obj, ClassTag classtag, Ordering ordering)
    {
        Sorting$.MODULE$.stableSort(obj, classtag, ordering);
    }

    public static void quickSort(float af[])
    {
        Sorting$.MODULE$.quickSort(af);
    }

    public static void quickSort(int ai[])
    {
        Sorting$.MODULE$.quickSort(ai);
    }

    public static void quickSort(Object obj, Ordering ordering)
    {
        Sorting$.MODULE$.quickSort(obj, ordering);
    }

    public static void quickSort(double ad[])
    {
        Sorting$.MODULE$.quickSort(ad);
    }

    // Unreferenced inner class scala/util/Sorting$$anonfun$stableSort$1

/* anonymous class */
    public static class .anonfun.stableSort._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final boolean apply(Object x, Object y)
        {
            return eta$0$1$1.lt(x, y);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToBoolean(apply(v1, v2));
        }

        public static final long serialVersionUID = 0L;
        private final Ordering eta$0$1$1;

            public 
            {
                this.eta$0$1$1 = eta$0$1$1;
                super();
            }
    }


    // Unreferenced inner class scala/util/Sorting$$anonfun$stableSort$2

/* anonymous class */
    public static class .anonfun.stableSort._cls2 extends AbstractFunction2
        implements Serializable
    {

        public final boolean apply(Object x, Object y)
        {
            return eta$0$2$1.lt(x, y);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToBoolean(apply(v1, v2));
        }

        public static final long serialVersionUID = 0L;
        private final Ordering eta$0$2$1;

            public 
            {
                this.eta$0$2$1 = eta$0$2$1;
                super();
            }
    }

}
