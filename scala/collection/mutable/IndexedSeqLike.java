// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedSeqLike.scala

package scala.collection.mutable;

import scala.Function0;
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
import scala.collection.GenSeqLike;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.IterableViewLike;
import scala.collection.Iterator;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.collection.SeqView;
import scala.collection.SeqViewLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.TraversableViewLike;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.SliceInterval;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Range;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.parallel.Combiner;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            IndexedSeq, IndexedSeqView, Builder, StringBuilder, 
//            Buffer, SeqLike, Traversable, Iterable, 
//            Seq

public interface IndexedSeqLike
    extends scala.collection.IndexedSeqLike
{

    public abstract scala.collection.mutable.IndexedSeq thisCollection();

    public abstract scala.collection.mutable.IndexedSeq toCollection(Object obj);

    public abstract void update(int i, Object obj);

    public abstract IndexedSeqView view();

    public abstract IndexedSeqView view(int i, int j);

    // Unreferenced inner class scala/collection/mutable/IndexedSeqLike$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements IndexedSeqView
    {
            private class class
            {

                public static scala.collection.mutable.IndexedSeq thisCollection(IndexedSeqLike $this)
                {
                    return (scala.collection.mutable.IndexedSeq)$this;
                }

                public static scala.collection.mutable.IndexedSeq toCollection(IndexedSeqLike $this, Object repr)
                {
                    return (scala.collection.mutable.IndexedSeq)repr;
                }

                public static IndexedSeqView view(IndexedSeqLike $this)
                {
                    return $this. new IndexedSeqView()     public class .anon._cls1
        implements IndexedSeqView
    {;
                }

                public static IndexedSeqView view(IndexedSeqLike $this, int from, int until)
                {
                    return $this.view().slice(from, until);
                }

                public static void $init$(IndexedSeqLike indexedseqlike)
                {
                }
            }


        private Object underlying$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                underlying = $outer.repr();
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return underlying;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public IndexedSeqView.Transformed newFiltered(Function1 p)
        {
            return IndexedSeqView.class.newFiltered(this, p);
        }

        public IndexedSeqView.Transformed newSliced(SliceInterval _endpoints)
        {
            return IndexedSeqView.class.newSliced(this, _endpoints);
        }

        public IndexedSeqView.Transformed newDroppedWhile(Function1 p)
        {
            return IndexedSeqView.class.newDroppedWhile(this, p);
        }

        public IndexedSeqView.Transformed newTakenWhile(Function1 p)
        {
            return IndexedSeqView.class.newTakenWhile(this, p);
        }

        public IndexedSeqView.Transformed newReversed()
        {
            return IndexedSeqView.class.newReversed(this);
        }

        public IndexedSeqView filter(Function1 p)
        {
            return IndexedSeqView.class.filter(this, p);
        }

        public IndexedSeqView init()
        {
            return IndexedSeqView.class.init(this);
        }

        public IndexedSeqView drop(int n)
        {
            return IndexedSeqView.class.drop(this, n);
        }

        public IndexedSeqView take(int n)
        {
            return IndexedSeqView.class.take(this, n);
        }

        public IndexedSeqView slice(int from, int until)
        {
            return IndexedSeqView.class.slice(this, from, until);
        }

        public IndexedSeqView dropWhile(Function1 p)
        {
            return IndexedSeqView.class.dropWhile(this, p);
        }

        public IndexedSeqView takeWhile(Function1 p)
        {
            return IndexedSeqView.class.takeWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return IndexedSeqView.class.span(this, p);
        }

        public Tuple2 splitAt(int n)
        {
            return IndexedSeqView.class.splitAt(this, n);
        }

        public IndexedSeqView reverse()
        {
            return IndexedSeqView.class.reverse(this);
        }

        public scala.collection.SeqViewLike.Transformed newForced(Function0 xs)
        {
            return scala.collection.SeqViewLike.class.newForced(this, xs);
        }

        public scala.collection.SeqViewLike.Transformed newAppended(GenTraversable that)
        {
            return scala.collection.SeqViewLike.class.newAppended(this, that);
        }

        public scala.collection.SeqViewLike.Transformed newMapped(Function1 f)
        {
            return scala.collection.SeqViewLike.class.newMapped(this, f);
        }

        public scala.collection.SeqViewLike.Transformed newFlatMapped(Function1 f)
        {
            return scala.collection.SeqViewLike.class.newFlatMapped(this, f);
        }

        public scala.collection.SeqViewLike.Transformed newZipped(GenIterable that)
        {
            return scala.collection.SeqViewLike.class.newZipped(this, that);
        }

        public scala.collection.SeqViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return scala.collection.SeqViewLike.class.newZippedAll(this, that, _thisElem, _thatElem);
        }

        public scala.collection.SeqViewLike.Transformed newPatched(int _from, GenSeq _patch, int _replaced)
        {
            return scala.collection.SeqViewLike.class.newPatched(this, _from, _patch, _replaced);
        }

        public scala.collection.SeqViewLike.Transformed newPrepended(Object elem)
        {
            return scala.collection.SeqViewLike.class.newPrepended(this, elem);
        }

        public scala.collection.SeqViewLike.Transformed newTaken(int n)
        {
            return scala.collection.SeqViewLike.class.newTaken(this, n);
        }

        public scala.collection.SeqViewLike.Transformed newDropped(int n)
        {
            return scala.collection.SeqViewLike.class.newDropped(this, n);
        }

        public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
        {
            return scala.collection.SeqViewLike.class.patch(this, from, patch, replaced, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqViewLike.class.padTo(this, len, elem, bf);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.SeqViewLike.class.reverseMap(this, f, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqViewLike.class.updated(this, index, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqViewLike.class.$plus$colon(this, elem, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return scala.collection.SeqViewLike.class.$colon$plus(this, elem, bf);
        }

        public Object union(GenSeq that, CanBuildFrom bf)
        {
            return scala.collection.SeqViewLike.class.union(this, that, bf);
        }

        public SeqView diff(GenSeq that)
        {
            return scala.collection.SeqViewLike.class.diff(this, that);
        }

        public SeqView intersect(GenSeq that)
        {
            return scala.collection.SeqViewLike.class.intersect(this, that);
        }

        public SeqView sorted(Ordering ord)
        {
            return scala.collection.SeqViewLike.class.sorted(this, ord);
        }

        public String stringPrefix()
        {
            return scala.collection.SeqViewLike.class.stringPrefix(this);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return scala.collection.IterableViewLike.class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return scala.collection.IterableViewLike.class.zipWithIndex(this, bf);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return scala.collection.IterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Iterator grouped(int size)
        {
            return scala.collection.IterableViewLike.class.grouped(this, size);
        }

        public Iterator sliding(int size, int step)
        {
            return scala.collection.IterableViewLike.class.sliding(this, size, step);
        }

        public Builder newBuilder()
        {
            return scala.collection.TraversableViewLike.class.newBuilder(this);
        }

        public String viewIdentifier()
        {
            return scala.collection.TraversableViewLike.class.viewIdentifier(this);
        }

        public String viewIdString()
        {
            return scala.collection.TraversableViewLike.class.viewIdString(this);
        }

        public Object force(CanBuildFrom bf)
        {
            return scala.collection.TraversableViewLike.class.force(this, bf);
        }

        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
        {
            return scala.collection.TraversableViewLike.class.$plus$plus(this, xs, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableViewLike.class.map(this, f, bf);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return scala.collection.TraversableViewLike.class.collect(this, pf, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return scala.collection.TraversableViewLike.class.flatMap(this, f, bf);
        }

        public scala.collection.TraversableViewLike.Transformed flatten(Function1 asTraversable)
        {
            return scala.collection.TraversableViewLike.class.flatten(this, asTraversable);
        }

        public TraversableView withFilter(Function1 p)
        {
            return scala.collection.TraversableViewLike.class.withFilter(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.TraversableViewLike.class.partition(this, p);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableViewLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return scala.collection.TraversableViewLike.class.scanRight(this, z, op, bf);
        }

        public Map groupBy(Function1 f)
        {
            return scala.collection.TraversableViewLike.class.groupBy(this, f);
        }

        public Tuple2 unzip(Function1 asPair)
        {
            return scala.collection.TraversableViewLike.class.unzip(this, asPair);
        }

        public Tuple3 unzip3(Function1 asTriple)
        {
            return scala.collection.TraversableViewLike.class.unzip3(this, asTriple);
        }

        public String toString()
        {
            return scala.collection.TraversableViewLike.class.toString(this);
        }

        public String viewToString()
        {
            return scala.collection.GenTraversableViewLike.class.viewToString(this);
        }

        public Seq thisSeq()
        {
            return scala.collection.ViewMkString.class.thisSeq(this);
        }

        public String mkString()
        {
            return scala.collection.ViewMkString.class.mkString(this);
        }

        public String mkString(String sep)
        {
            return scala.collection.ViewMkString.class.mkString(this, sep);
        }

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.ViewMkString.class.mkString(this, start, sep, end);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.ViewMkString.class.addString(this, b, start, sep, end);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$reduceLeft(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeft(this, op);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$reduceRight(Function2 op)
        {
            return scala.collection.IterableLike.class.reduceRight(this, op);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$zip(GenIterable that, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zip(this, that, bf);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$head()
        {
            return scala.collection.IterableLike.class.head(this);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$tail()
        {
            return scala.collection.TraversableLike.class.tail(this);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$last()
        {
            return scala.collection.TraversableLike.class.last(this);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$init()
        {
            return scala.collection.TraversableLike.class.init(this);
        }

        public boolean scala$collection$IndexedSeqOptimized$$super$sameElements(GenIterable that)
        {
            return scala.collection.IterableLike.class.sameElements(this, that);
        }

        public boolean scala$collection$IndexedSeqOptimized$$super$endsWith(GenSeq that)
        {
            return scala.collection.SeqLike.class.endsWith(this, that);
        }

        public boolean isEmpty()
        {
            return scala.collection.IndexedSeqOptimized.class.isEmpty(this);
        }

        public void foreach(Function1 f)
        {
            scala.collection.IndexedSeqOptimized.class.foreach(this, f);
        }

        public boolean forall(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.exists(this, p);
        }

        public Option find(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.find(this, p);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.reduceRight(this, op);
        }

        public Object head()
        {
            return scala.collection.IndexedSeqOptimized.class.head(this);
        }

        public Object tail()
        {
            return scala.collection.IndexedSeqOptimized.class.tail(this);
        }

        public Object last()
        {
            return scala.collection.IndexedSeqOptimized.class.last(this);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            scala.collection.IndexedSeqOptimized.class.copyToArray(this, xs, start, len);
        }

        public int lengthCompare(int len)
        {
            return scala.collection.IndexedSeqOptimized.class.lengthCompare(this, len);
        }

        public int segmentLength(Function1 p, int from)
        {
            return scala.collection.IndexedSeqOptimized.class.segmentLength(this, p, from);
        }

        public int indexWhere(Function1 p, int from)
        {
            return scala.collection.IndexedSeqOptimized.class.indexWhere(this, p, from);
        }

        public int lastIndexWhere(Function1 p, int end)
        {
            return scala.collection.IndexedSeqOptimized.class.lastIndexWhere(this, p, end);
        }

        public Iterator reverseIterator()
        {
            return scala.collection.IndexedSeqOptimized.class.reverseIterator(this);
        }

        public boolean startsWith(GenSeq that, int offset)
        {
            return scala.collection.IndexedSeqOptimized.class.startsWith(this, that, offset);
        }

        public boolean endsWith(GenSeq that)
        {
            return scala.collection.IndexedSeqOptimized.class.endsWith(this, that);
        }

        public GenericCompanion companion()
        {
            return IndexedSeq.class.companion(this);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return IndexedSeq.class.seq(this);
        }

        public scala.collection.mutable.IndexedSeq thisCollection()
        {
            return class.thisCollection(this);
        }

        public scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return class.toCollection(this, repr);
        }

        public IndexedSeqView view()
        {
            return class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return class.view(this, from, until);
        }

        public int hashCode()
        {
            return scala.collection.class.hashCode(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.class.toBuffer(this);
        }

        public Combiner parCombiner()
        {
            return SeqLike.class.parCombiner(this);
        }

        public scala.collection.mutable.SeqLike transform(Function1 f)
        {
            return SeqLike.class.transform(this, f);
        }

        public Object scala$collection$mutable$Cloneable$$super$clone()
        {
            return super.clone();
        }

        public Object clone()
        {
            return Cloneable.class.clone(this);
        }

        public int size()
        {
            return scala.collection.SeqLike.class.size(this);
        }

        public Iterator permutations()
        {
            return scala.collection.SeqLike.class.permutations(this);
        }

        public Iterator combinations(int n)
        {
            return scala.collection.SeqLike.class.combinations(this, n);
        }

        public int indexOfSlice(GenSeq that)
        {
            return scala.collection.SeqLike.class.indexOfSlice(this, that);
        }

        public int indexOfSlice(GenSeq that, int from)
        {
            return scala.collection.SeqLike.class.indexOfSlice(this, that, from);
        }

        public int lastIndexOfSlice(GenSeq that)
        {
            return scala.collection.SeqLike.class.lastIndexOfSlice(this, that);
        }

        public int lastIndexOfSlice(GenSeq that, int end)
        {
            return scala.collection.SeqLike.class.lastIndexOfSlice(this, that, end);
        }

        public boolean containsSlice(GenSeq that)
        {
            return scala.collection.SeqLike.class.containsSlice(this, that);
        }

        public boolean contains(Object elem)
        {
            return scala.collection.SeqLike.class.contains(this, elem);
        }

        public Object distinct()
        {
            return scala.collection.SeqLike.class.distinct(this);
        }

        public boolean corresponds(GenSeq that, Function2 p)
        {
            return scala.collection.SeqLike.class.corresponds(this, that, p);
        }

        public Object sortWith(Function2 lt)
        {
            return scala.collection.SeqLike.class.sortWith(this, lt);
        }

        public Object sortBy(Function1 f, Ordering ord)
        {
            return scala.collection.SeqLike.class.sortBy(this, f, ord);
        }

        public Seq toSeq()
        {
            return scala.collection.SeqLike.class.toSeq(this);
        }

        public Range indices()
        {
            return scala.collection.SeqLike.class.indices(this);
        }

        public boolean isDefinedAt(int idx)
        {
            return scala.collection.GenSeqLike.class.isDefinedAt(this, idx);
        }

        public int prefixLength(Function1 p)
        {
            return scala.collection.GenSeqLike.class.prefixLength(this, p);
        }

        public int indexWhere(Function1 p)
        {
            return scala.collection.GenSeqLike.class.indexWhere(this, p);
        }

        public int indexOf(Object elem)
        {
            return scala.collection.GenSeqLike.class.indexOf(this, elem);
        }

        public int indexOf(Object elem, int from)
        {
            return scala.collection.GenSeqLike.class.indexOf(this, elem, from);
        }

        public int lastIndexOf(Object elem)
        {
            return scala.collection.GenSeqLike.class.lastIndexOf(this, elem);
        }

        public int lastIndexOf(Object elem, int end)
        {
            return scala.collection.GenSeqLike.class.lastIndexOf(this, elem, end);
        }

        public int lastIndexWhere(Function1 p)
        {
            return scala.collection.GenSeqLike.class.lastIndexWhere(this, p);
        }

        public boolean startsWith(GenSeq that)
        {
            return scala.collection.GenSeqLike.class.startsWith(this, that);
        }

        public boolean equals(Object that)
        {
            return scala.collection.GenSeqLike.class.equals(this, that);
        }

        public PartialFunction orElse(PartialFunction that)
        {
            return scala.PartialFunction.class.orElse(this, that);
        }

        public PartialFunction andThen(Function1 k)
        {
            return scala.PartialFunction.class.andThen(this, k);
        }

        public Function1 lift()
        {
            return scala.PartialFunction.class.lift(this);
        }

        public Object applyOrElse(Object x, Function1 default)
        {
            return scala.PartialFunction.class.applyOrElse(this, x, default);
        }

        public Function1 runWith(Function1 action)
        {
            return scala.PartialFunction.class.runWith(this, action);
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

        public Iterable toIterable()
        {
            return scala.collection.IterableLike.class.toIterable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.IterableLike.class.toIterator(this);
        }

        public Iterator sliding(int size)
        {
            return scala.collection.IterableLike.class.sliding(this, size);
        }

        public Stream toStream()
        {
            return scala.collection.IterableLike.class.toStream(this);
        }

        public boolean canEqual(Object that)
        {
            return scala.collection.IterableLike.class.canEqual(this, that);
        }

        public Builder genericBuilder()
        {
            return scala.collection.generic.GenericTraversableTemplate.class.genericBuilder(this);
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

        public Object $plus$plus$colon(TraversableOnce that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object $plus$plus$colon(Traversable that, CanBuildFrom bf)
        {
            return scala.collection.TraversableLike.class.$plus$plus$colon(this, that, bf);
        }

        public Object filterNot(Function1 p)
        {
            return scala.collection.TraversableLike.class.filterNot(this, p);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom cbf)
        {
            return scala.collection.TraversableLike.class.scan(this, z, op, cbf);
        }

        public Option headOption()
        {
            return scala.collection.TraversableLike.class.headOption(this);
        }

        public Option lastOption()
        {
            return scala.collection.TraversableLike.class.lastOption(this);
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

        public Set toSet()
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

        public Object underlying()
        {
            return bitmap$0 ? underlying : underlying$lzycompute();
        }

        public Iterator iterator()
        {
            return $outer.iterator();
        }

        public int length()
        {
            return $outer.length();
        }

        public Object apply(int idx)
        {
            return $outer.apply(idx);
        }

        public void update(int idx, Object elem)
        {
            $outer.update(idx, elem);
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

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile Function1 andThen(Function1 g)
        {
            return andThen(g);
        }

        public volatile boolean isDefinedAt(Object x)
        {
            return isDefinedAt(BoxesRunTime.unboxToInt(x));
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile TraversableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile IterableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile SeqView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile TraversableView view()
        {
            return view();
        }

        public volatile IterableView view()
        {
            return view();
        }

        public volatile SeqView view()
        {
            return view();
        }

        public volatile Traversable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile scala.collection.IndexedSeq toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Traversable thisCollection()
        {
            return thisCollection();
        }

        public volatile Iterable thisCollection()
        {
            return thisCollection();
        }

        public volatile Seq thisCollection()
        {
            return thisCollection();
        }

        public volatile scala.collection.IndexedSeq thisCollection()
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

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile scala.collection.mutable.Seq seq()
        {
            return seq();
        }

        public volatile scala.collection.IndexedSeq seq()
        {
            return seq();
        }

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile FilterMonadic withFilter(Function1 p)
        {
            return withFilter(p);
        }

        public volatile GenTraversable flatten(Function1 asTraversable)
        {
            return flatten(asTraversable);
        }

        public volatile Object sorted(Ordering ord)
        {
            return sorted(ord);
        }

        public volatile Object intersect(GenSeq that)
        {
            return intersect(that);
        }

        public volatile Object diff(GenSeq that)
        {
            return diff(that);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newDropped(int n)
        {
            return newDropped(n);
        }

        public volatile scala.collection.IterableViewLike.Transformed newDropped(int n)
        {
            return newDropped(n);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newTaken(int n)
        {
            return newTaken(n);
        }

        public volatile scala.collection.IterableViewLike.Transformed newTaken(int n)
        {
            return newTaken(n);
        }

        public volatile scala.collection.IterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return newZippedAll(that, _thisElem, _thatElem);
        }

        public volatile scala.collection.IterableViewLike.Transformed newZipped(GenIterable that)
        {
            return newZipped(that);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return newFlatMapped(f);
        }

        public volatile scala.collection.IterableViewLike.Transformed newFlatMapped(Function1 f)
        {
            return newFlatMapped(f);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newMapped(Function1 f)
        {
            return newMapped(f);
        }

        public volatile scala.collection.IterableViewLike.Transformed newMapped(Function1 f)
        {
            return newMapped(f);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newAppended(GenTraversable that)
        {
            return newAppended(that);
        }

        public volatile scala.collection.IterableViewLike.Transformed newAppended(GenTraversable that)
        {
            return newAppended(that);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newForced(Function0 xs)
        {
            return newForced(xs);
        }

        public volatile scala.collection.IterableViewLike.Transformed newForced(Function0 xs)
        {
            return newForced(xs);
        }

        public volatile Object reverse()
        {
            return reverse();
        }

        public volatile SeqView reverse()
        {
            return reverse();
        }

        public volatile Object takeWhile(Function1 p)
        {
            return takeWhile(p);
        }

        public volatile TraversableView takeWhile(Function1 p)
        {
            return takeWhile(p);
        }

        public volatile Object dropWhile(Function1 p)
        {
            return dropWhile(p);
        }

        public volatile TraversableView dropWhile(Function1 p)
        {
            return dropWhile(p);
        }

        public volatile Object slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile TraversableView slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile Object take(int n)
        {
            return take(n);
        }

        public volatile TraversableView take(int n)
        {
            return take(n);
        }

        public volatile IterableView take(int n)
        {
            return take(n);
        }

        public volatile Object drop(int n)
        {
            return drop(n);
        }

        public volatile TraversableView drop(int n)
        {
            return drop(n);
        }

        public volatile IterableView drop(int n)
        {
            return drop(n);
        }

        public volatile Object init()
        {
            return init();
        }

        public volatile TraversableView init()
        {
            return init();
        }

        public volatile Object filter(Function1 p)
        {
            return filter(p);
        }

        public volatile TraversableView filter(Function1 p)
        {
            return filter(p);
        }

        public volatile scala.collection.SeqViewLike.Transformed newReversed()
        {
            return newReversed();
        }

        public volatile scala.collection.TraversableViewLike.Transformed newTakenWhile(Function1 p)
        {
            return newTakenWhile(p);
        }

        public volatile scala.collection.IterableViewLike.Transformed newTakenWhile(Function1 p)
        {
            return newTakenWhile(p);
        }

        public volatile scala.collection.SeqViewLike.Transformed newTakenWhile(Function1 p)
        {
            return newTakenWhile(p);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return newDroppedWhile(p);
        }

        public volatile scala.collection.IterableViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return newDroppedWhile(p);
        }

        public volatile scala.collection.SeqViewLike.Transformed newDroppedWhile(Function1 p)
        {
            return newDroppedWhile(p);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
        }

        public volatile scala.collection.IterableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
        }

        public volatile scala.collection.SeqViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
        }

        public volatile scala.collection.TraversableViewLike.Transformed newFiltered(Function1 p)
        {
            return newFiltered(p);
        }

        public volatile scala.collection.IterableViewLike.Transformed newFiltered(Function1 p)
        {
            return newFiltered(p);
        }

        public volatile scala.collection.SeqViewLike.Transformed newFiltered(Function1 p)
        {
            return newFiltered(p);
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private Object underlying;
        private final IndexedSeqLike $outer;
        private volatile boolean bitmap$0;

            public 
            {
                if(IndexedSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IndexedSeqLike.this;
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
                    scala.PartialFunction.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.SeqLike.class.$init$(this);
                    scala.collection.Seq.class.$init$(this);
                    Cloneable.class.$init$(this);
                    SeqLike.class.$init$(this);
                    Seq.class.$init$(this);
                    scala.collection.class..init.(this);
                    scala.collection.IndexedSeq.class.$init$(this);
                    class..init.(this);
                    IndexedSeq.class.$init$(this);
                    scala.collection.IndexedSeqOptimized.class.$init$(this);
                    scala.collection.ViewMkString.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.TraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.IterableViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.SeqViewLike.class.$init$(this);
                    IndexedSeqView.class.$init$(this);
                    return;
                }
            }
    }

}
