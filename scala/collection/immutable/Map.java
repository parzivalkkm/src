// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Map.scala

package scala.collection.immutable;

import scala.Function1;
import scala.Function2;
import scala.LowPriorityImplicits;
import scala.None$;
import scala.Option;
import scala.Predef;
import scala.Predef$;
import scala.Serializable;
import scala.Some;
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
import scala.collection.Iterator$;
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
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            Iterable, MapLike, AbstractMap, Map$, 
//            HashMap, Set, Traversable

public interface Map
    extends scala.collection.immutable.Iterable, scala.collection.Map, scala.collection.immutable.MapLike
{
    public static class Map1 extends AbstractMap
        implements Serializable
    {

        public int size()
        {
            return 1;
        }

        public Option get(Object key)
        {
            Object obj = key1;
            return ((Option) ((key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) ? None$.MODULE$ : new Some(value1)));
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
                new Tuple2(key1, value1)
            })));
        }

        public Map updated(Object key, Object value)
        {
            Object obj = key1;
            return ((Map) ((key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) ? new Map2(key1, value1, key, value) : new Map1(key1, value)));
        }

        public Map $plus(Tuple2 kv)
        {
            return updated(kv._1(), kv._2());
        }

        public Map $minus(Object key)
        {
            Object obj = key1;
            return ((Map) ((key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) ? this : Map$.MODULE$.empty()));
        }

        public void foreach(Function1 f)
        {
            f.apply(new Tuple2(key1, value1));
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

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile scala.collection.Map $plus(Tuple2 kv)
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

        private final Object key1;
        private final Object value1;

        public Map1(Object key1, Object value1)
        {
            this.key1 = key1;
            this.value1 = value1;
            super();
        }
    }

    public static class Map2 extends AbstractMap
        implements Serializable
    {

        public int size()
        {
            return 2;
        }

        public Option get(Object key)
        {
            Object obj = key1;
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Some(value1);
              goto _L3
_L2:
            Object obj1 = key2;
            (key != obj1 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj1) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj1) : !key.equals(obj1) : true : false) ? None$.MODULE$ : new Some(value2);
_L3:
            return;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
                new Tuple2(key1, value1), new Tuple2(key2, value2)
            })));
        }

        public Map updated(Object key, Object value)
        {
            Object obj = key1;
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Map2(key1, value, key2, value2);
              goto _L3
_L2:
            Object obj1 = key2;
            (key != obj1 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj1) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj1) : !key.equals(obj1) : true : false) ? new Map3(key1, value1, key2, value2, key, value) : new Map2(key1, value1, key2, value);
_L3:
            return;
        }

        public Map $plus(Tuple2 kv)
        {
            return updated(kv._1(), kv._2());
        }

        public Map $minus(Object key)
        {
            Object obj = key1;
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Map1(key2, value2);
              goto _L3
_L2:
            Object obj1 = key2;
            (key != obj1 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj1) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj1) : !key.equals(obj1) : true : false) ? this : new Map1(key1, value1);
_L3:
            return;
        }

        public void foreach(Function1 f)
        {
            f.apply(new Tuple2(key1, value1));
            f.apply(new Tuple2(key2, value2));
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

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile scala.collection.Map $plus(Tuple2 kv)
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

        private final Object key1;
        private final Object value1;
        private final Object key2;
        private final Object value2;

        public Map2(Object key1, Object value1, Object key2, Object value2)
        {
            this.key1 = key1;
            this.value1 = value1;
            this.key2 = key2;
            this.value2 = value2;
            super();
        }
    }

    public static class Map3 extends AbstractMap
        implements Serializable
    {

        public int size()
        {
            return 3;
        }

        public Option get(Object key)
        {
            Object obj = key1;
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Some(value1);
              goto _L3
_L2:
            Object obj1 = key2;
            if(key != obj1 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj1) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj1) : !key.equals(obj1) : true : false) goto _L5; else goto _L4
_L4:
            new Some(value2);
              goto _L3
_L5:
            Object obj2 = key3;
            (key != obj2 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj2) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj2) : !key.equals(obj2) : true : false) ? None$.MODULE$ : new Some(value3);
