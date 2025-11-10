// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Iterable.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.Stream;

// Referenced classes of package scala.collection:
//            AbstractTraversable, Iterable, TraversableLike, IterableLike, 
//            Iterator, GenIterable, IterableView, GenTraversable, 
//            GenMap, TraversableView, Traversable, TraversableOnce

public abstract class AbstractIterable extends AbstractTraversable
    implements Iterable
{

    public GenericCompanion companion()
    {
        return Iterable.class.companion(this);
    }

    public Iterable seq()
    {
        return Iterable.class.seq(this);
    }

    public Iterable thisCollection()
    {
        return IterableLike.class.thisCollection(this);
    }

    public Iterable toCollection(Object repr)
    {
        return IterableLike.class.toCollection(this, repr);
    }

    public void foreach(Function1 f)
    {
        IterableLike.class.foreach(this, f);
    }

    public boolean forall(Function1 p)
    {
        return IterableLike.class.forall(this, p);
    }

    public boolean exists(Function1 p)
    {
        return IterableLike.class.exists(this, p);
    }

    public Option find(Function1 p)
    {
        return IterableLike.class.find(this, p);
    }

    public boolean isEmpty()
    {
        return IterableLike.class.isEmpty(this);
    }

    public Object foldRight(Object z, Function2 op)
    {
        return IterableLike.class.foldRight(this, z, op);
    }

    public Object reduceRight(Function2 op)
    {
        return IterableLike.class.reduceRight(this, op);
    }

    public Iterable toIterable()
    {
        return IterableLike.class.toIterable(this);
    }

    public Iterator toIterator()
    {
        return IterableLike.class.toIterator(this);
    }

    public Object head()
    {
        return IterableLike.class.head(this);
    }

    public Object slice(int from, int until)
    {
        return IterableLike.class.slice(this, from, until);
    }

    public Object take(int n)
    {
        return IterableLike.class.take(this, n);
    }

    public Object drop(int n)
    {
        return IterableLike.class.drop(this, n);
    }

    public Object takeWhile(Function1 p)
    {
        return IterableLike.class.takeWhile(this, p);
    }

    public Iterator grouped(int size)
    {
        return IterableLike.class.grouped(this, size);
    }

    public Iterator sliding(int size)
    {
        return IterableLike.class.sliding(this, size);
    }

    public Iterator sliding(int size, int step)
    {
        return IterableLike.class.sliding(this, size, step);
    }

    public Object takeRight(int n)
    {
        return IterableLike.class.takeRight(this, n);
    }

    public Object dropRight(int n)
    {
        return IterableLike.class.dropRight(this, n);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        IterableLike.class.copyToArray(this, xs, start, len);
    }

    public Object zip(GenIterable that, CanBuildFrom bf)
    {
        return IterableLike.class.zip(this, that, bf);
    }

    public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
    {
        return IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
    }

    public Object zipWithIndex(CanBuildFrom bf)
    {
        return IterableLike.class.zipWithIndex(this, bf);
    }

    public boolean sameElements(GenIterable that)
    {
        return IterableLike.class.sameElements(this, that);
    }

    public Stream toStream()
    {
        return IterableLike.class.toStream(this);
    }

    public boolean canEqual(Object that)
    {
        return IterableLike.class.canEqual(this, that);
    }

    public IterableView view()
    {
        return IterableLike.class.view(this);
    }

    public IterableView view(int from, int until)
    {
        return IterableLike.class.view(this, from, until);
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public AbstractIterable()
    {
        GenIterable.class.$init$(this);
        IterableLike.class.$init$(this);
        Iterable.class.$init$(this);
    }
}
