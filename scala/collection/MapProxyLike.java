// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapProxyLike.scala

package scala.collection;

import scala.*;
import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.collection:
//            MapLike, IterableProxyLike, Iterator, Map, 
//            Set, Iterable, Seq, GenTraversableOnce

public interface MapProxyLike
    extends MapLike, IterableProxyLike
{

    public abstract Option get(Object obj);

    public abstract Iterator iterator();

    public abstract Map $plus(Tuple2 tuple2);

    public abstract Map $minus(Object obj);

    public abstract boolean isEmpty();

    public abstract Object getOrElse(Object obj, Function0 function0);

    public abstract Object apply(Object obj);

    public abstract boolean contains(Object obj);

    public abstract boolean isDefinedAt(Object obj);

    public abstract Set keySet();

    public abstract Iterator keysIterator();

    public abstract Iterable keys();

    public abstract Iterable values();

    public abstract Iterator valuesIterator();

    public abstract Object _mthdefault(Object obj);

    public abstract Map filterKeys(Function1 function1);

    public abstract Map mapValues(Function1 function1);

    public abstract Map updated(Object obj, Object obj1);

    public abstract Map $plus(Tuple2 tuple2, Tuple2 tuple2_1, Seq seq);

    public abstract Map $plus$plus(GenTraversableOnce gentraversableonce);

    public abstract Map filterNot(Function1 function1);

    public abstract StringBuilder addString(StringBuilder stringbuilder, String s, String s1, String s2);
}
