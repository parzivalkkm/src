// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeSet.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.*;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            SortedSet, TreeSet$, RedBlackTree$, Set, 
//            RedBlackTree, Stream, Map, List, 
//            IndexedSeq, Vector, Traversable, Iterable

public class TreeSet
    implements scala.collection.immutable.SortedSet, Serializable
{

    public static Builder implicitBuilder(Ordering ordering1)
    {
        return TreeSet$.MODULE$.implicitBuilder(ordering1);
    }

    public static CanBuildFrom newCanBuildFrom(Ordering ordering1)
    {
        return TreeSet$.MODULE$.newCanBuildFrom(ordering1);
    }

    public boolean scala$collection$SortedSetLike$$super$subsetOf(GenSet that)
    {
        return scala.collection.GenSetLike.class.subsetOf(this, that);
    }

    public SortedSet keySet()
    {
        return scala.collection.SortedSetLike.class.keySet(this);
    }

    public boolean subsetOf(GenSet that)
    {
        return scala.collection.SortedSetLike.class.subsetOf(this, that);
    }

    public int compare(Object k0, Object k1)
    {
        return scala.collection.generic.Sorted.class.compare(this, k0, k1);
    }

    public boolean hasAll(Iterator j)
    {
        return scala.collection.generic.Sorted.class.hasAll(this, j);
    }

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

    public Object scala$collection$SetLike$$super$map(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.map(this, f, bf);
    }

    public Builder newBuilder()
    {
        return scala.collection.SetLike.class.newBuilder(this);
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

    public Set $plus(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.SetLike.class.$plus(this, elem1, elem2, elems);
    }

    public Set $plus$plus(GenTraversableOnce elems)
    {
        return scala.collection.SetLike.class.$plus$plus(this, elems);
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

    public Subtractable $minus(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Subtractable.class.$minus(this, elem1, elem2, elems);
    }

    public Subtractable $minus$minus(GenTraversableOnce xs)
    {
        return scala.collection.generic.Subtractable.class.$minus$minus(this, xs);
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

    public Ordering ordering()
    {
        return ordering;
    }

    public String stringPrefix()
    {
        return "TreeSet";
    }

    public int size()
    {
        return RedBlackTree$.MODULE$.count(tree);
    }

    public Object head()
    {
        return RedBlackTree$.MODULE$.smallest(tree).key();
    }

    public Option headOption()
    {
        return ((Option) (RedBlackTree$.MODULE$.isEmpty(tree) ? None$.MODULE$ : new Some(head())));
    }

    public Object last()
    {
        return RedBlackTree$.MODULE$.greatest(tree).key();
    }

    public Option lastOption()
    {
        return ((Option) (RedBlackTree$.MODULE$.isEmpty(tree) ? None$.MODULE$ : new Some(last())));
    }

    public TreeSet tail()
    {
        return new TreeSet(RedBlackTree$.MODULE$.delete(tree, firstKey(), ordering()), ordering());
    }

    public TreeSet init()
    {
        return new TreeSet(RedBlackTree$.MODULE$.delete(tree, lastKey(), ordering()), ordering());
    }

    public TreeSet drop(int n)
    {
        return n > 0 ? n < size() ? newSet(RedBlackTree$.MODULE$.drop(tree, n, ordering())) : empty() : this;
    }

    public TreeSet take(int n)
    {
        return n > 0 ? n < size() ? newSet(RedBlackTree$.MODULE$.take(tree, n, ordering())) : this : empty();
    }

    public TreeSet slice(int from, int until)
    {
        return until > from ? from > 0 ? until < size() ? newSet(RedBlackTree$.MODULE$.slice(tree, from, until, ordering())) : drop(from) : take(until) : empty();
    }

    public TreeSet dropRight(int n)
    {
        return take(size() - n);
    }

    public TreeSet takeRight(int n)
    {
        return drop(size() - n);
    }

    public Tuple2 splitAt(int n)
    {
        return new Tuple2(take(n), drop(n));
    }

    private int countWhile(Function1 p)
    {
        int result = 0;
        for(Iterator it = iterator(); it.hasNext() && BoxesRunTime.unboxToBoolean(p.apply(it.next()));)
            result++;

        return result;
    }

    public TreeSet dropWhile(Function1 p)
    {
        return drop(countWhile(p));
    }

    public TreeSet takeWhile(Function1 p)
    {
        return take(countWhile(p));
    }

    public Tuple2 span(Function1 p)
    {
        return splitAt(countWhile(p));
    }

    /**
     * @deprecated Method isSmaller is deprecated
     */

    public boolean isSmaller(Object x, Object y)
    {
        return compare(x, y) < 0;
    }

    private TreeSet newSet(RedBlackTree.Tree t)
    {
        return new TreeSet(t, ordering());
    }

    public TreeSet empty()
    {
        return TreeSet$.MODULE$.empty(ordering());
    }

    public TreeSet $plus(Object elem)
    {
        return newSet(RedBlackTree$.MODULE$.update(tree, elem, BoxedUnit.UNIT, false, ordering()));
    }

    public TreeSet insert(Object elem)
    {
        Predef$.MODULE$.assert(!RedBlackTree$.MODULE$.contains(tree, elem, ordering()));
        return newSet(RedBlackTree$.MODULE$.update(tree, elem, BoxedUnit.UNIT, false, ordering()));
    }

    public TreeSet $minus(Object elem)
    {
        return RedBlackTree$.MODULE$.contains(tree, elem, ordering()) ? newSet(RedBlackTree$.MODULE$.delete(tree, elem, ordering())) : this;
    }

    public boolean contains(Object elem)
    {
        return RedBlackTree$.MODULE$.contains(tree, elem, ordering());
    }

    public Iterator iterator()
    {
        return RedBlackTree$.MODULE$.keysIterator(tree);
    }

    public void foreach(Function1 f)
    {
        RedBlackTree$.MODULE$.foreachKey(tree, f);
    }

    public TreeSet rangeImpl(Option from, Option until)
    {
        return newSet(RedBlackTree$.MODULE$.rangeImpl(tree, from, until, ordering()));
    }

    public TreeSet range(Object from, Object until)
    {
        return newSet(RedBlackTree$.MODULE$.range(tree, from, until, ordering()));
    }

    public TreeSet from(Object from)
    {
        return newSet(RedBlackTree$.MODULE$.from(tree, from, ordering()));
    }

    public TreeSet to(Object to)
    {
        return newSet(RedBlackTree$.MODULE$.to(tree, to, ordering()));
    }

    public TreeSet until(Object until)
    {
        return newSet(RedBlackTree$.MODULE$.until(tree, until, ordering()));
    }

    public Object firstKey()
    {
        return head();
    }

    public Object lastKey()
    {
        return last();
    }

    public volatile GenMap toMap(scala.Predef..less.colon.less ev)
    {
        return toMap(ev);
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

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Traversable seq()
    {
        return seq();
    }

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Iterable seq()
    {
        return seq();
    }

    public volatile Set seq()
    {
        return seq();
    }

    public volatile GenSet toSet()
    {
        return toSet();
    }

    public volatile Sorted until(Object until)
    {
        return until(until);
    }

    public volatile SortedSet until(Object until)
    {
        return until(until);
    }

    public volatile Sorted to(Object to)
    {
        return to(to);
    }

    public volatile Sorted from(Object from)
    {
        return from(from);
    }

    public volatile SortedSet from(Object from)
    {
        return from(from);
    }

    public volatile Sorted range(Object from, Object until)
    {
        return range(from, until);
    }

    public volatile SortedSet range(Object from, Object until)
    {
        return range(from, until);
    }

    public volatile Sorted rangeImpl(Option from, Option until)
    {
        return rangeImpl(from, until);
    }

    public volatile SortedSet rangeImpl(Option from, Option until)
    {
        return rangeImpl(from, until);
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

    public volatile SortedSet empty()
    {
        return empty();
    }

    public volatile scala.collection.immutable.SortedSet empty()
    {
        return empty();
    }

    public volatile Object takeWhile(Function1 p)
    {
        return takeWhile(p);
    }

    public volatile Object dropWhile(Function1 p)
    {
        return dropWhile(p);
    }

    public volatile Object takeRight(int n)
    {
        return takeRight(n);
    }

    public volatile Object dropRight(int n)
    {
        return dropRight(n);
    }

    public volatile Object slice(int from, int until)
    {
        return slice(from, until);
    }

    public volatile Object take(int n)
    {
        return take(n);
    }

    public volatile Object drop(int n)
    {
        return drop(n);
    }

    public volatile Object init()
    {
        return init();
    }

    public volatile Object tail()
    {
        return tail();
    }

    private TreeSet(RedBlackTree.Tree tree, Ordering ordering)
    {
        this.tree = tree;
        this.ordering = ordering;
        super();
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
        Set.class.$init$(this);
        scala.collection.generic.Sorted.class.$init$(this);
        scala.collection.SortedSetLike.class.$init$(this);
        scala.collection.SortedSet.class.$init$(this);
        SortedSet.class.$init$(this);
    }

    public TreeSet(Ordering ordering)
    {
        this(null, ordering);
    }

    public static final long serialVersionUID = 0xb117552038db580bL;
    private final RedBlackTree.Tree tree;
    private final Ordering ordering;
}
