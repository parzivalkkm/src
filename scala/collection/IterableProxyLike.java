// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterableProxyLike.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;

// Referenced classes of package scala.collection:
//            IterableLike, TraversableProxyLike, Iterator, Iterable, 
//            GenIterable, IterableView

public interface IterableProxyLike
    extends IterableLike, TraversableProxyLike
{

    public abstract Iterator iterator();

    public abstract Iterator grouped(int i);

    public abstract Iterator sliding(int i);

    public abstract Iterator sliding(int i, int j);

    public abstract Iterable takeRight(int i);

    public abstract Iterable dropRight(int i);

    public abstract Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract Object zipAll(GenIterable geniterable, Object obj, Object obj1, CanBuildFrom canbuildfrom);

    public abstract Object zipWithIndex(CanBuildFrom canbuildfrom);

    public abstract boolean sameElements(GenIterable geniterable);

    public abstract IterableView view();

    public abstract IterableView view(int i, int j);
}
