// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParMap.scala

package scala.collection.parallel.mutable;

import scala.Function1;
import scala.Option;
import scala.Predef;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.Traversable;
import scala.collection.TraversableOnce;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericParMapCompanion;
import scala.collection.generic.GenericParTemplate;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.mutable.Builder;
import scala.collection.mutable.Map;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.ParIterable;
import scala.collection.parallel.ParIterableLike;
import scala.collection.parallel.ParMapLike;
import scala.collection.parallel.ParSeq;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParIterable, ParMapLike, ParSeq, ParMap$, 
//            ParHashMap

public interface ParMap
    extends scala.collection.parallel.ParMap, scala.collection.parallel.mutable.ParIterable, scala.collection.parallel.mutable.ParMapLike
{
    public static class WithDefault extends scala.collection.parallel.WithDefault
        implements ParMap
    {
        private class class
        {

            public static Combiner newCombiner(ParMap $this)
            {
                return ParMap$.MODULE$.newCombiner();
            }

            public static GenericParMapCompanion mapCompanion(ParMap $this)
            {
                return ParMap$.MODULE$;
            }

            public static ParMap empty(ParMap $this)
            {
                return new ParHashMap();
            }

            public static ParMap updated(ParMap $this, Object key, Object value)
            {
                return $this.$plus(new Tuple2(key, value));
            }

            public static ParMap withDefault(ParMap $this, Function1 d)
            {
                return new WithDefault($this, d);
            }

            public static ParMap withDefaultValue(ParMap $this, Object d)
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

            public static void $init$(ParMap parmap)
            {
            }
        }


        public Combiner newCombiner()
        {
            return class.newCombiner(this);
        }

        public GenericParMapCompanion mapCompanion()
        {
            return class.mapCompanion(this);
        }

        public Object scala$collection$mutable$Cloneable$$super$clone()
        {
            return super.clone();
        }

        public Object clone()
        {
            return scala.collection.mutable.Cloneable.class.clone(this);
        }

        public Shrinkable $minus$eq(Object elem1, Object elem2, Seq elems)
        {
            return scala.collection.generic.Shrinkable.class.$minus$eq(this, elem1, elem2, elems);
        }

        public Shrinkable $minus$minus$eq(TraversableOnce xs)
        {
            return scala.collection.generic.Shrinkable.class.$minus$minus$eq(this, xs);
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
            return ParIterable.class.companion(this);
        }

        public scala.collection.parallel.mutable.ParIterable toIterable()
        {
            return ParIterable.class.toIterable(this);
        }

        public scala.collection.parallel.mutable.ParSeq toSeq()
        {
            return ParIterable.class.toSeq(this);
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

        public Map seq()
        {
            return underlying.seq().withDefault(d);
        }

        public void clear()
        {
            underlying.clear();
        }

        public Option put(Object key, Object value)
        {
            return underlying.put(key, value);
        }

        public ParMap withDefault(Function1 d)
        {
            return new WithDefault(underlying, d);
        }

        public ParMap withDefaultValue(Object d)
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

        public volatile Builder genericBuilder()
        {
            return genericBuilder();
        }

        public volatile GenMap toMap(scala.Predef..less.colon.less ev)
        {
            return toMap(ev);
        }

        public volatile GenSet toSet()
        {
            return toSet();
        }

        public volatile Object dropWhile(Function1 pred)
        {
            return dropWhile(pred);
        }

        public volatile Object takeWhile(Function1 pred)
        {
            return takeWhile(pred);
        }

        public volatile Object slice(int unc_from, int unc_until)
        {
            return slice(unc_from, unc_until);
        }

        public volatile Object drop(int n)
        {
            return drop(n);
        }

        public volatile Object take(int n)
        {
            return take(n);
        }

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile Object filterNot(Function1 pred)
        {
            return filterNot(pred);
        }

        public volatile Object filter(Function1 pred)
        {
            return filter(pred);
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        public volatile Object init()
        {
            return init();
        }

        public volatile Object tail()
        {
            return tail();
        }

        public volatile Object repr()
        {
            return repr();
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

        public volatile Iterator valuesIterator()
        {
            return valuesIterator();
        }

        public volatile Iterator keysIterator()
        {
            return keysIterator();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile ParSeq toSeq()
        {
            return toSeq();
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile ParIterable toIterable()
        {
            return toIterable();
        }

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Traversable seq()
        {
            return seq();
        }

        public volatile scala.collection.Map seq()
        {
            return seq();
        }

        public volatile Iterable seq()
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

        public volatile ParMap $minus(Object key)
        {
            return $minus(key);
        }

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile scala.collection.parallel.ParMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile ParMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile GenMap updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile scala.collection.parallel.ParMap updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile ParMap updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile scala.collection.parallel.ParMap empty()
        {
            return empty();
        }

        public volatile ParMap empty()
        {
            return empty();
        }

        public volatile Shrinkable $minus$eq(Object elem)
        {
            return $minus$eq(elem);
        }

        public volatile scala.collection.parallel.mutable.ParMapLike $minus$eq(Object key)
        {
            return $minus$eq(key);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq((Tuple2)elem);
        }

        public volatile scala.collection.parallel.mutable.ParMapLike $plus$eq(Tuple2 kv)
        {
            return $plus$eq(kv);
        }

        private final ParMap underlying;
        private final Function1 d;

        public WithDefault(ParMap underlying, Function1 d)
        {
            this.underlying = underlying;
            this.d = d;
            super(underlying, d);
            ParIterable.class.$init$(this);
            scala.collection.generic.Growable.class.$init$(this);
            scala.collection.generic.Shrinkable.class.$init$(this);
            scala.collection.mutable.Cloneable.class.$init$(this);
            ParMapLike.class.$init$(this);
            class..init.(this);
        }
    }


    public abstract Combiner newCombiner();

    public abstract GenericParMapCompanion mapCompanion();

    public abstract ParMap empty();

    public abstract Map seq();

    public abstract ParMap updated(Object obj, Object obj1);

    public abstract ParMap withDefault(Function1 function1);

    public abstract ParMap withDefaultValue(Object obj);
}
