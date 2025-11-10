// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedMap.scala

package scala.collection.immutable;

import scala.Function1;
import scala.Function2;
import scala.Option;
import scala.Predef;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.Iterator;
import scala.collection.Map;
import scala.collection.MapLike;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.SortedMap;
import scala.collection.SortedSet;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.ImmutableSortedMapFactory;
import scala.collection.generic.Sorted;
import scala.collection.generic.SortedMapFactory;
import scala.collection.generic.Subtractable;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.math.Ordering;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.collection.immutable:
//            TreeMap$, SortedMap, Map, SortedSet, 
//            Traversable, Iterable, Set

public final class SortedMap$ extends ImmutableSortedMapFactory
{

    public CanBuildFrom canBuildFrom(Ordering ord)
    {
        return new scala.collection.generic.SortedMapFactory.SortedMapCanBuildFrom(this, ord);
    }

    public scala.collection.immutable.SortedMap empty(Ordering ord)
    {
        return TreeMap$.MODULE$.empty(ord);
    }

    public volatile SortedMap empty(Ordering ord)
    {
        return empty(ord);
    }

    private SortedMap$()
    {
    }

    public static final SortedMap$ MODULE$ = this;

    static 
    {
        new SortedMap$();
    }

    // Unreferenced inner class scala/collection/immutable/SortedMap$$anon$1

/* anonymous class */
    public class anon._cls1 extends scala.collection.MapLike.FilteredKeys
        implements SortedMap.Default
    {

        public scala.collection.immutable.SortedMap $plus(Tuple2 kv)
        {
            return SortedMap.Default.class.$plus(this, kv);
        }

        public scala.collection.immutable.SortedMap $minus(Object key)
        {
            return SortedMap.Default.class.$minus(this, key);
        }

        public Builder newBuilder()
        {
            return SortedMap.class.newBuilder(this);
        }

        public scala.collection.immutable.SortedMap empty()
        {
            return SortedMap.class.empty(this);
        }

        public scala.collection.immutable.SortedMap updated(Object key, Object value)
        {
            return SortedMap.class.updated(this, key, value);
        }

        public scala.collection.immutable.SortedSet keySet()
        {
            return SortedMap.class.keySet(this);
        }

        public scala.collection.immutable.SortedMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return SortedMap.class.$plus(this, elem1, elem2, elems);
        }

        public scala.collection.immutable.SortedMap $plus$plus(GenTraversableOnce xs)
        {
            return SortedMap.class.$plus$plus(this, xs);
        }

        public scala.collection.immutable.SortedMap filterKeys(Function1 p)
        {
            return SortedMap.class.filterKeys(this, p);
        }

        public scala.collection.immutable.SortedMap mapValues(Function1 f)
        {
            return SortedMap.class.mapValues(this, f);
        }

        public Object firstKey()
        {
            return scala.collection.SortedMapLike.class.firstKey(this);
        }

        public Object lastKey()
        {
            return scala.collection.SortedMapLike.class.lastKey(this);
        }

        public int compare(Object k0, Object k1)
        {
            return scala.collection.generic.Sorted.class.compare(this, k0, k1);
        }

        public Sorted from(Object from)
        {
            return scala.collection.generic.Sorted.class.from(this, from);
        }

        public Sorted until(Object until)
        {
            return scala.collection.generic.Sorted.class.until(this, until);
        }

        public Sorted range(Object from, Object until)
        {
            return scala.collection.generic.Sorted.class.range(this, from, until);
        }

        public Sorted to(Object to)
        {
            return scala.collection.generic.Sorted.class.to(this, to);
        }

