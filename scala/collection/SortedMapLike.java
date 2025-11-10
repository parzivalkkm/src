// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedMapLike.scala

package scala.collection;

import scala.*;
import scala.collection.generic.Sorted;
import scala.collection.generic.SortedSetFactory;
import scala.collection.generic.Subtractable;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.Builder;
import scala.math.Ordering;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            MapLike, SortedMap, SortedSet, Seq, 
//            GenTraversableOnce, SortedSet$, Set, TraversableLike, 
//            IterableLike, GenSetLike, SetLike, SortedSetLike, 
//            GenSet, Iterator, GenTraversable, GenMap, 
//            TraversableView, GenIterable, Traversable, GenSeq, 
//            Map, TraversableOnce

public interface SortedMapLike
    extends Sorted, MapLike
{
    public class DefaultKeySortedSet extends MapLike.DefaultKeySet
        implements SortedSet
    {

        public SortedSet empty()
        {
            return SortedSet.class.empty(this);
        }

        public boolean scala$collection$SortedSetLike$$super$subsetOf(GenSet that)
        {
            return GenSetLike.class.subsetOf(this, that);
        }

        public SortedSet keySet()
        {
            return SortedSetLike.class.keySet(this);
        }

        public Object firstKey()
        {
            return SortedSetLike.class.firstKey(this);
        }

        public Object lastKey()
        {
            return SortedSetLike.class.lastKey(this);
        }

        public SortedSet from(Object from)
        {
            return SortedSetLike.class.from(this, from);
        }

        public SortedSet until(Object until)
        {
            return SortedSetLike.class.until(this, until);
        }

        public SortedSet range(Object from, Object until)
        {
            return SortedSetLike.class.range(this, from, until);
        }

        public boolean subsetOf(GenSet that)
        {
            return SortedSetLike.class.subsetOf(this, that);
        }

        public int compare(Object k0, Object k1)
        {
            return scala.collection.generic.Sorted.class.compare(this, k0, k1);
        }

        public Sorted to(Object to)
        {
            return scala.collection.generic.Sorted.class.to(this, to);
        }

        public boolean hasAll(Iterator j)
        {
            return scala.collection.generic.Sorted.class.hasAll(this, j);
        }

        public Ordering ordering()
        {
            return scala$collection$SortedMapLike$DefaultKeySortedSet$$$outer().ordering();
        }

        public SortedSet $plus(Object elem)
        {
            return (SortedSet)SortedSet$.MODULE$.apply(Nil$.MODULE$, ordering()).$plus$plus(this).$plus(elem);
        }

        public SortedSet $minus(Object elem)
        {
            return (SortedSet)SortedSet$.MODULE$.apply(Nil$.MODULE$, ordering()).$plus$plus(this).$minus(elem);
        }

        public SortedSet rangeImpl(Option from, Option until)
        {
            SortedMap map = scala$collection$SortedMapLike$DefaultKeySortedSet$$$outer().rangeImpl(from, until);
            return map. new DefaultKeySortedSet();
        }

        public SortedMapLike scala$collection$SortedMapLike$DefaultKeySortedSet$$$outer()
        {
            return (SortedMapLike)$outer;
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

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public volatile Object diff(GenSet that)
        {
            return diff(that);
        }

        public volatile Object union(GenSet that)
        {
            return union(that);
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile Sorted range(Object from, Object until)
        {
            return range(from, until);
        }

        public volatile Sorted until(Object until)
        {
            return until(until);
        }

        public volatile Sorted from(Object from)
        {
            return from(from);
        }

        public volatile Set empty()
        {
            return empty();
        }

        public volatile GenSet empty()
        {
            return empty();
        }

        public volatile Sorted rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        public volatile Object $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Set $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus(elem);
        }

        public volatile Set $plus(Object elem)
        {
            return $plus(elem);
        }

        public DefaultKeySortedSet()
        {
            scala.collection.generic.Sorted.class.$init$(this);
            SortedSetLike.class.$init$(this);
            SortedSet.class.$init$(this);
        }
    }


    public abstract Object firstKey();

    public abstract Object lastKey();

    public abstract Ordering ordering();

    public abstract SortedMap rangeImpl(Option option, Option option1);

    public abstract SortedSet keySet();

    public abstract SortedMap updated(Object obj, Object obj1);

    public abstract SortedMap $plus(Tuple2 tuple2);

    public abstract SortedMap $plus(Tuple2 tuple2, Tuple2 tuple2_1, Seq seq);

    public abstract SortedMap filterKeys(Function1 function1);

    public abstract SortedMap mapValues(Function1 function1);

    public abstract SortedMap $plus$plus(GenTraversableOnce gentraversableonce);

    // Unreferenced inner class scala/collection/SortedMapLike$$anon$1

/* anonymous class */
    public class .anon._cls1 extends MapLike.FilteredKeys
        implements SortedMap.Default
    {
            private class class
            {

                public static Object firstKey(SortedMapLike $this)
                {
                    return ((Tuple2)$this.head())._1();
                }

                public static Object lastKey(SortedMapLike $this)
                {
                    return ((Tuple2)$this.last())._1();
                }

                public static SortedSet keySet(SortedMapLike $this)
                {
                    return $this. new DefaultKeySortedSet();
                }

                public static SortedMap updated(SortedMapLike $this, Object key, Object value)
                {
                    return $this.$plus(new Tuple2(key, value));
                }

                public static SortedMap $plus(SortedMapLike $this, Tuple2 elem1, Tuple2 elem2, Seq elems)
                {
                    ObjectRef m = new ObjectRef($this.$plus(elem1).$plus(elem2));
                    elems.foreach($this. new Serializable(m) {

                        public final void apply(Tuple2 e)
                        {
                            m$1.elem = ((SortedMap)m$1.elem).$plus(e);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply((Tuple2)v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final ObjectRef m$1;

            public 
            {
                this.m$1 = m$1;
                super();
            }
                    }
);
                    return (SortedMap)m.elem;
                }

                public static SortedMap filterKeys(SortedMapLike $this, Function1 p)
                {
                    return $this. new SortedMap.Default(p)     public class .anon._cls1 extends MapLike.FilteredKeys
        implements SortedMap.Default
    {;
                }

                public static SortedMap mapValues(SortedMapLike $this, Function1 f)
                {
                    return $this. new SortedMap.Default(f) {

                        public SortedMap $plus(Tuple2 kv)
                        {
                            return SortedMap.Default.class.$plus(this, kv);
                        }

                        public SortedMap $minus(Object key)
                        {
                            return SortedMap.Default.class.$minus(this, key);
                        }

                        public SortedMap empty()
                        {
                            return SortedMap.class.empty(this);
                        }

                        public Builder newBuilder()
                        {
                            return SortedMap.class.newBuilder(this);
                        }

                        public Object firstKey()
                        {
                            return class.firstKey(this);
                        }

                        public Object lastKey()
                        {
                            return class.lastKey(this);
                        }

                        public SortedSet keySet()
                        {
                            return class.keySet(this);
                        }

                        public SortedMap updated(Object key, Object value)
                        {
                            return class.updated(this, key, value);
                        }

                        public SortedMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
                        {
                            return class..plus(this, elem1, elem2, elems);
                        }

                        public SortedMap filterKeys(Function1 p)
                        {
                            return class.filterKeys(this, p);
                        }

                        public SortedMap mapValues(Function1 f)
                        {
                            return class.mapValues(this, f);
                        }

                        public SortedMap $plus$plus(GenTraversableOnce xs)
                        {
                            return class..plus.plus(this, xs);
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

                        public Ordering ordering()
                        {
                            return $outer.ordering();
                        }

                        public SortedMap rangeImpl(Option from, Option until)
                        {
                            return $outer.rangeImpl(from, until).mapValues(f$1);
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

                        public volatile Map $plus$plus(GenTraversableOnce xs)
                        {
                            return $plus$plus(xs);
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

                        public volatile GenSet keySet()
                        {
                            return keySet();
                        }

                        public volatile Set keySet()
                        {
                            return keySet();
                        }

                        public volatile Map empty()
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

                        public volatile GenMap $plus(Tuple2 kv)
                        {
                            return $plus(kv);
                        }

                        public volatile Map $plus(Tuple2 kv)
                        {
                            return $plus(kv);
                        }

                        public volatile Sorted rangeImpl(Option from, Option until)
                        {
                            return rangeImpl(from, until);
                        }

                        private final SortedMapLike $outer;
                        private final Function1 f$1;

            public 
            {
                if(SortedMapLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SortedMapLike.this;
                    this.f$1 = f$1;
                    super(SortedMapLike.this, f$1);
                    scala.collection.generic.Sorted.class.$init$(this);
                    class..init.(this);
                    SortedMap.class.$init$(this);
                    SortedMap.Default.class.$init$(this);
                    return;
                }
            }
                    }
;
                }

                public static SortedMap $plus$plus(SortedMapLike $this, GenTraversableOnce xs)
                {
                    SortedMap sortedmap = (SortedMap)$this.repr();
                    return (SortedMap)xs.seq().$div$colon(sortedmap, $this. new Serializable() {

                        public final SortedMap apply(SortedMap x$2, Tuple2 x$3)
                        {
                            return x$2.$plus(x$3);
                        }

                        public final volatile Object apply(Object v1, Object v2)
                        {
                            return apply((SortedMap)v1, (Tuple2)v2);
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                }

                public static void $init$(SortedMapLike sortedmaplike)
                {
                }
            }


        public SortedMap $plus(Tuple2 kv)
        {
            return SortedMap.Default.class.$plus(this, kv);
        }

        public SortedMap $minus(Object key)
        {
            return SortedMap.Default.class.$minus(this, key);
        }

        public SortedMap empty()
        {
            return SortedMap.class.empty(this);
        }

        public Builder newBuilder()
        {
            return SortedMap.class.newBuilder(this);
        }

        public Object firstKey()
        {
            return class.firstKey(this);
        }

        public Object lastKey()
        {
            return class.lastKey(this);
        }

        public SortedSet keySet()
        {
            return class.keySet(this);
        }

        public SortedMap updated(Object key, Object value)
        {
            return class.updated(this, key, value);
        }

        public SortedMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return class..plus(this, elem1, elem2, elems);
        }

        public SortedMap filterKeys(Function1 p)
        {
            return class.filterKeys(this, p);
        }

        public SortedMap mapValues(Function1 f)
        {
            return class.mapValues(this, f);
        }

        public SortedMap $plus$plus(GenTraversableOnce xs)
        {
            return class..plus.plus(this, xs);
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

        public Ordering ordering()
        {
            return $outer.ordering();
        }

        public SortedMap rangeImpl(Option from, Option until)
        {
            return $outer.rangeImpl(from, until).filterKeys(p$1);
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

        public volatile Map $plus$plus(GenTraversableOnce xs)
        {
            return $plus$plus(xs);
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

        public volatile GenSet keySet()
        {
            return keySet();
        }

        public volatile Set keySet()
        {
            return keySet();
        }

        public volatile Map empty()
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

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile Map $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile Sorted rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        private final SortedMapLike $outer;
        private final Function1 p$1;

            public 
            {
                if(SortedMapLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SortedMapLike.this;
                    this.p$1 = p$1;
                    super(SortedMapLike.this, p$1);
                    scala.collection.generic.Sorted.class.$init$(this);
                    class..init.(this);
                    SortedMap.class.$init$(this);
                    SortedMap.Default.class.$init$(this);
                    return;
                }
            }
    }

}