_L3:
            return;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
                new Tuple2(key1, value1), new Tuple2(key2, value2), new Tuple2(key3, value3)
            })));
        }

        public Map updated(Object key, Object value)
        {
            Object obj = key1;
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Map3(key1, value, key2, value2, key3, value3);
              goto _L3
_L2:
            Object obj1 = key2;
            if(key != obj1 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj1) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj1) : !key.equals(obj1) : true : false) goto _L5; else goto _L4
_L4:
            new Map3(key1, value1, key2, value, key3, value3);
              goto _L3
_L5:
            Object obj2 = key3;
            (key != obj2 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj2) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj2) : !key.equals(obj2) : true : false) ? new Map4(key1, value1, key2, value2, key3, value3, key, value) : new Map3(key1, value1, key2, value2, key3, value);
_L3:
            return;
        }

        public Map $plus(Tuple2 kv)
        {
            return updated(kv._1(), kv._2());
        }

        public Map $minus(Object key)
        {
            Object obj = key1;
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Map2(key2, value2, key3, value3);
              goto _L3
_L2:
            Object obj1 = key2;
            if(key != obj1 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj1) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj1) : !key.equals(obj1) : true : false) goto _L5; else goto _L4
_L4:
            new Map2(key1, value1, key3, value3);
              goto _L3
_L5:
            Object obj2 = key3;
            (key != obj2 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj2) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj2) : !key.equals(obj2) : true : false) ? this : new Map2(key1, value1, key2, value2);
_L3:
            return;
        }

        public void foreach(Function1 f)
        {
            f.apply(new Tuple2(key1, value1));
            f.apply(new Tuple2(key2, value2));
            f.apply(new Tuple2(key3, value3));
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

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile scala.collection.Map $plus(Tuple2 kv)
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

        private final Object key1;
        private final Object value1;
        private final Object key2;
        private final Object value2;
        private final Object key3;
        private final Object value3;

        public Map3(Object key1, Object value1, Object key2, Object value2, Object key3, Object value3)
        {
            this.key1 = key1;
            this.value1 = value1;
            this.key2 = key2;
            this.value2 = value2;
            this.key3 = key3;
            this.value3 = value3;
            super();
        }
    }

    public static class Map4 extends AbstractMap
        implements Serializable
    {

        public int size()
        {
            return 4;
        }

        public Option get(Object key)
        {
            Object obj = key1;
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Some(value1);
              goto _L3
_L2:
            Object obj1 = key2;
            if(key != obj1 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj1) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj1) : !key.equals(obj1) : true : false) goto _L5; else goto _L4
_L4:
            new Some(value2);
              goto _L3
_L5:
            Object obj2 = key3;
            if(key != obj2 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj2) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj2) : !key.equals(obj2) : true : false) goto _L7; else goto _L6
_L6:
            new Some(value3);
              goto _L3
_L7:
            Object obj3 = key4;
            (key != obj3 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj3) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj3) : !key.equals(obj3) : true : false) ? None$.MODULE$ : new Some(value4);
_L3:
            return;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
                new Tuple2(key1, value1), new Tuple2(key2, value2), new Tuple2(key3, value3), new Tuple2(key4, value4)
            })));
        }

        public Map updated(Object key, Object value)
        {
            Object obj = key1;
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Map4(key1, value, key2, value2, key3, value3, key4, value4);
              goto _L3
_L2:
            Object obj1 = key2;
            if(key != obj1 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj1) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj1) : !key.equals(obj1) : true : false) goto _L5; else goto _L4
_L4:
            new Map4(key1, value1, key2, value, key3, value3, key4, value4);
              goto _L3
_L5:
            Object obj2 = key3;
            if(key != obj2 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj2) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj2) : !key.equals(obj2) : true : false) goto _L7; else goto _L6
_L6:
            new Map4(key1, value1, key2, value2, key3, value, key4, value4);
              goto _L3
_L7:
            Object obj3 = key4;
            (key != obj3 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj3) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj3) : !key.equals(obj3) : true : false) ? (new HashMap()).$plus(new Tuple2(key1, value1), new Tuple2(key2, value2), Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
                new Tuple2(key3, value3), new Tuple2(key4, value4), new Tuple2(key, value)
            }))) : new Map4(key1, value1, key2, value2, key3, value3, key4, value);
