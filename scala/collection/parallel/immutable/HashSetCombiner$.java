// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashSet.scala

package scala.collection.parallel.immutable;

import scala.Serializable;
import scala.collection.immutable.HashSet;
import scala.collection.mutable.UnrolledBuffer;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.immutable:
//            HashSetCombiner

public final class HashSetCombiner$
{

    public HashSetCombiner apply()
    {
        return new HashSetCombiner() {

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

    private HashSetCombiner$()
    {
    }

    public static final HashSetCombiner$ MODULE$ = this;
    private final int rootbits = 5;
    private final int rootsize = 32;

    static 
    {
        new HashSetCombiner$();
    }

    // Unreferenced inner class scala/collection/parallel/immutable/HashSetCombiner$$anonfun$1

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


    // Unreferenced inner class scala/collection/parallel/immutable/HashSetCombiner$$anonfun$2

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


    // Unreferenced inner class scala/collection/parallel/immutable/HashSetCombiner$$anonfun$3

/* anonymous class */
    public class anonfun._cls3 extends AbstractFunction2
        implements Serializable
    {

        public final int apply(int x$5, HashSet x$6)
        {
            return x$5 + x$6.size();
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (HashSet)v2));
        }

        public static final long serialVersionUID = 0L;

    }

}
