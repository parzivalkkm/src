// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Map.scala

package scala.collection.immutable;

import scala.Function1;
import scala.Function2;
import scala.Predef;
import scala.Tuple2;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.Map;
import scala.collection.MapLike;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.Subtractable;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.immutable:
//            Map, MapLike, Set, Traversable, 
//            Iterable

public abstract class AbstractMap extends scala.collection.AbstractMap
    implements scala.collection.immutable.Map
{

    public scala.collection.immutable.Map empty()
    {
        return Map.class.empty(this);
    }

    public scala.collection.immutable.Map toMap(scala.Predef..less.colon.less ev)
    {
        return Map.class.toMap(this, ev);
    }

    public scala.collection.immutable.Map seq()
    {
        return Map.class.seq(this);
    }

    public scala.collection.immutable.Map withDefault(Function1 d)
    {
        return Map.class.withDefault(this, d);
    }

    public scala.collection.immutable.Map withDefaultValue(Object d)
    {
        return Map.class.withDefaultValue(this, d);
    }

    public Combiner parCombiner()
    {
        return MapLike.class.parCombiner(this);
    }

    public scala.collection.immutable.Map updated(Object key, Object value)
    {
        return MapLike.class.updated(this, key, value);
    }

    public scala.collection.immutable.Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
    {
        return MapLike.class.$plus(this, elem1, elem2, elems);
    }

    public scala.collection.immutable.Map $plus$plus(GenTraversableOnce xs)
    {
        return MapLike.class.$plus$plus(this, xs);
    }

    public scala.collection.immutable.Map filterKeys(Function1 p)
    {
        return MapLike.class.filterKeys(this, p);
    }

    public scala.collection.immutable.Map mapValues(Function1 f)
    {
        return MapLike.class.mapValues(this, f);
    }

    public scala.collection.immutable.Set keySet()
    {
        return MapLike.class.keySet(this);
    }

    public Object transform(Function2 f, CanBuildFrom bf)
    {
        return MapLike.class.transform(this, f, bf);
    }

    public GenericCompanion companion()
    {
        return Iterable.class.companion(this);
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile Subtractable repr()
    {
        return (Subtractable)repr();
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

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Object filterNot(Function1 p)
    {
        return filterNot(p);
    }

    public volatile GenIterable values()
    {
        return values();
    }

    public volatile GenIterable keys()
    {
        return keys();
    }

    public volatile GenSet keySet()
    {
        return keySet();
    }

    public volatile Set keySet()
    {
        return keySet();
    }

    public volatile GenMap mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile Map mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile GenMap filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile Map filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile Map $plus$plus(GenTraversableOnce xs)
    {
        return $plus$plus(xs);
    }

    public volatile Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
    {
        return $plus(kv1, kv2, kvs);
    }

    public volatile GenMap updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile Map updated(Object key, Object value)
    {
        return updated(key, value);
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

    public volatile Map seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Iterable seq()
    {
        return seq();
    }

    public volatile GenMap toMap(scala.Predef..less.colon.less ev)
    {
        return toMap(ev);
    }

    public volatile Map empty()
    {
        return empty();
    }

    public AbstractMap()
    {
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        MapLike.class.$init$(this);
        Map.class.$init$(this);
    }
}
