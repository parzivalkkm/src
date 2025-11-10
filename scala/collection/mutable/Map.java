// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Map.scala

package scala.collection.mutable;

import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.Option;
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
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.mutable:
//            Iterable, MapLike, Builder, Traversable, 
//            Map$

public interface Map
    extends scala.collection.mutable.Iterable, scala.collection.Map, scala.collection.mutable.MapLike
{
    public static class WithDefault extends scala.collection.WithDefault
        implements Map
    {
        private class class
        {

            public static Map empty(Map $this)
            {
                return Map$.MODULE$.empty();
            }

            public static Map seq(Map $this)
            {
                return $this;
            }

            public static Map withDefault(Map $this, Function1 d)
            {
                return new WithDefault($this, d);
            }

            public static Map withDefaultValue(Map $this, Object d)
            {
                return new WithDefault($this, $this. new Serializable(d) {

                    public final Object apply(Object x)
                    {
                        return d$2;
                    }

                    public static final long serialVersionUID = 0L;
                    private final Object d$2;

            public 
            {
                this.d$2 = d$2;
                super();
            }
                }
);
            }

            public static void $init$(Map map)
            {
            }
        }


        public Map seq()
        {
            return class.seq(this);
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

        public Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return MapLike.class.$plus(this, elem1, elem2, elems);
        }

        public Map $plus$plus(GenTraversableOnce xs)
        {
            return MapLike.class.$plus$plus(this, xs);
        }

        public Option remove(Object key)
        {
            return MapLike.class.remove(this, key);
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

        public Map clone()
        {
            return MapLike.class.clone(this);
        }

        public Map result()
        {
            return MapLike.class.result(this);
        }

        public Map $minus(Object elem1, Object elem2, Seq elems)
        {
            return MapLike.class.$minus(this, elem1, elem2, elems);
        }

        public Map $minus$minus(GenTraversableOnce xs)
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

        public WithDefault $plus$eq(Tuple2 kv)
        {
            underlying.$plus$eq(kv);
            return this;
        }

        public WithDefault $minus$eq(Object key)
        {
            underlying.$minus$eq(key);
            return this;
        }

        public WithDefault empty()
        {
            return new WithDefault(underlying.empty(), d);
        }

        public WithDefault updated(Object key, Object value)
        {
            return new WithDefault(underlying.updated(key, value), d);
        }

        public WithDefault $plus(Tuple2 kv)
        {
            return updated(kv._1(), kv._2());
        }

        public WithDefault $minus(Object key)
        {
            return new WithDefault(underlying.$minus(key), d);
        }

        public Map withDefault(Function1 d)
        {
            return new WithDefault(underlying, d);
        }

        public Map withDefaultValue(Object d)
        {
            return new WithDefault(underlying, new Serializable(d) {

                public final Object apply(Object x)
                {
                    return d$1;
                }

                public static final long serialVersionUID = 0L;
                private final Object d$1;

                public 
                {
                    this.d$1 = d$1;
                    super();
                }
            }
);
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

        public volatile scala.collection.Map $plus$plus(GenTraversableOnce xs)
        {
            return $plus$plus(xs);
        }

        public volatile scala.collection.Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
        {
            return $plus(kv1, kv2, kvs);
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

        public volatile scala.collection.Map seq()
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

        public volatile Object $minus(Object key)
        {
            return $minus(key);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile scala.collection.Map $minus(Object key)
        {
            return $minus(key);
        }

        public volatile Map $minus(Object key)
        {
            return $minus(key);
        }

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile scala.collection.Map $plus(Tuple2 kv)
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

        public volatile scala.collection.Map updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile Map updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile scala.collection.Map empty()
        {
            return empty();
        }

        public volatile Map empty()
        {
            return empty();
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

        private final Map underlying;
        private final Function1 d;

        public WithDefault(Map underlying, Function1 d)
        {
            this.underlying = underlying;
            this.d = d;
            super(underlying, d);
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            scala.collection.generic.Growable.class.$init$(this);
            Builder.class.$init$(this);
            scala.collection.generic.Shrinkable.class.$init$(this);
            Cloneable.class.$init$(this);
            MapLike.class.$init$(this);
            class..init.(this);
        }
    }


    public abstract Map empty();

    public abstract Map seq();

    public abstract Map withDefault(Function1 function1);

    public abstract Map withDefaultValue(Object obj);
}
