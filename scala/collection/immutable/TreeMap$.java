// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeMap.scala

package scala.collection.immutable;

import scala.Serializable;
import scala.Tuple2;
import scala.collection.SortedMap;
import scala.collection.generic.*;
import scala.math.Ordering;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.collection.immutable:
//            TreeMap

public final class TreeMap$ extends ImmutableSortedMapFactory
    implements Serializable
{

    public TreeMap empty(Ordering ord)
    {
        return new TreeMap(ord);
    }

    public CanBuildFrom canBuildFrom(Ordering ord)
    {
        return new scala.collection.generic.SortedMapFactory.SortedMapCanBuildFrom(this, ord);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile SortedMap empty(Ordering ord)
    {
        return empty(ord);
    }

    private TreeMap$()
    {
    }

    public static final TreeMap$ MODULE$ = this;

    static 
    {
        new TreeMap$();
    }

    // Unreferenced inner class scala/collection/immutable/TreeMap$$anonfun$$plus$plus$1

/* anonymous class */
    public class anonfun..plus.plus._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final TreeMap apply(TreeMap x$2, Tuple2 x$3)
        {
            return x$2.$plus(x$3);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((TreeMap)v1, (Tuple2)v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
