// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashMap.scala

package scala.collection.parallel.immutable;

import scala.Serializable;
import scala.collection.immutable.HashMap;
import scala.collection.mutable.UnrolledBuffer;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.immutable:
//            HashMapCombiner

public final class HashMapCombiner$
{

    public HashMapCombiner apply()
    {
        return new HashMapCombiner() {

        }
;
    }

    public int rootbits()
    {
        return rootbits;
    }

    public int rootsize()
    {
        return rootsize;
    }

    private HashMapCombiner$()
    {
    }

    public static final HashMapCombiner$ MODULE$ = this;
    private final int rootbits = 5;
    private final int rootsize = 32;

    static 
    {
        new HashMapCombiner$();
    }

    // Unreferenced inner class scala/collection/parallel/immutable/HashMapCombiner$$anonfun$1

/* anonymous class */
    public class anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(UnrolledBuffer x$3)
        {
            return x$3 != null;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((UnrolledBuffer)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/parallel/immutable/HashMapCombiner$$anonfun$2

/* anonymous class */
    public class anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final scala.collection.mutable.UnrolledBuffer.Unrolled apply(UnrolledBuffer x$4)
        {
            return x$4.headPtr();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((UnrolledBuffer)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/parallel/immutable/HashMapCombiner$$anonfun$3

/* anonymous class */
    public class anonfun._cls3 extends AbstractFunction2
        implements Serializable
    {

        public final int apply(int x$5, HashMap x$6)
        {
            return x$5 + x$6.size();
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (HashMap)v2));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/parallel/immutable/HashMapCombiner$$anonfun$4

/* anonymous class */
    public class anonfun._cls4 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(UnrolledBuffer x$7)
        {
            return x$7 != null;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((UnrolledBuffer)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/parallel/immutable/HashMapCombiner$$anonfun$5

/* anonymous class */
    public class anonfun._cls5 extends AbstractFunction1
        implements Serializable
    {

        public final scala.collection.mutable.UnrolledBuffer.Unrolled apply(UnrolledBuffer x$8)
        {
            return x$8.headPtr();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((UnrolledBuffer)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/parallel/immutable/HashMapCombiner$$anonfun$6

/* anonymous class */
    public class anonfun._cls6 extends AbstractFunction2
        implements Serializable
    {

        public final int apply(int x$9, HashMap x$10)
        {
            return x$9 + x$10.size();
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (HashMap)v2));
        }

        public static final long serialVersionUID = 0L;

    }

}
