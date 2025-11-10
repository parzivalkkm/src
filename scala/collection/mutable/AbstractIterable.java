// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Iterable.scala

package scala.collection.mutable;

import scala.Function1;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenTraversable;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.GenericCompanion;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.mutable:
//            Iterable, Traversable

public abstract class AbstractIterable extends scala.collection.AbstractIterable
    implements scala.collection.mutable.Iterable
{

    public GenericCompanion companion()
    {
        return Iterable.class.companion(this);
    }

    public Combiner parCombiner()
    {
        return Iterable.class.parCombiner(this);
    }

    public scala.collection.mutable.Iterable seq()
    {
        return Iterable.class.seq(this);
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

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Traversable seq()
    {
        return seq();
    }

    public AbstractIterable()
    {
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
    }
}
