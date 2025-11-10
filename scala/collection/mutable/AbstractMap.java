// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Map.scala

package scala.collection.mutable;

import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.Option;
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
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.generic.Subtractable;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.mutable:
//            Map, MapLike, Builder, Traversable, 
//            Iterable

public abstract class AbstractMap extends scala.collection.AbstractMap
    implements scala.collection.mutable.Map
{

    public scala.collection.mutable.Map empty()
    {
        return Map.class.empty(this);
    }

    public scala.collection.mutable.Map seq()
    {
        return Map.class.seq(this);
    }

    public scala.collection.mutable.Map withDefault(Function1 d)
    {
        return Map.class.withDefault(this, d);
    }

    public scala.collection.mutable.Map withDefaultValue(Object d)
    {
        return Map.class.withDefaultValue(this, d);
    }

    public Builder newBuilder()
    {
        return MapLike.class.newBuilder(this);
    }

    public Combiner parCombiner()
    {
        return MapLike.class.parCombiner(this);
    }

    public Option put(Object key, Object value)
    {
        return MapLike.class.put(this, key, value);
    }

    public void update(Object key, Object value)
    {
        MapLike.class.update(this, key, value);
    }

    public scala.collection.mutable.Map updated(Object key, Object value)
    {
        return MapLike.class.updated(this, key, value);
    }

    public scala.collection.mutable.Map $plus(Tuple2 kv)
    {
        return MapLike.class.$plus(this, kv);
    }

    public scala.collection.mutable.Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
    {
        return MapLike.class.$plus(this, elem1, elem2, elems);
    }

    public scala.collection.mutable.Map $plus$plus(GenTraversableOnce xs)
    {
        return MapLike.class.$plus$plus(this, xs);
    }

    public Option remove(Object key)
    {
        return MapLike.class.remove(this, key);
    }

    public scala.collection.mutable.Map $minus(Object key)
    {
        return MapLike.class.$minus(this, key);
    }

    public void clear()
    {
        MapLike.class.clear(this);
    }

    public Object getOrElseUpdate(Object key, Function0 op)
    {
        return MapLike.class.getOrElseUpdate(this, key, op);
    }

    public scala.collection.mutable.MapLike transform(Function2 f)
    {
        return MapLike.class.transform(this, f);
    }

    public scala.collection.mutable.MapLike retain(Function2 p)
    {
        return MapLike.class.retain(this, p);
    }

    public scala.collection.mutable.Map clone()
    {
        return MapLike.class.clone(this);
    }

    public scala.collection.mutable.Map result()
    {
        return MapLike.class.result(this);
    }

    public scala.collection.mutable.Map $minus(Object elem1, Object elem2, Seq elems)
    {
        return MapLike.class.$minus(this, elem1, elem2, elems);
    }

    public scala.collection.mutable.Map $minus$minus(GenTraversableOnce xs)
    {
        return MapLike.class.$minus$minus(this, xs);
    }

    public Object scala$collection$mutable$Cloneable$$super$clone()
    {
        return super.clone();
    }

    public Shrinkable $minus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Shrinkable.class.$minus$eq(this, elem1, elem2, elems);
    }

    public Shrinkable $minus$minus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Shrinkable.class.$minus$minus$eq(this, xs);
    }

    public void sizeHint(int size)
    {
        Builder.class.sizeHint(this, size);
    }

    public void sizeHint(TraversableLike coll)
    {
        Builder.class.sizeHint(this, coll);
    }

    public void sizeHint(TraversableLike coll, int delta)
    {
        Builder.class.sizeHint(this, coll, delta);
    }

    public void sizeHintBounded(int size, TraversableLike boundingColl)
    {
        Builder.class.sizeHintBounded(this, size, boundingColl);
    }

    public Builder mapResult(Function1 f)
    {
        return Builder.class.mapResult(this, f);
    }

    public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
    }

    public Growable $plus$plus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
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

    public volatile scala.collection.mutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Iterable seq()
    {
        return seq();
    }

    public volatile Map empty()
    {
        return empty();
    }

    public AbstractMap()
    {
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
        scala.collection.generic.Shrinkable.class.$init$(this);
        Cloneable.class.$init$(this);
        MapLike.class.$init$(this);
        Map.class.$init$(this);
    }
}
