// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeSet.scala

package scala.collection.mutable;

import java.util.NoSuchElementException;
import scala.Function1;
import scala.Function2;
import scala.None$;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.Tuple3;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenSetLike;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.Iterator;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.SetLike;
import scala.collection.SortedSet;
import scala.collection.SortedSetLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.generic.Sorted;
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
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            SortedSet, TreeSet$, AVLTree, SetLike, 
//            Set, Leaf$, Builder, Buffer, 
//            StringBuilder, Traversable, Iterable

public class TreeSet
    implements scala.collection.mutable.SortedSet, Serializable
{

    public static CanBuildFrom newCanBuildFrom(Ordering ordering1)
    {
        return TreeSet$.MODULE$.newCanBuildFrom(ordering1);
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

    public scala.collection.mutable.Set result()
    {
        return SetLike.class.result(this);
    }

    public scala.collection.mutable.Set $plus(Object elem)
    {
        return SetLike.class.$plus(this, elem);
    }

    public scala.collection.mutable.Set $plus(Object elem1, Object elem2, Seq elems)
    {
        return SetLike.class.$plus(this, elem1, elem2, elems);
    }

    public scala.collection.mutable.Set $plus$plus(GenTraversableOnce xs)
    {
        return SetLike.class.$plus$plus(this, xs);
    }

    public scala.collection.mutable.Set $minus(Object elem)
    {
        return SetLike.class.$minus(this, elem);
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

    public boolean scala$collection$SortedSetLike$$super$subsetOf(GenSet that)
    {
        return scala.collection.GenSetLike.class.subsetOf(this, that);
    }

    public SortedSet keySet()
    {
        return scala.collection.SortedSetLike.class.keySet(this);
    }

    public Object firstKey()
    {
        return scala.collection.SortedSetLike.class.firstKey(this);
    }

    public Object lastKey()
    {
        return scala.collection.SortedSetLike.class.lastKey(this);
    }

    public SortedSet from(Object from)
    {
        return scala.collection.SortedSetLike.class.from(this, from);
    }

    public SortedSet until(Object until)
    {
        return scala.collection.SortedSetLike.class.until(this, until);
    }

    public SortedSet range(Object from, Object until)
    {
        return scala.collection.SortedSetLike.class.range(this, from, until);
    }

    public boolean subsetOf(GenSet that)
    {
        return scala.collection.SortedSetLike.class.subsetOf(this, that);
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

    public Object scala$collection$SetLike$$super$map(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.map(this, f, bf);
    }

    public Seq toSeq()
    {
        return scala.collection.SetLike.class.toSeq(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.SetLike.class.toBuffer(this);
    }

    public Object map(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.SetLike.class.map(this, f, bf);
    }

    public boolean isEmpty()
    {
        return scala.collection.SetLike.class.isEmpty(this);
    }

    public Set union(GenSet that)
    {
        return scala.collection.SetLike.class.union(this, that);
    }

    public Set diff(GenSet that)
    {
        return scala.collection.SetLike.class.diff(this, that);
    }

    public Iterator subsets(int len)
    {
        return scala.collection.SetLike.class.subsets(this, len);
    }

    public Iterator subsets()
    {
        return scala.collection.SetLike.class.subsets(this);
    }

    public String toString()
    {
        return scala.collection.SetLike.class.toString(this);
    }

    public boolean apply(Object elem)
    {
        return scala.collection.GenSetLike.class.apply(this, elem);
    }

    public Object intersect(GenSet that)
    {
        return scala.collection.GenSetLike.class.intersect(this, that);
    }

    public Object $amp(GenSet that)
    {
        return scala.collection.GenSetLike.class.$amp(this, that);
    }

    public Object $bar(GenSet that)
    {
        return scala.collection.GenSetLike.class.$bar(this, that);
    }

    public Object $amp$tilde(GenSet that)
    {
        return scala.collection.GenSetLike.class.$amp$tilde(this, that);
    }

    public boolean equals(Object that)
    {
        return scala.collection.GenSetLike.class.equals(this, that);
    }

    public int hashCode()
    {
        return scala.collection.GenSetLike.class.hashCode(this);
    }

    public Iterable thisCollection()
    {
        return scala.collection.IterableLike.class.thisCollection(this);
    }

    public Iterable toCollection(Object repr)
    {
        return scala.collection.IterableLike.class.toCollection(this, repr);
    }

    public void foreach(Function1 f)
    {
        scala.collection.IterableLike.class.foreach(this, f);
    }

    public boolean forall(Function1 p)
    {
        return scala.collection.IterableLike.class.forall(this, p);
    }

    public boolean exists(Function1 p)
    {
        return scala.collection.IterableLike.class.exists(this, p);
    }

    public Option find(Function1 p)
    {
        return scala.collection.IterableLike.class.find(this, p);
    }

    public Object foldRight(Object z, Function2 op)
    {
        return scala.collection.IterableLike.class.foldRight(this, z, op);
    }

    public Object reduceRight(Function2 op)
    {
        return scala.collection.IterableLike.class.reduceRight(this, op);
    }

    public Iterable toIterable()
    {
        return scala.collection.IterableLike.class.toIterable(this);
    }

    public Iterator toIterator()
    {
        return scala.collection.IterableLike.class.toIterator(this);
    }

    public Object head()
    {
        return scala.collection.IterableLike.class.head(this);
    }

    public Object slice(int from, int until)
    {
        return scala.collection.IterableLike.class.slice(this, from, until);
    }

    public Object take(int n)
    {
        return scala.collection.IterableLike.class.take(this, n);
    }

    public Object drop(int n)
    {
        return scala.collection.IterableLike.class.drop(this, n);
    }

    public Object takeWhile(Function1 p)
    {
        return scala.collection.IterableLike.class.takeWhile(this, p);
    }

    public Iterator grouped(int size)
    {
        return scala.collection.IterableLike.class.grouped(this, size);
    }

    public Iterator sliding(int size)
    {
        return scala.collection.IterableLike.class.sliding(this, size);
    }

    public Iterator sliding(int size, int step)
    {
        return scala.collection.IterableLike.class.sliding(this, size, step);
    }

    public Object takeRight(int n)
    {
        return scala.collection.IterableLike.class.takeRight(this, n);
    }

    public Object dropRight(int n)
    {
        return scala.collection.IterableLike.class.dropRight(this, n);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        scala.collection.IterableLike.class.copyToArray(this, xs, start, len);
    }

    public Object zip(GenIterable that, CanBuildFrom bf)
    {
        return scala.collection.IterableLike.class.zip(this, that, bf);
    }

    public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
    {
        return scala.collection.IterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
    }

    public Object zipWithIndex(CanBuildFrom bf)
    {
        return scala.collection.IterableLike.class.zipWithIndex(this, bf);
    }

    public boolean sameElements(GenIterable that)
    {
        return scala.collection.IterableLike.class.sameElements(this, that);
    }

    public Stream toStream()
    {
        return scala.collection.IterableLike.class.toStream(this);
    }

    public boolean canEqual(Object that)
    {
        return scala.collection.IterableLike.class.canEqual(this, that);
    }

    public IterableView view()
    {
        return scala.collection.IterableLike.class.view(this);
    }

    public IterableView view(int from, int until)
    {
        return scala.collection.IterableLike.class.view(this, from, until);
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

    public Object repr()
    {
        return scala.collection.TraversableLike.class.repr(this);
    }

    public final boolean isTraversableAgain()
    {
        return scala.collection.TraversableLike.class.isTraversableAgain(this);
    }

    public boolean hasDefiniteSize()
    {
        return scala.collection.TraversableLike.class.hasDefiniteSize(this);
    }

    public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.$plus$plus(this, that, bf);
    }

    public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
    }

    public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
    }

    public Object flatMap(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.flatMap(this, f, bf);
    }

    public Object filter(Function1 p)
    {
        return scala.collection.TraversableLike.class.filter(this, p);
    }

    public Object filterNot(Function1 p)
    {
        return scala.collection.TraversableLike.class.filterNot(this, p);
    }

    public Object collect(PartialFunction pf, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.collect(this, pf, bf);
    }

    public Tuple2 partition(Function1 p)
    {
        return scala.collection.TraversableLike.class.partition(this, p);
    }

    public Map groupBy(Function1 f)
    {
        return scala.collection.TraversableLike.class.groupBy(this, f);
    }

    public Object scan(Object z, Function2 op, CanBuildFrom cbf)
    {
        return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
    }

    public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.scanLeft(this, z, op, bf);
    }

    public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.scanRight(this, z, op, bf);
    }

    public Option headOption()
    {
        return scala.collection.TraversableLike.class.headOption(this);
    }

    public Object tail()
    {
        return scala.collection.TraversableLike.class.tail(this);
    }

    public Object last()
    {
        return scala.collection.TraversableLike.class.last(this);
    }

    public Option lastOption()
    {
        return scala.collection.TraversableLike.class.lastOption(this);
    }

    public Object init()
    {
        return scala.collection.TraversableLike.class.init(this);
    }

    public Object sliceWithKnownDelta(int from, int until, int delta)
    {
        return scala.collection.TraversableLike.class.sliceWithKnownDelta(this, from, until, delta);
    }

    public Object sliceWithKnownBound(int from, int until)
    {
        return scala.collection.TraversableLike.class.sliceWithKnownBound(this, from, until);
    }

    public Object dropWhile(Function1 p)
    {
        return scala.collection.TraversableLike.class.dropWhile(this, p);
    }

    public Tuple2 span(Function1 p)
    {
        return scala.collection.TraversableLike.class.span(this, p);
    }

    public Tuple2 splitAt(int n)
    {
        return scala.collection.TraversableLike.class.splitAt(this, n);
    }

    public Iterator tails()
    {
        return scala.collection.TraversableLike.class.tails(this);
    }

    public Iterator inits()
    {
        return scala.collection.TraversableLike.class.inits(this);
    }

    public Traversable toTraversable()
    {
        return scala.collection.TraversableLike.class.toTraversable(this);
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

    public boolean nonEmpty()
    {
        return scala.collection.TraversableOnce.class.nonEmpty(this);
    }

    public int count(Function1 p)
    {
        return scala.collection.TraversableOnce.class.count(this, p);
    }

    public Option collectFirst(PartialFunction pf)
    {
        return scala.collection.TraversableOnce.class.collectFirst(this, pf);
    }

    public Object $div$colon(Object z, Function2 op)
    {
        return scala.collection.TraversableOnce.class.$div$colon(this, z, op);
    }

    public Object $colon$bslash(Object z, Function2 op)
    {
        return scala.collection.TraversableOnce.class.$colon$bslash(this, z, op);
    }

    public Object foldLeft(Object z, Function2 op)
    {
        return scala.collection.TraversableOnce.class.foldLeft(this, z, op);
    }

    public Object reduceLeft(Function2 op)
    {
        return scala.collection.TraversableOnce.class.reduceLeft(this, op);
    }

    public Option reduceLeftOption(Function2 op)
    {
        return scala.collection.TraversableOnce.class.reduceLeftOption(this, op);
    }

    public Option reduceRightOption(Function2 op)
    {
        return scala.collection.TraversableOnce.class.reduceRightOption(this, op);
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

    public Object sum(Numeric num)
    {
        return scala.collection.TraversableOnce.class.sum(this, num);
    }

    public Object product(Numeric num)
    {
        return scala.collection.TraversableOnce.class.product(this, num);
    }

    public Object min(Ordering cmp)
    {
        return scala.collection.TraversableOnce.class.min(this, cmp);
    }

    public Object max(Ordering cmp)
    {
        return scala.collection.TraversableOnce.class.max(this, cmp);
    }

    public Object maxBy(Function1 f, Ordering cmp)
    {
        return scala.collection.TraversableOnce.class.maxBy(this, f, cmp);
    }

    public Object minBy(Function1 f, Ordering cmp)
    {
        return scala.collection.TraversableOnce.class.minBy(this, f, cmp);
    }

    public void copyToBuffer(Buffer dest)
    {
        scala.collection.TraversableOnce.class.copyToBuffer(this, dest);
    }

    public void copyToArray(Object xs, int start)
    {
        scala.collection.TraversableOnce.class.copyToArray(this, xs, start);
    }

    public void copyToArray(Object xs)
    {
        scala.collection.TraversableOnce.class.copyToArray(this, xs);
    }

    public Object toArray(ClassTag evidence$1)
    {
        return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
    }

    public List toList()
    {
        return scala.collection.TraversableOnce.class.toList(this);
    }

    public IndexedSeq toIndexedSeq()
    {
        return scala.collection.TraversableOnce.class.toIndexedSeq(this);
    }

    public scala.collection.immutable.Set toSet()
    {
        return scala.collection.TraversableOnce.class.toSet(this);
    }

    public Vector toVector()
    {
        return scala.collection.TraversableOnce.class.toVector(this);
    }

    public Map toMap(scala.Predef..less.colon.less ev)
    {
        return scala.collection.TraversableOnce.class.toMap(this, ev);
    }

    public String mkString(String start, String sep, String end)
    {
        return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
    }

    public String mkString(String sep)
    {
        return scala.collection.TraversableOnce.class.mkString(this, sep);
    }

    public String mkString()
    {
        return scala.collection.TraversableOnce.class.mkString(this);
    }

    public StringBuilder addString(StringBuilder b, String start, String sep, String end)
    {
        return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
    }

    public StringBuilder addString(StringBuilder b, String sep)
    {
        return scala.collection.TraversableOnce.class.addString(this, b, sep);
    }

    public StringBuilder addString(StringBuilder b)
    {
        return scala.collection.TraversableOnce.class.addString(this, b);
    }

    /**
     * @deprecated Method $div$colon$bslash is deprecated
     */

    public Object $div$colon$bslash(Object z, Function2 op)
    {
        return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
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

    public int scala$collection$mutable$TreeSet$$super$size()
    {
        return scala.collection.TraversableOnce.class.size(this);
    }

    public Ordering ordering()
    {
        return ordering;
    }

    private Option base()
    {
        return base;
    }

    private void base_$eq(Option x$1)
    {
        base = x$1;
    }

    public Option scala$collection$mutable$TreeSet$$from()
    {
        return scala$collection$mutable$TreeSet$$from;
    }

    private void scala$collection$mutable$TreeSet$$from_$eq(Option x$1)
    {
        scala$collection$mutable$TreeSet$$from = x$1;
    }

    public Option scala$collection$mutable$TreeSet$$until()
    {
        return scala$collection$mutable$TreeSet$$until;
    }

    private void scala$collection$mutable$TreeSet$$until_$eq(Option x$1)
    {
        scala$collection$mutable$TreeSet$$until = x$1;
    }

    private AVLTree avl()
    {
        return avl;
    }

    private void avl_$eq(AVLTree x$1)
    {
        avl = x$1;
    }

    public int scala$collection$mutable$TreeSet$$cardinality()
    {
        return scala$collection$mutable$TreeSet$$cardinality;
    }

    private void scala$collection$mutable$TreeSet$$cardinality_$eq(int x$1)
    {
        scala$collection$mutable$TreeSet$$cardinality = x$1;
    }

    public TreeSet resolve()
    {
        Option option;
        return (TreeSet)((option = base()).isEmpty() ? this : option.get());
    }

    public boolean scala$collection$mutable$TreeSet$$isLeftAcceptable(Option from, Ordering ordering, Object a)
    {
        Object obj;
        Object obj1;
        Object obj2 = from.isEmpty() ? ((Object) (None$.MODULE$)) : ((Object) (new Some(BoxesRunTime.boxToBoolean(ordering.gteq(a, obj = from.get())))));
        obj1 = obj2;
        return BoxesRunTime.unboxToBoolean(((Option) (obj2)).isEmpty() ? ((Object) (BoxesRunTime.boxToBoolean(true))) : ((Option) (obj1)).get());
    }

    public boolean scala$collection$mutable$TreeSet$$isRightAcceptable(Option until, Ordering ordering, Object a)
    {
        Object obj;
        Object obj1;
        Object obj2 = until.isEmpty() ? ((Object) (None$.MODULE$)) : ((Object) (new Some(BoxesRunTime.boxToBoolean(ordering.lt(a, obj = until.get())))));
        obj1 = obj2;
        return BoxesRunTime.unboxToBoolean(((Option) (obj2)).isEmpty() ? ((Object) (BoxesRunTime.boxToBoolean(true))) : ((Option) (obj1)).get());
    }

    public int size()
    {
        Option option;
        Object obj;
        Object obj1 = (option = base()).isEmpty() ? ((Object) (None$.MODULE$)) : ((Object) (new Some(((BoxesRunTime) (option.get())).boxToInteger(scala.collection.TraversableOnce.class.size(this)))));
        obj = obj1;
        return BoxesRunTime.unboxToInt(((Option) (obj1)).isEmpty() ? ((Object) (BoxesRunTime.boxToInteger(scala$collection$mutable$TreeSet$$cardinality()))) : ((Option) (obj)).get());
    }

    public String stringPrefix()
    {
        return "TreeSet";
    }

    public TreeSet empty()
    {
        return TreeSet$.MODULE$.empty(ordering());
    }

    public TreeSet rangeImpl(Option from, Option until)
    {
        return new TreeSet(new Some(this), from, until, ordering());
    }

    public TreeSet $minus$eq(Object elem)
    {
        try
        {
            resolve().avl_$eq(resolve().avl().remove(elem, ordering()));
            resolve().scala$collection$mutable$TreeSet$$cardinality_$eq(resolve().scala$collection$mutable$TreeSet$$cardinality() - 1);
        }
        catch(NoSuchElementException _ex) { }
        return this;
    }

    public TreeSet $plus$eq(Object elem)
    {
        try
        {
            resolve().avl_$eq(resolve().avl().insert(elem, ordering()));
            resolve().scala$collection$mutable$TreeSet$$cardinality_$eq(resolve().scala$collection$mutable$TreeSet$$cardinality() + 1);
        }
        catch(IllegalArgumentException _ex) { }
        return this;
    }

    public TreeSet clone()
    {
        TreeSet clone = new TreeSet(base(), scala$collection$mutable$TreeSet$$from(), scala$collection$mutable$TreeSet$$until(), ordering());
        clone.avl_$eq(resolve().avl());
        clone.scala$collection$mutable$TreeSet$$cardinality_$eq(resolve().scala$collection$mutable$TreeSet$$cardinality());
        return clone;
    }

    public boolean contains(Object elem)
    {
        return scala$collection$mutable$TreeSet$$isLeftAcceptable(scala$collection$mutable$TreeSet$$from(), ordering(), elem) && scala$collection$mutable$TreeSet$$isRightAcceptable(scala$collection$mutable$TreeSet$$until(), ordering(), elem) && resolve().avl().contains(elem, ordering());
    }

    public Iterator iterator()
    {
        return resolve().avl().iterator().dropWhile(new Serializable() {

            public final boolean apply(Object e)
            {
                return !$outer.scala$collection$mutable$TreeSet$$isLeftAcceptable($outer.scala$collection$mutable$TreeSet$$from(), $outer.ordering(), e);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(v1));
            }

            public static final long serialVersionUID = 0L;
            private final TreeSet $outer;

            public 
            {
                if(TreeSet.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TreeSet.this;
                    super();
                    return;
                }
            }
        }
).takeWhile(new Serializable() {

            public final boolean apply(Object e)
            {
                return $outer.scala$collection$mutable$TreeSet$$isRightAcceptable($outer.scala$collection$mutable$TreeSet$$until(), $outer.ordering(), e);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply(v1));
            }

            public static final long serialVersionUID = 0L;
            private final TreeSet $outer;

            public 
            {
                if(TreeSet.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TreeSet.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public volatile GenMap toMap(scala.Predef..less.colon.less ev)
    {
        return toMap(ev);
    }

    public volatile GenSet toSet()
    {
        return toSet();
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

    public volatile scala.collection.mutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Iterable seq()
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

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile scala.collection.mutable.SetLike $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile Sorted rangeImpl(Option from, Option until)
    {
        return rangeImpl(from, until);
    }

    public volatile SortedSet rangeImpl(Option from, Option until)
    {
        return rangeImpl(from, until);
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

    public volatile scala.collection.mutable.SortedSet empty()
    {
        return empty();
    }

    public TreeSet(Ordering ordering)
    {
        this.ordering = ordering;
        super();
        scala.Function1.class.$init$(this);
        scala.collection.GenTraversableOnce.class.$init$(this);
        scala.collection.TraversableOnce.class.$init$(this);
        scala.collection.Parallelizable.class.$init$(this);
        scala.collection.TraversableLike.class.$init$(this);
        scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
        scala.collection.GenTraversable.class.$init$(this);
        scala.collection.Traversable.class.$init$(this);
        scala.collection.GenIterable.class.$init$(this);
        scala.collection.IterableLike.class.$init$(this);
        scala.collection.Iterable.class.$init$(this);
        scala.collection.GenSetLike.class.$init$(this);
        scala.collection.generic.GenericSetTemplate.class.$init$(this);
        scala.collection.GenSet.class.$init$(this);
        scala.collection.generic.Subtractable.class.$init$(this);
        scala.collection.SetLike.class.$init$(this);
        scala.collection.Set.class.$init$(this);
        scala.collection.generic.Sorted.class.$init$(this);
        scala.collection.SortedSetLike.class.$init$(this);
        scala.collection.SortedSet.class.$init$(this);
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
        scala.collection.generic.Shrinkable.class.$init$(this);
        Cloneable.class.$init$(this);
        SetLike.class.$init$(this);
        Set.class.$init$(this);
        SortedSet.class.$init$(this);
        base = None$.MODULE$;
        scala$collection$mutable$TreeSet$$from = None$.MODULE$;
        scala$collection$mutable$TreeSet$$until = None$.MODULE$;
        avl = Leaf$.MODULE$;
        scala$collection$mutable$TreeSet$$cardinality = 0;
    }

    private TreeSet(Option base, Option from, Option until, Ordering ordering)
    {
        this(ordering);
        base_$eq(base);
        scala$collection$mutable$TreeSet$$from_$eq(from);
        scala$collection$mutable$TreeSet$$until_$eq(until);
    }

    private final Ordering ordering;
    private Option base;
    private Option scala$collection$mutable$TreeSet$$from;
    private Option scala$collection$mutable$TreeSet$$until;
    private AVLTree avl;
    private int scala$collection$mutable$TreeSet$$cardinality;
}
