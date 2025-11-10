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
import scala.collection.GenSetLike;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.Iterator;
import scala.collection.Map;
import scala.collection.MapLike;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.SetLike;
import scala.collection.SortedMapLike;
import scala.collection.SortedSet;
import scala.collection.SortedSetLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.Sorted;
import scala.collection.generic.SortedMapFactory;
import scala.collection.generic.SortedSetFactory;
import scala.collection.generic.Subtractable;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.math.Ordering;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            Map, SortedSet, SortedMap$, SortedSet$, 
//            Nil$, Set, Traversable, Iterable

public interface SortedMap
    extends scala.collection.immutable.Map, scala.collection.SortedMap
{
    public static interface Default
        extends SortedMap, scala.collection.Default
    {

        public abstract SortedMap $plus(Tuple2 tuple2);

        public abstract SortedMap $minus(Object obj);

        // Unreferenced inner class scala/collection/immutable/SortedMap$Default$$anonfun$$minus$1

/* anonymous class */
        public class .anonfun..minus._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final boolean apply(Tuple2 kv)
            {
                Object obj;
                Object obj1;
                Object obj2 = kv._1();
                obj1 = key$1;
                obj = obj2;
                return obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
            }

            public static final long serialVersionUID = 0L;
            private final Object key$1;

                public 
                {
                    this.key$1 = key$1;
                    super();
                }
        }


        // Unreferenced inner class scala/collection/immutable/SortedMap$Default$$anonfun$$minus$2

/* anonymous class */
        public class .anonfun..minus._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final Builder apply(Tuple2 kv)
            {
                return b$1.$plus$eq(kv);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Tuple2)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Builder b$1;

                public 
                {
                    this.b$1 = b$1;
                    super();
                }
        }

    }

    public static abstract class Default.class
    {

        public static SortedMap $plus(Default $this, Tuple2 kv)
        {
            Builder b = SortedMap$.MODULE$.newBuilder($this.ordering());
            b.$plus$plus$eq($this);
            b.$plus$eq(new Tuple2(kv._1(), kv._2()));
            return (SortedMap)b.result();
        }

        public static SortedMap $minus(Default $this, Object key)
        {
            Builder b = $this.newBuilder();
            $this.withFilter($this. new Serializable(key)         public class .anonfun..minus._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final boolean apply(Tuple2 kv)
            {
                Object obj;
                Object obj1;
                Object obj2 = kv._1();
                obj1 = key$1;
                obj = obj2;
                return obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
            }

            public static final long serialVersionUID = 0L;
            private final Object key$1;

                public 
                {
                    this.key$1 = key$1;
                    super();
                }
        }
).foreach($this. new Serializable(b)         public class .anonfun..minus._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final Builder apply(Tuple2 kv)
            {
                return b$1.$plus$eq(kv);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Tuple2)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Builder b$1;

                public 
                {
                    this.b$1 = b$1;
                    super();
                }
        }
);
            return (SortedMap)b.result();
        }

        public static void $init$(Default default1)
        {
        }
    }

    public class DefaultKeySortedSet extends scala.collection.SortedMapLike.DefaultKeySortedSet
        implements scala.collection.immutable.SortedSet
    {

        public scala.collection.immutable.SortedSet empty()
        {
            return SortedSet.class.empty(this);
        }

        public GenericCompanion companion()
        {
            return Set.class.companion(this);
        }

        public scala.collection.immutable.Set toSet()
        {
            return Set.class.toSet(this);
        }

        public scala.collection.immutable.Set seq()
        {
            return Set.class.seq(this);
        }

        public Combiner parCombiner()
        {
            return Set.class.parCombiner(this);
        }

        public scala.collection.immutable.SortedSet $plus(Object elem)
        {
            return ((scala.collection.immutable.SortedSet) (apply(elem) ? this : (scala.collection.immutable.SortedSet)SortedSet$.MODULE$.apply(Nil$.MODULE$, ordering()).$plus$plus(this).$plus(elem)));
        }

        public scala.collection.immutable.SortedSet $minus(Object elem)
        {
            return ((scala.collection.immutable.SortedSet) (apply(elem) ? (scala.collection.immutable.SortedSet)SortedSet$.MODULE$.apply(Nil$.MODULE$, ordering()).$plus$plus(this).$minus(elem) : this));
        }

        public scala.collection.immutable.SortedSet rangeImpl(Option from, Option until)
        {
            SortedMap map = (SortedMap)scala$collection$immutable$SortedMap$DefaultKeySortedSet$$$outer().rangeImpl(from, until);
            return map. new DefaultKeySortedSet();
        }

        public SortedMap scala$collection$immutable$SortedMap$DefaultKeySortedSet$$$outer()
        {
            return (SortedMap)$outer;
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

        public volatile Set seq()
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

        public volatile GenSet toSet()
        {
            return toSet();
        }

        public volatile Set empty()
        {
            return empty();
        }

        public volatile GenSet empty()
        {
            return empty();
        }

        public volatile SortedSet empty()
        {
            return empty();
        }

        public volatile Sorted rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        public volatile SortedSet rangeImpl(Option from, Option until)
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

        public volatile SortedSet $minus(Object elem)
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

        public volatile SortedSet $plus(Object elem)
        {
            return $plus(elem);
        }

        public DefaultKeySortedSet()
        {
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            Set.class.$init$(this);
            SortedSet.class.$init$(this);
        }
    }


    public abstract Builder newBuilder();

    public abstract SortedMap empty();

    public abstract SortedMap updated(Object obj, Object obj1);

    public abstract scala.collection.immutable.SortedSet keySet();

    public abstract SortedMap $plus(Tuple2 tuple2);

    public abstract SortedMap $plus(Tuple2 tuple2, Tuple2 tuple2_1, Seq seq);

    public abstract SortedMap $plus$plus(GenTraversableOnce gentraversableonce);

    public abstract SortedMap filterKeys(Function1 function1);

    public abstract SortedMap mapValues(Function1 function1);

    // Unreferenced inner class scala/collection/immutable/SortedMap$$anon$1

/* anonymous class */
    public class .anon._cls1 extends scala.collection.MapLike.FilteredKeys
        implements Default
    {
            private class class
            {

                public static Builder newBuilder(SortedMap $this)
                {
                    return SortedMap$.MODULE$.newBuilder($this.ordering());
                }

                public static SortedMap empty(SortedMap $this)
                {
                    return SortedMap$.MODULE$.empty($this.ordering());
                }

                public static SortedMap updated(SortedMap $this, Object key, Object value)
                {
                    return $this.$plus(new Tuple2(key, value));
                }

                public static scala.collection.immutable.SortedSet keySet(SortedMap $this)
                {
                    return $this. new DefaultKeySortedSet();
                }

                public static SortedMap $plus(SortedMap $this, Tuple2 kv)
                {
                    throw new AbstractMethodError("SortedMap.+");
                }

                public static SortedMap $plus(SortedMap $this, Tuple2 elem1, Tuple2 elem2, Seq elems)
                {
                    return $this.$plus(elem1).$plus(elem2).$plus$plus(elems);
                }

                public static SortedMap $plus$plus(SortedMap $this, GenTraversableOnce xs)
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

                public static SortedMap filterKeys(SortedMap $this, Function1 p)
                {
                    return $this. new Default(p)     public class .anon._cls1 extends scala.collection.MapLike.FilteredKeys
        implements Default
    {;
                }

                public static SortedMap mapValues(SortedMap $this, Function1 f)
                {
                    return $this. new Default(f) {

                        public SortedMap $plus(Tuple2 kv)
                        {
                            return Default.class..plus(this, kv);
                        }

                        public SortedMap $minus(Object key)
                        {
                            return Default.class..minus(this, key);
                        }

                        public Builder newBuilder()
                        {
                            return class.newBuilder(this);
                        }

                        public SortedMap empty()
                        {
                            return class.empty(this);
                        }

                        public SortedMap updated(Object key, Object value)
                        {
                            return class.updated(this, key, value);
                        }

                        public scala.collection.immutable.SortedSet keySet()
                        {
                            return class.keySet(this);
                        }

                        public SortedMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
                        {
                            return class..plus(this, elem1, elem2, elems);
                        }

                        public SortedMap $plus$plus(GenTraversableOnce xs)
                        {
                            return class..plus.plus(this, xs);
                        }

                        public SortedMap filterKeys(Function1 p)
                        {
                            return class.filterKeys(this, p);
                        }

                        public SortedMap mapValues(Function1 f)
                        {
                            return class.mapValues(this, f);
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

                        public SortedMap rangeImpl(Option from, Option until)
                        {
                            return ((SortedMap)$outer.rangeImpl(from, until)).mapValues(f$1);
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

                        public volatile scala.collection.SortedMap mapValues(Function1 f)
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

                        public volatile scala.collection.SortedMap filterKeys(Function1 p)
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

                        public volatile scala.collection.SortedMap $plus$plus(GenTraversableOnce xs)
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

                        public volatile scala.collection.SortedMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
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

                        public volatile scala.collection.SortedMap updated(Object key, Object value)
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

                        public volatile scala.collection.SortedMap empty()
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

                        public volatile scala.collection.SortedMap $minus(Object key)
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

                        public volatile scala.collection.SortedMap $plus(Tuple2 kv)
                        {
                            return $plus(kv);
                        }

                        public volatile Sorted rangeImpl(Option from, Option until)
                        {
                            return rangeImpl(from, until);
                        }

                        public volatile scala.collection.SortedMap rangeImpl(Option from, Option until)
                        {
                            return rangeImpl(from, until);
                        }

                        private final SortedMap $outer;
                        private final Function1 f$1;

            public 
            {
                if(SortedMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SortedMap.this;
                    this.f$1 = f$1;
                    super(SortedMap.this, f$1);
                    Traversable.class.$init$(this);
                    Iterable.class.$init$(this);
                    MapLike.class.$init$(this);
                    Map.class.$init$(this);
                    scala.collection.generic.Sorted.class.$init$(this);
                    scala.collection.SortedMapLike.class.$init$(this);
                    scala.collection.class..init.(this);
                    class..init.(this);
                    scala.collection.Default.class..init.(this);
                    Default.class..init.(this);
                    return;
                }
            }
                    }
;
                }

                public static void $init$(SortedMap sortedmap)
                {
                }
            }


        public SortedMap $plus(Tuple2 kv)
        {
            return Default.class..plus(this, kv);
        }

        public SortedMap $minus(Object key)
        {
            return Default.class..minus(this, key);
        }

        public Builder newBuilder()
        {
            return class.newBuilder(this);
        }

        public SortedMap empty()
        {
            return class.empty(this);
        }

        public SortedMap updated(Object key, Object value)
        {
            return class.updated(this, key, value);
        }

        public scala.collection.immutable.SortedSet keySet()
        {
            return class.keySet(this);
        }

        public SortedMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return class..plus(this, elem1, elem2, elems);
        }

        public SortedMap $plus$plus(GenTraversableOnce xs)
        {
            return class..plus.plus(this, xs);
        }

        public SortedMap filterKeys(Function1 p)
        {
            return class.filterKeys(this, p);
        }

        public SortedMap mapValues(Function1 f)
        {
            return class.mapValues(this, f);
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

        public SortedMap rangeImpl(Option from, Option until)
        {
            return ((SortedMap)$outer.rangeImpl(from, until)).filterKeys(p$1);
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

        public volatile scala.collection.SortedMap mapValues(Function1 f)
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

        public volatile scala.collection.SortedMap filterKeys(Function1 p)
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

        public volatile scala.collection.SortedMap $plus$plus(GenTraversableOnce xs)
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

        public volatile scala.collection.SortedMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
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

        public volatile scala.collection.SortedMap updated(Object key, Object value)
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

        public volatile scala.collection.SortedMap empty()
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

        public volatile scala.collection.SortedMap $minus(Object key)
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

        public volatile scala.collection.SortedMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile Sorted rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        public volatile scala.collection.SortedMap rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        private final SortedMap $outer;
        private final Function1 p$1;

            public 
            {
                if(SortedMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SortedMap.this;
                    this.p$1 = p$1;
                    super(SortedMap.this, p$1);
                    Traversable.class.$init$(this);
                    Iterable.class.$init$(this);
                    MapLike.class.$init$(this);
                    Map.class.$init$(this);
                    scala.collection.generic.Sorted.class.$init$(this);
                    scala.collection.SortedMapLike.class.$init$(this);
                    scala.collection.class..init.(this);
                    class..init.(this);
                    scala.collection.Default.class..init.(this);
                    Default.class..init.(this);
                    return;
                }
            }
    }

}
