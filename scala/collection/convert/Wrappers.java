// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Wrappers.scala

package scala.collection.convert;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import scala.Function1;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.None$;
import scala.Option;
import scala.Predef$;
import scala.Product;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.collection.AbstractIterable;
import scala.collection.AbstractIterator;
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
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableView;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.generic.Subtractable;
import scala.collection.mutable.AbstractBuffer;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;
import scala.runtime.Nothing$;
import scala.runtime.ScalaRunTime$;
import scala.util.hashing.package$;

// Referenced classes of package scala.collection.convert:
//            WrapAsScala$, WrapAsScala, WrapAsJava$, WrapAsJava

public interface Wrappers
{
    public class SeqWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "SeqWrapper";
        }

        public SeqWrapper apply(Seq underlying)
        {
            return $outer. new SeqWrapper(underlying);
        }

        public Option unapply(SeqWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.SeqWrapper();
        }

        private final Wrappers $outer;

        public SeqWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class SeqWrapper extends AbstractList
        implements IterableWrapperTrait, Product, Serializable
    {

        public int size()
        {
            return IterableWrapperTrait.class.size(this);
        }

        public IteratorWrapper iterator()
        {
            return IterableWrapperTrait.class.iterator(this);
        }

        public boolean isEmpty()
        {
            return IterableWrapperTrait.class.isEmpty(this);
        }

        public Seq underlying()
        {
            return underlying;
        }

        public Object get(int i)
        {
            return underlying().apply(i);
        }

        public SeqWrapper copy(Seq underlying)
        {
            return scala$collection$convert$Wrappers$SeqWrapper$$$outer(). new SeqWrapper(underlying);
        }

        public Seq copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "SeqWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof SeqWrapper;
        }

        public Wrappers scala$collection$convert$Wrappers$SeqWrapper$$$outer()
        {
            return $outer;
        }

        public Wrappers scala$collection$convert$Wrappers$IterableWrapperTrait$$$outer()
        {
            return scala$collection$convert$Wrappers$SeqWrapper$$$outer();
        }

        public volatile java.util.Iterator iterator()
        {
            return iterator();
        }

        public volatile Iterable underlying()
        {
            return underlying();
        }

        private final Seq underlying;
        public final Wrappers $outer;

        public SeqWrapper(Seq underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                IterableWrapperTrait.class..init.(this);
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class SetWrapper extends AbstractSet
    {

        public int size()
        {
            return scala$collection$convert$Wrappers$SetWrapper$$underlying.size();
        }

        public java.util.Iterator iterator()
        {
            return new java.util.Iterator() {

                private Iterator ui()
                {
                    return ui;
                }

                private Option prev()
                {
                    return prev;
                }

                private void prev_$eq(Option x$1)
                {
                    prev = x$1;
                }

                public boolean hasNext()
                {
                    return ui().hasNext();
                }

                public Object next()
                {
                    Object e = ui().next();
                    prev_$eq(new Some(e));
                    return e;
                }

                public void remove()
                {
                    Option option = prev();
                    if(option instanceof Some)
                    {
                        Some some = (Some)option;
                        Set set = $outer.underlying;
                        if(set instanceof scala.collection.mutable.Set)
                        {
                            scala.collection.mutable.Set set1 = (scala.collection.mutable.Set)set;
                            set1.remove(some.x());
                            prev_$eq(None$.MODULE$);
                            return;
                        } else
                        {
                            throw new UnsupportedOperationException("remove");
                        }
                    } else
                    {
                        throw new IllegalStateException("next must be called at least once before remove");
                    }
                }

                private final Iterator ui;
                private Option prev;
                private final SetWrapper $outer;

                public 
                {
                    if(SetWrapper.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = SetWrapper.this;
                        super();
                        ui = underlying.iterator();
                        prev = None$.MODULE$;
                        return;
                    }
                }
            }
;
        }

        public Wrappers scala$collection$convert$Wrappers$SetWrapper$$$outer()
        {
            return $outer;
        }

        public final Set scala$collection$convert$Wrappers$SetWrapper$$underlying;
        public final Wrappers $outer;

        public SetWrapper(Set underlying)
        {
            scala$collection$convert$Wrappers$SetWrapper$$underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class MapWrapper extends AbstractMap
    {

        public int size()
        {
            return scala$collection$convert$Wrappers$MapWrapper$$underlying.size();
        }

        public Object get(Object key)
        {
            Option option = scala$collection$convert$Wrappers$MapWrapper$$underlying.get(key);
            None$.MODULE$;
            if(None$.MODULE$ != null) goto _L2; else goto _L1
_L1:
            JVM INSTR pop ;
            if(option == null) goto _L4; else goto _L3
_L2:
            option;
            equals();
            JVM INSTR ifeq 41;
               goto _L4 _L3
_L4:
            Object obj = null;
              goto _L5
_L3:
            if(!(option instanceof Some)) goto _L7; else goto _L6
_L6:
            Some some = (Some)option;
            obj = some.x();
_L5:
            obj;
              goto _L8
_L7:
            throw new MatchError(option);
            JVM INSTR pop ;
            null;
_L8:
            return;
        }

        public java.util.Set entrySet()
        {
            return new AbstractSet() {

                public int size()
                {
                    return $outer.size();
                }

                public java.util.Iterator iterator()
                {
                    return new java.util.Iterator() {

                        private Iterator ui()
                        {
                            return ui;
                        }

                        private Option prev()
                        {
                            return prev;
                        }

                        private void prev_$eq(Option x$1)
                        {
                            prev = x$1;
                        }

                        public boolean hasNext()
                        {
                            return ui().hasNext();
                        }

                        public java.util.Map.Entry next()
                        {
                            Tuple2 tuple2_1 = (Tuple2)ui().next();
                            if(tuple2_1 != null)
                            {
                                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                                Object k = tuple2._1();
                                Object v = tuple2._2();
                                prev_$eq(new Some(k));
                                return new java.util.Map.Entry(k, v) {

                                    public Object getKey()
                                    {
                                        return k$1;
                                    }

                                    public Object getValue()
                                    {
                                        return v$1;
                                    }

                                    public Object setValue(Object v1)
                                    {
                                        return $outer.outer().outer().put(k$1, v1);
                                    }

                                    public int hashCode()
                                    {
                                        return package$.MODULE$.byteswap32(k$1.hashCode()) + (package$.MODULE$.byteswap32(v$1.hashCode()) << 16);
                                    }

                                    public boolean equals(Object other)
                                    {
                                        boolean flag;
                                        if(other instanceof java.util.Map.Entry)
                                        {
                                            java.util.Map.Entry entry = (java.util.Map.Entry)other;
                                            Object obj1 = entry.getKey();
                                            Object obj = k$1;
                                            if(k$1 != obj1 ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, obj1) : obj.equals(obj1) : false : true)
                                            {
                                                Object obj3 = entry.getValue();
                                                Object obj2 = v$1;
                                                if(v$1 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj2, obj3) : obj2.equals(obj3) : false : true)
                                                {
                                                    flag = true;
                                                    break MISSING_BLOCK_LABEL_186;
                                                }
                                            }
                                            flag = false;
                                        } else
                                        {
                                            flag = false;
                                        }
                                        return flag;
                                    }

                                    private final .anon._cls5 $outer;
                                    private final Object k$1;
                                    private final Object v$1;

                            public 
                            {
                                if(.anon._cls5.this == null)
                                {
                                    throw new NullPointerException();
                                } else
                                {
                                    this.$outer = .anon._cls5.this;
                                    this.k$1 = k$1;
                                    this.v$1 = v$1;
                                    super();
                                    return;
                                }
                            }
                                }
;
                            } else
                            {
                                throw new MatchError(tuple2_1);
                            }
                        }

                        public void remove()
                        {
                            Option option = prev();
                            if(option instanceof Some)
                            {
                                Some some = (Some)option;
                                Map map = $outer.outer().underlying;
                                if(map instanceof scala.collection.mutable.Map)
                                {
                                    scala.collection.mutable.Map map1 = (scala.collection.mutable.Map)map;
                                    map1.remove(some.x());
                                    prev_$eq(None$.MODULE$);
                                    return;
                                } else
                                {
                                    throw new UnsupportedOperationException("remove");
                                }
                            } else
                            {
                                throw new IllegalStateException("next must be called at least once before remove");
                            }
                        }

                        public .anon._cls1 scala$collection$convert$Wrappers$MapWrapper$$anon$$anon$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Object next()
                        {
                            return next();
                        }

                        private final Iterator ui;
                        private Option prev;
                        private final .anon._cls1 $outer;

                        public 
                        {
                            if(.anon._cls1.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anon._cls1.this;
                                super();
                                ui = outer().underlying.iterator();
                                prev = None$.MODULE$;
                                return;
                            }
                        }
                    }
;
                }

                public MapWrapper scala$collection$convert$Wrappers$MapWrapper$$anon$$$outer()
                {
                    return $outer;
                }

                private final MapWrapper $outer;

                public 
                {
                    if(MapWrapper.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = MapWrapper.this;
                        super();
                        return;
                    }
                }
            }
;
        }

        public Wrappers scala$collection$convert$Wrappers$MapWrapper$$$outer()
        {
            return $outer;
        }

        public final Map scala$collection$convert$Wrappers$MapWrapper$$underlying;
        public final Wrappers $outer;

        public MapWrapper(Map underlying)
        {
            scala$collection$convert$Wrappers$MapWrapper$$underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JSetWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "JSetWrapper";
        }

        public JSetWrapper apply(java.util.Set underlying)
        {
            return $outer. new JSetWrapper(underlying);
        }

        public Option unapply(JSetWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JSetWrapper();
        }

        private final Wrappers $outer;

        public JSetWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JMapWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "JMapWrapper";
        }

        public JMapWrapper apply(java.util.Map underlying)
        {
            return $outer. new JMapWrapper(underlying);
        }

        public Option unapply(JMapWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JMapWrapper();
        }

        private final Wrappers $outer;

        public JMapWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JSetWrapper extends scala.collection.mutable.AbstractSet
        implements Product, Serializable
    {

        public java.util.Set underlying()
        {
            return underlying;
        }

        public int size()
        {
            return underlying().size();
        }

        public Iterator iterator()
        {
            return WrapAsScala$.MODULE$.asScalaIterator(underlying().iterator());
        }

        public boolean contains(Object elem)
        {
            return underlying().contains(elem);
        }

        public JSetWrapper $plus$eq(Object elem)
        {
            underlying().add(elem);
            return this;
        }

        public JSetWrapper $minus$eq(Object elem)
        {
            underlying().remove(elem);
            return this;
        }

        public boolean add(Object elem)
        {
            return underlying().add(elem);
        }

        public boolean remove(Object elem)
        {
            return underlying().remove(elem);
        }

        public void clear()
        {
            underlying().clear();
        }

        public JSetWrapper empty()
        {
            return scala$collection$convert$Wrappers$JSetWrapper$$$outer(). new JSetWrapper(new HashSet());
        }

        public JSetWrapper clone()
        {
            return scala$collection$convert$Wrappers$JSetWrapper$$$outer(). new JSetWrapper(new LinkedHashSet(underlying()));
        }

        public JSetWrapper copy(java.util.Set underlying)
        {
            return scala$collection$convert$Wrappers$JSetWrapper$$$outer(). new JSetWrapper(underlying);
        }

        public java.util.Set copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JSetWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public Wrappers scala$collection$convert$Wrappers$JSetWrapper$$$outer()
        {
            return $outer;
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

        public volatile Subtractable $minus$minus(GenTraversableOnce xs)
        {
            return $minus$minus(xs);
        }

        public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
        {
            return $minus(elem1, elem2, elems);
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

        public volatile Set $plus$plus(GenTraversableOnce elems)
        {
            return $plus$plus(elems);
        }

        public volatile Set $plus(Object elem1, Object elem2, Seq elems)
        {
            return $plus(elem1, elem2, elems);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus(elem);
        }

        public volatile Set $plus(Object elem)
        {
            return $plus(elem);
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Set seq()
        {
            return seq();
        }

        public volatile Object clone()
        {
            return clone();
        }

        public volatile scala.collection.mutable.Set clone()
        {
            return clone();
        }

        public volatile Set empty()
        {
            return empty();
        }

        public volatile GenSet empty()
        {
            return empty();
        }

        public volatile Shrinkable $minus$eq(Object elem)
        {
            return $minus$eq(elem);
        }

        public volatile scala.collection.mutable.SetLike $minus$eq(Object elem)
        {
            return $minus$eq(elem);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile scala.collection.mutable.SetLike $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        private final java.util.Set underlying;
        public final Wrappers $outer;

        public JSetWrapper(java.util.Set underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class JMapWrapper extends scala.collection.mutable.AbstractMap
        implements JMapWrapperLike, Product, Serializable
    {

        public int size()
        {
            return JMapWrapperLike.class.size(this);
        }

        public Option get(Object k)
        {
            return JMapWrapperLike.class.get(this, k);
        }

        public JMapWrapperLike $plus$eq(Tuple2 kv)
        {
            return JMapWrapperLike.class..plus.eq(this, kv);
        }

        public JMapWrapperLike $minus$eq(Object key)
        {
            return JMapWrapperLike.class..minus.eq(this, key);
        }

        public Option put(Object k, Object v)
        {
            return JMapWrapperLike.class.put(this, k, v);
        }

        public void update(Object k, Object v)
        {
            JMapWrapperLike.class.update(this, k, v);
        }

        public Option remove(Object k)
        {
            return JMapWrapperLike.class.remove(this, k);
        }

        public Iterator iterator()
        {
            return JMapWrapperLike.class.iterator(this);
        }

        public void clear()
        {
            JMapWrapperLike.class.clear(this);
        }

        public java.util.Map underlying()
        {
            return underlying;
        }

        public JMapWrapper empty()
        {
            return scala$collection$convert$Wrappers$JMapWrapper$$$outer(). new JMapWrapper(new HashMap());
        }

        public JMapWrapper copy(java.util.Map underlying)
        {
            return scala$collection$convert$Wrappers$JMapWrapper$$$outer(). new JMapWrapper(underlying);
        }

        public java.util.Map copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JMapWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public Wrappers scala$collection$convert$Wrappers$JMapWrapper$$$outer()
        {
            return $outer;
        }

        public Wrappers scala$collection$convert$Wrappers$JMapWrapperLike$$$outer()
        {
            return scala$collection$convert$Wrappers$JMapWrapper$$$outer();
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
            return eq(elem);
        }

        public volatile scala.collection.mutable.MapLike $minus$eq(Object key)
        {
            return eq(key);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return eq((Tuple2)elem);
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return eq((Tuple2)elem);
        }

        public volatile scala.collection.mutable.MapLike $plus$eq(Tuple2 kv)
        {
            return eq(kv);
        }

        public volatile Map empty()
        {
            return empty();
        }

        public volatile scala.collection.mutable.Map empty()
        {
            return empty();
        }

        private final java.util.Map underlying;
        public final Wrappers $outer;

        public JMapWrapper(java.util.Map underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                JMapWrapperLike.class..init.(this);
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class JListWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "JListWrapper";
        }

        public JListWrapper apply(List underlying)
        {
            return $outer. new JListWrapper(underlying);
        }

        public Option unapply(JListWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JListWrapper();
        }

        private final Wrappers $outer;

        public JListWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JListWrapper extends AbstractBuffer
        implements Product, Serializable
    {

        public List underlying()
        {
            return underlying;
        }

        public int length()
        {
            return underlying().size();
        }

        public boolean isEmpty()
        {
            return underlying().isEmpty();
        }

        public Iterator iterator()
        {
            return WrapAsScala$.MODULE$.asScalaIterator(underlying().iterator());
        }

        public Object apply(int i)
        {
            return underlying().get(i);
        }

        public void update(int i, Object elem)
        {
            underlying().set(i, elem);
        }

        public JListWrapper $plus$eq$colon(Object elem)
        {
            underlying().subList(0, 0).add(elem);
            return this;
        }

        public JListWrapper $plus$eq(Object elem)
        {
            underlying().add(elem);
            return this;
        }

        public void insertAll(int i, Traversable elems)
        {
            List ins = underlying().subList(0, i);
            elems.seq().foreach(new Serializable(ins) {

                public final boolean apply(Object x$1)
                {
                    return ins$1.add(x$1);
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply(v1));
                }

                public static final long serialVersionUID = 0L;
                private final List ins$1;

                public 
                {
                    this.ins$1 = ins$1;
                    super();
                }
            }
);
        }

        public Object remove(int i)
        {
            return underlying().remove(i);
        }

        public void clear()
        {
            underlying().clear();
        }

        public JListWrapper result()
        {
            return this;
        }

        public JListWrapper clone()
        {
            return scala$collection$convert$Wrappers$JListWrapper$$$outer(). new JListWrapper(new ArrayList(underlying()));
        }

        public JListWrapper copy(List underlying)
        {
            return scala$collection$convert$Wrappers$JListWrapper$$$outer(). new JListWrapper(underlying);
        }

        public List copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JListWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public Wrappers scala$collection$convert$Wrappers$JListWrapper$$$outer()
        {
            return $outer;
        }

        public volatile Object clone()
        {
            return clone();
        }

        public volatile Buffer clone()
        {
            return clone();
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Buffer $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Buffer $plus$eq$colon(Object elem)
        {
            return $plus$eq$colon(elem);
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final List underlying;
        public final Wrappers $outer;

        public JListWrapper(List underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class IteratorWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "IteratorWrapper";
        }

        public IteratorWrapper apply(Iterator underlying)
        {
            return $outer. new IteratorWrapper(underlying);
        }

        public Option unapply(IteratorWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.IteratorWrapper();
        }

        private final Wrappers $outer;

        public IteratorWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class IterableWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "IterableWrapper";
        }

        public IterableWrapper apply(Iterable underlying)
        {
            return $outer. new IterableWrapper(underlying);
        }

        public Option unapply(IterableWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.IterableWrapper();
        }

        private final Wrappers $outer;

        public IterableWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class IteratorWrapper
        implements java.util.Iterator, Enumeration, Product, Serializable
    {

        public Iterator underlying()
        {
            return underlying;
        }

        public boolean hasNext()
        {
            return underlying().hasNext();
        }

        public Object next()
        {
            return underlying().next();
        }

        public boolean hasMoreElements()
        {
            return underlying().hasNext();
        }

        public Object nextElement()
        {
            return underlying().next();
        }

        public Nothing$ remove()
        {
            throw new UnsupportedOperationException();
        }

        public IteratorWrapper copy(Iterator underlying)
        {
            return scala$collection$convert$Wrappers$IteratorWrapper$$$outer(). new IteratorWrapper(underlying);
        }

        public Iterator copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "IteratorWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof IteratorWrapper;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public String toString()
        {
            return ScalaRunTime$.MODULE$._toString(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof IteratorWrapper) && ((IteratorWrapper)x$1).scala$collection$convert$Wrappers$IteratorWrapper$$$outer() == scala$collection$convert$Wrappers$IteratorWrapper$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Iterator iterator;
            IteratorWrapper iteratorwrapper;
            Iterator iterator1;
            iteratorwrapper = (IteratorWrapper)x$1;
            iterator1 = underlying();
            iterator1;
            iterator1;
            iterator = iteratorwrapper.underlying();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(iterator == null) goto _L8; else goto _L7
_L6:
            iterator;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!iteratorwrapper.canEqual(this)) goto _L7; else goto _L9
_L9:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L10
_L4:
            false;
_L10:
            return;
        }

        public Wrappers scala$collection$convert$Wrappers$IteratorWrapper$$$outer()
        {
            return $outer;
        }

        public volatile void remove()
        {
            throw remove();
        }

        private final Iterator underlying;
        public final Wrappers $outer;

        public IteratorWrapper(Iterator underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class IterableWrapper extends AbstractCollection
        implements IterableWrapperTrait, Product, Serializable
    {

        public int size()
        {
            return IterableWrapperTrait.class.size(this);
        }

        public IteratorWrapper iterator()
        {
            return IterableWrapperTrait.class.iterator(this);
        }

        public boolean isEmpty()
        {
            return IterableWrapperTrait.class.isEmpty(this);
        }

        public Iterable underlying()
        {
            return underlying;
        }

        public IterableWrapper copy(Iterable underlying)
        {
            return scala$collection$convert$Wrappers$IterableWrapper$$$outer(). new IterableWrapper(underlying);
        }

        public Iterable copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "IterableWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof IterableWrapper;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof IterableWrapper) && ((IterableWrapper)x$1).scala$collection$convert$Wrappers$IterableWrapper$$$outer() == scala$collection$convert$Wrappers$IterableWrapper$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Iterable iterable;
            IterableWrapper iterablewrapper;
            Iterable iterable1;
            iterablewrapper = (IterableWrapper)x$1;
            iterable1 = underlying();
            iterable1;
            iterable1;
            iterable = iterablewrapper.underlying();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(iterable == null) goto _L8; else goto _L7
_L6:
            iterable;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!iterablewrapper.canEqual(this)) goto _L7; else goto _L9
_L9:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L10
_L4:
            false;
_L10:
            return;
        }

        public Wrappers scala$collection$convert$Wrappers$IterableWrapper$$$outer()
        {
            return $outer;
        }

        public Wrappers scala$collection$convert$Wrappers$IterableWrapperTrait$$$outer()
        {
            return scala$collection$convert$Wrappers$IterableWrapper$$$outer();
        }

        public volatile java.util.Iterator iterator()
        {
            return iterator();
        }

        private final Iterable underlying;
        public final Wrappers $outer;

        public IterableWrapper(Iterable underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                IterableWrapperTrait.class..init.(this);
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public interface JMapWrapperLike
        extends scala.collection.mutable.Map
    {

        public abstract java.util.Map underlying();

        public abstract int size();

        public abstract Option get(Object obj);

        public abstract JMapWrapperLike $plus$eq(Tuple2 tuple2);

        public abstract JMapWrapperLike $minus$eq(Object obj);

        public abstract Option put(Object obj, Object obj1);

        public abstract void update(Object obj, Object obj1);

        public abstract Option remove(Object obj);

        public abstract Iterator iterator();

        public abstract void clear();

        public abstract scala.collection.mutable.Map empty();

        public abstract Wrappers scala$collection$convert$Wrappers$JMapWrapperLike$$$outer();

        // Unreferenced inner class scala/collection/convert/Wrappers$JMapWrapperLike$$anon$2

/* anonymous class */
        public class .anon._cls2 extends AbstractIterator
        {

            private java.util.Iterator ui()
            {
                return ui;
            }

            public boolean hasNext()
            {
                return ui().hasNext();
            }

            public Tuple2 next()
            {
                java.util.Map.Entry e = (java.util.Map.Entry)ui().next();
                return new Tuple2(e.getKey(), e.getValue());
            }

            public volatile Object next()
            {
                return next();
            }

            private final java.util.Iterator ui;

                public 
                {
                    ui = underlying().entrySet().iterator();
                }
        }

    }

    public class JIteratorWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "JIteratorWrapper";
        }

        public JIteratorWrapper apply(java.util.Iterator underlying)
        {
            return $outer. new JIteratorWrapper(underlying);
        }

        public Option unapply(JIteratorWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JIteratorWrapper();
        }

        private final Wrappers $outer;

        public JIteratorWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JIterableWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "JIterableWrapper";
        }

        public JIterableWrapper apply(Iterable underlying)
        {
            return $outer. new JIterableWrapper(underlying);
        }

        public Option unapply(JIterableWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JIterableWrapper();
        }

        private final Wrappers $outer;

        public JIterableWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JIteratorWrapper extends AbstractIterator
        implements Product, Serializable
    {

        public java.util.Iterator underlying()
        {
            return underlying;
        }

        public boolean hasNext()
        {
            return underlying().hasNext();
        }

        public Object next()
        {
            return underlying().next();
        }

        public JIteratorWrapper copy(java.util.Iterator underlying)
        {
            return scala$collection$convert$Wrappers$JIteratorWrapper$$$outer(). new JIteratorWrapper(underlying);
        }

        public java.util.Iterator copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JIteratorWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof JIteratorWrapper;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof JIteratorWrapper) && ((JIteratorWrapper)x$1).scala$collection$convert$Wrappers$JIteratorWrapper$$$outer() == scala$collection$convert$Wrappers$JIteratorWrapper$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            java.util.Iterator iterator;
            JIteratorWrapper jiteratorwrapper;
            java.util.Iterator iterator1;
            jiteratorwrapper = (JIteratorWrapper)x$1;
            iterator1 = underlying();
            iterator1;
            iterator1;
            iterator = jiteratorwrapper.underlying();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(iterator == null) goto _L8; else goto _L7
_L6:
            iterator;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!jiteratorwrapper.canEqual(this)) goto _L7; else goto _L9
_L9:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L10
_L4:
            false;
_L10:
            return;
        }

        public Wrappers scala$collection$convert$Wrappers$JIteratorWrapper$$$outer()
        {
            return $outer;
        }

        private final java.util.Iterator underlying;
        public final Wrappers $outer;

        public JIteratorWrapper(java.util.Iterator underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class JIterableWrapper extends AbstractIterable
        implements Product, Serializable
    {

        public Iterable underlying()
        {
            return underlying;
        }

        public Iterator iterator()
        {
            return WrapAsScala$.MODULE$.asScalaIterator(underlying().iterator());
        }

        public ArrayBuffer newBuilder()
        {
            return new ArrayBuffer();
        }

        public JIterableWrapper copy(Iterable underlying)
        {
            return scala$collection$convert$Wrappers$JIterableWrapper$$$outer(). new JIterableWrapper(underlying);
        }

        public Iterable copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JIterableWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof JIterableWrapper) && ((JIterableWrapper)x$1).scala$collection$convert$Wrappers$JIterableWrapper$$$outer() == scala$collection$convert$Wrappers$JIterableWrapper$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Iterable iterable;
            JIterableWrapper jiterablewrapper;
            Iterable iterable1;
            jiterablewrapper = (JIterableWrapper)x$1;
            iterable1 = underlying();
            iterable1;
            iterable1;
            iterable = jiterablewrapper.underlying();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(iterable == null) goto _L8; else goto _L7
_L6:
            iterable;
            equals();
            JVM INSTR ifeq 87;
               goto _L8 _L7
_L8:
            if(!jiterablewrapper.canEqual(this)) goto _L7; else goto _L9
_L9:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L10
_L4:
            false;
_L10:
            return;
        }

        public Wrappers scala$collection$convert$Wrappers$JIterableWrapper$$$outer()
        {
            return $outer;
        }

        private final Iterable underlying;
        public final Wrappers $outer;

        public JIterableWrapper(Iterable underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class MutableSeqWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "MutableSeqWrapper";
        }

        public MutableSeqWrapper apply(scala.collection.mutable.Seq underlying)
        {
            return $outer. new MutableSeqWrapper(underlying);
        }

        public Option unapply(MutableSeqWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.MutableSeqWrapper();
        }

        private final Wrappers $outer;

        public MutableSeqWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class MutableSetWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "MutableSetWrapper";
        }

        public MutableSetWrapper apply(scala.collection.mutable.Set underlying)
        {
            return $outer. new MutableSetWrapper(underlying);
        }

        public Option unapply(MutableSetWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.MutableSetWrapper();
        }

        private final Wrappers $outer;

        public MutableSetWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class MutableMapWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "MutableMapWrapper";
        }

        public MutableMapWrapper apply(scala.collection.mutable.Map underlying)
        {
            return $outer. new MutableMapWrapper(underlying);
        }

        public Option unapply(MutableMapWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.MutableMapWrapper();
        }

        private final Wrappers $outer;

        public MutableMapWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class DictionaryWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "DictionaryWrapper";
        }

        public DictionaryWrapper apply(scala.collection.mutable.Map underlying)
        {
            return $outer. new DictionaryWrapper(underlying);
        }

        public Option unapply(DictionaryWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.DictionaryWrapper();
        }

        private final Wrappers $outer;

        public DictionaryWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class ToIteratorWrapper
    {

        public IteratorWrapper asJava()
        {
            return scala$collection$convert$Wrappers$ToIteratorWrapper$$$outer(). new IteratorWrapper(underlying);
        }

        public Wrappers scala$collection$convert$Wrappers$ToIteratorWrapper$$$outer()
        {
            return $outer;
        }

        private final Iterator underlying;
        public final Wrappers $outer;

        public ToIteratorWrapper(Iterator underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class MutableSeqWrapper extends AbstractList
        implements IterableWrapperTrait, Product, Serializable
    {

        public int size()
        {
            return IterableWrapperTrait.class.size(this);
        }

        public IteratorWrapper iterator()
        {
            return IterableWrapperTrait.class.iterator(this);
        }

        public boolean isEmpty()
        {
            return IterableWrapperTrait.class.isEmpty(this);
        }

        public scala.collection.mutable.Seq underlying()
        {
            return underlying;
        }

        public Object get(int i)
        {
            return underlying().apply(i);
        }

        public Object set(int i, Object elem)
        {
            Object p = underlying().apply(i);
            underlying().update(i, elem);
            return p;
        }

        public MutableSeqWrapper copy(scala.collection.mutable.Seq underlying)
        {
            return scala$collection$convert$Wrappers$MutableSeqWrapper$$$outer(). new MutableSeqWrapper(underlying);
        }

        public scala.collection.mutable.Seq copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "MutableSeqWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof MutableSeqWrapper;
        }

        public Wrappers scala$collection$convert$Wrappers$MutableSeqWrapper$$$outer()
        {
            return $outer;
        }

        public Wrappers scala$collection$convert$Wrappers$IterableWrapperTrait$$$outer()
        {
            return scala$collection$convert$Wrappers$MutableSeqWrapper$$$outer();
        }

        public volatile java.util.Iterator iterator()
        {
            return iterator();
        }

        public volatile Iterable underlying()
        {
            return underlying();
        }

        private final scala.collection.mutable.Seq underlying;
        public final Wrappers $outer;

        public MutableSeqWrapper(scala.collection.mutable.Seq underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                IterableWrapperTrait.class..init.(this);
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class MutableSetWrapper extends SetWrapper
        implements Product, Serializable
    {

        public scala.collection.mutable.Set underlying()
        {
            return underlying;
        }

        public boolean add(Object elem)
        {
            int sz = underlying().size();
            underlying().$plus$eq(elem);
            return sz < underlying().size();
        }

        public boolean remove(Object elem)
        {
            underlying().remove(elem);
              goto _L1
            JVM INSTR pop ;
            false;
_L1:
            return;
        }

        public void clear()
        {
            underlying().clear();
        }

        public MutableSetWrapper copy(scala.collection.mutable.Set underlying)
        {
            return scala$collection$convert$Wrappers$MutableSetWrapper$$$outer(). new MutableSetWrapper(underlying);
        }

        public scala.collection.mutable.Set copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "MutableSetWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof MutableSetWrapper;
        }

        public Wrappers scala$collection$convert$Wrappers$MutableSetWrapper$$$outer()
        {
            return $outer;
        }

        private final scala.collection.mutable.Set underlying;

        public MutableSetWrapper(scala.collection.mutable.Set underlying)
        {
            this.underlying = underlying;
            super(underlying);
            scala.Product.class.$init$(this);
        }
    }

    public class MutableMapWrapper extends MapWrapper
        implements Product, Serializable
    {

        public scala.collection.mutable.Map underlying()
        {
            return underlying;
        }

        public Object put(Object k, Object v)
        {
            Object obj;
            Option option;
            option = underlying().put(k, v);
            if(option instanceof Some)
            {
                Some some = (Some)option;
                obj = some.x();
                break MISSING_BLOCK_LABEL_63;
            }
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_52;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_66;
            break MISSING_BLOCK_LABEL_60;
            option;
            equals();
            JVM INSTR ifeq 66;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_60;
_L2:
            break MISSING_BLOCK_LABEL_66;
            obj = null;
            return obj;
            throw new MatchError(option);
        }

        public Object remove(Object k)
        {
            Option option = underlying().remove(k);
            None$.MODULE$;
            if(None$.MODULE$ != null) goto _L2; else goto _L1
_L1:
            JVM INSTR pop ;
            if(option == null) goto _L4; else goto _L3
_L2:
            option;
            equals();
            JVM INSTR ifeq 41;
               goto _L4 _L3
_L4:
            Object obj = null;
              goto _L5
_L3:
            if(!(option instanceof Some)) goto _L7; else goto _L6
_L6:
            Some some = (Some)option;
            obj = some.x();
_L5:
            obj;
              goto _L8
_L7:
            throw new MatchError(option);
            JVM INSTR pop ;
            null;
_L8:
            return;
        }

        public void clear()
        {
            underlying().clear();
        }

        public MutableMapWrapper copy(scala.collection.mutable.Map underlying)
        {
            return scala$collection$convert$Wrappers$MutableMapWrapper$$$outer(). new MutableMapWrapper(underlying);
        }

        public scala.collection.mutable.Map copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "MutableMapWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof MutableMapWrapper;
        }

        public Wrappers scala$collection$convert$Wrappers$MutableMapWrapper$$$outer()
        {
            return $outer;
        }

        private final scala.collection.mutable.Map underlying;

        public MutableMapWrapper(scala.collection.mutable.Map underlying)
        {
            this.underlying = underlying;
            super(underlying);
            scala.Product.class.$init$(this);
        }
    }

    public class DictionaryWrapper extends Dictionary
        implements Product, Serializable
    {

        public scala.collection.mutable.Map underlying()
        {
            return underlying;
        }

        public int size()
        {
            return underlying().size();
        }

        public boolean isEmpty()
        {
            return underlying().isEmpty();
        }

        public Enumeration keys()
        {
            return WrapAsJava$.MODULE$.asJavaEnumeration(underlying().keysIterator());
        }

        public Enumeration elements()
        {
            return WrapAsJava$.MODULE$.asJavaEnumeration(underlying().valuesIterator());
        }

        public Object get(Object key)
        {
            Option option = underlying().get(key);
            None$.MODULE$;
            if(None$.MODULE$ != null) goto _L2; else goto _L1
_L1:
            JVM INSTR pop ;
            if(option == null) goto _L4; else goto _L3
_L2:
            option;
            equals();
            JVM INSTR ifeq 41;
               goto _L4 _L3
_L4:
            Object obj = null;
              goto _L5
_L3:
            if(!(option instanceof Some)) goto _L7; else goto _L6
_L6:
            Some some = (Some)option;
            obj = some.x();
_L5:
            obj;
              goto _L8
_L7:
            throw new MatchError(option);
            JVM INSTR pop ;
            null;
_L8:
            return;
        }

        public Object put(Object key, Object value)
        {
            Object obj;
            Option option;
            option = underlying().put(key, value);
            if(option instanceof Some)
            {
                Some some = (Some)option;
                obj = some.x();
                break MISSING_BLOCK_LABEL_63;
            }
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_52;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_66;
            break MISSING_BLOCK_LABEL_60;
            option;
            equals();
            JVM INSTR ifeq 66;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_60;
_L2:
            break MISSING_BLOCK_LABEL_66;
            obj = null;
            return obj;
            throw new MatchError(option);
        }

        public Object remove(Object key)
        {
            Option option = underlying().remove(key);
            None$.MODULE$;
            if(None$.MODULE$ != null) goto _L2; else goto _L1
_L1:
            JVM INSTR pop ;
            if(option == null) goto _L4; else goto _L3
_L2:
            option;
            equals();
            JVM INSTR ifeq 41;
               goto _L4 _L3
_L4:
            Object obj = null;
              goto _L5
_L3:
            if(!(option instanceof Some)) goto _L7; else goto _L6
_L6:
            Some some = (Some)option;
            obj = some.x();
_L5:
            obj;
              goto _L8
_L7:
            throw new MatchError(option);
            JVM INSTR pop ;
            null;
_L8:
            return;
        }

        public DictionaryWrapper copy(scala.collection.mutable.Map underlying)
        {
            return scala$collection$convert$Wrappers$DictionaryWrapper$$$outer(). new DictionaryWrapper(underlying);
        }

        public scala.collection.mutable.Map copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "DictionaryWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof DictionaryWrapper;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public String toString()
        {
            return ScalaRunTime$.MODULE$._toString(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof DictionaryWrapper) && ((DictionaryWrapper)x$1).scala$collection$convert$Wrappers$DictionaryWrapper$$$outer() == scala$collection$convert$Wrappers$DictionaryWrapper$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            scala.collection.mutable.Map map;
            DictionaryWrapper dictionarywrapper;
            scala.collection.mutable.Map map1;
            dictionarywrapper = (DictionaryWrapper)x$1;
            map1 = underlying();
            map1;
            map1;
            map = dictionarywrapper.underlying();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(map == null) goto _L8; else goto _L7
_L6:
            map;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!dictionarywrapper.canEqual(this)) goto _L7; else goto _L9
_L9:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L10
_L4:
            false;
_L10:
            return;
        }

        public Wrappers scala$collection$convert$Wrappers$DictionaryWrapper$$$outer()
        {
            return $outer;
        }

        private final scala.collection.mutable.Map underlying;
        public final Wrappers $outer;

        public DictionaryWrapper(scala.collection.mutable.Map underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class JCollectionWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "JCollectionWrapper";
        }

        public JCollectionWrapper apply(Collection underlying)
        {
            return $outer. new JCollectionWrapper(underlying);
        }

        public Option unapply(JCollectionWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JCollectionWrapper();
        }

        private final Wrappers $outer;

        public JCollectionWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JDictionaryWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "JDictionaryWrapper";
        }

        public JDictionaryWrapper apply(Dictionary underlying)
        {
            return $outer. new JDictionaryWrapper(underlying);
        }

        public Option unapply(JDictionaryWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JDictionaryWrapper();
        }

        private final Wrappers $outer;

        public JDictionaryWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JPropertiesWrapper. extends AbstractFunction1
        implements Serializable
    {

        public final String toString()
        {
            return "JPropertiesWrapper";
        }

        public JPropertiesWrapper apply(Properties underlying)
        {
            return $outer. new JPropertiesWrapper(underlying);
        }

        public Option unapply(JPropertiesWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JPropertiesWrapper();
        }

        public volatile Object apply(Object v1)
        {
            return apply((Properties)v1);
        }

        private final Wrappers $outer;

        public JPropertiesWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JCollectionWrapper extends AbstractIterable
        implements Product, Serializable
    {

        public Collection underlying()
        {
            return underlying;
        }

        public Iterator iterator()
        {
            return WrapAsScala$.MODULE$.asScalaIterator(underlying().iterator());
        }

        public int size()
        {
            return underlying().size();
        }

        public boolean isEmpty()
        {
            return underlying().isEmpty();
        }

        public ArrayBuffer newBuilder()
        {
            return new ArrayBuffer();
        }

        public JCollectionWrapper copy(Collection underlying)
        {
            return scala$collection$convert$Wrappers$JCollectionWrapper$$$outer(). new JCollectionWrapper(underlying);
        }

        public Collection copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JCollectionWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof JCollectionWrapper) && ((JCollectionWrapper)x$1).scala$collection$convert$Wrappers$JCollectionWrapper$$$outer() == scala$collection$convert$Wrappers$JCollectionWrapper$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Collection collection;
            JCollectionWrapper jcollectionwrapper;
            Collection collection1;
            jcollectionwrapper = (JCollectionWrapper)x$1;
            collection1 = underlying();
            collection1;
            collection1;
            collection = jcollectionwrapper.underlying();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(collection == null) goto _L8; else goto _L7
_L6:
            collection;
            equals();
            JVM INSTR ifeq 87;
               goto _L8 _L7
_L8:
            if(!jcollectionwrapper.canEqual(this)) goto _L7; else goto _L9
_L9:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L10
_L4:
            false;
_L10:
            return;
        }

        public Wrappers scala$collection$convert$Wrappers$JCollectionWrapper$$$outer()
        {
            return $outer;
        }

        private final Collection underlying;
        public final Wrappers $outer;

        public JCollectionWrapper(Collection underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class JDictionaryWrapper extends scala.collection.mutable.AbstractMap
        implements Product, Serializable
    {

        public Dictionary underlying()
        {
            return underlying;
        }

        public int size()
        {
            return underlying().size();
        }

        public Option get(Object k)
        {
            Object v = underlying().get(k);
            return ((Option) (v != null ? new Some(v) : None$.MODULE$));
        }

        public JDictionaryWrapper $plus$eq(Tuple2 kv)
        {
            underlying().put(kv._1(), kv._2());
            return this;
        }

        public JDictionaryWrapper $minus$eq(Object key)
        {
            underlying().remove(key);
            return this;
        }

        public Option put(Object k, Object v)
        {
            Object r = underlying().put(k, v);
            return ((Option) (r != null ? new Some(r) : None$.MODULE$));
        }

        public void update(Object k, Object v)
        {
            underlying().put(k, v);
        }

        public Option remove(Object k)
        {
            Object r = underlying().remove(k);
            return ((Option) (r != null ? new Some(r) : None$.MODULE$));
        }

        public Iterator iterator()
        {
            return WrapAsScala$.MODULE$.enumerationAsScalaIterator(underlying().keys()).map(new Serializable() {

                public final Tuple2 apply(Object k)
                {
                    return new Tuple2(k, $outer.underlying().get(k));
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(v1);
                }

                public static final long serialVersionUID = 0L;
                private final JDictionaryWrapper $outer;

                public 
                {
                    if(JDictionaryWrapper.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = JDictionaryWrapper.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void clear()
        {
            WrapAsScala$.MODULE$.dictionaryAsScalaMap(underlying()).clear();
        }

        public JDictionaryWrapper copy(Dictionary underlying)
        {
            return scala$collection$convert$Wrappers$JDictionaryWrapper$$$outer(). new JDictionaryWrapper(underlying);
        }

        public Dictionary copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JDictionaryWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public Wrappers scala$collection$convert$Wrappers$JDictionaryWrapper$$$outer()
        {
            return $outer;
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

        private final Dictionary underlying;
        public final Wrappers $outer;

        public JDictionaryWrapper(Dictionary underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class JPropertiesWrapper extends scala.collection.mutable.AbstractMap
        implements Product, Serializable
    {

        public Properties underlying()
        {
            return underlying;
        }

        public int size()
        {
            return underlying().size();
        }

        public Option get(String k)
        {
            Object v = underlying().get(k);
            return ((Option) (v != null ? new Some((String)v) : None$.MODULE$));
        }

        public JPropertiesWrapper $plus$eq(Tuple2 kv)
        {
            underlying().put(kv._1(), kv._2());
            return this;
        }

        public JPropertiesWrapper $minus$eq(String key)
        {
            underlying().remove(key);
            return this;
        }

        public Option put(String k, String v)
        {
            Object r = underlying().put(k, v);
            return ((Option) (r != null ? new Some((String)r) : None$.MODULE$));
        }

        public void update(String k, String v)
        {
            underlying().put(k, v);
        }

        public Option remove(String k)
        {
            Object r = underlying().remove(k);
            return ((Option) (r != null ? new Some((String)r) : None$.MODULE$));
        }

        public Iterator iterator()
        {
            return new AbstractIterator() {

                private java.util.Iterator ui()
                {
                    return ui;
                }

                public boolean hasNext()
                {
                    return ui().hasNext();
                }

                public Tuple2 next()
                {
                    java.util.Map.Entry e = (java.util.Map.Entry)ui().next();
                    return new Tuple2((String)e.getKey(), (String)e.getValue());
                }

                public volatile Object next()
                {
                    return next();
                }

                private final java.util.Iterator ui;

                public 
                {
                    ui = underlying().entrySet().iterator();
                }
            }
;
        }

        public void clear()
        {
            underlying().clear();
        }

        public JPropertiesWrapper empty()
        {
            return scala$collection$convert$Wrappers$JPropertiesWrapper$$$outer(). new JPropertiesWrapper(new Properties());
        }

        public String getProperty(String key)
        {
            return underlying().getProperty(key);
        }

        public String getProperty(String key, String defaultValue)
        {
            return underlying().getProperty(key, defaultValue);
        }

        public Object setProperty(String key, String value)
        {
            return underlying().setProperty(key, value);
        }

        public JPropertiesWrapper copy(Properties underlying)
        {
            return scala$collection$convert$Wrappers$JPropertiesWrapper$$$outer(). new JPropertiesWrapper(underlying);
        }

        public Properties copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JPropertiesWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public Wrappers scala$collection$convert$Wrappers$JPropertiesWrapper$$$outer()
        {
            return $outer;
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

        public volatile Map empty()
        {
            return empty();
        }

        public volatile scala.collection.mutable.Map empty()
        {
            return empty();
        }

        public volatile Option remove(Object key)
        {
            return remove((String)key);
        }

        public volatile void update(Object key, Object value)
        {
            update((String)key, (String)value);
        }

        public volatile Option put(Object key, Object value)
        {
            return put((String)key, (String)value);
        }

        public volatile Shrinkable $minus$eq(Object elem)
        {
            return $minus$eq((String)elem);
        }

        public volatile scala.collection.mutable.MapLike $minus$eq(Object key)
        {
            return $minus$eq((String)key);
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

        public volatile Option get(Object key)
        {
            return get((String)key);
        }

        private final Properties underlying;
        public final Wrappers $outer;

        public JPropertiesWrapper(Properties underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class JEnumerationWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "JEnumerationWrapper";
        }

        public JEnumerationWrapper apply(Enumeration underlying)
        {
            return $outer. new JEnumerationWrapper(underlying);
        }

        public Option unapply(JEnumerationWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JEnumerationWrapper();
        }

        private final Wrappers $outer;

        public JEnumerationWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JEnumerationWrapper extends AbstractIterator
        implements Product, Serializable
    {

        public Enumeration underlying()
        {
            return underlying;
        }

        public boolean hasNext()
        {
            return underlying().hasMoreElements();
        }

        public Object next()
        {
            return underlying().nextElement();
        }

        public JEnumerationWrapper copy(Enumeration underlying)
        {
            return scala$collection$convert$Wrappers$JEnumerationWrapper$$$outer(). new JEnumerationWrapper(underlying);
        }

        public Enumeration copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JEnumerationWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof JEnumerationWrapper;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof JEnumerationWrapper) && ((JEnumerationWrapper)x$1).scala$collection$convert$Wrappers$JEnumerationWrapper$$$outer() == scala$collection$convert$Wrappers$JEnumerationWrapper$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Enumeration enumeration;
            JEnumerationWrapper jenumerationwrapper;
            Enumeration enumeration1;
            jenumerationwrapper = (JEnumerationWrapper)x$1;
            enumeration1 = underlying();
            enumeration1;
            enumeration1;
            enumeration = jenumerationwrapper.underlying();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(enumeration == null) goto _L8; else goto _L7
_L6:
            enumeration;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!jenumerationwrapper.canEqual(this)) goto _L7; else goto _L9
_L9:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L10
_L4:
            false;
_L10:
            return;
        }

        public Wrappers scala$collection$convert$Wrappers$JEnumerationWrapper$$$outer()
        {
            return $outer;
        }

        private final Enumeration underlying;
        public final Wrappers $outer;

        public JEnumerationWrapper(Enumeration underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class MutableBufferWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "MutableBufferWrapper";
        }

        public MutableBufferWrapper apply(Buffer underlying)
        {
            return $outer. new MutableBufferWrapper(underlying);
        }

        public Option unapply(MutableBufferWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.MutableBufferWrapper();
        }

        private final Wrappers $outer;

        public MutableBufferWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public interface IterableWrapperTrait
    {

        public abstract Iterable underlying();

        public abstract int size();

        public abstract IteratorWrapper iterator();

        public abstract boolean isEmpty();

        public abstract Wrappers scala$collection$convert$Wrappers$IterableWrapperTrait$$$outer();
    }

    public class MutableBufferWrapper extends AbstractList
        implements IterableWrapperTrait, Product, Serializable
    {

        public int size()
        {
            return IterableWrapperTrait.class.size(this);
        }

        public IteratorWrapper iterator()
        {
            return IterableWrapperTrait.class.iterator(this);
        }

        public boolean isEmpty()
        {
            return IterableWrapperTrait.class.isEmpty(this);
        }

        public Buffer underlying()
        {
            return underlying;
        }

        public Object get(int i)
        {
            return underlying().apply(i);
        }

        public Object set(int i, Object elem)
        {
            Object p = underlying().apply(i);
            underlying().update(i, elem);
            return p;
        }

        public boolean add(Object elem)
        {
            underlying().append(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                elem
            }))));
            return true;
        }

        public Object remove(int i)
        {
            return underlying().remove(i);
        }

        public MutableBufferWrapper copy(Buffer underlying)
        {
            return scala$collection$convert$Wrappers$MutableBufferWrapper$$$outer(). new MutableBufferWrapper(underlying);
        }

        public Buffer copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "MutableBufferWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof MutableBufferWrapper;
        }

        public Wrappers scala$collection$convert$Wrappers$MutableBufferWrapper$$$outer()
        {
            return $outer;
        }

        public Wrappers scala$collection$convert$Wrappers$IterableWrapperTrait$$$outer()
        {
            return scala$collection$convert$Wrappers$MutableBufferWrapper$$$outer();
        }

        public volatile java.util.Iterator iterator()
        {
            return iterator();
        }

        public volatile Iterable underlying()
        {
            return underlying();
        }

        private final Buffer underlying;
        public final Wrappers $outer;

        public MutableBufferWrapper(Buffer underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                IterableWrapperTrait.class..init.(this);
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class ConcurrentMapWrapper extends MutableMapWrapper
        implements ConcurrentMap
    {

        public scala.collection.concurrent.Map underlying()
        {
            return (scala.collection.concurrent.Map)super.underlying();
        }

        public Object putIfAbsent(Object k, Object v)
        {
            Object obj;
            Option option;
            option = underlying().putIfAbsent(k, v);
            if(option instanceof Some)
            {
                Some some = (Some)option;
                obj = some.x();
                break MISSING_BLOCK_LABEL_63;
            }
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_52;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_66;
            break MISSING_BLOCK_LABEL_60;
            option;
            equals();
            JVM INSTR ifeq 66;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_60;
_L2:
            break MISSING_BLOCK_LABEL_66;
            obj = null;
            return obj;
            throw new MatchError(option);
        }

        public boolean remove(Object k, Object v)
        {
            underlying().remove(k, v);
              goto _L1
            JVM INSTR pop ;
            false;
_L1:
            return;
        }

        public Object replace(Object k, Object v)
        {
            Object obj;
            Option option;
            option = underlying().replace(k, v);
            if(option instanceof Some)
            {
                Some some = (Some)option;
                obj = some.x();
                break MISSING_BLOCK_LABEL_63;
            }
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_52;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_66;
            break MISSING_BLOCK_LABEL_60;
            option;
            equals();
            JVM INSTR ifeq 66;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_60;
_L2:
            break MISSING_BLOCK_LABEL_66;
            obj = null;
            return obj;
            throw new MatchError(option);
        }

        public boolean replace(Object k, Object oldval, Object newval)
        {
            return underlying().replace(k, oldval, newval);
        }

        public Wrappers scala$collection$convert$Wrappers$ConcurrentMapWrapper$$$outer()
        {
            return $outer;
        }

        public volatile scala.collection.mutable.Map underlying()
        {
            return underlying();
        }

        public ConcurrentMapWrapper(scala.collection.concurrent.Map underlying)
        {
            super(underlying);
        }
    }

    public class JConcurrentMapWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "JConcurrentMapWrapper";
        }

        public JConcurrentMapWrapper apply(ConcurrentMap underlying)
        {
            return $outer. new JConcurrentMapWrapper(underlying);
        }

        public Option unapply(JConcurrentMapWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JConcurrentMapWrapper();
        }

        private final Wrappers $outer;

        public JConcurrentMapWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JConcurrentMapWrapper extends scala.collection.mutable.AbstractMap
        implements JMapWrapperLike, scala.collection.concurrent.Map, Product, Serializable
    {

        public int size()
        {
            return JMapWrapperLike.class.size(this);
        }

        public JMapWrapperLike $plus$eq(Tuple2 kv)
        {
            return JMapWrapperLike.class..plus.eq(this, kv);
        }

        public JMapWrapperLike $minus$eq(Object key)
        {
            return JMapWrapperLike.class..minus.eq(this, key);
        }

        public Option put(Object k, Object v)
        {
            return JMapWrapperLike.class.put(this, k, v);
        }

        public void update(Object k, Object v)
        {
            JMapWrapperLike.class.update(this, k, v);
        }

        public Option remove(Object k)
        {
            return JMapWrapperLike.class.remove(this, k);
        }

        public Iterator iterator()
        {
            return JMapWrapperLike.class.iterator(this);
        }

        public void clear()
        {
            JMapWrapperLike.class.clear(this);
        }

        public ConcurrentMap underlying()
        {
            return underlying;
        }

        public Option get(Object k)
        {
            Object v = underlying().get(k);
            return ((Option) (v != null ? new Some(v) : None$.MODULE$));
        }

        public JConcurrentMapWrapper empty()
        {
            return scala$collection$convert$Wrappers$JConcurrentMapWrapper$$$outer(). new JConcurrentMapWrapper(new ConcurrentHashMap());
        }

        public Option putIfAbsent(Object k, Object v)
        {
            Object r = underlying().putIfAbsent(k, v);
            return ((Option) (r != null ? new Some(r) : None$.MODULE$));
        }

        public boolean remove(Object k, Object v)
        {
            return underlying().remove(k, v);
        }

        public Option replace(Object k, Object v)
        {
            Object prev = underlying().replace(k, v);
            return ((Option) (prev != null ? new Some(prev) : None$.MODULE$));
        }

        public boolean replace(Object k, Object oldvalue, Object newvalue)
        {
            return underlying().replace(k, oldvalue, newvalue);
        }

        public JConcurrentMapWrapper copy(ConcurrentMap underlying)
        {
            return scala$collection$convert$Wrappers$JConcurrentMapWrapper$$$outer(). new JConcurrentMapWrapper(underlying);
        }

        public ConcurrentMap copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JConcurrentMapWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public Wrappers scala$collection$convert$Wrappers$JConcurrentMapWrapper$$$outer()
        {
            return $outer;
        }

        public Wrappers scala$collection$convert$Wrappers$JMapWrapperLike$$$outer()
        {
            return scala$collection$convert$Wrappers$JConcurrentMapWrapper$$$outer();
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
            return eq(elem);
        }

        public volatile scala.collection.mutable.MapLike $minus$eq(Object key)
        {
            return eq(key);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return eq((Tuple2)elem);
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return eq((Tuple2)elem);
        }

        public volatile scala.collection.mutable.MapLike $plus$eq(Tuple2 kv)
        {
            return eq(kv);
        }

        public volatile Map empty()
        {
            return empty();
        }

        public volatile scala.collection.mutable.Map empty()
        {
            return empty();
        }

        public volatile java.util.Map underlying()
        {
            return underlying();
        }

        private final ConcurrentMap underlying;
        public final Wrappers $outer;

        public JConcurrentMapWrapper(ConcurrentMap underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                JMapWrapperLike.class..init.(this);
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public abstract class JMapWrapperLike.class
    {

        public static int size(JMapWrapperLike $this)
        {
            return $this.underlying().size();
        }

        public static Option get(JMapWrapperLike $this, Object k)
        {
            Object v = $this.underlying().get(k);
            return ((Option) (v != null ? new Some(v) : $this.underlying().containsKey(k) ? new Some(null) : None$.MODULE$));
        }

        public static JMapWrapperLike $plus$eq(JMapWrapperLike $this, Tuple2 kv)
        {
            $this.underlying().put(kv._1(), kv._2());
            return $this;
        }

        public static JMapWrapperLike $minus$eq(JMapWrapperLike $this, Object key)
        {
            $this.underlying().remove(key);
            return $this;
        }

        public static Option put(JMapWrapperLike $this, Object k, Object v)
        {
            Object r = $this.underlying().put(k, v);
            return ((Option) (r != null ? new Some(r) : None$.MODULE$));
        }

        public static void update(JMapWrapperLike $this, Object k, Object v)
        {
            $this.underlying().put(k, v);
        }

        public static Option remove(JMapWrapperLike $this, Object k)
        {
            Object r = $this.underlying().remove(k);
            return ((Option) (r != null ? new Some(r) : None$.MODULE$));
        }

        public static Iterator iterator(JMapWrapperLike $this)
        {
            return $this. new AbstractIterator()         public class .anon._cls2 extends AbstractIterator
        {

            private java.util.Iterator ui()
            {
                return ui;
            }

            public boolean hasNext()
            {
                return ui().hasNext();
            }

            public Tuple2 next()
            {
                java.util.Map.Entry e = (java.util.Map.Entry)ui().next();
                return new Tuple2(e.getKey(), e.getValue());
            }

            public volatile Object next()
            {
                return next();
            }

            private final java.util.Iterator ui;

                public 
                {
                    ui = underlying().entrySet().iterator();
                }
        }
;
        }

        public static void clear(JMapWrapperLike $this)
        {
            $this.underlying().clear();
        }

        public static scala.collection.mutable.Map empty(JMapWrapperLike $this)
        {
            return null;
        }

        public static void $init$(JMapWrapperLike jmapwrapperlike)
        {
        }
    }

    public abstract class IterableWrapperTrait.class
    {

        public static int size(IterableWrapperTrait $this)
        {
            return $this.underlying().size();
        }

        public static IteratorWrapper iterator(IterableWrapperTrait $this)
        {
            return $this.outer(). new IteratorWrapper($this.underlying().iterator());
        }

        public static boolean isEmpty(IterableWrapperTrait $this)
        {
            return $this.underlying().isEmpty();
        }

        public static void $init$(IterableWrapperTrait iterablewrappertrait)
        {
        }
    }

    public class ConcurrentMapDeprecatedWrapper extends MutableMapWrapper
        implements ConcurrentMap
    {

        public scala.collection.mutable.ConcurrentMap underlying()
        {
            return (scala.collection.mutable.ConcurrentMap)super.underlying();
        }

        public Object putIfAbsent(Object k, Object v)
        {
            Object obj;
            Option option;
            option = underlying().putIfAbsent(k, v);
            if(option instanceof Some)
            {
                Some some = (Some)option;
                obj = some.x();
                break MISSING_BLOCK_LABEL_63;
            }
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_52;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_66;
            break MISSING_BLOCK_LABEL_60;
            option;
            equals();
            JVM INSTR ifeq 66;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_60;
_L2:
            break MISSING_BLOCK_LABEL_66;
            obj = null;
            return obj;
            throw new MatchError(option);
        }

        public boolean remove(Object k, Object v)
        {
            underlying().remove(k, v);
              goto _L1
            JVM INSTR pop ;
            false;
_L1:
            return;
        }

        public Object replace(Object k, Object v)
        {
            Object obj;
            Option option;
            option = underlying().replace(k, v);
            if(option instanceof Some)
            {
                Some some = (Some)option;
                obj = some.x();
                break MISSING_BLOCK_LABEL_63;
            }
            None$.MODULE$;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_52;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_66;
            break MISSING_BLOCK_LABEL_60;
            option;
            equals();
            JVM INSTR ifeq 66;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_60;
_L2:
            break MISSING_BLOCK_LABEL_66;
            obj = null;
            return obj;
            throw new MatchError(option);
        }

        public boolean replace(Object k, Object oldval, Object newval)
        {
            return underlying().replace(k, oldval, newval);
        }

        public Wrappers scala$collection$convert$Wrappers$ConcurrentMapDeprecatedWrapper$$$outer()
        {
            return $outer;
        }

        public volatile scala.collection.mutable.Map underlying()
        {
            return underlying();
        }

        public ConcurrentMapDeprecatedWrapper(scala.collection.mutable.ConcurrentMap underlying)
        {
            super(underlying);
        }
    }

    public class JConcurrentMapDeprecatedWrapper.
        implements Serializable
    {

        public final String toString()
        {
            return "JConcurrentMapDeprecatedWrapper";
        }

        public JConcurrentMapDeprecatedWrapper apply(ConcurrentMap underlying)
        {
            return $outer. new JConcurrentMapDeprecatedWrapper(underlying);
        }

        public Option unapply(JConcurrentMapDeprecatedWrapper x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.underlying()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.JConcurrentMapDeprecatedWrapper();
        }

        private final Wrappers $outer;

        public JConcurrentMapDeprecatedWrapper.()
        {
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                return;
            }
        }
    }

    public class JConcurrentMapDeprecatedWrapper extends scala.collection.mutable.AbstractMap
        implements JMapWrapperLike, scala.collection.mutable.ConcurrentMap, Product, Serializable
    {

        public int size()
        {
            return JMapWrapperLike.class.size(this);
        }

        public JMapWrapperLike $plus$eq(Tuple2 kv)
        {
            return JMapWrapperLike.class..plus.eq(this, kv);
        }

        public JMapWrapperLike $minus$eq(Object key)
        {
            return JMapWrapperLike.class..minus.eq(this, key);
        }

        public Option put(Object k, Object v)
        {
            return JMapWrapperLike.class.put(this, k, v);
        }

        public void update(Object k, Object v)
        {
            JMapWrapperLike.class.update(this, k, v);
        }

        public Option remove(Object k)
        {
            return JMapWrapperLike.class.remove(this, k);
        }

        public Iterator iterator()
        {
            return JMapWrapperLike.class.iterator(this);
        }

        public void clear()
        {
            JMapWrapperLike.class.clear(this);
        }

        public ConcurrentMap underlying()
        {
            return underlying;
        }

        public Option get(Object k)
        {
            Object v = underlying().get(k);
            return ((Option) (v != null ? new Some(v) : None$.MODULE$));
        }

        public JConcurrentMapDeprecatedWrapper empty()
        {
            return scala$collection$convert$Wrappers$JConcurrentMapDeprecatedWrapper$$$outer(). new JConcurrentMapDeprecatedWrapper(new ConcurrentHashMap());
        }

        public Option putIfAbsent(Object k, Object v)
        {
            Object r = underlying().putIfAbsent(k, v);
            return ((Option) (r != null ? new Some(r) : None$.MODULE$));
        }

        public boolean remove(Object k, Object v)
        {
            return underlying().remove(k, v);
        }

        public Option replace(Object k, Object v)
        {
            Object prev = underlying().replace(k, v);
            return ((Option) (prev != null ? new Some(prev) : None$.MODULE$));
        }

        public boolean replace(Object k, Object oldvalue, Object newvalue)
        {
            return underlying().replace(k, oldvalue, newvalue);
        }

        public JConcurrentMapDeprecatedWrapper copy(ConcurrentMap underlying)
        {
            return scala$collection$convert$Wrappers$JConcurrentMapDeprecatedWrapper$$$outer(). new JConcurrentMapDeprecatedWrapper(underlying);
        }

        public ConcurrentMap copy$default$1()
        {
            return underlying();
        }

        public String productPrefix()
        {
            return "JConcurrentMapDeprecatedWrapper";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return underlying();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public Wrappers scala$collection$convert$Wrappers$JConcurrentMapDeprecatedWrapper$$$outer()
        {
            return $outer;
        }

        public Wrappers scala$collection$convert$Wrappers$JMapWrapperLike$$$outer()
        {
            return scala$collection$convert$Wrappers$JConcurrentMapDeprecatedWrapper$$$outer();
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
            return eq(elem);
        }

        public volatile scala.collection.mutable.MapLike $minus$eq(Object key)
        {
            return eq(key);
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return eq((Tuple2)elem);
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return eq((Tuple2)elem);
        }

        public volatile scala.collection.mutable.MapLike $plus$eq(Tuple2 kv)
        {
            return eq(kv);
        }

        public volatile Map empty()
        {
            return empty();
        }

        public volatile scala.collection.mutable.Map empty()
        {
            return empty();
        }

        public volatile java.util.Map underlying()
        {
            return underlying();
        }

        private final ConcurrentMap underlying;
        public final Wrappers $outer;

        public JConcurrentMapDeprecatedWrapper(ConcurrentMap underlying)
        {
            this.underlying = underlying;
            if(Wrappers.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Wrappers.this;
                super();
                JMapWrapperLike.class..init.(this);
                scala.Product.class.$init$(this);
                return;
            }
        }
    }


    public abstract IteratorWrapper. IteratorWrapper();

    public abstract JIteratorWrapper. JIteratorWrapper();

    public abstract JEnumerationWrapper. JEnumerationWrapper();

    public abstract IterableWrapper. IterableWrapper();

    public abstract JIterableWrapper. JIterableWrapper();

    public abstract JCollectionWrapper. JCollectionWrapper();

    public abstract SeqWrapper. SeqWrapper();

    public abstract MutableSeqWrapper. MutableSeqWrapper();

    public abstract MutableBufferWrapper. MutableBufferWrapper();

    public abstract JListWrapper. JListWrapper();

    public abstract MutableSetWrapper. MutableSetWrapper();

    public abstract JSetWrapper. JSetWrapper();

    public abstract MutableMapWrapper. MutableMapWrapper();

    public abstract JMapWrapper. JMapWrapper();

    public abstract JConcurrentMapDeprecatedWrapper. JConcurrentMapDeprecatedWrapper();

    public abstract JConcurrentMapWrapper. JConcurrentMapWrapper();

    public abstract DictionaryWrapper. DictionaryWrapper();

    public abstract JDictionaryWrapper. JDictionaryWrapper();

    public abstract JPropertiesWrapper. JPropertiesWrapper();
}
