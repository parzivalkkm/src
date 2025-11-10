// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapLike.scala

package scala.collection.immutable;

import scala.Function1;
import scala.Function2;
import scala.MatchError;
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
import scala.collection.Map;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.SetLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericSetTemplate;
import scala.collection.generic.Subtractable;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.immutable.ParMap$;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            Map, Set, Set$, Nil$, 
//            Traversable, Iterable, DefaultMap

public interface MapLike
    extends scala.collection.MapLike
{
    public class ImmutableDefaultKeySet extends scala.collection.DefaultKeySet
        implements scala.collection.immutable.Set
    {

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

        public scala.collection.immutable.Set $plus(Object elem)
        {
            return ((scala.collection.immutable.Set) (apply(elem) ? this : (scala.collection.immutable.Set)((SetLike)Set$.MODULE$.apply(Nil$.MODULE$)).$plus$plus(this).$plus(elem)));
        }

        public scala.collection.immutable.Set $minus(Object elem)
        {
            return ((scala.collection.immutable.Set) (apply(elem) ? (scala.collection.immutable.Set)((SetLike)Set$.MODULE$.apply(Nil$.MODULE$)).$plus$plus(this).$minus(elem) : this));
        }

        public MapLike scala$collection$immutable$MapLike$ImmutableDefaultKeySet$$$outer()
        {
            return (MapLike)$outer;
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

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public volatile Set empty()
        {
            return (Set)empty();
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

        public ImmutableDefaultKeySet()
        {
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            Set.class.$init$(this);
        }
    }


    public abstract Combiner parCombiner();

    public abstract scala.collection.immutable.Map updated(Object obj, Object obj1);

    public abstract scala.collection.immutable.Map $plus(Tuple2 tuple2);

    public abstract scala.collection.immutable.Map $plus(Tuple2 tuple2, Tuple2 tuple2_1, Seq seq);

    public abstract scala.collection.immutable.Map $plus$plus(GenTraversableOnce gentraversableonce);

    public abstract scala.collection.immutable.Map filterKeys(Function1 function1);

    public abstract scala.collection.immutable.Map mapValues(Function1 function1);

    public abstract scala.collection.immutable.Set keySet();

    public abstract Object transform(Function2 function2, CanBuildFrom canbuildfrom);

    // Unreferenced inner class scala/collection/immutable/MapLike$$anon$1

/* anonymous class */
    public class .anon._cls1 extends scala.collection.FilteredKeys
        implements DefaultMap
    {
            private class class
            {

                public static Combiner parCombiner(MapLike $this)
                {
                    return ParMap$.MODULE$.newCombiner();
                }

                public static scala.collection.immutable.Map updated(MapLike $this, Object key, Object value)
                {
                    return $this.$plus(new Tuple2(key, value));
                }

                public static scala.collection.immutable.Map $plus(MapLike $this, Tuple2 elem1, Tuple2 elem2, Seq elems)
                {
                    return $this.$plus(elem1).$plus(elem2).$plus$plus(elems);
                }

                public static scala.collection.immutable.Map $plus$plus(MapLike $this, GenTraversableOnce xs)
                {
                    scala.collection.immutable.Map map = (scala.collection.immutable.Map)$this.repr();
                    return (scala.collection.immutable.Map)xs.seq().$div$colon(map, $this. new Serializable() {

                        public final scala.collection.immutable.Map apply(scala.collection.immutable.Map x$2, Tuple2 x$3)
                        {
                            return x$2.$plus(x$3);
                        }

                        public final volatile Object apply(Object v1, Object v2)
                        {
                            return apply((scala.collection.immutable.Map)v1, (Tuple2)v2);
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                }

                public static scala.collection.immutable.Map filterKeys(MapLike $this, Function1 p)
                {
                    return $this. new DefaultMap(p)     public class .anon._cls1 extends scala.collection.FilteredKeys
        implements DefaultMap
    {;
                }

                public static scala.collection.immutable.Map mapValues(MapLike $this, Function1 f)
                {
                    return $this. new DefaultMap(f) {

                        public scala.collection.immutable.Map $plus(Tuple2 kv)
                        {
                            return DefaultMap.class.$plus(this, kv);
                        }

                        public scala.collection.immutable.Map $minus(Object key)
                        {
                            return DefaultMap.class.$minus(this, key);
                        }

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
                            return class.parCombiner(this);
                        }

                        public scala.collection.immutable.Map updated(Object key, Object value)
                        {
                            return class.updated(this, key, value);
                        }

                        public scala.collection.immutable.Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
                        {
                            return class..plus(this, elem1, elem2, elems);
                        }

                        public scala.collection.immutable.Map $plus$plus(GenTraversableOnce xs)
                        {
                            return class..plus.plus(this, xs);
                        }

                        public scala.collection.immutable.Map filterKeys(Function1 p)
                        {
                            return class.filterKeys(this, p);
                        }

                        public scala.collection.immutable.Map mapValues(Function1 f)
                        {
                            return class.mapValues(this, f);
                        }

                        public scala.collection.immutable.Set keySet()
                        {
                            return class.keySet(this);
                        }

                        public Object transform(Function2 f, CanBuildFrom bf)
                        {
                            return class.transform(this, f, bf);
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

            public 
            {
                Traversable.class.$init$(this);
                Iterable.class.$init$(this);
                class..init.(this);
                Map.class.$init$(this);
                DefaultMap.class.$init$(this);
            }
                    }
;
                }

                public static scala.collection.immutable.Set keySet(MapLike $this)
                {
                    return $this. new ImmutableDefaultKeySet();
                }

                public static Object transform(MapLike $this, Function2 f, CanBuildFrom bf)
                {
                    Builder b = bf.apply($this.repr());
                    $this.withFilter($this. new Serializable() {

                        public final boolean apply(Tuple2 check$ifrefutable$1)
                        {
                            boolean flag;
                            if(check$ifrefutable$1 != null)
                                flag = true;
                            else
                                flag = false;
                            return flag;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                        }

                        public static final long serialVersionUID = 0L;

                    }
).foreach($this. new Serializable(b, f) {

                        public final Builder apply(Tuple2 x$4)
                        {
                            if(x$4 != null)
                                return b$1.$plus$eq(new Tuple2(x$4._1(), f$2.apply(x$4._1(), x$4._2())));
                            else
                                throw new MatchError(x$4);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Tuple2)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$1;
                        private final Function2 f$2;

            public 
            {
                this.b$1 = b$1;
                this.f$2 = f$2;
                super();
            }
                    }
);
                    return b.result();
                }

                public static void $init$(MapLike maplike)
                {
                }
            }


        public scala.collection.immutable.Map $plus(Tuple2 kv)
        {
            return DefaultMap.class.$plus(this, kv);
        }

        public scala.collection.immutable.Map $minus(Object key)
        {
            return DefaultMap.class.$minus(this, key);
        }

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
            return class.parCombiner(this);
        }

        public scala.collection.immutable.Map updated(Object key, Object value)
        {
            return class.updated(this, key, value);
        }

        public scala.collection.immutable.Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return class..plus(this, elem1, elem2, elems);
        }

        public scala.collection.immutable.Map $plus$plus(GenTraversableOnce xs)
        {
            return class..plus.plus(this, xs);
        }

        public scala.collection.immutable.Map filterKeys(Function1 p)
        {
            return class.filterKeys(this, p);
        }

        public scala.collection.immutable.Map mapValues(Function1 f)
        {
            return class.mapValues(this, f);
        }

        public scala.collection.immutable.Set keySet()
        {
            return class.keySet(this);
        }

        public Object transform(Function2 f, CanBuildFrom bf)
        {
            return class.transform(this, f, bf);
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

            public 
            {
                Traversable.class.$init$(this);
                Iterable.class.$init$(this);
                class..init.(this);
                Map.class.$init$(this);
                DefaultMap.class.$init$(this);
            }
    }

}
