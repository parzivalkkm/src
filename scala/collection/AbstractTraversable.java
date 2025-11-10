// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Traversable.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;

// Referenced classes of package scala.collection:
//            Traversable, TraversableOnce, TraversableLike, GenTraversable, 
//            GenTraversableOnce, Iterator, TraversableView, Parallel, 
//            Iterable, Seq, GenMap, GenSet, 
//            GenSeq, GenIterable

public abstract class AbstractTraversable
    implements Traversable
{

    public GenericCompanion companion()
    {
        return Traversable.class.companion(this);
    }

    public Traversable seq()
    {
        return Traversable.class.seq(this);
    }

    public Builder newBuilder()
    {
        return scala.collection.generic.GenericTraversableTemplate.class.newBuilder(this);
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
        return TraversableLike.class.repr(this);
    }

    public final boolean isTraversableAgain()
    {
        return TraversableLike.class.isTraversableAgain(this);
    }

    public Traversable thisCollection()
    {
        return TraversableLike.class.thisCollection(this);
    }

    public Traversable toCollection(Object repr)
    {
        return TraversableLike.class.toCollection(this, repr);
    }

    public Combiner parCombiner()
    {
        return TraversableLike.class.parCombiner(this);
    }

    public boolean isEmpty()
    {
        return TraversableLike.class.isEmpty(this);
    }

    public boolean hasDefiniteSize()
    {
        return TraversableLike.class.hasDefiniteSize(this);
    }

    public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
    {
        return TraversableLike.class.$plus$plus(this, that, bf);
    }

    public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
    {
        return TraversableLike.class.$plus$plus$colon(this, that, bf);
    }

    public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
    {
        return TraversableLike.class.$plus$plus$colon(this, that, bf);
    }

    public Object map(Function1 f, CanBuildFrom bf)
    {
        return TraversableLike.class.map(this, f, bf);
    }

    public Object flatMap(Function1 f, CanBuildFrom bf)
    {
        return TraversableLike.class.flatMap(this, f, bf);
    }

    public Object filter(Function1 p)
    {
        return TraversableLike.class.filter(this, p);
    }

    public Object filterNot(Function1 p)
    {
        return TraversableLike.class.filterNot(this, p);
    }

    public Object collect(PartialFunction pf, CanBuildFrom bf)
    {
        return TraversableLike.class.collect(this, pf, bf);
    }

    public Tuple2 partition(Function1 p)
    {
        return TraversableLike.class.partition(this, p);
    }

    public Map groupBy(Function1 f)
    {
        return TraversableLike.class.groupBy(this, f);
    }

    public boolean forall(Function1 p)
    {
        return TraversableLike.class.forall(this, p);
    }

    public boolean exists(Function1 p)
    {
        return TraversableLike.class.exists(this, p);
    }

    public Option find(Function1 p)
    {
        return TraversableLike.class.find(this, p);
    }

    public Object scan(Object z, Function2 op, CanBuildFrom cbf)
    {
        return TraversableLike.class.scan(this, z, op, cbf);
    }

    public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
    {
        return TraversableLike.class.scanLeft(this, z, op, bf);
    }

    public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
    {
        return TraversableLike.class.scanRight(this, z, op, bf);
    }

    public Object head()
    {
        return TraversableLike.class.head(this);
    }

    public Option headOption()
    {
        return TraversableLike.class.headOption(this);
    }

    public Object tail()
    {
        return TraversableLike.class.tail(this);
    }

    public Object last()
    {
        return TraversableLike.class.last(this);
    }

    public Option lastOption()
    {
        return TraversableLike.class.lastOption(this);
    }

    public Object init()
    {
        return TraversableLike.class.init(this);
    }

    public Object take(int n)
    {
        return TraversableLike.class.take(this, n);
    }

    public Object drop(int n)
    {
        return TraversableLike.class.drop(this, n);
    }

    public Object slice(int from, int until)
    {
        return TraversableLike.class.slice(this, from, until);
    }

    public Object sliceWithKnownDelta(int from, int until, int delta)
    {
        return TraversableLike.class.sliceWithKnownDelta(this, from, until, delta);
    }

    public Object sliceWithKnownBound(int from, int until)
    {
        return TraversableLike.class.sliceWithKnownBound(this, from, until);
    }

    public Object takeWhile(Function1 p)
    {
        return TraversableLike.class.takeWhile(this, p);
    }

    public Object dropWhile(Function1 p)
    {
        return TraversableLike.class.dropWhile(this, p);
    }

    public Tuple2 span(Function1 p)
    {
        return TraversableLike.class.span(this, p);
    }

    public Tuple2 splitAt(int n)
    {
        return TraversableLike.class.splitAt(this, n);
    }

    public Iterator tails()
    {
        return TraversableLike.class.tails(this);
    }

    public Iterator inits()
    {
        return TraversableLike.class.inits(this);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        TraversableLike.class.copyToArray(this, xs, start, len);
    }

    public Traversable toTraversable()
    {
        return TraversableLike.class.toTraversable(this);
    }

    public Iterator toIterator()
    {
        return TraversableLike.class.toIterator(this);
    }

    public Stream toStream()
    {
        return TraversableLike.class.toStream(this);
    }

    public Object to(CanBuildFrom cbf)
    {
        return TraversableLike.class.to(this, cbf);
    }

    public String toString()
    {
        return TraversableLike.class.toString(this);
    }

    public String stringPrefix()
    {
        return TraversableLike.class.stringPrefix(this);
    }

    public TraversableView view()
    {
        return TraversableLike.class.view(this);
    }

    public TraversableView view(int from, int until)
    {
        return TraversableLike.class.view(this, from, until);
    }

    public FilterMonadic withFilter(Function1 p)
    {
        return TraversableLike.class.withFilter(this, p);
    }

    public Parallel par()
    {
        return Parallelizable.class.par(this);
    }

    public List reversed()
    {
        return TraversableOnce.class.reversed(this);
    }

    public int size()
    {
        return TraversableOnce.class.size(this);
    }

    public boolean nonEmpty()
    {
        return TraversableOnce.class.nonEmpty(this);
    }

    public int count(Function1 p)
    {
        return TraversableOnce.class.count(this, p);
    }

    public Option collectFirst(PartialFunction pf)
    {
        return TraversableOnce.class.collectFirst(this, pf);
    }

    public Object $div$colon(Object z, Function2 op)
    {
        return TraversableOnce.class.$div$colon(this, z, op);
    }

    public Object $colon$bslash(Object z, Function2 op)
    {
        return TraversableOnce.class.$colon$bslash(this, z, op);
    }

    public Object foldLeft(Object z, Function2 op)
    {
        return TraversableOnce.class.foldLeft(this, z, op);
    }

    public Object foldRight(Object z, Function2 op)
    {
        return TraversableOnce.class.foldRight(this, z, op);
    }

    public Object reduceLeft(Function2 op)
    {
        return TraversableOnce.class.reduceLeft(this, op);
    }

    public Object reduceRight(Function2 op)
    {
        return TraversableOnce.class.reduceRight(this, op);
    }

    public Option reduceLeftOption(Function2 op)
    {
        return TraversableOnce.class.reduceLeftOption(this, op);
    }

    public Option reduceRightOption(Function2 op)
    {
        return TraversableOnce.class.reduceRightOption(this, op);
    }

    public Object reduce(Function2 op)
    {
        return TraversableOnce.class.reduce(this, op);
    }

    public Option reduceOption(Function2 op)
    {
        return TraversableOnce.class.reduceOption(this, op);
    }

    public Object fold(Object z, Function2 op)
    {
        return TraversableOnce.class.fold(this, z, op);
    }

    public Object aggregate(Object z, Function2 seqop, Function2 combop)
    {
        return TraversableOnce.class.aggregate(this, z, seqop, combop);
    }

    public Object sum(Numeric num)
    {
        return TraversableOnce.class.sum(this, num);
    }

    public Object product(Numeric num)
    {
        return TraversableOnce.class.product(this, num);
    }

    public Object min(Ordering cmp)
    {
        return TraversableOnce.class.min(this, cmp);
    }

    public Object max(Ordering cmp)
    {
        return TraversableOnce.class.max(this, cmp);
    }

    public Object maxBy(Function1 f, Ordering cmp)
    {
        return TraversableOnce.class.maxBy(this, f, cmp);
    }

    public Object minBy(Function1 f, Ordering cmp)
    {
        return TraversableOnce.class.minBy(this, f, cmp);
    }

    public void copyToBuffer(Buffer dest)
    {
        TraversableOnce.class.copyToBuffer(this, dest);
    }

    public void copyToArray(Object xs, int start)
    {
        TraversableOnce.class.copyToArray(this, xs, start);
    }

    public void copyToArray(Object xs)
    {
        TraversableOnce.class.copyToArray(this, xs);
    }

    public Object toArray(ClassTag evidence$1)
    {
        return TraversableOnce.class.toArray(this, evidence$1);
    }

    public List toList()
    {
        return TraversableOnce.class.toList(this);
    }

    public Iterable toIterable()
    {
        return TraversableOnce.class.toIterable(this);
    }

    public Seq toSeq()
    {
        return TraversableOnce.class.toSeq(this);
    }

    public IndexedSeq toIndexedSeq()
    {
        return TraversableOnce.class.toIndexedSeq(this);
    }

    public Buffer toBuffer()
    {
        return TraversableOnce.class.toBuffer(this);
    }

    public Set toSet()
    {
        return TraversableOnce.class.toSet(this);
    }

    public Vector toVector()
    {
        return TraversableOnce.class.toVector(this);
    }

    public Map toMap(scala.Predef..less.colon.less ev)
    {
        return TraversableOnce.class.toMap(this, ev);
    }

    public String mkString(String start, String sep, String end)
    {
        return TraversableOnce.class.mkString(this, start, sep, end);
    }

    public String mkString(String sep)
    {
        return TraversableOnce.class.mkString(this, sep);
    }

    public String mkString()
    {
        return TraversableOnce.class.mkString(this);
    }

    public StringBuilder addString(StringBuilder b, String start, String sep, String end)
    {
        return TraversableOnce.class.addString(this, b, start, sep, end);
    }

    public StringBuilder addString(StringBuilder b, String sep)
    {
        return TraversableOnce.class.addString(this, b, sep);
    }

    public StringBuilder addString(StringBuilder b)
    {
        return TraversableOnce.class.addString(this, b);
    }

    /**
     * @deprecated Method $div$colon$bslash is deprecated
     */

    public Object $div$colon$bslash(Object z, Function2 op)
    {
        return GenTraversableOnce.class.$div$colon$bslash(this, z, op);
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

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public AbstractTraversable()
    {
        GenTraversableOnce.class.$init$(this);
        TraversableOnce.class.$init$(this);
        Parallelizable.class.$init$(this);
        TraversableLike.class.$init$(this);
        scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
        GenTraversable.class.$init$(this);
        Traversable.class.$init$(this);
    }
}
