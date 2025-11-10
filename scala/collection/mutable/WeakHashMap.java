// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeakHashMap.scala

package scala.collection.mutable;

import scala.Function1;
import scala.Tuple2;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.IterableLike;
import scala.collection.Map;
import scala.collection.MapLike;
import scala.collection.Seq;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableView;
import scala.collection.convert.Wrappers;
import scala.collection.convert.Wrappers$;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.generic.Subtractable;

// Referenced classes of package scala.collection.mutable:
//            WeakHashMap$, MapLike, Map, Builder

public class WeakHashMap extends scala.collection.convert.Wrappers.JMapWrapper
{

    public static CanBuildFrom canBuildFrom()
    {
        return WeakHashMap$.MODULE$.canBuildFrom();
    }

    public WeakHashMap empty()
    {
        return new WeakHashMap();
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

    public volatile GenMap mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile GenMap filterKeys(Function1 p)
    {
        return filterKeys(p);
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

    public volatile Subtractable $minus$minus(GenTraversableOnce xs)
    {
        return $minus$minus(xs);
    }

    public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
    {
        return $minus(elem1, elem2, elems);
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Object $minus(Object key)
    {
        return $minus(key);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Map $minus(Object key)
    {
        return $minus(key);
    }

    public volatile Map $plus$plus(GenTraversableOnce xs)
    {
        return $plus$plus(xs);
    }

    public volatile Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
    {
        return $plus(kv1, kv2, kvs);
    }

    public volatile GenMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile Map $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile GenMap updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile Map updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile Map seq()
    {
        return seq();
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile scala.collection.mutable.MapLike $minus$eq(Object key)
    {
        return $minus$eq(key);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile scala.collection.mutable.MapLike $plus$eq(Tuple2 kv)
    {
        return $plus$eq(kv);
    }

    public volatile Map empty()
    {
        return empty();
    }

    public volatile scala.collection.mutable.Map empty()
    {
        return empty();
    }

    public volatile scala.collection.convert.Wrappers.JMapWrapper empty()
    {
        return empty();
    }

    public WeakHashMap()
    {
        super(Wrappers$.MODULE$, new java.util.WeakHashMap());
    }
}
