// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapLike.scala

package scala.collection;

import scala.*;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.Subtractable;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            IterableLike, GenMapLike, Map, Iterator, 
//            Set, Iterable, Seq, GenTraversableOnce, 
//            AbstractMap, DefaultMap, GenMap, AbstractSet, 
//            Set$, SetLike, AbstractIterable, AbstractIterator

public interface MapLike
    extends PartialFunction, IterableLike, GenMapLike, Subtractable
{
    public class FilteredKeys extends AbstractMap
        implements DefaultMap
    {

        public Map $plus(Tuple2 kv)
        {
            return DefaultMap.class.$plus(this, kv);
        }

        public Map $minus(Object key)
        {
            return DefaultMap.class.$minus(this, key);
        }

        public void foreach(Function1 f)
        {
            scala$collection$MapLike$FilteredKeys$$$outer().foreach(new Serializable(f) {

                public final Object apply(Tuple2 kv)
                {
                    return BoxesRunTime.unboxToBoolean($outer.p.apply(kv._1())) ? f$1.apply(kv) : BoxedUnit.UNIT;
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final FilteredKeys $outer;
                private final Function1 f$1;

                public 
                {
                    if(FilteredKeys.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = FilteredKeys.this;
                        this.f$1 = f$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Iterator iterator()
        {
            return scala$collection$MapLike$FilteredKeys$$$outer().iterator().filter(new Serializable() {

                public final boolean apply(Tuple2 kv)
                {
                    return BoxesRunTime.unboxToBoolean($outer.p.apply(kv._1()));
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;
                private final FilteredKeys $outer;

                public 
                {
                    if(FilteredKeys.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = FilteredKeys.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public boolean contains(Object key)
        {
            return scala$collection$MapLike$FilteredKeys$$$outer().contains(key) && BoxesRunTime.unboxToBoolean(scala$collection$MapLike$FilteredKeys$$p.apply(key));
        }

        public Option get(Object key)
        {
            return ((Option) (BoxesRunTime.unboxToBoolean(scala$collection$MapLike$FilteredKeys$$p.apply(key)) ? scala$collection$MapLike$FilteredKeys$$$outer().get(key) : None$.MODULE$));
        }

        public MapLike scala$collection$MapLike$FilteredKeys$$$outer()
        {
            return $outer;
        }

        public volatile Object $minus(Object key)
        {
            return $minus(key);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public final Function1 scala$collection$MapLike$FilteredKeys$$p;
        public final MapLike $outer;

        public FilteredKeys(Function1 p)
        {
            scala$collection$MapLike$FilteredKeys$$p = p;
            if(MapLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = MapLike.this;
                super();
                DefaultMap.class.$init$(this);
                return;
            }
        }
    }

    public class MappedValues extends AbstractMap
        implements DefaultMap
    {

        public Map $plus(Tuple2 kv)
        {
            return DefaultMap.class.$plus(this, kv);
        }

        public Map $minus(Object key)
        {
            return DefaultMap.class.$minus(this, key);
        }

        public void foreach(Function1 g)
        {
            scala$collection$MapLike$MappedValues$$$outer().withFilter(new Serializable() {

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
).foreach(new Serializable(g) {

                public final Object apply(Tuple2 x$1)
                {
                    if(x$1 != null)
                        return g$1.apply(new Tuple2(x$1._1(), $outer.f.apply(x$1._2())));
                    else
                        throw new MatchError(x$1);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final MappedValues $outer;
                private final Function1 g$1;

                public 
                {
                    if(MappedValues.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = MappedValues.this;
                        this.g$1 = g$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Iterator iterator()
        {
            return scala$collection$MapLike$MappedValues$$$outer().iterator().withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$2)
                {
                    boolean flag;
                    if(check$ifrefutable$2 != null)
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
).map(new Serializable() {

                public final Tuple2 apply(Tuple2 x$2)
                {
                    if(x$2 != null)
                        return new Tuple2(x$2._1(), $outer.f.apply(x$2._2()));
                    else
                        throw new MatchError(x$2);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final MappedValues $outer;

                public 
                {
                    if(MappedValues.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = MappedValues.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public int size()
        {
            return scala$collection$MapLike$MappedValues$$$outer().size();
        }

        public boolean contains(Object key)
        {
            return scala$collection$MapLike$MappedValues$$$outer().contains(key);
        }

        public Option get(Object key)
        {
            Function1 function1;
            Option option;
            Option option1 = scala$collection$MapLike$MappedValues$$$outer().get(key);
            function1 = scala$collection$MapLike$MappedValues$$f;
            option = option1;
            return ((Option) (option1.isEmpty() ? None$.MODULE$ : new Some(function1.apply(option.get()))));
        }

        public MapLike scala$collection$MapLike$MappedValues$$$outer()
        {
            return $outer;
        }

        public volatile Object $minus(Object key)
        {
            return $minus(key);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
        }

        public final Function1 scala$collection$MapLike$MappedValues$$f;
        public final MapLike $outer;

        public MappedValues(Function1 f)
        {
            scala$collection$MapLike$MappedValues$$f = f;
            if(MapLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = MapLike.this;
                super();
                DefaultMap.class.$init$(this);
                return;
            }
        }
    }

    public class DefaultKeySet extends AbstractSet
        implements Serializable
    {

        public boolean contains(Object key)
        {
            return scala$collection$MapLike$DefaultKeySet$$$outer().contains(key);
        }

        public Iterator iterator()
        {
            return scala$collection$MapLike$DefaultKeySet$$$outer().keysIterator();
        }

        public Set $plus(Object elem)
        {
            return ((SetLike)Set$.MODULE$.apply(Nil$.MODULE$)).$plus$plus(this).$plus(elem);
        }

        public Set $minus(Object elem)
        {
            return ((SetLike)Set$.MODULE$.apply(Nil$.MODULE$)).$plus$plus(this).$minus(elem);
        }

        public int size()
        {
            return scala$collection$MapLike$DefaultKeySet$$$outer().size();
        }

        public void foreach(Function1 f)
        {
            scala$collection$MapLike$DefaultKeySet$$$outer().keysIterator().foreach(f);
        }

        public MapLike scala$collection$MapLike$DefaultKeySet$$$outer()
        {
            return $outer;
        }

        public volatile Object $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus(elem);
        }

        public final MapLike $outer;

        public DefaultKeySet()
        {
            if(MapLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = MapLike.this;
                super();
                return;
            }
        }
    }

    public class DefaultValuesIterable extends AbstractIterable
        implements Serializable
    {

        public Iterator iterator()
        {
            return scala$collection$MapLike$DefaultValuesIterable$$$outer().valuesIterator();
        }

        public int size()
        {
            return scala$collection$MapLike$DefaultValuesIterable$$$outer().size();
        }

        public void foreach(Function1 f)
        {
            scala$collection$MapLike$DefaultValuesIterable$$$outer().valuesIterator().foreach(f);
        }

        public MapLike scala$collection$MapLike$DefaultValuesIterable$$$outer()
        {
            return $outer;
        }

        public final MapLike $outer;

        public DefaultValuesIterable()
        {
            if(MapLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = MapLike.this;
                super();
                return;
            }
        }
    }


    public abstract Map empty();

    public abstract Builder newBuilder();

    public abstract Option get(Object obj);

    public abstract Iterator iterator();

    public abstract Map $plus(Tuple2 tuple2);

    public abstract Map $minus(Object obj);

    public abstract boolean isEmpty();

    public abstract Object getOrElse(Object obj, Function0 function0);

    public abstract Object apply(Object obj);

    public abstract boolean contains(Object obj);

    public abstract boolean isDefinedAt(Object obj);

    public abstract Set keySet();

    public abstract Iterator keysIterator();

    public abstract Iterable keys();

    public abstract Iterable values();

    public abstract Iterator valuesIterator();

    public abstract Object _mthdefault(Object obj);

    public abstract Map filterKeys(Function1 function1);

    public abstract Map mapValues(Function1 function1);

    public abstract Map updated(Object obj, Object obj1);

    public abstract Map $plus(Tuple2 tuple2, Tuple2 tuple2_1, Seq seq);

    public abstract Map $plus$plus(GenTraversableOnce gentraversableonce);

    public abstract Map filterNot(Function1 function1);

    public abstract Seq toSeq();

    public abstract Buffer toBuffer();

    public abstract Combiner parCombiner();

    public abstract StringBuilder addString(StringBuilder stringbuilder, String s, String s1, String s2);

    public abstract String stringPrefix();

    public abstract String toString();

    // Unreferenced inner class scala/collection/MapLike$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractIterator
    {

        private Iterator iter()
        {
            return iter;
        }

        public boolean hasNext()
        {
            return iter().hasNext();
        }

        public Object next()
        {
            return ((Tuple2)iter().next())._1();
        }

        private final Iterator iter;

            public 
            {
                iter = iterator();
            }
    }


    // Unreferenced inner class scala/collection/MapLike$$anon$2

/* anonymous class */
    public class .anon._cls2 extends AbstractIterator
    {

        private Iterator iter()
        {
            return iter;
        }

        public boolean hasNext()
        {
            return iter().hasNext();
        }

        public Object next()
        {
            return ((Tuple2)iter().next())._2();
        }

        private final Iterator iter;

            public 
            {
                iter = iterator();
            }
    }


    // Unreferenced inner class scala/collection/MapLike$$anonfun$filterNot$1

/* anonymous class */
    public class .anonfun.filterNot._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Tuple2 kv)
        {
            if(BoxesRunTime.unboxToBoolean(p$1.apply(kv)))
                res$1.elem = ((Map)res$1.elem).$minus(kv._1());
        }

        public final volatile Object apply(Object v1)
        {
            apply((Tuple2)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ObjectRef res$1;
        private final Function1 p$1;

            public 
            {
                this.res$1 = res$1;
                this.p$1 = p$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/MapLike$$anonfun$addString$1

/* anonymous class */
    public class .anonfun.addString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Tuple2 x0$1)
        {
            if(x0$1 != null)
                return (new StringBuilder()).append(StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd(x0$1._1()), " -> ")).append(x0$1._2()).toString();
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/MapLike$$anonfun$$plus$plus$1

/* anonymous class */
    public class .anonfun..plus.plus._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Map apply(Map x$4, Tuple2 x$5)
        {
            return x$4.$plus(x$5);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Map)v1, (Tuple2)v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