        public boolean hasAll(Iterator j)
        {
            return scala.collection.generic.Sorted.class.hasAll(this, j);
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

        public Object transform(Function2 f, CanBuildFrom bf)
        {
            return MapLike.class.transform(this, f, bf);
        }

        public GenericCompanion companion()
        {
            return Iterable.class.companion(this);
        }

        public Ordering ordering()
        {
            return $outer.ordering();
        }

        public scala.collection.immutable.SortedMap rangeImpl(Option from, Option until)
        {
            return ((scala.collection.immutable.SortedMap)$outer.rangeImpl(from, until)).filterKeys(p$1);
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

        public volatile Sorted repr()
        {
            return (Sorted)repr();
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

        public volatile GenMap mapValues(Function1 f)
        {
            return mapValues(f);
        }

        public volatile Map mapValues(Function1 f)
        {
            return mapValues(f);
        }

        public volatile scala.collection.immutable.Map mapValues(Function1 f)
        {
            return mapValues(f);
        }

        public volatile SortedMap mapValues(Function1 f)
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

        public volatile scala.collection.immutable.Map filterKeys(Function1 p)
        {
            return filterKeys(p);
        }

        public volatile SortedMap filterKeys(Function1 p)
        {
            return filterKeys(p);
        }

        public volatile Map $plus$plus(GenTraversableOnce xs)
        {
            return $plus$plus(xs);
        }

        public volatile scala.collection.immutable.Map $plus$plus(GenTraversableOnce xs)
        {
            return $plus$plus(xs);
        }

        public volatile SortedMap $plus$plus(GenTraversableOnce xs)
        {
            return $plus$plus(xs);
        }

        public volatile Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
        {
            return $plus(kv1, kv2, kvs);
        }

        public volatile scala.collection.immutable.Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return $plus(elem1, elem2, elems);
        }

        public volatile SortedMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return $plus(elem1, elem2, elems);
        }

        public volatile GenSet keySet()
        {
            return keySet();
        }

        public volatile Set keySet()
        {
            return keySet();
        }

        public volatile scala.collection.immutable.Set keySet()
        {
            return keySet();
        }

        public volatile SortedSet keySet()
        {
            return keySet();
        }

        public volatile GenMap updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile Map updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile scala.collection.immutable.Map updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile SortedMap updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile Map empty()
        {
            return empty();
        }

        public volatile scala.collection.immutable.Map empty()
        {
            return empty();
        }

        public volatile SortedMap empty()
        {
            return empty();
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

        public volatile SortedMap $minus(Object key)
        {
            return $minus(key);
        }

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile scala.collection.immutable.Map $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile Map $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile SortedMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile Sorted rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        public volatile SortedMap rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        private final scala.collection.immutable.SortedMap $outer;
        private final Function1 p$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.p$1 = p$1;
                    super($outer, p$1);
                    Traversable.class.$init$(this);
                    Iterable.class.$init$(this);
                    MapLike.class.$init$(this);
                    Map.class.$init$(this);
                    scala.collection.generic.Sorted.class.$init$(this);
                    scala.collection.SortedMapLike.class.$init$(this);
                    scala.collection.SortedMap.class.$init$(this);
                    SortedMap.class.$init$(this);
                    scala.collection.SortedMap.Default.class.$init$(this);
                    SortedMap.Default.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/SortedMap$$anon$2

/* anonymous class */
    public class anon._cls2 extends scala.collection.MapLike.MappedValues
        implements SortedMap.Default
    {

        public scala.collection.immutable.SortedMap $plus(Tuple2 kv)
        {
            return SortedMap.Default.class.$plus(this, kv);
        }

        public scala.collection.immutable.SortedMap $minus(Object key)
        {
            return SortedMap.Default.class.$minus(this, key);
        }

        public Builder newBuilder()
        {
            return SortedMap.class.newBuilder(this);
        }

        public scala.collection.immutable.SortedMap empty()
        {
            return SortedMap.class.empty(this);
        }

        public scala.collection.immutable.SortedMap updated(Object key, Object value)
        {
            return SortedMap.class.updated(this, key, value);
        }

        public scala.collection.immutable.SortedSet keySet()
        {
            return SortedMap.class.keySet(this);
        }

        public scala.collection.immutable.SortedMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return SortedMap.class.$plus(this, elem1, elem2, elems);
        }

        public scala.collection.immutable.SortedMap $plus$plus(GenTraversableOnce xs)
        {
            return SortedMap.class.$plus$plus(this, xs);
        }

        public scala.collection.immutable.SortedMap filterKeys(Function1 p)
        {
            return SortedMap.class.filterKeys(this, p);
        }

        public scala.collection.immutable.SortedMap mapValues(Function1 f)
        {
            return SortedMap.class.mapValues(this, f);
        }

        public Object firstKey()
        {
            return scala.collection.SortedMapLike.class.firstKey(this);
        }

        public Object lastKey()
        {
            return scala.collection.SortedMapLike.class.lastKey(this);
        }

        public int compare(Object k0, Object k1)
        {
            return scala.collection.generic.Sorted.class.compare(this, k0, k1);
        }

        public Sorted from(Object from)
        {
            return scala.collection.generic.Sorted.class.from(this, from);
        }

        public Sorted until(Object until)
        {
            return scala.collection.generic.Sorted.class.until(this, until);
        }

        public Sorted range(Object from, Object until)
        {
            return scala.collection.generic.Sorted.class.range(this, from, until);
        }

        public Sorted to(Object to)
        {
            return scala.collection.generic.Sorted.class.to(this, to);
        }

        public boolean hasAll(Iterator j)
        {
            return scala.collection.generic.Sorted.class.hasAll(this, j);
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

        public Object transform(Function2 f, CanBuildFrom bf)
        {
            return MapLike.class.transform(this, f, bf);
        }

        public GenericCompanion companion()
        {
            return Iterable.class.companion(this);
        }

        public Ordering ordering()
        {
            return $outer.ordering();
        }

        public scala.collection.immutable.SortedMap rangeImpl(Option from, Option until)
        {
            return ((scala.collection.immutable.SortedMap)$outer.rangeImpl(from, until)).mapValues(f$1);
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

        public volatile Sorted repr()
        {
            return (Sorted)repr();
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

        public volatile GenMap mapValues(Function1 f)
        {
            return mapValues(f);
        }

        public volatile Map mapValues(Function1 f)
        {
            return mapValues(f);
        }

        public volatile scala.collection.immutable.Map mapValues(Function1 f)
        {
            return mapValues(f);
        }

        public volatile SortedMap mapValues(Function1 f)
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

        public volatile scala.collection.immutable.Map filterKeys(Function1 p)
        {
            return filterKeys(p);
        }

        public volatile SortedMap filterKeys(Function1 p)
        {
            return filterKeys(p);
        }

        public volatile Map $plus$plus(GenTraversableOnce xs)
        {
            return $plus$plus(xs);
        }

        public volatile scala.collection.immutable.Map $plus$plus(GenTraversableOnce xs)
        {
            return $plus$plus(xs);
        }

        public volatile SortedMap $plus$plus(GenTraversableOnce xs)
        {
            return $plus$plus(xs);
        }

        public volatile Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
        {
            return $plus(kv1, kv2, kvs);
        }

        public volatile scala.collection.immutable.Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return $plus(elem1, elem2, elems);
        }

        public volatile SortedMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return $plus(elem1, elem2, elems);
        }

        public volatile GenSet keySet()
        {
            return keySet();
        }

        public volatile Set keySet()
        {
            return keySet();
        }

        public volatile scala.collection.immutable.Set keySet()
        {
            return keySet();
        }

        public volatile SortedSet keySet()
        {
            return keySet();
        }

        public volatile GenMap updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile Map updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile scala.collection.immutable.Map updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile SortedMap updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile Map empty()
        {
            return empty();
        }

        public volatile scala.collection.immutable.Map empty()
        {
            return empty();
        }

        public volatile SortedMap empty()
        {
            return empty();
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

        public volatile SortedMap $minus(Object key)
        {
            return $minus(key);
        }

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile scala.collection.immutable.Map $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile Map $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile SortedMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile Sorted rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        public volatile SortedMap rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        private final scala.collection.immutable.SortedMap $outer;
        private final Function1 f$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$1 = f$1;
                    super($outer, f$1);
                    Traversable.class.$init$(this);
                    Iterable.class.$init$(this);
                    MapLike.class.$init$(this);
                    Map.class.$init$(this);
                    scala.collection.generic.Sorted.class.$init$(this);
                    scala.collection.SortedMapLike.class.$init$(this);
                    scala.collection.SortedMap.class.$init$(this);
                    SortedMap.class.$init$(this);
                    scala.collection.SortedMap.Default.class.$init$(this);
                    SortedMap.Default.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/immutable/SortedMap$$anonfun$$plus$plus$1

/* anonymous class */
    public class anonfun..plus.plus._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final scala.collection.immutable.SortedMap apply(scala.collection.immutable.SortedMap x$2, Tuple2 x$3)
        {
            return x$2.$plus(x$3);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((scala.collection.immutable.SortedMap)v1, (Tuple2)v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