_L3:
            return;
        }

        public Map $plus(Tuple2 kv)
        {
            return updated(kv._1(), kv._2());
        }

        public Map $minus(Object key)
        {
            Object obj = key1;
            if(key != obj ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj) : !key.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Map3(key2, value2, key3, value3, key4, value4);
              goto _L3
_L2:
            Object obj1 = key2;
            if(key != obj1 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj1) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj1) : !key.equals(obj1) : true : false) goto _L5; else goto _L4
_L4:
            new Map3(key1, value1, key3, value3, key4, value4);
              goto _L3
_L5:
            Object obj2 = key3;
            if(key != obj2 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj2) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj2) : !key.equals(obj2) : true : false) goto _L7; else goto _L6
_L6:
            new Map3(key1, value1, key2, value2, key4, value4);
              goto _L3
_L7:
            Object obj3 = key4;
            (key != obj3 ? key != null ? (key instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)key, obj3) : (key instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)key, obj3) : !key.equals(obj3) : true : false) ? this : new Map3(key1, value1, key2, value2, key3, value3);
_L3:
            return;
        }

        public void foreach(Function1 f)
        {
            f.apply(new Tuple2(key1, value1));
            f.apply(new Tuple2(key2, value2));
            f.apply(new Tuple2(key3, value3));
            f.apply(new Tuple2(key4, value4));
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

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile scala.collection.Map $plus(Tuple2 kv)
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

        private final Object key1;
        private final Object value1;
        private final Object key2;
        private final Object value2;
        private final Object key3;
        private final Object value3;
        private final Object key4;
        private final Object value4;

        public Map4(Object key1, Object value1, Object key2, Object value2, Object key3, Object value3, Object key4, 
                Object value4)
        {
            this.key1 = key1;
            this.value1 = value1;
            this.key2 = key2;
            this.value2 = value2;
            this.key3 = key3;
            this.value3 = value3;
            this.key4 = key4;
            this.value4 = value4;
            super();
        }
    }

    public static class EmptyMap. extends AbstractMap
        implements Serializable
    {

        public int size()
        {
            return 0;
        }

        public Option get(Object key)
        {
            return None$.MODULE$;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.empty();
        }

        public Map updated(Object key, Object value)
        {
            return new Map1(key, value);
        }

        public Map $plus(Tuple2 kv)
        {
            return updated(kv._1(), kv._2());
        }

        public Map $minus(Object key)
        {
            return this;
        }

        private Object readResolve()
        {
            return MODULE$;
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

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public volatile scala.collection.Map $plus(Tuple2 kv)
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

        public static final EmptyMap. MODULE$ = this;

        static 
        {
            new EmptyMap.();
        }

        public EmptyMap.()
        {
        }
    }

    public static class WithDefault extends scala.collection.WithDefault
        implements Map
    {
        private class class
        {

            public static Map empty(Map $this)
            {
                return Map$.MODULE$.empty();
            }

            public static Map toMap(Map $this, scala.Predef..less.colon.less ev)
            {
                return $this;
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


        public Map toMap(scala.Predef..less.colon.less ev)
        {
            return class.toMap(this, ev);
        }

        public Map seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return MapLike.class.parCombiner(this);
        }

        public Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
        {
            return MapLike.class.$plus(this, elem1, elem2, elems);
        }

        public Map $plus$plus(GenTraversableOnce xs)
        {
            return MapLike.class.$plus$plus(this, xs);
        }

        public Map filterKeys(Function1 p)
        {
            return MapLike.class.filterKeys(this, p);
        }

        public Map mapValues(Function1 f)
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
            return new WithDefault((Map)underlying.$minus(key), d);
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

        public volatile scala.collection.Map mapValues(Function1 f)
        {
            return mapValues(f);
        }

        public volatile GenMap filterKeys(Function1 p)
        {
            return filterKeys(p);
        }

        public volatile scala.collection.Map filterKeys(Function1 p)
        {
            return filterKeys(p);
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

        private final Map underlying;
        private final Function1 d;

        public WithDefault(Map underlying, Function1 d)
        {
            this.underlying = underlying;
            this.d = d;
            super(underlying, d);
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            MapLike.class.$init$(this);
            class..init.(this);
        }
    }


    public abstract Map empty();

    public abstract Map toMap(scala.Predef..less.colon.less less1);

    public abstract Map seq();

    public abstract Map withDefault(Function1 function1);

    public abstract Map withDefaultValue(Object obj);

    public abstract Map updated(Object obj, Object obj1);

    public abstract Map $plus(Tuple2 tuple2);
}
