// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SetProxy.scala

package scala.collection.immutable;

import scala.Function1;
import scala.Function2;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Tuple2;
import scala.collection.AbstractSet;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableProxyLike;
import scala.collection.IterableView;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.SetLike;
import scala.collection.SetProxyLike;
import scala.collection.Traversable;
import scala.collection.TraversableOnce;
import scala.collection.TraversableProxyLike;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericSetTemplate;
import scala.collection.generic.Subtractable;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            Set, Map, List, IndexedSeq, 
//            Stream, Traversable, Iterable

public interface SetProxy
    extends scala.collection.immutable.Set, SetProxyLike
{

    public abstract SetProxy repr();

    public abstract SetProxy empty();

    public abstract SetProxy $plus(Object obj);

    public abstract SetProxy $minus(Object obj);

    // Unreferenced inner class scala/collection/immutable/SetProxy$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractSet
        implements SetProxy
    {
            private class class
            {

                public static SetProxy repr(SetProxy $this)
                {
                    return $this;
                }

                private static SetProxy newProxy(SetProxy $this, final scala.collection.immutable.Set newSelf)
                {
                    return $this. new SetProxy()     public class .anon._cls1 extends AbstractSet
        implements SetProxy
    {;
                }

                public static SetProxy empty(SetProxy $this)
                {
                    return newProxy($this, (scala.collection.immutable.Set)((GenericSetTemplate)$this.self()).empty());
                }

                public static SetProxy $plus(SetProxy $this, Object elem)
                {
                    return newProxy($this, (scala.collection.immutable.Set)((SetLike)$this.self()).$plus(elem));
                }

                public static SetProxy $minus(SetProxy $this, Object elem)
                {
                    return newProxy($this, (scala.collection.immutable.Set)((SetLike)$this.self()).$minus(elem));
                }

                public static void $init$(SetProxy setproxy)
                {
                }
            }


        public SetProxy repr()
        {
            return class.repr(this);
        }

        public SetProxy empty()
        {
            return class.empty(this);
        }

        public SetProxy $plus(Object elem)
        {
            return class..plus(this, elem);
        }

        public SetProxy $minus(Object elem)
        {
            return class..minus(this, elem);
        }

        public boolean contains(Object elem)
        {
            return scala.collection.SetProxyLike.class.contains(this, elem);
        }

        public boolean isEmpty()
        {
            return scala.collection.SetProxyLike.class.isEmpty(this);
        }

        public boolean apply(Object elem)
        {
            return scala.collection.SetProxyLike.class.apply(this, elem);
        }

        public Set intersect(GenSet that)
        {
            return scala.collection.SetProxyLike.class.intersect(this, that);
        }

        public Set $amp(GenSet that)
        {
            return scala.collection.SetProxyLike.class.$amp(this, that);
        }

        public Set union(GenSet that)
        {
            return scala.collection.SetProxyLike.class.union(this, that);
        }

        public Set $bar(GenSet that)
        {
            return scala.collection.SetProxyLike.class.$bar(this, that);
        }

        public Set diff(GenSet that)
        {
            return scala.collection.SetProxyLike.class.diff(this, that);
        }

        public Set $amp$tilde(GenSet that)
        {
            return scala.collection.SetProxyLike.class.$amp$tilde(this, that);
        }

        public boolean subsetOf(GenSet that)
        {
            return scala.collection.SetProxyLike.class.subsetOf(this, that);
        }

        public Iterator iterator()
        {
            return scala.collection.IterableProxyLike.class.iterator(this);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableProxyLike.class.grouped(this, size);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableProxyLike.class.sliding(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableProxyLike.class.sliding(this, size, step);
        }

        public Iterable takeRight(int n)
        {
            return scala.collection.IterableProxyLike.class.takeRight(this, n);
        }

        public Iterable dropRight(int n)
        {
            return scala.collection.IterableProxyLike.class.dropRight(this, n);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return scala.collection.IterableProxyLike.class.zip(this, that, bf);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableProxyLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return scala.collection.IterableProxyLike.class.zipWithIndex(this, bf);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IterableProxyLike.class.sameElements(this, that);
        }

        public IterableView view()
        {
            return scala.collection.IterableProxyLike.class.view(this);
        }

        public IterableView view(int from, int until)
        {
            return scala.collection.IterableProxyLike.class.view(this, from, until);
        }

        public void foreach(Function1 f)
        {
            scala.collection.TraversableProxyLike.class.foreach(this, f);
        }

        public boolean nonEmpty()
        {
            return scala.collection.TraversableProxyLike.class.nonEmpty(this);
        }

        public int size()
        {
            return scala.collection.TraversableProxyLike.class.size(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.TraversableProxyLike.class.hasDefiniteSize(this);
        }

        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
        {
            return scala.collection.TraversableProxyLike.class.$plus$plus(this, xs, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableProxyLike.class.map(this, f, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableProxyLike.class.flatMap(this, f, bf);
        }

        public Traversable filter(Function1 p)
        {
            return scala.collection.TraversableProxyLike.class.filter(this, p);
        }

        public Traversable filterNot(Function1 p)
        {
            return scala.collection.TraversableProxyLike.class.filterNot(this, p);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableProxyLike.class.collect(this, pf, bf);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableProxyLike.class.partition(this, p);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableProxyLike.class.groupBy(this, f);
        }

        public boolean forall(Function1 p)
        {
            return scala.collection.TraversableProxyLike.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return scala.collection.TraversableProxyLike.class.exists(this, p);
        }

        public int count(Function1 p)
        {
            return scala.collection.TraversableProxyLike.class.count(this, p);
        }

        public Option find(Function1 p)
        {
            return scala.collection.TraversableProxyLike.class.find(this, p);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return scala.collection.TraversableProxyLike.class.foldLeft(this, z, op);
        }

        public Object $div$colon(Object z, Function2 op)
        {
            return scala.collection.TraversableProxyLike.class.$div$colon(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return scala.collection.TraversableProxyLike.class.foldRight(this, z, op);
        }

        public Object $colon$bslash(Object z, Function2 op)
        {
            return scala.collection.TraversableProxyLike.class.$colon$bslash(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return scala.collection.TraversableProxyLike.class.reduceLeft(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return scala.collection.TraversableProxyLike.class.reduceLeftOption(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return scala.collection.TraversableProxyLike.class.reduceRight(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return scala.collection.TraversableProxyLike.class.reduceRightOption(this, op);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableProxyLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableProxyLike.class.scanRight(this, z, op, bf);
        }

        public Object sum(Numeric num)
        {
            return scala.collection.TraversableProxyLike.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return scala.collection.TraversableProxyLike.class.product(this, num);
        }

        public Object min(Ordering cmp)
        {
            return scala.collection.TraversableProxyLike.class.min(this, cmp);
        }

        public Object max(Ordering cmp)
        {
            return scala.collection.TraversableProxyLike.class.max(this, cmp);
        }

        public Object head()
        {
            return scala.collection.TraversableProxyLike.class.head(this);
        }

        public Option headOption()
        {
            return scala.collection.TraversableProxyLike.class.headOption(this);
        }

        public Traversable tail()
        {
            return scala.collection.TraversableProxyLike.class.tail(this);
        }

        public Object last()
        {
            return scala.collection.TraversableProxyLike.class.last(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableProxyLike.class.lastOption(this);
        }

        public Traversable init()
        {
            return scala.collection.TraversableProxyLike.class.init(this);
        }

        public Traversable take(int n)
        {
            return scala.collection.TraversableProxyLike.class.take(this, n);
        }

        public Traversable drop(int n)
        {
            return scala.collection.TraversableProxyLike.class.drop(this, n);
        }

        public Traversable slice(int from, int until)
        {
            return scala.collection.TraversableProxyLike.class.slice(this, from, until);
        }

        public Traversable takeWhile(Function1 p)
        {
            return scala.collection.TraversableProxyLike.class.takeWhile(this, p);
        }

        public Traversable dropWhile(Function1 p)
        {
            return scala.collection.TraversableProxyLike.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.TraversableProxyLike.class.span(this, p);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.TraversableProxyLike.class.splitAt(this, n);
        }

        public void copyToBuffer(Buffer dest)
        {
            scala.collection.TraversableProxyLike.class.copyToBuffer(this, dest);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            scala.collection.TraversableProxyLike.class.copyToArray(this, xs, start, len);
        }

        public void copyToArray(Object xs, int start)
        {
            scala.collection.TraversableProxyLike.class.copyToArray(this, xs, start);
        }

        public void copyToArray(Object xs)
        {
            scala.collection.TraversableProxyLike.class.copyToArray(this, xs);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableProxyLike.class.toArray(this, evidence$1);
        }

        public List toList()
        {
            return scala.collection.TraversableProxyLike.class.toList(this);
        }

        public Iterable toIterable()
        {
            return scala.collection.TraversableProxyLike.class.toIterable(this);
        }

        public Seq toSeq()
        {
            return scala.collection.TraversableProxyLike.class.toSeq(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableProxyLike.class.toIndexedSeq(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.TraversableProxyLike.class.toBuffer(this);
        }

        public Stream toStream()
        {
            return scala.collection.TraversableProxyLike.class.toStream(this);
        }

        public scala.collection.immutable.Set toSet()
        {
            return scala.collection.TraversableProxyLike.class.toSet(this);
        }

        public Map toMap(scala.Predef..less.colon.less ev)
        {
            return scala.collection.TraversableProxyLike.class.toMap(this, ev);
        }

        public Traversable toTraversable()
        {
            return scala.collection.TraversableProxyLike.class.toTraversable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.TraversableProxyLike.class.toIterator(this);
        }

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableProxyLike.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableProxyLike.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableProxyLike.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableProxyLike.class.addString(this, b, start, sep, end);
        }

        public StringBuilder addString(StringBuilder b, String sep)
        {
            return scala.collection.TraversableProxyLike.class.addString(this, b, sep);
        }

        public StringBuilder addString(StringBuilder b)
        {
            return scala.collection.TraversableProxyLike.class.addString(this, b);
        }

        public String stringPrefix()
        {
            return scala.collection.TraversableProxyLike.class.stringPrefix(this);
        }

        public int hashCode()
        {
            return scala.Proxy.class.hashCode(this);
        }

        public boolean equals(Object that)
        {
            return scala.Proxy.class.equals(this, that);
        }

        public String toString()
        {
            return scala.Proxy.class.toString(this);
        }

        public GenericCompanion companion()
        {
            return Set.class.companion(this);
        }

        public scala.collection.immutable.Set seq()
        {
            return Set.class.seq(this);
        }

        public Combiner parCombiner()
        {
            return Set.class.parCombiner(this);
        }

        public scala.collection.immutable.Set self()
        {
            return self;
        }

        public volatile Traversable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Traversable thisCollection()
        {
            return thisCollection();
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

        public volatile GenTraversable toTraversable()
        {
            return toTraversable();
        }

        public volatile GenMap toMap(scala.Predef..less.colon.less ev)
        {
            return toMap(ev);
        }

        public volatile GenSet toSet()
        {
            return toSet();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile Object dropWhile(Function1 p)
        {
            return dropWhile(p);
        }

        public volatile Object takeWhile(Function1 p)
        {
            return takeWhile(p);
        }

        public volatile Object slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile Object drop(int n)
        {
            return drop(n);
        }

        public volatile Object take(int n)
        {
            return take(n);
        }

        public volatile Object init()
        {
            return init();
        }

        public volatile Object tail()
        {
            return tail();
        }

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile Object filterNot(Function1 p)
        {
            return filterNot(p);
        }

        public volatile Object filter(Function1 p)
        {
            return filter(p);
        }

        public volatile TraversableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile TraversableView view()
        {
            return view();
        }

        public volatile Object dropRight(int n)
        {
            return dropRight(n);
        }

        public volatile Object takeRight(int n)
        {
            return takeRight(n);
        }

        public volatile Object $amp$tilde(GenSet that)
        {
            return $amp$tilde(that);
        }

        public volatile Object diff(GenSet that)
        {
            return diff(that);
        }

        public volatile Object $bar(GenSet that)
        {
            return $bar(that);
        }

        public volatile Object union(GenSet that)
        {
            return union(that);
        }

        public volatile Object $amp(GenSet that)
        {
            return $amp(that);
        }

        public volatile Object intersect(GenSet that)
        {
            return intersect(that);
        }

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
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

        public volatile Set empty()
        {
            return empty();
        }

        public volatile GenSet empty()
        {
            return empty();
        }

        public volatile Subtractable repr()
        {
            return repr();
        }

        public volatile Object repr()
        {
            return repr();
        }

        public volatile Object self()
        {
            return self();
        }

        public volatile Traversable self()
        {
            return self();
        }

        private final scala.collection.immutable.Set self;

            public 
            {
                Traversable.class.$init$(this);
                Iterable.class.$init$(this);
                Set.class.$init$(this);
                scala.Proxy.class.$init$(this);
                scala.collection.TraversableProxyLike.class.$init$(this);
                scala.collection.IterableProxyLike.class.$init$(this);
                scala.collection.SetProxyLike.class.$init$(this);
                class..init.(this);
                self = newSelf$1;
            }
    }

}
