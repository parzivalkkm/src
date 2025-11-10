// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SetProxy.scala

package scala.collection.mutable;

import scala.Function1;
import scala.Function2;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Tuple2;
import scala.Tuple3;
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
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.SetProxyLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableProxyLike;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericSetTemplate;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.generic.Subtractable;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.parallel.Combiner;
import scala.collection.script.Message;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            Set, SetLike, Buffer, StringBuilder, 
//            Builder, Traversable, Iterable

public interface SetProxy
    extends scala.collection.mutable.Set, SetProxyLike
{

    public abstract SetProxy repr();

    public abstract SetProxy empty();

    public abstract SetProxy $plus(Object obj);

    public abstract SetProxy $minus(Object obj);

    public abstract SetProxy $plus$eq(Object obj);

    public abstract SetProxy $minus$eq(Object obj);

    // Unreferenced inner class scala/collection/mutable/SetProxy$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements SetProxy
    {
            private class class
            {

                public static SetProxy repr(SetProxy $this)
                {
                    return $this;
                }

                public static SetProxy empty(SetProxy $this)
                {
                    return $this. new SetProxy()     public class .anon._cls1
        implements SetProxy
    {;
                }

                public static SetProxy $plus(SetProxy $this, Object elem)
                {
                    ((SetLike)$this.self()).$plus$eq(elem);
                    return $this;
                }

                public static SetProxy $minus(SetProxy $this, Object elem)
                {
                    ((SetLike)$this.self()).$minus$eq(elem);
                    return $this;
                }

                public static SetProxy $plus$eq(SetProxy $this, Object elem)
                {
                    ((SetLike)$this.self()).$plus$eq(elem);
                    return $this;
                }

                public static SetProxy $minus$eq(SetProxy $this, Object elem)
                {
                    ((SetLike)$this.self()).$minus$eq(elem);
                    return $this;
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

        public SetProxy $plus$eq(Object elem)
        {
            return class..plus.eq(this, elem);
        }

        public SetProxy $minus$eq(Object elem)
        {
            return class..minus.eq(this, elem);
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

        public scala.collection.mutable.Set seq()
        {
            return Set.class.seq(this);
        }

        public Builder newBuilder()
        {
            return SetLike.class.newBuilder(this);
        }

        public Combiner parCombiner()
        {
            return SetLike.class.parCombiner(this);
        }

        public boolean add(Object elem)
        {
            return SetLike.class.add(this, elem);
        }

        public boolean remove(Object elem)
        {
            return SetLike.class.remove(this, elem);
        }

        public void update(Object elem, boolean included)
        {
            SetLike.class.update(this, elem, included);
        }

        public void retain(Function1 p)
        {
            SetLike.class.retain(this, p);
        }

        public void clear()
        {
            SetLike.class.clear(this);
        }

        public scala.collection.mutable.Set clone()
        {
            return SetLike.class.clone(this);
        }

        public scala.collection.mutable.Set result()
        {
            return SetLike.class.result(this);
        }

        public scala.collection.mutable.Set $plus(Object elem1, Object elem2, Seq elems)
        {
            return SetLike.class.$plus(this, elem1, elem2, elems);
        }

        public scala.collection.mutable.Set $plus$plus(GenTraversableOnce xs)
        {
            return SetLike.class.$plus$plus(this, xs);
        }

        public scala.collection.mutable.Set $minus(Object elem1, Object elem2, Seq elems)
        {
            return SetLike.class.$minus(this, elem1, elem2, elems);
        }

        public scala.collection.mutable.Set $minus$minus(GenTraversableOnce xs)
        {
            return SetLike.class.$minus$minus(this, xs);
        }

        public void $less$less(Message cmd)
        {
            SetLike.class.$less$less(this, cmd);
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

        public Object scala$collection$SetLike$$super$map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.map(this, f, bf);
        }

        public Iterator subsets(int len)
        {
            return scala.collection.SetLike.class.subsets(this, len);
        }

        public Iterator subsets()
        {
            return scala.collection.SetLike.class.subsets(this);
        }

        public boolean apply$mcZD$sp(double v1)
        {
            return scala.Function1.class.apply$mcZD$sp(this, v1);
        }

        public double apply$mcDD$sp(double v1)
        {
            return scala.Function1.class.apply$mcDD$sp(this, v1);
        }

        public float apply$mcFD$sp(double v1)
        {
            return scala.Function1.class.apply$mcFD$sp(this, v1);
        }

        public int apply$mcID$sp(double v1)
        {
            return scala.Function1.class.apply$mcID$sp(this, v1);
        }

        public long apply$mcJD$sp(double v1)
        {
            return scala.Function1.class.apply$mcJD$sp(this, v1);
        }

        public void apply$mcVD$sp(double v1)
        {
            scala.Function1.class.apply$mcVD$sp(this, v1);
        }

        public boolean apply$mcZF$sp(float v1)
        {
            return scala.Function1.class.apply$mcZF$sp(this, v1);
        }

        public double apply$mcDF$sp(float v1)
        {
            return scala.Function1.class.apply$mcDF$sp(this, v1);
        }

        public float apply$mcFF$sp(float v1)
        {
            return scala.Function1.class.apply$mcFF$sp(this, v1);
        }

        public int apply$mcIF$sp(float v1)
        {
            return scala.Function1.class.apply$mcIF$sp(this, v1);
        }

        public long apply$mcJF$sp(float v1)
        {
            return scala.Function1.class.apply$mcJF$sp(this, v1);
        }

        public void apply$mcVF$sp(float v1)
        {
            scala.Function1.class.apply$mcVF$sp(this, v1);
        }

        public boolean apply$mcZI$sp(int v1)
        {
            return scala.Function1.class.apply$mcZI$sp(this, v1);
        }

        public double apply$mcDI$sp(int v1)
        {
            return scala.Function1.class.apply$mcDI$sp(this, v1);
        }

        public float apply$mcFI$sp(int v1)
        {
            return scala.Function1.class.apply$mcFI$sp(this, v1);
        }

        public int apply$mcII$sp(int v1)
        {
            return scala.Function1.class.apply$mcII$sp(this, v1);
        }

        public long apply$mcJI$sp(int v1)
        {
            return scala.Function1.class.apply$mcJI$sp(this, v1);
        }

        public void apply$mcVI$sp(int v1)
        {
            scala.Function1.class.apply$mcVI$sp(this, v1);
        }

        public boolean apply$mcZJ$sp(long v1)
        {
            return scala.Function1.class.apply$mcZJ$sp(this, v1);
        }

        public double apply$mcDJ$sp(long v1)
        {
            return scala.Function1.class.apply$mcDJ$sp(this, v1);
        }

        public float apply$mcFJ$sp(long v1)
        {
            return scala.Function1.class.apply$mcFJ$sp(this, v1);
        }

        public int apply$mcIJ$sp(long v1)
        {
            return scala.Function1.class.apply$mcIJ$sp(this, v1);
        }

        public long apply$mcJJ$sp(long v1)
        {
            return scala.Function1.class.apply$mcJJ$sp(this, v1);
        }

        public void apply$mcVJ$sp(long v1)
        {
            scala.Function1.class.apply$mcVJ$sp(this, v1);
        }

        public Function1 compose(Function1 g)
        {
            return scala.Function1.class.compose(this, g);
        }

        public Function1 compose$mcZD$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcZD$sp(this, g);
        }

        public Function1 compose$mcDD$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcDD$sp(this, g);
        }

        public Function1 compose$mcFD$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcFD$sp(this, g);
        }

        public Function1 compose$mcID$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcID$sp(this, g);
        }

        public Function1 compose$mcJD$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcJD$sp(this, g);
        }

        public Function1 compose$mcVD$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcVD$sp(this, g);
        }

        public Function1 compose$mcZF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcZF$sp(this, g);
        }

        public Function1 compose$mcDF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcDF$sp(this, g);
        }

        public Function1 compose$mcFF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcFF$sp(this, g);
        }

        public Function1 compose$mcIF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcIF$sp(this, g);
        }

        public Function1 compose$mcJF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcJF$sp(this, g);
        }

        public Function1 compose$mcVF$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcVF$sp(this, g);
        }

        public Function1 compose$mcZI$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcZI$sp(this, g);
        }

        public Function1 compose$mcDI$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcDI$sp(this, g);
        }

        public Function1 compose$mcFI$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcFI$sp(this, g);
        }

        public Function1 compose$mcII$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcII$sp(this, g);
        }

        public Function1 compose$mcJI$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcJI$sp(this, g);
        }

        public Function1 compose$mcVI$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcVI$sp(this, g);
        }

        public Function1 compose$mcZJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcZJ$sp(this, g);
        }

        public Function1 compose$mcDJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcDJ$sp(this, g);
        }

        public Function1 compose$mcFJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcFJ$sp(this, g);
        }

        public Function1 compose$mcIJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcIJ$sp(this, g);
        }

        public Function1 compose$mcJJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcJJ$sp(this, g);
        }

        public Function1 compose$mcVJ$sp(Function1 g)
        {
            return scala.Function1.class.compose$mcVJ$sp(this, g);
        }

        public Function1 andThen(Function1 g)
        {
            return scala.Function1.class.andThen(this, g);
        }

        public Function1 andThen$mcZD$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcZD$sp(this, g);
        }

        public Function1 andThen$mcDD$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcDD$sp(this, g);
        }

        public Function1 andThen$mcFD$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcFD$sp(this, g);
        }

        public Function1 andThen$mcID$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcID$sp(this, g);
        }

        public Function1 andThen$mcJD$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcJD$sp(this, g);
        }

        public Function1 andThen$mcVD$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcVD$sp(this, g);
        }

        public Function1 andThen$mcZF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcZF$sp(this, g);
        }

        public Function1 andThen$mcDF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcDF$sp(this, g);
        }

        public Function1 andThen$mcFF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcFF$sp(this, g);
        }

        public Function1 andThen$mcIF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcIF$sp(this, g);
        }

        public Function1 andThen$mcJF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcJF$sp(this, g);
        }

        public Function1 andThen$mcVF$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcVF$sp(this, g);
        }

        public Function1 andThen$mcZI$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcZI$sp(this, g);
        }

        public Function1 andThen$mcDI$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcDI$sp(this, g);
        }

        public Function1 andThen$mcFI$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcFI$sp(this, g);
        }

        public Function1 andThen$mcII$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcII$sp(this, g);
        }

        public Function1 andThen$mcJI$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcJI$sp(this, g);
        }

        public Function1 andThen$mcVI$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcVI$sp(this, g);
        }

        public Function1 andThen$mcZJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcZJ$sp(this, g);
        }

        public Function1 andThen$mcDJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcDJ$sp(this, g);
        }

        public Function1 andThen$mcFJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcFJ$sp(this, g);
        }

        public Function1 andThen$mcIJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcIJ$sp(this, g);
        }

        public Function1 andThen$mcJJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcJJ$sp(this, g);
        }

        public Function1 andThen$mcVJ$sp(Function1 g)
        {
            return scala.Function1.class.andThen$mcVJ$sp(this, g);
        }

        public Iterable thisCollection()
        {
            return scala.collection.IterableLike.class.thisCollection(this);
        }

        public Iterable toCollection(Object repr)
        {
            return scala.collection.IterableLike.class.toCollection(this, repr);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public Builder genericBuilder()
        {
            return scala.collection.generic.GenericTraversableTemplate.class.genericBuilder(this);
        }

        public Tuple2 unzip(Function1 asPair)
        {
            return scala.collection.generic.GenericTraversableTemplate.class.unzip(this, asPair);
        }

        public Tuple3 unzip3(Function1 asTriple)
        {
            return scala.collection.generic.GenericTraversableTemplate.class.unzip3(this, asTriple);
        }

        public GenTraversable flatten(Function1 asTraversable)
        {
            return scala.collection.generic.GenericTraversableTemplate.class.flatten(this, asTraversable);
        }

        public GenTraversable transpose(Function1 asTraversable)
        {
            return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
        }

        public final boolean isTraversableAgain()
        {
            return scala.collection.TraversableLike.class.isTraversableAgain(this);
        }

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Object sliceWithKnownDelta(int from, int until, int delta)
        {
            return scala.collection.TraversableLike.class.sliceWithKnownDelta(this, from, until, delta);
        }

        public Object sliceWithKnownBound(int from, int until)
        {
            return scala.collection.TraversableLike.class.sliceWithKnownBound(this, from, until);
        }

        public Iterator tails()
        {
            return scala.collection.TraversableLike.class.tails(this);
        }

        public Iterator inits()
        {
            return scala.collection.TraversableLike.class.inits(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.to(this, cbf);
        }

        public FilterMonadic withFilter(Function1 p)
        {
            return scala.collection.TraversableLike.class.withFilter(this, p);
        }

        public Parallel par()
        {
            return scala.collection.Parallelizable.class.par(this);
        }

        public List reversed()
        {
            return scala.collection.TraversableOnce.class.reversed(this);
        }

        public Option collectFirst(PartialFunction pf)
        {
            return scala.collection.TraversableOnce.class.collectFirst(this, pf);
        }

        public Object reduce(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduce(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceOption(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.fold(this, z, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return scala.collection.TraversableOnce.class.aggregate(this, z, seqop, combop);
        }

        public Object maxBy(Function1 f, Ordering cmp)
        {
            return scala.collection.TraversableOnce.class.maxBy(this, f, cmp);
        }

        public Object minBy(Function1 f, Ordering cmp)
        {
            return scala.collection.TraversableOnce.class.minBy(this, f, cmp);
        }

        public Vector toVector()
        {
            return scala.collection.TraversableOnce.class.toVector(this);
        }

        /**
         * @deprecated Method $div$colon$bslash is deprecated
         */

        public Object $div$colon$bslash(Object z, Function2 op)
        {
            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
        }

        public scala.collection.mutable.Set self()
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

        public volatile Subtractable $minus$minus(GenTraversableOnce xs)
        {
            return $minus$minus(xs);
        }

        public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
        {
            return $minus(elem1, elem2, elems);
        }

        public volatile Set $plus$plus(GenTraversableOnce elems)
        {
            return $plus$plus(elems);
        }

        public volatile Set $plus(Object elem1, Object elem2, Seq elems)
        {
            return $plus(elem1, elem2, elems);
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Object clone()
        {
            return clone();
        }

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Traversable seq()
        {
            return seq();
        }

        public volatile scala.collection.mutable.Traversable seq()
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

        public volatile Set seq()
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

        public volatile Shrinkable $minus$eq(Object elem)
        {
            return $minus$eq(elem);
        }

        public volatile SetLike $minus$eq(Object elem)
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

        public volatile SetLike $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Object $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile scala.collection.mutable.Set $minus(Object elem)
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

        public volatile scala.collection.mutable.Set $plus(Object elem)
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

        private final scala.collection.mutable.Set self;

            public 
            {
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Parallelizable.class.$init$(this);
                scala.collection.TraversableLike.class.$init$(this);
                scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                scala.collection.GenTraversable.class.$init$(this);
                scala.collection.Traversable.class.$init$(this);
                Traversable.class.$init$(this);
                scala.collection.GenIterable.class.$init$(this);
                scala.collection.IterableLike.class.$init$(this);
                scala.collection.Iterable.class.$init$(this);
                Iterable.class.$init$(this);
                scala.Function1.class.$init$(this);
                scala.collection.GenSetLike.class.$init$(this);
                scala.collection.generic.GenericSetTemplate.class.$init$(this);
                scala.collection.GenSet.class.$init$(this);
                scala.collection.generic.Subtractable.class.$init$(this);
                scala.collection.SetLike.class.$init$(this);
                scala.collection.Set.class.$init$(this);
                scala.collection.generic.Growable.class.$init$(this);
                Builder.class.$init$(this);
                scala.collection.generic.Shrinkable.class.$init$(this);
                Cloneable.class.$init$(this);
                SetLike.class.$init$(this);
                Set.class.$init$(this);
                scala.Proxy.class.$init$(this);
                scala.collection.TraversableProxyLike.class.$init$(this);
                scala.collection.IterableProxyLike.class.$init$(this);
                scala.collection.SetProxyLike.class.$init$(this);
                class..init.(this);
                self = (scala.collection.mutable.Set)((GenericSetTemplate)SetProxy.this.self()).empty();
            }
    }

}
