// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParMapLike.scala

package scala.collection.parallel;

import java.util.NoSuchElementException;
import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.MatchError;
import scala.None$;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.Tuple3;
import scala.collection.BufferedIterator;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenMapLike;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenSetLike;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.MapLike;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.Seq$;
import scala.collection.Set;
import scala.collection.Traversable;
import scala.collection.TraversableOnce;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.DelegatedSignalling;
import scala.collection.generic.GenMapFactory;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericParMapCompanion;
import scala.collection.generic.GenericParTemplate;
import scala.collection.generic.Signalling;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.immutable.ParMap;
import scala.collection.parallel.immutable.ParSet;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.parallel:
//            ParIterableLike, ParMap, IterableSplitter, ParSet, 
//            ParIterable, ParSet$, ParSetLike, TaskSupport, 
//            Splitter, Combiner, CombinerFactory, ParIterableView, 
//            ParSeq, SeqSplitter, RemainsIterator, ParMap$

public interface ParMapLike
    extends GenMapLike, ParIterableLike
{
    public class DefaultKeySet
        implements scala.collection.parallel.ParSet
    {

        public scala.collection.parallel.ParSet empty()
        {
            return ParSet.class.empty(this);
        }

        public GenericCompanion companion()
        {
            return ParSet.class.companion(this);
        }

        public String stringPrefix()
        {
            return ParSet.class.stringPrefix(this);
        }

        public scala.collection.parallel.ParSet union(GenSet that)
        {
            return ParSetLike.class.union(this, that);
        }

        public scala.collection.parallel.ParSet diff(GenSet that)
        {
            return ParSetLike.class.diff(this, that);
        }

        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
        {
            return scala$collection$parallel$ParIterableLike$$_tasksupport;
        }

        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
        {
            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
        }

        private ParIterableLike.ScanNode. ScanNode$lzycompute()
        {
            DefaultKeySet defaultkeyset = this;
            JVM INSTR monitorenter ;
            if(ScanNode$module == null)
                ScanNode$module = new ParIterableLike.ScanNode.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanNode$module;
            defaultkeyset;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanNode. ScanNode()
        {
            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
        }

        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
        {
            DefaultKeySet defaultkeyset = this;
            JVM INSTR monitorenter ;
            if(ScanLeaf$module == null)
                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanLeaf$module;
            defaultkeyset;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanLeaf. ScanLeaf()
        {
            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
        }

        public void initTaskSupport()
        {
            ParIterableLike.class.initTaskSupport(this);
        }

        public TaskSupport tasksupport()
        {
            return ParIterableLike.class.tasksupport(this);
        }

        public void tasksupport_$eq(TaskSupport ts)
        {
            ParIterableLike.class.tasksupport_$eq(this, ts);
        }

        public ParIterable repr()
        {
            return ParIterableLike.class.repr(this);
        }

        public final boolean isTraversableAgain()
        {
            return ParIterableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return ParIterableLike.class.hasDefiniteSize(this);
        }

        public boolean isEmpty()
        {
            return ParIterableLike.class.isEmpty(this);
        }

        public boolean nonEmpty()
        {
            return ParIterableLike.class.nonEmpty(this);
        }

        public Object head()
        {
            return ParIterableLike.class.head(this);
        }

        public Option headOption()
        {
            return ParIterableLike.class.headOption(this);
        }

        public ParIterable tail()
        {
            return ParIterableLike.class.tail(this);
        }

        public Object last()
        {
            return ParIterableLike.class.last(this);
        }

        public Option lastOption()
        {
            return ParIterableLike.class.lastOption(this);
        }

        public ParIterable init()
        {
            return ParIterableLike.class.init(this);
        }

        public Splitter iterator()
        {
            return ParIterableLike.class.iterator(this);
        }

        public ParIterable par()
        {
            return ParIterableLike.class.par(this);
        }

        public boolean isStrictSplitterCollection()
        {
            return ParIterableLike.class.isStrictSplitterCollection(this);
        }

        public Combiner reuse(Option oldc, Combiner newc)
        {
            return ParIterableLike.class.reuse(this, oldc, newc);
        }

        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
        {
            return ParIterableLike.class.task2ops(this, tsk);
        }

        public ParIterableLike.NonDivisible wrap(Function0 body)
        {
            return ParIterableLike.class.wrap(this, body);
        }

        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
        {
            return ParIterableLike.class.delegatedSignalling2ops(this, it);
        }

        public ParIterableLike.BuilderOps builder2ops(Builder cb)
        {
            return ParIterableLike.class.builder2ops(this, cb);
        }

        public CanBuildFrom bf2seq(CanBuildFrom bf)
        {
            return ParIterableLike.class.bf2seq(this, bf);
        }

        public ParIterable sequentially(Function1 b)
        {
            return ParIterableLike.class.sequentially(this, b);
        }

        public String mkString(String start, String sep, String end)
        {
            return ParIterableLike.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return ParIterableLike.class.mkString(this, sep);
        }

        public String mkString()
        {
            return ParIterableLike.class.mkString(this);
        }

        public String toString()
        {
            return ParIterableLike.class.toString(this);
        }

        public boolean canEqual(Object other)
        {
            return ParIterableLike.class.canEqual(this, other);
        }

        public Object reduce(Function2 op)
        {
            return ParIterableLike.class.reduce(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return ParIterableLike.class.reduceOption(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return ParIterableLike.class.fold(this, z, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return ParIterableLike.class.aggregate(this, z, seqop, combop);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return ParIterableLike.class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return ParIterableLike.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return ParIterableLike.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return ParIterableLike.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return ParIterableLike.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return ParIterableLike.class.reduceRightOption(this, op);
        }

        public int count(Function1 p)
        {
            return ParIterableLike.class.count(this, p);
        }

        public Object sum(Numeric num)
        {
            return ParIterableLike.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return ParIterableLike.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return ParIterableLike.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return ParIterableLike.class.max(this, ord);
        }

        public Object maxBy(Function1 f, Ordering cmp)
        {
            return ParIterableLike.class.maxBy(this, f, cmp);
        }

        public Object minBy(Function1 f, Ordering cmp)
        {
            return ParIterableLike.class.minBy(this, f, cmp);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return ParIterableLike.class.map(this, f, bf);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return ParIterableLike.class.collect(this, pf, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return ParIterableLike.class.flatMap(this, f, bf);
        }

        public boolean forall(Function1 pred)
        {
            return ParIterableLike.class.forall(this, pred);
        }

        public boolean exists(Function1 pred)
        {
            return ParIterableLike.class.exists(this, pred);
        }

        public Option find(Function1 pred)
        {
            return ParIterableLike.class.find(this, pred);
        }

        public CombinerFactory combinerFactory()
        {
            return ParIterableLike.class.combinerFactory(this);
        }

        public CombinerFactory combinerFactory(Function0 cbf)
        {
            return ParIterableLike.class.combinerFactory(this, cbf);
        }

        public ParIterable filter(Function1 pred)
        {
            return ParIterableLike.class.filter(this, pred);
        }

        public ParIterable filterNot(Function1 pred)
        {
            return ParIterableLike.class.filterNot(this, pred);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return ParIterableLike.class.$plus$plus(this, that, bf);
        }

        public Tuple2 partition(Function1 pred)
        {
            return ParIterableLike.class.partition(this, pred);
        }

        public ParMap groupBy(Function1 f)
        {
            return ParIterableLike.class.groupBy(this, f);
        }

        public ParIterable take(int n)
        {
            return ParIterableLike.class.take(this, n);
        }

        public ParIterable drop(int n)
        {
            return ParIterableLike.class.drop(this, n);
        }

        public ParIterable slice(int unc_from, int unc_until)
        {
            return ParIterableLike.class.slice(this, unc_from, unc_until);
        }

        public Tuple2 splitAt(int n)
        {
            return ParIterableLike.class.splitAt(this, n);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scan(this, z, op, bf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scanRight(this, z, op, bf);
        }

        public ParIterable takeWhile(Function1 pred)
        {
            return ParIterableLike.class.takeWhile(this, pred);
        }

        public Tuple2 span(Function1 pred)
        {
            return ParIterableLike.class.span(this, pred);
        }

        public ParIterable dropWhile(Function1 pred)
        {
            return ParIterableLike.class.dropWhile(this, pred);
        }

        public void copyToArray(Object xs)
        {
            ParIterableLike.class.copyToArray(this, xs);
        }

        public void copyToArray(Object xs, int start)
        {
            ParIterableLike.class.copyToArray(this, xs, start);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            ParIterableLike.class.copyToArray(this, xs, start, len);
        }

        public boolean sameElements(GenIterable that)
        {
            return ParIterableLike.class.sameElements(this, that);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return ParIterableLike.class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return ParIterableLike.class.zipWithIndex(this, bf);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return ParIterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Object toParCollection(Function0 cbf)
        {
            return ParIterableLike.class.toParCollection(this, cbf);
        }

        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toParMap(this, cbf, ev);
        }

        public ParIterableView view()
        {
            return ParIterableLike.class.view(this);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return ParIterableLike.class.toArray(this, evidence$1);
        }

        public List toList()
        {
            return ParIterableLike.class.toList(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return ParIterableLike.class.toIndexedSeq(this);
        }

        public Stream toStream()
        {
            return ParIterableLike.class.toStream(this);
        }

        public Iterator toIterator()
        {
            return ParIterableLike.class.toIterator(this);
        }

        public Buffer toBuffer()
        {
            return ParIterableLike.class.toBuffer(this);
        }

        public GenTraversable toTraversable()
        {
            return ParIterableLike.class.toTraversable(this);
        }

        public ParIterable toIterable()
        {
            return ParIterableLike.class.toIterable(this);
        }

        public ParSeq toSeq()
        {
            return ParIterableLike.class.toSeq(this);
        }

        public ParSet toSet()
        {
            return ParIterableLike.class.toSet(this);
        }

        public ParMap toMap(scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toMap(this, ev);
        }

        public Vector toVector()
        {
            return ParIterableLike.class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return ParIterableLike.class.to(this, cbf);
        }

        public int scanBlockSize()
        {
            return ParIterableLike.class.scanBlockSize(this);
        }

        public Object $div$colon(Object z, Function2 op)
        {
            return ParIterableLike.class.$div$colon(this, z, op);
        }

        public Object $colon$bslash(Object z, Function2 op)
        {
            return ParIterableLike.class.$colon$bslash(this, z, op);
        }

        public String debugInformation()
        {
            return ParIterableLike.class.debugInformation(this);
        }

        public Seq brokenInvariants()
        {
            return ParIterableLike.class.brokenInvariants(this);
        }

        public ArrayBuffer debugBuffer()
        {
            return ParIterableLike.class.debugBuffer(this);
        }

        public void debugclear()
        {
            ParIterableLike.class.debugclear(this);
        }

        public ArrayBuffer debuglog(String s)
        {
            return ParIterableLike.class.debuglog(this, s);
        }

        public void printDebugBuffer()
        {
            ParIterableLike.class.printDebugBuffer(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public Builder newBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
        }

        public Combiner newCombiner()
        {
            return scala.collection.generic.GenericParTemplate.class.newCombiner(this);
        }

        public Combiner genericBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
        }

        public Combiner genericCombiner()
        {
            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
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

        public boolean subsetOf(GenSet that)
        {
            return scala.collection.GenSetLike.class.subsetOf(this, that);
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

        /**
         * @deprecated Method $div$colon$bslash is deprecated
         */

        public Object $div$colon$bslash(Object z, Function2 op)
        {
            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
        }

        public boolean contains(Object key)
        {
            return scala$collection$parallel$ParMapLike$DefaultKeySet$$$outer().contains(key);
        }

        public IterableSplitter splitter()
        {
            return class.scala.collection.parallel.ParMapLike..keysIterator(scala$collection$parallel$ParMapLike$DefaultKeySet$$$outer(), scala$collection$parallel$ParMapLike$DefaultKeySet$$$outer().splitter());
        }

        public scala.collection.parallel.ParSet $plus(Object elem)
        {
            return (scala.collection.parallel.ParSet)((GenSetLike)((ParIterableLike)ParSet$.MODULE$.apply(Nil$.MODULE$)).$plus$plus(this, ParSet$.MODULE$.canBuildFrom())).$plus(elem);
        }

        public scala.collection.parallel.ParSet $minus(Object elem)
        {
            return (scala.collection.parallel.ParSet)((GenSetLike)((ParIterableLike)ParSet$.MODULE$.apply(Nil$.MODULE$)).$plus$plus(this, ParSet$.MODULE$.canBuildFrom())).$minus(elem);
        }

        public int size()
        {
            return scala$collection$parallel$ParMapLike$DefaultKeySet$$$outer().size();
        }

        public void foreach(Function1 f)
        {
            scala$collection$parallel$ParMapLike$DefaultKeySet$$$outer().filter(new Serializable() {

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
).foreach(new Serializable(f) {

                public final Object apply(Tuple2 x$5)
                {
                    if(x$5 != null)
                        return f$1.apply(x$5._1());
                    else
                        throw new MatchError(x$5);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Function1 f$1;

                public 
                {
                    this.f$1 = f$1;
                    super();
                }
            }
);
        }

        public Set seq()
        {
            return ((MapLike)scala$collection$parallel$ParMapLike$DefaultKeySet$$$outer().seq()).keySet();
        }

        public ParMapLike scala$collection$parallel$ParMapLike$DefaultKeySet$$$outer()
        {
            return $outer;
        }

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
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

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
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

        public volatile Object diff(GenSet that)
        {
            return diff(that);
        }

        public volatile Object union(GenSet that)
        {
            return union(that);
        }

        public volatile GenSet empty()
        {
            return empty();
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

        public volatile Object $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus(elem);
        }

        public final ParMapLike $outer;
        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
        private volatile ParIterableLike.ScanNode. ScanNode$module;
        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;

        public DefaultKeySet()
        {
            if(ParMapLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParMapLike.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.Parallelizable.class.$init$(this);
                scala.Function1.class.$init$(this);
                scala.collection.GenSetLike.class.$init$(this);
                scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                scala.collection.GenTraversable.class.$init$(this);
                scala.collection.GenIterable.class.$init$(this);
                scala.collection.generic.GenericSetTemplate.class.$init$(this);
                scala.collection.GenSet.class.$init$(this);
                scala.collection.generic.GenericParTemplate.class.$init$(this);
                scala.collection.CustomParallelizable.class.$init$(this);
                ParIterableLike.class.$init$(this);
                ParIterable.class.$init$(this);
                ParSetLike.class.$init$(this);
                ParSet.class.$init$(this);
                return;
            }
        }
    }

    public class DefaultValuesIterable
        implements ParIterable
    {

        public GenericCompanion companion()
        {
            return ParIterable.class.companion(this);
        }

        public String stringPrefix()
        {
            return ParIterable.class.stringPrefix(this);
        }

        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
        {
            return scala$collection$parallel$ParIterableLike$$_tasksupport;
        }

        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
        {
            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
        }

        private ParIterableLike.ScanNode. ScanNode$lzycompute()
        {
            DefaultValuesIterable defaultvaluesiterable = this;
            JVM INSTR monitorenter ;
            if(ScanNode$module == null)
                ScanNode$module = new ParIterableLike.ScanNode.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanNode$module;
            defaultvaluesiterable;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanNode. ScanNode()
        {
            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
        }

        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
        {
            DefaultValuesIterable defaultvaluesiterable = this;
            JVM INSTR monitorenter ;
            if(ScanLeaf$module == null)
                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanLeaf$module;
            defaultvaluesiterable;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanLeaf. ScanLeaf()
        {
            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
        }

        public void initTaskSupport()
        {
            ParIterableLike.class.initTaskSupport(this);
        }

        public TaskSupport tasksupport()
        {
            return ParIterableLike.class.tasksupport(this);
        }

        public void tasksupport_$eq(TaskSupport ts)
        {
            ParIterableLike.class.tasksupport_$eq(this, ts);
        }

        public ParIterable repr()
        {
            return ParIterableLike.class.repr(this);
        }

        public final boolean isTraversableAgain()
        {
            return ParIterableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return ParIterableLike.class.hasDefiniteSize(this);
        }

        public boolean isEmpty()
        {
            return ParIterableLike.class.isEmpty(this);
        }

        public boolean nonEmpty()
        {
            return ParIterableLike.class.nonEmpty(this);
        }

        public Object head()
        {
            return ParIterableLike.class.head(this);
        }

        public Option headOption()
        {
            return ParIterableLike.class.headOption(this);
        }

        public ParIterable tail()
        {
            return ParIterableLike.class.tail(this);
        }

        public Object last()
        {
            return ParIterableLike.class.last(this);
        }

        public Option lastOption()
        {
            return ParIterableLike.class.lastOption(this);
        }

        public ParIterable init()
        {
            return ParIterableLike.class.init(this);
        }

        public Splitter iterator()
        {
            return ParIterableLike.class.iterator(this);
        }

        public ParIterable par()
        {
            return ParIterableLike.class.par(this);
        }

        public boolean isStrictSplitterCollection()
        {
            return ParIterableLike.class.isStrictSplitterCollection(this);
        }

        public Combiner reuse(Option oldc, Combiner newc)
        {
            return ParIterableLike.class.reuse(this, oldc, newc);
        }

        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
        {
            return ParIterableLike.class.task2ops(this, tsk);
        }

        public ParIterableLike.NonDivisible wrap(Function0 body)
        {
            return ParIterableLike.class.wrap(this, body);
        }

        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
        {
            return ParIterableLike.class.delegatedSignalling2ops(this, it);
        }

        public ParIterableLike.BuilderOps builder2ops(Builder cb)
        {
            return ParIterableLike.class.builder2ops(this, cb);
        }

        public CanBuildFrom bf2seq(CanBuildFrom bf)
        {
            return ParIterableLike.class.bf2seq(this, bf);
        }

        public ParIterable sequentially(Function1 b)
        {
            return ParIterableLike.class.sequentially(this, b);
        }

        public String mkString(String start, String sep, String end)
        {
            return ParIterableLike.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return ParIterableLike.class.mkString(this, sep);
        }

        public String mkString()
        {
            return ParIterableLike.class.mkString(this);
        }

        public String toString()
        {
            return ParIterableLike.class.toString(this);
        }

        public boolean canEqual(Object other)
        {
            return ParIterableLike.class.canEqual(this, other);
        }

        public Object reduce(Function2 op)
        {
            return ParIterableLike.class.reduce(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return ParIterableLike.class.reduceOption(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return ParIterableLike.class.fold(this, z, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return ParIterableLike.class.aggregate(this, z, seqop, combop);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return ParIterableLike.class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return ParIterableLike.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return ParIterableLike.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return ParIterableLike.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return ParIterableLike.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return ParIterableLike.class.reduceRightOption(this, op);
        }

        public int count(Function1 p)
        {
            return ParIterableLike.class.count(this, p);
        }

        public Object sum(Numeric num)
        {
            return ParIterableLike.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return ParIterableLike.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return ParIterableLike.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return ParIterableLike.class.max(this, ord);
        }

        public Object maxBy(Function1 f, Ordering cmp)
        {
            return ParIterableLike.class.maxBy(this, f, cmp);
        }

        public Object minBy(Function1 f, Ordering cmp)
        {
            return ParIterableLike.class.minBy(this, f, cmp);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return ParIterableLike.class.map(this, f, bf);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return ParIterableLike.class.collect(this, pf, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return ParIterableLike.class.flatMap(this, f, bf);
        }

        public boolean forall(Function1 pred)
        {
            return ParIterableLike.class.forall(this, pred);
        }

        public boolean exists(Function1 pred)
        {
            return ParIterableLike.class.exists(this, pred);
        }

        public Option find(Function1 pred)
        {
            return ParIterableLike.class.find(this, pred);
        }

        public CombinerFactory combinerFactory()
        {
            return ParIterableLike.class.combinerFactory(this);
        }

        public CombinerFactory combinerFactory(Function0 cbf)
        {
            return ParIterableLike.class.combinerFactory(this, cbf);
        }

        public ParIterable filter(Function1 pred)
        {
            return ParIterableLike.class.filter(this, pred);
        }

        public ParIterable filterNot(Function1 pred)
        {
            return ParIterableLike.class.filterNot(this, pred);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return ParIterableLike.class.$plus$plus(this, that, bf);
        }

        public Tuple2 partition(Function1 pred)
        {
            return ParIterableLike.class.partition(this, pred);
        }

        public ParMap groupBy(Function1 f)
        {
            return ParIterableLike.class.groupBy(this, f);
        }

        public ParIterable take(int n)
        {
            return ParIterableLike.class.take(this, n);
        }

        public ParIterable drop(int n)
        {
            return ParIterableLike.class.drop(this, n);
        }

        public ParIterable slice(int unc_from, int unc_until)
        {
            return ParIterableLike.class.slice(this, unc_from, unc_until);
        }

        public Tuple2 splitAt(int n)
        {
            return ParIterableLike.class.splitAt(this, n);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scan(this, z, op, bf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scanRight(this, z, op, bf);
        }

        public ParIterable takeWhile(Function1 pred)
        {
            return ParIterableLike.class.takeWhile(this, pred);
        }

        public Tuple2 span(Function1 pred)
        {
            return ParIterableLike.class.span(this, pred);
        }

        public ParIterable dropWhile(Function1 pred)
        {
            return ParIterableLike.class.dropWhile(this, pred);
        }

        public void copyToArray(Object xs)
        {
            ParIterableLike.class.copyToArray(this, xs);
        }

        public void copyToArray(Object xs, int start)
        {
            ParIterableLike.class.copyToArray(this, xs, start);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            ParIterableLike.class.copyToArray(this, xs, start, len);
        }

        public boolean sameElements(GenIterable that)
        {
            return ParIterableLike.class.sameElements(this, that);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return ParIterableLike.class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return ParIterableLike.class.zipWithIndex(this, bf);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return ParIterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Object toParCollection(Function0 cbf)
        {
            return ParIterableLike.class.toParCollection(this, cbf);
        }

        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toParMap(this, cbf, ev);
        }

        public ParIterableView view()
        {
            return ParIterableLike.class.view(this);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return ParIterableLike.class.toArray(this, evidence$1);
        }

        public List toList()
        {
            return ParIterableLike.class.toList(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return ParIterableLike.class.toIndexedSeq(this);
        }

        public Stream toStream()
        {
            return ParIterableLike.class.toStream(this);
        }

        public Iterator toIterator()
        {
            return ParIterableLike.class.toIterator(this);
        }

        public Buffer toBuffer()
        {
            return ParIterableLike.class.toBuffer(this);
        }

        public GenTraversable toTraversable()
        {
            return ParIterableLike.class.toTraversable(this);
        }

        public ParIterable toIterable()
        {
            return ParIterableLike.class.toIterable(this);
        }

        public ParSeq toSeq()
        {
            return ParIterableLike.class.toSeq(this);
        }

        public ParSet toSet()
        {
            return ParIterableLike.class.toSet(this);
        }

        public ParMap toMap(scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toMap(this, ev);
        }

        public Vector toVector()
        {
            return ParIterableLike.class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return ParIterableLike.class.to(this, cbf);
        }

        public int scanBlockSize()
        {
            return ParIterableLike.class.scanBlockSize(this);
        }

        public Object $div$colon(Object z, Function2 op)
        {
            return ParIterableLike.class.$div$colon(this, z, op);
        }

        public Object $colon$bslash(Object z, Function2 op)
        {
            return ParIterableLike.class.$colon$bslash(this, z, op);
        }

        public String debugInformation()
        {
            return ParIterableLike.class.debugInformation(this);
        }

        public Seq brokenInvariants()
        {
            return ParIterableLike.class.brokenInvariants(this);
        }

        public ArrayBuffer debugBuffer()
        {
            return ParIterableLike.class.debugBuffer(this);
        }

        public void debugclear()
        {
            ParIterableLike.class.debugclear(this);
        }

        public ArrayBuffer debuglog(String s)
        {
            return ParIterableLike.class.debuglog(this, s);
        }

        public void printDebugBuffer()
        {
            ParIterableLike.class.printDebugBuffer(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public Builder newBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
        }

        public Combiner newCombiner()
        {
            return scala.collection.generic.GenericParTemplate.class.newCombiner(this);
        }

        public Combiner genericBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
        }

        public Combiner genericCombiner()
        {
            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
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

        /**
         * @deprecated Method $div$colon$bslash is deprecated
         */

        public Object $div$colon$bslash(Object z, Function2 op)
        {
            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
        }

        public IterableSplitter splitter()
        {
            return class.scala.collection.parallel.ParMapLike..valuesIterator(scala$collection$parallel$ParMapLike$DefaultValuesIterable$$$outer(), scala$collection$parallel$ParMapLike$DefaultValuesIterable$$$outer().splitter());
        }

        public int size()
        {
            return scala$collection$parallel$ParMapLike$DefaultValuesIterable$$$outer().size();
        }

        public void foreach(Function1 f)
        {
            scala$collection$parallel$ParMapLike$DefaultValuesIterable$$$outer().filter(new Serializable() {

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
).foreach(new Serializable(f) {

                public final Object apply(Tuple2 x$6)
                {
                    if(x$6 != null)
                        return f$2.apply(x$6._2());
                    else
                        throw new MatchError(x$6);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Function1 f$2;

                public 
                {
                    this.f$2 = f$2;
                    super();
                }
            }
);
        }

        public Iterable seq()
        {
            return ((MapLike)scala$collection$parallel$ParMapLike$DefaultValuesIterable$$$outer().seq()).values();
        }

        public ParMapLike scala$collection$parallel$ParMapLike$DefaultValuesIterable$$$outer()
        {
            return $outer;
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

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Traversable seq()
        {
            return seq();
        }

        public final ParMapLike $outer;
        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
        private volatile ParIterableLike.ScanNode. ScanNode$module;
        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;

        public DefaultValuesIterable()
        {
            if(ParMapLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParMapLike.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.Parallelizable.class.$init$(this);
                scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                scala.collection.GenTraversable.class.$init$(this);
                scala.collection.GenIterable.class.$init$(this);
                scala.collection.generic.GenericParTemplate.class.$init$(this);
                scala.collection.CustomParallelizable.class.$init$(this);
                ParIterableLike.class.$init$(this);
                ParIterable.class.$init$(this);
                return;
            }
        }
    }


    public abstract Object _mthdefault(Object obj);

    public abstract scala.collection.parallel.ParMap empty();

    public abstract Object apply(Object obj);

    public abstract Object getOrElse(Object obj, Function0 function0);

    public abstract boolean contains(Object obj);

    public abstract boolean isDefinedAt(Object obj);

    public abstract IterableSplitter keysIterator();

    public abstract IterableSplitter valuesIterator();

    public abstract scala.collection.parallel.ParSet keySet();

    public abstract ParIterable keys();

    public abstract ParIterable values();

    public abstract scala.collection.parallel.ParMap filterKeys(Function1 function1);

    public abstract scala.collection.parallel.ParMap mapValues(Function1 function1);

    // Unreferenced inner class scala/collection/parallel/ParMapLike$$anon$3

/* anonymous class */
    public class .anon._cls3
        implements IterableSplitter
    {

        public Signalling signalDelegate()
        {
            return signalDelegate;
        }

        public void signalDelegate_$eq(Signalling x$1)
        {
            signalDelegate = x$1;
        }

        public Seq splitWithSignalling()
        {
            return IterableSplitter.class.splitWithSignalling(this);
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return IterableSplitter.class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return IterableSplitter.class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return IterableSplitter.class.debugInformation(this);
        }

        public IterableSplitter.Taken newTaken(int until)
        {
            return IterableSplitter.class.newTaken(this, until);
        }

        public IterableSplitter.Taken newSliceInternal(IterableSplitter.Taken it, int from1)
        {
            return IterableSplitter.class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter take(int n)
        {
            return IterableSplitter.class.take(this, n);
        }

        public IterableSplitter slice(int from1, int until1)
        {
            return IterableSplitter.class.slice(this, from1, until1);
        }

        public IterableSplitter.Mapped map(Function1 f)
        {
            return IterableSplitter.class.map(this, f);
        }

        public IterableSplitter.Appended appendParIterable(IterableSplitter that)
        {
            return IterableSplitter.class.appendParIterable(this, that);
        }

        public IterableSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return IterableSplitter.class.zipParSeq(this, that);
        }

        public IterableSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return IterableSplitter.class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public boolean isAborted()
        {
            return scala.collection.generic.DelegatedSignalling.class.isAborted(this);
        }

        public void abort()
        {
            scala.collection.generic.DelegatedSignalling.class.abort(this);
        }

        public int indexFlag()
        {
            return scala.collection.generic.DelegatedSignalling.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfLesser(this, f);
        }

        public int tag()
        {
            return scala.collection.generic.DelegatedSignalling.class.tag(this);
        }

        public int count(Function1 p)
        {
            return AugmentedIterableIterator.class.count(this, p);
        }

        public Object reduce(Function2 op)
        {
            return AugmentedIterableIterator.class.reduce(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return AugmentedIterableIterator.class.fold(this, z, op);
        }

        public Object sum(Numeric num)
        {
            return AugmentedIterableIterator.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return AugmentedIterableIterator.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return AugmentedIterableIterator.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return AugmentedIterableIterator.class.max(this, ord);
        }

        public void copyToArray(Object array, int from, int len)
        {
            AugmentedIterableIterator.class.copyToArray(this, array, from, len);
        }

        public Object reduceLeft(int howmany, Function2 op)
        {
            return AugmentedIterableIterator.class.reduceLeft(this, howmany, op);
        }

        public Combiner map2combiner(Function1 f, Combiner cb)
        {
            return AugmentedIterableIterator.class.map2combiner(this, f, cb);
        }

        public Combiner collect2combiner(PartialFunction pf, Combiner cb)
        {
            return AugmentedIterableIterator.class.collect2combiner(this, pf, cb);
        }

        public Combiner flatmap2combiner(Function1 f, Combiner cb)
        {
            return AugmentedIterableIterator.class.flatmap2combiner(this, f, cb);
        }

        public Builder copy2builder(Builder b)
        {
            return AugmentedIterableIterator.class.copy2builder(this, b);
        }

        public Combiner filter2combiner(Function1 pred, Combiner cb)
        {
            return AugmentedIterableIterator.class.filter2combiner(this, pred, cb);
        }

        public Combiner filterNot2combiner(Function1 pred, Combiner cb)
        {
            return AugmentedIterableIterator.class.filterNot2combiner(this, pred, cb);
        }

        public Tuple2 partition2combiners(Function1 pred, Combiner btrue, Combiner bfalse)
        {
            return AugmentedIterableIterator.class.partition2combiners(this, pred, btrue, bfalse);
        }

        public Combiner take2combiner(int n, Combiner cb)
        {
            return AugmentedIterableIterator.class.take2combiner(this, n, cb);
        }

        public Combiner drop2combiner(int n, Combiner cb)
        {
            return AugmentedIterableIterator.class.drop2combiner(this, n, cb);
        }

        public Combiner slice2combiner(int from, int until, Combiner cb)
        {
            return AugmentedIterableIterator.class.slice2combiner(this, from, until, cb);
        }

        public Tuple2 splitAt2combiners(int at, Combiner before, Combiner after)
        {
            return AugmentedIterableIterator.class.splitAt2combiners(this, at, before, after);
        }

        public Tuple2 takeWhile2combiner(Function1 p, Combiner cb)
        {
            return AugmentedIterableIterator.class.takeWhile2combiner(this, p, cb);
        }

        public Tuple2 span2combiners(Function1 p, Combiner before, Combiner after)
        {
            return AugmentedIterableIterator.class.span2combiners(this, p, before, after);
        }

        public void scanToArray(Object z, Function2 op, Object array, int from)
        {
            AugmentedIterableIterator.class.scanToArray(this, z, op, array, from);
        }

        public Combiner scanToCombiner(Object startValue, Function2 op, Combiner cb)
        {
            return AugmentedIterableIterator.class.scanToCombiner(this, startValue, op, cb);
        }

        public Combiner scanToCombiner(int howmany, Object startValue, Function2 op, Combiner cb)
        {
            return AugmentedIterableIterator.class.scanToCombiner(this, howmany, startValue, op, cb);
        }

        public Combiner zip2combiner(RemainsIterator otherpit, Combiner cb)
        {
            return AugmentedIterableIterator.class.zip2combiner(this, otherpit, cb);
        }

        public Combiner zipAll2combiner(RemainsIterator that, Object thiselem, Object thatelem, Combiner cb)
        {
            return AugmentedIterableIterator.class.zipAll2combiner(this, that, thiselem, thatelem, cb);
        }

        public boolean isRemainingCheap()
        {
            return RemainsIterator.class.isRemainingCheap(this);
        }

        public Iterator seq()
        {
            return scala.collection.Iterator.class.seq(this);
        }

        public boolean isEmpty()
        {
            return scala.collection.Iterator.class.isEmpty(this);
        }

        public boolean isTraversableAgain()
        {
            return scala.collection.Iterator.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.Iterator.class.hasDefiniteSize(this);
        }

        public Iterator drop(int n)
        {
            return scala.collection.Iterator.class.drop(this, n);
        }

        public Iterator $plus$plus(Function0 that)
        {
            return scala.collection.Iterator.class.$plus$plus(this, that);
        }

        public Iterator flatMap(Function1 f)
        {
            return scala.collection.Iterator.class.flatMap(this, f);
        }

        public Iterator filter(Function1 p)
        {
            return scala.collection.Iterator.class.filter(this, p);
        }

        public boolean corresponds(GenTraversableOnce that, Function2 p)
        {
            return scala.collection.Iterator.class.corresponds(this, that, p);
        }

        public Iterator withFilter(Function1 p)
        {
            return scala.collection.Iterator.class.withFilter(this, p);
        }

        public Iterator filterNot(Function1 p)
        {
            return scala.collection.Iterator.class.filterNot(this, p);
        }

        public Iterator collect(PartialFunction pf)
        {
            return scala.collection.Iterator.class.collect(this, pf);
        }

        public Iterator scanLeft(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanLeft(this, z, op);
        }

        public Iterator scanRight(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanRight(this, z, op);
        }

        public Iterator takeWhile(Function1 p)
        {
            return scala.collection.Iterator.class.takeWhile(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.Iterator.class.partition(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.Iterator.class.span(this, p);
        }

        public Iterator dropWhile(Function1 p)
        {
            return scala.collection.Iterator.class.dropWhile(this, p);
        }

        public Iterator zip(Iterator that)
        {
            return scala.collection.Iterator.class.zip(this, that);
        }

        public Iterator padTo(int len, Object elem)
        {
            return scala.collection.Iterator.class.padTo(this, len, elem);
        }

        public Iterator zipWithIndex()
        {
            return scala.collection.Iterator.class.zipWithIndex(this);
        }

        public Iterator zipAll(Iterator that, Object thisElem, Object thatElem)
        {
            return scala.collection.Iterator.class.zipAll(this, that, thisElem, thatElem);
        }

        public void foreach(Function1 f)
        {
            scala.collection.Iterator.class.foreach(this, f);
        }

        public boolean forall(Function1 p)
        {
            return scala.collection.Iterator.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return scala.collection.Iterator.class.exists(this, p);
        }

        public boolean contains(Object elem)
        {
            return scala.collection.Iterator.class.contains(this, elem);
        }

        public Option find(Function1 p)
        {
            return scala.collection.Iterator.class.find(this, p);
        }

        public int indexWhere(Function1 p)
        {
            return scala.collection.Iterator.class.indexWhere(this, p);
        }

        public int indexOf(Object elem)
        {
            return scala.collection.Iterator.class.indexOf(this, elem);
        }

        public BufferedIterator buffered()
        {
            return scala.collection.Iterator.class.buffered(this);
        }

        public scala.collection.Iterator.GroupedIterator grouped(int size)
        {
            return scala.collection.Iterator.class.grouped(this, size);
        }

        public scala.collection.Iterator.GroupedIterator sliding(int size, int step)
        {
            return scala.collection.Iterator.class.sliding(this, size, step);
        }

        public int length()
        {
            return scala.collection.Iterator.class.length(this);
        }

        public Tuple2 duplicate()
        {
            return scala.collection.Iterator.class.duplicate(this);
        }

        public Iterator patch(int from, Iterator patchElems, int replaced)
        {
            return scala.collection.Iterator.class.patch(this, from, patchElems, replaced);
        }

        public boolean sameElements(Iterator that)
        {
            return scala.collection.Iterator.class.sameElements(this, that);
        }

        public Traversable toTraversable()
        {
            return scala.collection.Iterator.class.toTraversable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.Iterator.class.toIterator(this);
        }

        public Stream toStream()
        {
            return scala.collection.Iterator.class.toStream(this);
        }

        public String toString()
        {
            return scala.collection.Iterator.class.toString(this);
        }

        public int sliding$default$2()
        {
            return scala.collection.Iterator.class.sliding$default$2(this);
        }

        public List reversed()
        {
            return scala.collection.TraversableOnce.class.reversed(this);
        }

        public int size()
        {
            return scala.collection.TraversableOnce.class.size(this);
        }

        public boolean nonEmpty()
        {
            return scala.collection.TraversableOnce.class.nonEmpty(this);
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

        public Object foldRight(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRightOption(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceOption(this, op);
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

        public Iterable toIterable()
        {
            return scala.collection.TraversableOnce.class.toIterable(this);
        }

        public Seq toSeq()
        {
            return scala.collection.TraversableOnce.class.toSeq(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.TraversableOnce.class.toBuffer(this);
        }

        public scala.collection.immutable.Set toSet()
        {
            return scala.collection.TraversableOnce.class.toSet(this);
        }

        public Vector toVector()
        {
            return scala.collection.TraversableOnce.class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return scala.collection.TraversableOnce.class.to(this, cbf);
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

        private IterableSplitter iter()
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

        public Seq split()
        {
            Seq ss = (Seq)iter().split().map(new Serializable() {

                public final IterableSplitter apply(IterableSplitter x$1)
                {
    public class .anon._cls3
        implements IterableSplitter
    {

        public Signalling signalDelegate()
        {
            return signalDelegate;
        }

        public void signalDelegate_$eq(Signalling x$1)
        {
            signalDelegate = x$1;
        }

        public Seq splitWithSignalling()
        {
            return IterableSplitter.class.splitWithSignalling(this);
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return IterableSplitter.class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return IterableSplitter.class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return IterableSplitter.class.debugInformation(this);
        }

        public IterableSplitter.Taken newTaken(int until)
        {
            return IterableSplitter.class.newTaken(this, until);
        }

        public IterableSplitter.Taken newSliceInternal(IterableSplitter.Taken it, int from1)
        {
            return IterableSplitter.class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter take(int n)
        {
            return IterableSplitter.class.take(this, n);
        }

        public IterableSplitter slice(int from1, int until1)
        {
            return IterableSplitter.class.slice(this, from1, until1);
        }

        public IterableSplitter.Mapped map(Function1 f)
        {
            return IterableSplitter.class.map(this, f);
        }

        public IterableSplitter.Appended appendParIterable(IterableSplitter that)
        {
            return IterableSplitter.class.appendParIterable(this, that);
        }

        public IterableSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return IterableSplitter.class.zipParSeq(this, that);
        }

        public IterableSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return IterableSplitter.class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public boolean isAborted()
        {
            return scala.collection.generic.DelegatedSignalling.class.isAborted(this);
        }

        public void abort()
        {
            scala.collection.generic.DelegatedSignalling.class.abort(this);
        }

        public int indexFlag()
        {
            return scala.collection.generic.DelegatedSignalling.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfLesser(this, f);
        }

        public int tag()
        {
            return scala.collection.generic.DelegatedSignalling.class.tag(this);
        }

        public int count(Function1 p)
        {
            return AugmentedIterableIterator.class.count(this, p);
        }

        public Object reduce(Function2 op)
        {
            return AugmentedIterableIterator.class.reduce(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return AugmentedIterableIterator.class.fold(this, z, op);
        }

        public Object sum(Numeric num)
        {
            return AugmentedIterableIterator.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return AugmentedIterableIterator.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return AugmentedIterableIterator.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return AugmentedIterableIterator.class.max(this, ord);
        }

        public void copyToArray(Object array, int from, int len)
        {
            AugmentedIterableIterator.class.copyToArray(this, array, from, len);
        }

        public Object reduceLeft(int howmany, Function2 op)
        {
            return AugmentedIterableIterator.class.reduceLeft(this, howmany, op);
        }

        public Combiner map2combiner(Function1 f, Combiner cb)
        {
            return AugmentedIterableIterator.class.map2combiner(this, f, cb);
        }

        public Combiner collect2combiner(PartialFunction pf, Combiner cb)
        {
            return AugmentedIterableIterator.class.collect2combiner(this, pf, cb);
        }

        public Combiner flatmap2combiner(Function1 f, Combiner cb)
        {
            return AugmentedIterableIterator.class.flatmap2combiner(this, f, cb);
        }

        public Builder copy2builder(Builder b)
        {
            return AugmentedIterableIterator.class.copy2builder(this, b);
        }

        public Combiner filter2combiner(Function1 pred, Combiner cb)
        {
            return AugmentedIterableIterator.class.filter2combiner(this, pred, cb);
        }

        public Combiner filterNot2combiner(Function1 pred, Combiner cb)
        {
            return AugmentedIterableIterator.class.filterNot2combiner(this, pred, cb);
        }

        public Tuple2 partition2combiners(Function1 pred, Combiner btrue, Combiner bfalse)
        {
            return AugmentedIterableIterator.class.partition2combiners(this, pred, btrue, bfalse);
        }

        public Combiner take2combiner(int n, Combiner cb)
        {
            return AugmentedIterableIterator.class.take2combiner(this, n, cb);
        }

        public Combiner drop2combiner(int n, Combiner cb)
        {
            return AugmentedIterableIterator.class.drop2combiner(this, n, cb);
        }

        public Combiner slice2combiner(int from, int until, Combiner cb)
        {
            return AugmentedIterableIterator.class.slice2combiner(this, from, until, cb);
        }

        public Tuple2 splitAt2combiners(int at, Combiner before, Combiner after)
        {
            return AugmentedIterableIterator.class.splitAt2combiners(this, at, before, after);
        }

        public Tuple2 takeWhile2combiner(Function1 p, Combiner cb)
        {
            return AugmentedIterableIterator.class.takeWhile2combiner(this, p, cb);
        }

        public Tuple2 span2combiners(Function1 p, Combiner before, Combiner after)
        {
            return AugmentedIterableIterator.class.span2combiners(this, p, before, after);
        }

        public void scanToArray(Object z, Function2 op, Object array, int from)
        {
            AugmentedIterableIterator.class.scanToArray(this, z, op, array, from);
        }

        public Combiner scanToCombiner(Object startValue, Function2 op, Combiner cb)
        {
            return AugmentedIterableIterator.class.scanToCombiner(this, startValue, op, cb);
        }

        public Combiner scanToCombiner(int howmany, Object startValue, Function2 op, Combiner cb)
        {
            return AugmentedIterableIterator.class.scanToCombiner(this, howmany, startValue, op, cb);
        }

        public Combiner zip2combiner(RemainsIterator otherpit, Combiner cb)
        {
            return AugmentedIterableIterator.class.zip2combiner(this, otherpit, cb);
        }

        public Combiner zipAll2combiner(RemainsIterator that, Object thiselem, Object thatelem, Combiner cb)
        {
            return AugmentedIterableIterator.class.zipAll2combiner(this, that, thiselem, thatelem, cb);
        }

        public boolean isRemainingCheap()
        {
            return RemainsIterator.class.isRemainingCheap(this);
        }

        public Iterator seq()
        {
            return scala.collection.Iterator.class.seq(this);
        }

        public boolean isEmpty()
        {
            return scala.collection.Iterator.class.isEmpty(this);
        }

        public boolean isTraversableAgain()
        {
            return scala.collection.Iterator.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.Iterator.class.hasDefiniteSize(this);
        }

        public Iterator drop(int n)
        {
            return scala.collection.Iterator.class.drop(this, n);
        }

        public Iterator $plus$plus(Function0 that)
        {
            return scala.collection.Iterator.class.$plus$plus(this, that);
        }

        public Iterator flatMap(Function1 f)
        {
            return scala.collection.Iterator.class.flatMap(this, f);
        }

        public Iterator filter(Function1 p)
        {
            return scala.collection.Iterator.class.filter(this, p);
        }

        public boolean corresponds(GenTraversableOnce that, Function2 p)
        {
            return scala.collection.Iterator.class.corresponds(this, that, p);
        }

        public Iterator withFilter(Function1 p)
        {
            return scala.collection.Iterator.class.withFilter(this, p);
        }

        public Iterator filterNot(Function1 p)
        {
            return scala.collection.Iterator.class.filterNot(this, p);
        }

        public Iterator collect(PartialFunction pf)
        {
            return scala.collection.Iterator.class.collect(this, pf);
        }

        public Iterator scanLeft(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanLeft(this, z, op);
        }

        public Iterator scanRight(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanRight(this, z, op);
        }

        public Iterator takeWhile(Function1 p)
        {
            return scala.collection.Iterator.class.takeWhile(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.Iterator.class.partition(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.Iterator.class.span(this, p);
        }

        public Iterator dropWhile(Function1 p)
        {
            return scala.collection.Iterator.class.dropWhile(this, p);
        }

        public Iterator zip(Iterator that)
        {
            return scala.collection.Iterator.class.zip(this, that);
        }

        public Iterator padTo(int len, Object elem)
        {
            return scala.collection.Iterator.class.padTo(this, len, elem);
        }

        public Iterator zipWithIndex()
        {
            return scala.collection.Iterator.class.zipWithIndex(this);
        }

        public Iterator zipAll(Iterator that, Object thisElem, Object thatElem)
        {
            return scala.collection.Iterator.class.zipAll(this, that, thisElem, thatElem);
        }

        public void foreach(Function1 f)
        {
            scala.collection.Iterator.class.foreach(this, f);
        }

        public boolean forall(Function1 p)
        {
            return scala.collection.Iterator.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return scala.collection.Iterator.class.exists(this, p);
        }

        public boolean contains(Object elem)
        {
            return scala.collection.Iterator.class.contains(this, elem);
        }

        public Option find(Function1 p)
        {
            return scala.collection.Iterator.class.find(this, p);
        }

        public int indexWhere(Function1 p)
        {
            return scala.collection.Iterator.class.indexWhere(this, p);
        }

        public int indexOf(Object elem)
        {
            return scala.collection.Iterator.class.indexOf(this, elem);
        }

        public BufferedIterator buffered()
        {
            return scala.collection.Iterator.class.buffered(this);
        }

        public scala.collection.Iterator.GroupedIterator grouped(int size)
        {
            return scala.collection.Iterator.class.grouped(this, size);
        }

        public scala.collection.Iterator.GroupedIterator sliding(int size, int step)
        {
            return scala.collection.Iterator.class.sliding(this, size, step);
        }

        public int length()
        {
            return scala.collection.Iterator.class.length(this);
        }

        public Tuple2 duplicate()
        {
            return scala.collection.Iterator.class.duplicate(this);
        }

        public Iterator patch(int from, Iterator patchElems, int replaced)
        {
            return scala.collection.Iterator.class.patch(this, from, patchElems, replaced);
        }

        public boolean sameElements(Iterator that)
        {
            return scala.collection.Iterator.class.sameElements(this, that);
        }

        public Traversable toTraversable()
        {
            return scala.collection.Iterator.class.toTraversable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.Iterator.class.toIterator(this);
        }

        public Stream toStream()
        {
            return scala.collection.Iterator.class.toStream(this);
        }

        public String toString()
        {
            return scala.collection.Iterator.class.toString(this);
        }

        public int sliding$default$2()
        {
            return scala.collection.Iterator.class.sliding$default$2(this);
        }

        public List reversed()
        {
            return scala.collection.TraversableOnce.class.reversed(this);
        }

        public int size()
        {
            return scala.collection.TraversableOnce.class.size(this);
        }

        public boolean nonEmpty()
        {
            return scala.collection.TraversableOnce.class.nonEmpty(this);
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

        public Object foldRight(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRightOption(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceOption(this, op);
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

        public Iterable toIterable()
        {
            return scala.collection.TraversableOnce.class.toIterable(this);
        }

        public Seq toSeq()
        {
            return scala.collection.TraversableOnce.class.toSeq(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.TraversableOnce.class.toBuffer(this);
        }

        public scala.collection.immutable.Set toSet()
        {
            return scala.collection.TraversableOnce.class.toSet(this);
        }

        public Vector toVector()
        {
            return scala.collection.TraversableOnce.class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return scala.collection.TraversableOnce.class.to(this, cbf);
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

        private IterableSplitter iter()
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

        public Seq split()
        {
            Seq ss = (Seq)iter().split().map(new Serializable()                     return class.scala.collection.parallel.ParMapLike..keysIterator($outer.outer(), x$1);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((IterableSplitter)v1);
                }

                public static final long serialVersionUID = 0L;
                private final .anon._cls3 $outer;

                    public 
                    {
                        if(.anon._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls3.this;
                            super();
                            return;
                        }
                    }
            }
, Seq$.MODULE$.canBuildFrom());
            ss.foreach(new Serializable() {

                public final void apply(IterableSplitter x$2)
                {
                    x$2.signalDelegate_$eq($outer.signalDelegate());
                }

                public final volatile Object apply(Object v1)
                {
                    apply((IterableSplitter)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final .anon._cls3 $outer;

                    public 
                    {
                        if(.anon._cls3.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls3.this;
                            super();
                            return;
                        }
                    }
            }
);
            return ss;
        }

        public int remaining()
        {
            return iter().remaining();
        }

        public IterableSplitter dup()
        {
            return class.scala.collection.parallel.ParMapLike..keysIterator($outer, iter().dup());
        }

        public ParMapLike scala$collection$parallel$ParMapLike$$anon$$$outer()
        {
            return $outer;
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Iterator map(Function1 f)
        {
            return map(f);
        }

        public volatile Iterator slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile Iterator take(int n)
        {
            return take(n);
        }

        private final IterableSplitter iter;
        private final ParMapLike $outer;
        private Signalling signalDelegate;

            public 
            {
                if(ParMapLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParMapLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.TraversableOnce.class.$init$(this);
                    scala.collection.Iterator.class.$init$(this);
                    RemainsIterator.class.$init$(this);
                    AugmentedIterableIterator.class.$init$(this);
                    scala.collection.generic.DelegatedSignalling.class.$init$(this);
                    IterableSplitter.class.$init$(this);
                    iter = s$1;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/parallel/ParMapLike$$anon$4

/* anonymous class */
    public class .anon._cls4
        implements IterableSplitter
    {

        public Signalling signalDelegate()
        {
            return signalDelegate;
        }

        public void signalDelegate_$eq(Signalling x$1)
        {
            signalDelegate = x$1;
        }

        public Seq splitWithSignalling()
        {
            return IterableSplitter.class.splitWithSignalling(this);
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return IterableSplitter.class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return IterableSplitter.class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return IterableSplitter.class.debugInformation(this);
        }

        public IterableSplitter.Taken newTaken(int until)
        {
            return IterableSplitter.class.newTaken(this, until);
        }

        public IterableSplitter.Taken newSliceInternal(IterableSplitter.Taken it, int from1)
        {
            return IterableSplitter.class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter take(int n)
        {
            return IterableSplitter.class.take(this, n);
        }

        public IterableSplitter slice(int from1, int until1)
        {
            return IterableSplitter.class.slice(this, from1, until1);
        }

        public IterableSplitter.Mapped map(Function1 f)
        {
            return IterableSplitter.class.map(this, f);
        }

        public IterableSplitter.Appended appendParIterable(IterableSplitter that)
        {
            return IterableSplitter.class.appendParIterable(this, that);
        }

        public IterableSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return IterableSplitter.class.zipParSeq(this, that);
        }

        public IterableSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return IterableSplitter.class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public boolean isAborted()
        {
            return scala.collection.generic.DelegatedSignalling.class.isAborted(this);
        }

        public void abort()
        {
            scala.collection.generic.DelegatedSignalling.class.abort(this);
        }

        public int indexFlag()
        {
            return scala.collection.generic.DelegatedSignalling.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfLesser(this, f);
        }

        public int tag()
        {
            return scala.collection.generic.DelegatedSignalling.class.tag(this);
        }

        public int count(Function1 p)
        {
            return AugmentedIterableIterator.class.count(this, p);
        }

        public Object reduce(Function2 op)
        {
            return AugmentedIterableIterator.class.reduce(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return AugmentedIterableIterator.class.fold(this, z, op);
        }

        public Object sum(Numeric num)
        {
            return AugmentedIterableIterator.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return AugmentedIterableIterator.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return AugmentedIterableIterator.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return AugmentedIterableIterator.class.max(this, ord);
        }

        public void copyToArray(Object array, int from, int len)
        {
            AugmentedIterableIterator.class.copyToArray(this, array, from, len);
        }

        public Object reduceLeft(int howmany, Function2 op)
        {
            return AugmentedIterableIterator.class.reduceLeft(this, howmany, op);
        }

        public Combiner map2combiner(Function1 f, Combiner cb)
        {
            return AugmentedIterableIterator.class.map2combiner(this, f, cb);
        }

        public Combiner collect2combiner(PartialFunction pf, Combiner cb)
        {
            return AugmentedIterableIterator.class.collect2combiner(this, pf, cb);
        }

        public Combiner flatmap2combiner(Function1 f, Combiner cb)
        {
            return AugmentedIterableIterator.class.flatmap2combiner(this, f, cb);
        }

        public Builder copy2builder(Builder b)
        {
            return AugmentedIterableIterator.class.copy2builder(this, b);
        }

        public Combiner filter2combiner(Function1 pred, Combiner cb)
        {
            return AugmentedIterableIterator.class.filter2combiner(this, pred, cb);
        }

        public Combiner filterNot2combiner(Function1 pred, Combiner cb)
        {
            return AugmentedIterableIterator.class.filterNot2combiner(this, pred, cb);
        }

        public Tuple2 partition2combiners(Function1 pred, Combiner btrue, Combiner bfalse)
        {
            return AugmentedIterableIterator.class.partition2combiners(this, pred, btrue, bfalse);
        }

        public Combiner take2combiner(int n, Combiner cb)
        {
            return AugmentedIterableIterator.class.take2combiner(this, n, cb);
        }

        public Combiner drop2combiner(int n, Combiner cb)
        {
            return AugmentedIterableIterator.class.drop2combiner(this, n, cb);
        }

        public Combiner slice2combiner(int from, int until, Combiner cb)
        {
            return AugmentedIterableIterator.class.slice2combiner(this, from, until, cb);
        }

        public Tuple2 splitAt2combiners(int at, Combiner before, Combiner after)
        {
            return AugmentedIterableIterator.class.splitAt2combiners(this, at, before, after);
        }

        public Tuple2 takeWhile2combiner(Function1 p, Combiner cb)
        {
            return AugmentedIterableIterator.class.takeWhile2combiner(this, p, cb);
        }

        public Tuple2 span2combiners(Function1 p, Combiner before, Combiner after)
        {
            return AugmentedIterableIterator.class.span2combiners(this, p, before, after);
        }

        public void scanToArray(Object z, Function2 op, Object array, int from)
        {
            AugmentedIterableIterator.class.scanToArray(this, z, op, array, from);
        }

        public Combiner scanToCombiner(Object startValue, Function2 op, Combiner cb)
        {
            return AugmentedIterableIterator.class.scanToCombiner(this, startValue, op, cb);
        }

        public Combiner scanToCombiner(int howmany, Object startValue, Function2 op, Combiner cb)
        {
            return AugmentedIterableIterator.class.scanToCombiner(this, howmany, startValue, op, cb);
        }

        public Combiner zip2combiner(RemainsIterator otherpit, Combiner cb)
        {
            return AugmentedIterableIterator.class.zip2combiner(this, otherpit, cb);
        }

        public Combiner zipAll2combiner(RemainsIterator that, Object thiselem, Object thatelem, Combiner cb)
        {
            return AugmentedIterableIterator.class.zipAll2combiner(this, that, thiselem, thatelem, cb);
        }

        public boolean isRemainingCheap()
        {
            return RemainsIterator.class.isRemainingCheap(this);
        }

        public Iterator seq()
        {
            return scala.collection.Iterator.class.seq(this);
        }

        public boolean isEmpty()
        {
            return scala.collection.Iterator.class.isEmpty(this);
        }

        public boolean isTraversableAgain()
        {
            return scala.collection.Iterator.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.Iterator.class.hasDefiniteSize(this);
        }

        public Iterator drop(int n)
        {
            return scala.collection.Iterator.class.drop(this, n);
        }

        public Iterator $plus$plus(Function0 that)
        {
            return scala.collection.Iterator.class.$plus$plus(this, that);
        }

        public Iterator flatMap(Function1 f)
        {
            return scala.collection.Iterator.class.flatMap(this, f);
        }

        public Iterator filter(Function1 p)
        {
            return scala.collection.Iterator.class.filter(this, p);
        }

        public boolean corresponds(GenTraversableOnce that, Function2 p)
        {
            return scala.collection.Iterator.class.corresponds(this, that, p);
        }

        public Iterator withFilter(Function1 p)
        {
            return scala.collection.Iterator.class.withFilter(this, p);
        }

        public Iterator filterNot(Function1 p)
        {
            return scala.collection.Iterator.class.filterNot(this, p);
        }

        public Iterator collect(PartialFunction pf)
        {
            return scala.collection.Iterator.class.collect(this, pf);
        }

        public Iterator scanLeft(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanLeft(this, z, op);
        }

        public Iterator scanRight(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanRight(this, z, op);
        }

        public Iterator takeWhile(Function1 p)
        {
            return scala.collection.Iterator.class.takeWhile(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.Iterator.class.partition(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.Iterator.class.span(this, p);
        }

        public Iterator dropWhile(Function1 p)
        {
            return scala.collection.Iterator.class.dropWhile(this, p);
        }

        public Iterator zip(Iterator that)
        {
            return scala.collection.Iterator.class.zip(this, that);
        }

        public Iterator padTo(int len, Object elem)
        {
            return scala.collection.Iterator.class.padTo(this, len, elem);
        }

        public Iterator zipWithIndex()
        {
            return scala.collection.Iterator.class.zipWithIndex(this);
        }

        public Iterator zipAll(Iterator that, Object thisElem, Object thatElem)
        {
            return scala.collection.Iterator.class.zipAll(this, that, thisElem, thatElem);
        }

        public void foreach(Function1 f)
        {
            scala.collection.Iterator.class.foreach(this, f);
        }

        public boolean forall(Function1 p)
        {
            return scala.collection.Iterator.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return scala.collection.Iterator.class.exists(this, p);
        }

        public boolean contains(Object elem)
        {
            return scala.collection.Iterator.class.contains(this, elem);
        }

        public Option find(Function1 p)
        {
            return scala.collection.Iterator.class.find(this, p);
        }

        public int indexWhere(Function1 p)
        {
            return scala.collection.Iterator.class.indexWhere(this, p);
        }

        public int indexOf(Object elem)
        {
            return scala.collection.Iterator.class.indexOf(this, elem);
        }

        public BufferedIterator buffered()
        {
            return scala.collection.Iterator.class.buffered(this);
        }

        public scala.collection.Iterator.GroupedIterator grouped(int size)
        {
            return scala.collection.Iterator.class.grouped(this, size);
        }

        public scala.collection.Iterator.GroupedIterator sliding(int size, int step)
        {
            return scala.collection.Iterator.class.sliding(this, size, step);
        }

        public int length()
        {
            return scala.collection.Iterator.class.length(this);
        }

        public Tuple2 duplicate()
        {
            return scala.collection.Iterator.class.duplicate(this);
        }

        public Iterator patch(int from, Iterator patchElems, int replaced)
        {
            return scala.collection.Iterator.class.patch(this, from, patchElems, replaced);
        }

        public boolean sameElements(Iterator that)
        {
            return scala.collection.Iterator.class.sameElements(this, that);
        }

        public Traversable toTraversable()
        {
            return scala.collection.Iterator.class.toTraversable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.Iterator.class.toIterator(this);
        }

        public Stream toStream()
        {
            return scala.collection.Iterator.class.toStream(this);
        }

        public String toString()
        {
            return scala.collection.Iterator.class.toString(this);
        }

        public int sliding$default$2()
        {
            return scala.collection.Iterator.class.sliding$default$2(this);
        }

        public List reversed()
        {
            return scala.collection.TraversableOnce.class.reversed(this);
        }

        public int size()
        {
            return scala.collection.TraversableOnce.class.size(this);
        }

        public boolean nonEmpty()
        {
            return scala.collection.TraversableOnce.class.nonEmpty(this);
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

        public Object foldRight(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRightOption(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceOption(this, op);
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

        public Iterable toIterable()
        {
            return scala.collection.TraversableOnce.class.toIterable(this);
        }

        public Seq toSeq()
        {
            return scala.collection.TraversableOnce.class.toSeq(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.TraversableOnce.class.toBuffer(this);
        }

        public scala.collection.immutable.Set toSet()
        {
            return scala.collection.TraversableOnce.class.toSet(this);
        }

        public Vector toVector()
        {
            return scala.collection.TraversableOnce.class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return scala.collection.TraversableOnce.class.to(this, cbf);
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

        private IterableSplitter iter()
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

        public Seq split()
        {
            Seq ss = (Seq)iter().split().map(new Serializable() {

                public final IterableSplitter apply(IterableSplitter x$3)
                {
    public class .anon._cls4
        implements IterableSplitter
    {

        public Signalling signalDelegate()
        {
            return signalDelegate;
        }

        public void signalDelegate_$eq(Signalling x$1)
        {
            signalDelegate = x$1;
        }

        public Seq splitWithSignalling()
        {
            return IterableSplitter.class.splitWithSignalling(this);
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return IterableSplitter.class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return IterableSplitter.class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return IterableSplitter.class.debugInformation(this);
        }

        public IterableSplitter.Taken newTaken(int until)
        {
            return IterableSplitter.class.newTaken(this, until);
        }

        public IterableSplitter.Taken newSliceInternal(IterableSplitter.Taken it, int from1)
        {
            return IterableSplitter.class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter take(int n)
        {
            return IterableSplitter.class.take(this, n);
        }

        public IterableSplitter slice(int from1, int until1)
        {
            return IterableSplitter.class.slice(this, from1, until1);
        }

        public IterableSplitter.Mapped map(Function1 f)
        {
            return IterableSplitter.class.map(this, f);
        }

        public IterableSplitter.Appended appendParIterable(IterableSplitter that)
        {
            return IterableSplitter.class.appendParIterable(this, that);
        }

        public IterableSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return IterableSplitter.class.zipParSeq(this, that);
        }

        public IterableSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return IterableSplitter.class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public boolean isAborted()
        {
            return scala.collection.generic.DelegatedSignalling.class.isAborted(this);
        }

        public void abort()
        {
            scala.collection.generic.DelegatedSignalling.class.abort(this);
        }

        public int indexFlag()
        {
            return scala.collection.generic.DelegatedSignalling.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfLesser(this, f);
        }

        public int tag()
        {
            return scala.collection.generic.DelegatedSignalling.class.tag(this);
        }

        public int count(Function1 p)
        {
            return AugmentedIterableIterator.class.count(this, p);
        }

        public Object reduce(Function2 op)
        {
            return AugmentedIterableIterator.class.reduce(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return AugmentedIterableIterator.class.fold(this, z, op);
        }

        public Object sum(Numeric num)
        {
            return AugmentedIterableIterator.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return AugmentedIterableIterator.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return AugmentedIterableIterator.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return AugmentedIterableIterator.class.max(this, ord);
        }

        public void copyToArray(Object array, int from, int len)
        {
            AugmentedIterableIterator.class.copyToArray(this, array, from, len);
        }

        public Object reduceLeft(int howmany, Function2 op)
        {
            return AugmentedIterableIterator.class.reduceLeft(this, howmany, op);
        }

        public Combiner map2combiner(Function1 f, Combiner cb)
        {
            return AugmentedIterableIterator.class.map2combiner(this, f, cb);
        }

        public Combiner collect2combiner(PartialFunction pf, Combiner cb)
        {
            return AugmentedIterableIterator.class.collect2combiner(this, pf, cb);
        }

        public Combiner flatmap2combiner(Function1 f, Combiner cb)
        {
            return AugmentedIterableIterator.class.flatmap2combiner(this, f, cb);
        }

        public Builder copy2builder(Builder b)
        {
            return AugmentedIterableIterator.class.copy2builder(this, b);
        }

        public Combiner filter2combiner(Function1 pred, Combiner cb)
        {
            return AugmentedIterableIterator.class.filter2combiner(this, pred, cb);
        }

        public Combiner filterNot2combiner(Function1 pred, Combiner cb)
        {
            return AugmentedIterableIterator.class.filterNot2combiner(this, pred, cb);
        }

        public Tuple2 partition2combiners(Function1 pred, Combiner btrue, Combiner bfalse)
        {
            return AugmentedIterableIterator.class.partition2combiners(this, pred, btrue, bfalse);
        }

        public Combiner take2combiner(int n, Combiner cb)
        {
            return AugmentedIterableIterator.class.take2combiner(this, n, cb);
        }

        public Combiner drop2combiner(int n, Combiner cb)
        {
            return AugmentedIterableIterator.class.drop2combiner(this, n, cb);
        }

        public Combiner slice2combiner(int from, int until, Combiner cb)
        {
            return AugmentedIterableIterator.class.slice2combiner(this, from, until, cb);
        }

        public Tuple2 splitAt2combiners(int at, Combiner before, Combiner after)
        {
            return AugmentedIterableIterator.class.splitAt2combiners(this, at, before, after);
        }

        public Tuple2 takeWhile2combiner(Function1 p, Combiner cb)
        {
            return AugmentedIterableIterator.class.takeWhile2combiner(this, p, cb);
        }

        public Tuple2 span2combiners(Function1 p, Combiner before, Combiner after)
        {
            return AugmentedIterableIterator.class.span2combiners(this, p, before, after);
        }

        public void scanToArray(Object z, Function2 op, Object array, int from)
        {
            AugmentedIterableIterator.class.scanToArray(this, z, op, array, from);
        }

        public Combiner scanToCombiner(Object startValue, Function2 op, Combiner cb)
        {
            return AugmentedIterableIterator.class.scanToCombiner(this, startValue, op, cb);
        }

        public Combiner scanToCombiner(int howmany, Object startValue, Function2 op, Combiner cb)
        {
            return AugmentedIterableIterator.class.scanToCombiner(this, howmany, startValue, op, cb);
        }

        public Combiner zip2combiner(RemainsIterator otherpit, Combiner cb)
        {
            return AugmentedIterableIterator.class.zip2combiner(this, otherpit, cb);
        }

        public Combiner zipAll2combiner(RemainsIterator that, Object thiselem, Object thatelem, Combiner cb)
        {
            return AugmentedIterableIterator.class.zipAll2combiner(this, that, thiselem, thatelem, cb);
        }

        public boolean isRemainingCheap()
        {
            return RemainsIterator.class.isRemainingCheap(this);
        }

        public Iterator seq()
        {
            return scala.collection.Iterator.class.seq(this);
        }

        public boolean isEmpty()
        {
            return scala.collection.Iterator.class.isEmpty(this);
        }

        public boolean isTraversableAgain()
        {
            return scala.collection.Iterator.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.Iterator.class.hasDefiniteSize(this);
        }

        public Iterator drop(int n)
        {
            return scala.collection.Iterator.class.drop(this, n);
        }

        public Iterator $plus$plus(Function0 that)
        {
            return scala.collection.Iterator.class.$plus$plus(this, that);
        }

        public Iterator flatMap(Function1 f)
        {
            return scala.collection.Iterator.class.flatMap(this, f);
        }

        public Iterator filter(Function1 p)
        {
            return scala.collection.Iterator.class.filter(this, p);
        }

        public boolean corresponds(GenTraversableOnce that, Function2 p)
        {
            return scala.collection.Iterator.class.corresponds(this, that, p);
        }

        public Iterator withFilter(Function1 p)
        {
            return scala.collection.Iterator.class.withFilter(this, p);
        }

        public Iterator filterNot(Function1 p)
        {
            return scala.collection.Iterator.class.filterNot(this, p);
        }

        public Iterator collect(PartialFunction pf)
        {
            return scala.collection.Iterator.class.collect(this, pf);
        }

        public Iterator scanLeft(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanLeft(this, z, op);
        }

        public Iterator scanRight(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanRight(this, z, op);
        }

        public Iterator takeWhile(Function1 p)
        {
            return scala.collection.Iterator.class.takeWhile(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.Iterator.class.partition(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.Iterator.class.span(this, p);
        }

        public Iterator dropWhile(Function1 p)
        {
            return scala.collection.Iterator.class.dropWhile(this, p);
        }

        public Iterator zip(Iterator that)
        {
            return scala.collection.Iterator.class.zip(this, that);
        }

        public Iterator padTo(int len, Object elem)
        {
            return scala.collection.Iterator.class.padTo(this, len, elem);
        }

        public Iterator zipWithIndex()
        {
            return scala.collection.Iterator.class.zipWithIndex(this);
        }

        public Iterator zipAll(Iterator that, Object thisElem, Object thatElem)
        {
            return scala.collection.Iterator.class.zipAll(this, that, thisElem, thatElem);
        }

        public void foreach(Function1 f)
        {
            scala.collection.Iterator.class.foreach(this, f);
        }

        public boolean forall(Function1 p)
        {
            return scala.collection.Iterator.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return scala.collection.Iterator.class.exists(this, p);
        }

        public boolean contains(Object elem)
        {
            return scala.collection.Iterator.class.contains(this, elem);
        }

        public Option find(Function1 p)
        {
            return scala.collection.Iterator.class.find(this, p);
        }

        public int indexWhere(Function1 p)
        {
            return scala.collection.Iterator.class.indexWhere(this, p);
        }

        public int indexOf(Object elem)
        {
            return scala.collection.Iterator.class.indexOf(this, elem);
        }

        public BufferedIterator buffered()
        {
            return scala.collection.Iterator.class.buffered(this);
        }

        public scala.collection.Iterator.GroupedIterator grouped(int size)
        {
            return scala.collection.Iterator.class.grouped(this, size);
        }

        public scala.collection.Iterator.GroupedIterator sliding(int size, int step)
        {
            return scala.collection.Iterator.class.sliding(this, size, step);
        }

        public int length()
        {
            return scala.collection.Iterator.class.length(this);
        }

        public Tuple2 duplicate()
        {
            return scala.collection.Iterator.class.duplicate(this);
        }

        public Iterator patch(int from, Iterator patchElems, int replaced)
        {
            return scala.collection.Iterator.class.patch(this, from, patchElems, replaced);
        }

        public boolean sameElements(Iterator that)
        {
            return scala.collection.Iterator.class.sameElements(this, that);
        }

        public Traversable toTraversable()
        {
            return scala.collection.Iterator.class.toTraversable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.Iterator.class.toIterator(this);
        }

        public Stream toStream()
        {
            return scala.collection.Iterator.class.toStream(this);
        }

        public String toString()
        {
            return scala.collection.Iterator.class.toString(this);
        }

        public int sliding$default$2()
        {
            return scala.collection.Iterator.class.sliding$default$2(this);
        }

        public List reversed()
        {
            return scala.collection.TraversableOnce.class.reversed(this);
        }

        public int size()
        {
            return scala.collection.TraversableOnce.class.size(this);
        }

        public boolean nonEmpty()
        {
            return scala.collection.TraversableOnce.class.nonEmpty(this);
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

        public Object foldRight(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRightOption(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceOption(this, op);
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

        public Iterable toIterable()
        {
            return scala.collection.TraversableOnce.class.toIterable(this);
        }

        public Seq toSeq()
        {
            return scala.collection.TraversableOnce.class.toSeq(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.TraversableOnce.class.toBuffer(this);
        }

        public scala.collection.immutable.Set toSet()
        {
            return scala.collection.TraversableOnce.class.toSet(this);
        }

        public Vector toVector()
        {
            return scala.collection.TraversableOnce.class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return scala.collection.TraversableOnce.class.to(this, cbf);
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

        private IterableSplitter iter()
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

        public Seq split()
        {
            Seq ss = (Seq)iter().split().map(new Serializable()                     return class.scala.collection.parallel.ParMapLike..valuesIterator($outer.outer(), x$3);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((IterableSplitter)v1);
                }

                public static final long serialVersionUID = 0L;
                private final .anon._cls4 $outer;

                    public 
                    {
                        if(.anon._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls4.this;
                            super();
                            return;
                        }
                    }
            }
, Seq$.MODULE$.canBuildFrom());
            ss.foreach(new Serializable() {

                public final void apply(IterableSplitter x$4)
                {
                    x$4.signalDelegate_$eq($outer.signalDelegate());
                }

                public final volatile Object apply(Object v1)
                {
                    apply((IterableSplitter)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final .anon._cls4 $outer;

                    public 
                    {
                        if(.anon._cls4.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls4.this;
                            super();
                            return;
                        }
                    }
            }
);
            return ss;
        }

        public int remaining()
        {
            return iter().remaining();
        }

        public IterableSplitter dup()
        {
            return class.scala.collection.parallel.ParMapLike..valuesIterator($outer, iter().dup());
        }

        public ParMapLike scala$collection$parallel$ParMapLike$$anon$$$outer()
        {
            return $outer;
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

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Iterator map(Function1 f)
        {
            return map(f);
        }

        public volatile Iterator slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile Iterator take(int n)
        {
            return take(n);
        }

        private final IterableSplitter iter;
        private final ParMapLike $outer;
        private Signalling signalDelegate;

            public 
            {
                if(ParMapLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParMapLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.TraversableOnce.class.$init$(this);
                    scala.collection.Iterator.class.$init$(this);
                    RemainsIterator.class.$init$(this);
                    AugmentedIterableIterator.class.$init$(this);
                    scala.collection.generic.DelegatedSignalling.class.$init$(this);
                    IterableSplitter.class.$init$(this);
                    iter = s$2;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/parallel/ParMapLike$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements scala.collection.parallel.ParMap
    {
            private class class
            {

                public static Object _mthdefault(ParMapLike $this, Object key)
                {
                    throw new NoSuchElementException((new StringBuilder()).append("key not found: ").append(key).toString());
                }

                public static Object apply(ParMapLike $this, Object key)
                {
                    Object obj;
                    Option option;
                    option = $this.get(key);
                    if(option instanceof Some)
                    {
                        Some some = (Some)option;
                        obj = some.x();
                        break MISSING_BLOCK_LABEL_63;
                    }
                    None$.MODULE$;
                    if(None$.MODULE$ != null)
                        break MISSING_BLOCK_LABEL_47;
                    JVM INSTR pop ;
                    if(option != null)
                        break MISSING_BLOCK_LABEL_65;
                    break MISSING_BLOCK_LABEL_55;
                    option;
                    equals();
                    JVM INSTR ifeq 65;
                       goto _L1 _L2
_L1:
                    break MISSING_BLOCK_LABEL_55;
_L2:
                    break MISSING_BLOCK_LABEL_65;
                    obj = $this._mthdefault(key);
                    return obj;
                    throw new MatchError(option);
                }

                public static Object getOrElse(ParMapLike $this, Object key, Function0 default)
                {
                    Object obj;
                    Option option;
                    option = $this.get(key);
                    if(option instanceof Some)
                    {
                        Some some = (Some)option;
                        obj = some.x();
                        break MISSING_BLOCK_LABEL_64;
                    }
                    None$.MODULE$;
                    if(None$.MODULE$ != null)
                        break MISSING_BLOCK_LABEL_48;
                    JVM INSTR pop ;
                    if(option != null)
                        break MISSING_BLOCK_LABEL_67;
                    break MISSING_BLOCK_LABEL_56;
                    option;
                    equals();
                    JVM INSTR ifeq 67;
                       goto _L1 _L2
_L1:
                    break MISSING_BLOCK_LABEL_56;
_L2:
                    break MISSING_BLOCK_LABEL_67;
                    obj = default.apply();
                    return obj;
                    throw new MatchError(option);
                }

                public static boolean contains(ParMapLike $this, Object key)
                {
                    return $this.get(key).isDefined();
                }

                public static boolean isDefinedAt(ParMapLike $this, Object key)
                {
                    return $this.contains(key);
                }

                public static IterableSplitter scala$collection$parallel$ParMapLike$$keysIterator(ParMapLike $this, IterableSplitter s)
                {
                    return $this. new .anon._cls3(s);
                }

                public static IterableSplitter keysIterator(ParMapLike $this)
                {
                    return scala$collection$parallel$ParMapLike$$keysIterator($this, $this.splitter());
                }

                public static IterableSplitter scala$collection$parallel$ParMapLike$$valuesIterator(ParMapLike $this, IterableSplitter s)
                {
                    return $this. new .anon._cls4(s);
                }

                public static IterableSplitter valuesIterator(ParMapLike $this)
                {
                    return scala$collection$parallel$ParMapLike$$valuesIterator($this, $this.splitter());
                }

                public static scala.collection.parallel.ParSet keySet(ParMapLike $this)
                {
                    return $this. new DefaultKeySet();
                }

                public static ParIterable keys(ParMapLike $this)
                {
                    return $this.keySet();
                }

                public static ParIterable values(ParMapLike $this)
                {
                    return $this. new DefaultValuesIterable();
                }

                public static scala.collection.parallel.ParMap filterKeys(ParMapLike $this, Function1 p)
                {
                    return $this. new scala.collection.parallel.ParMap(p)     public class .anon._cls1
        implements scala.collection.parallel.ParMap
    {;
                }

                public static scala.collection.parallel.ParMap mapValues(ParMapLike $this, Function1 f)
                {
                    return $this. new scala.collection.parallel.ParMap(f) {

                        public GenericParMapCompanion mapCompanion()
                        {
                            return ParMap.class.mapCompanion(this);
                        }

                        public scala.collection.parallel.ParMap empty()
                        {
                            return ParMap.class.empty(this);
                        }

                        public String stringPrefix()
                        {
                            return ParMap.class.stringPrefix(this);
                        }

                        public scala.collection.parallel.ParMap updated(Object key, Object value)
                        {
                            return ParMap.class.updated(this, key, value);
                        }

                        public Object _mthdefault(Object key)
                        {
                            return class._mthdefault(this, key);
                        }

                        public Object apply(Object key)
                        {
                            return class.apply(this, key);
                        }

                        public Object getOrElse(Object key, Function0 default)
                        {
                            return class.getOrElse(this, key, default);
                        }

                        public boolean isDefinedAt(Object key)
                        {
                            return class.isDefinedAt(this, key);
                        }

                        public IterableSplitter keysIterator()
                        {
                            return class.keysIterator(this);
                        }

                        public IterableSplitter valuesIterator()
                        {
                            return class.valuesIterator(this);
                        }

                        public scala.collection.parallel.ParSet keySet()
                        {
                            return class.keySet(this);
                        }

                        public ParIterable keys()
                        {
                            return class.keys(this);
                        }

                        public ParIterable values()
                        {
                            return class.values(this);
                        }

                        public scala.collection.parallel.ParMap filterKeys(Function1 p)
                        {
                            return class.filterKeys(this, p);
                        }

                        public scala.collection.parallel.ParMap mapValues(Function1 f)
                        {
                            return class.mapValues(this, f);
                        }

                        public GenericCompanion companion()
                        {
                            return ParIterable.class.companion(this);
                        }

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls2 _lcls2 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls2;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls2 _lcls2 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls2;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public Splitter iterator()
                        {
                            return ParIterableLike.class.iterator(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public String toString()
                        {
                            return ParIterableLike.class.toString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.map(this, f, bf);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.collect(this, pf, bf);
                        }

                        public Object flatMap(Function1 f, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.flatMap(this, f, bf);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public ParIterable filter(Function1 pred)
                        {
                            return ParIterableLike.class.filter(this, pred);
                        }

                        public ParIterable filterNot(Function1 pred)
                        {
                            return ParIterableLike.class.filterNot(this, pred);
                        }

                        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.$plus$plus(this, that, bf);
                        }

                        public Tuple2 partition(Function1 pred)
                        {
                            return ParIterableLike.class.partition(this, pred);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return ParIterableLike.class.groupBy(this, f);
                        }

                        public ParIterable take(int n)
                        {
                            return ParIterableLike.class.take(this, n);
                        }

                        public ParIterable drop(int n)
                        {
                            return ParIterableLike.class.drop(this, n);
                        }

                        public ParIterable slice(int unc_from, int unc_until)
                        {
                            return ParIterableLike.class.slice(this, unc_from, unc_until);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return ParIterableLike.class.splitAt(this, n);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scanRight(this, z, op, bf);
                        }

                        public ParIterable takeWhile(Function1 pred)
                        {
                            return ParIterableLike.class.takeWhile(this, pred);
                        }

                        public Tuple2 span(Function1 pred)
                        {
                            return ParIterableLike.class.span(this, pred);
                        }

                        public ParIterable dropWhile(Function1 pred)
                        {
                            return ParIterableLike.class.dropWhile(this, pred);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParIterableLike.class.sameElements(this, that);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.zipWithIndex(this, bf);
                        }

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public ParIterableView view()
                        {
                            return ParIterableLike.class.view(this);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParIterableLike.class.toSeq(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
                        }

                        public Combiner parCombiner()
                        {
                            return scala.collection.CustomParallelizable.class.parCombiner(this);
                        }

                        public Combiner newCombiner()
                        {
                            return scala.collection.generic.GenericParMapTemplate.class.newCombiner(this);
                        }

                        public Combiner genericMapCombiner()
                        {
                            return scala.collection.generic.GenericParMapTemplate.class.genericMapCombiner(this);
                        }

                        public Builder newBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
                        }

                        public Combiner genericBuilder()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
                        }

                        public Combiner genericCombiner()
                        {
                            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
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

                        public int hashCode()
                        {
                            return scala.collection.GenMapLike.class.hashCode(this);
                        }

                        public boolean equals(Object that)
                        {
                            return scala.collection.GenMapLike.class.equals(this, that);
                        }

                        /**
                         * @deprecated Method $div$colon$bslash is deprecated
                         */

                        public Object $div$colon$bslash(Object z, Function2 op)
                        {
                            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
                        }

                        public void foreach(Function1 g)
                        {
                            $outer.filter(new Serializable() {

                                public final boolean apply(Tuple2 check$ifrefutable$3)
                                {
                                    boolean flag;
                                    if(check$ifrefutable$3 != null)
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

                                public final Object apply(Tuple2 x$7)
                                {
                                    if(x$7 != null)
                                        return g$1.apply(new Tuple2(x$7._1(), $outer._fld4.apply(x$7._2())));
                                    else
                                        throw new MatchError(x$7);
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    return apply((Tuple2)v1);
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anon._cls2 $outer;
                                private final Function1 g$1;

                    public 
                    {
                        if(.anon._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls2.this;
                            this.g$1 = g$1;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public IterableSplitter.Mapped splitter()
                        {
                            return $outer.splitter().map(new Serializable() {

                                public final Tuple2 apply(Tuple2 kv)
                                {
                                    return new Tuple2(kv._1(), $outer._fld4.apply(kv._2()));
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    return apply((Tuple2)v1);
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anon._cls2 $outer;

                    public 
                    {
                        if(.anon._cls2.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls2.this;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public int size()
                        {
                            return $outer.size();
                        }

                        public boolean contains(Object key)
                        {
                            return $outer.contains(key);
                        }

                        public Option get(Object key)
                        {
                            Function1 function1;
                            Option option;
                            Option option1 = $outer.get(key);
                            function1 = f$4;
                            option = option1;
                            return ((Option) (option1.isEmpty() ? None$.MODULE$ : new Some(function1.apply(option.get()))));
                        }

                        public scala.collection.Map seq()
                        {
                            return ((MapLike)$outer.seq()).mapValues(f$4);
                        }

                        public scala.collection.parallel.ParMap $plus(Tuple2 kv)
                        {
                            return ((scala.collection.parallel.ParMap)((ParIterableLike)ParMap$.MODULE$.apply(Nil$.MODULE$)).$plus$plus(this, ParMap$.MODULE$.canBuildFrom())).$plus(kv);
                        }

                        public scala.collection.parallel.ParMap $minus(Object key)
                        {
                            return (scala.collection.parallel.ParMap)((GenMapLike)((ParIterableLike)ParMap$.MODULE$.apply(Nil$.MODULE$)).$plus$plus(this, ParMap$.MODULE$.canBuildFrom())).$minus(key);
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

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
                        }

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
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

                        public volatile GenMap updated(Object key, Object value)
                        {
                            return updated(key, value);
                        }

                        public volatile Object $minus(Object key)
                        {
                            return $minus(key);
                        }

                        public volatile GenMap $plus(Tuple2 kv)
                        {
                            return $plus(kv);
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

                        public volatile IterableSplitter splitter()
                        {
                            return splitter();
                        }

                        private final ParMapLike $outer;
                        public final Function1 f$4;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;

            public 
            {
                if(ParMapLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParMapLike.this;
                    this.f$4 = f$4;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.GenMapLike.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.generic.GenericParMapTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    class..init.(this);
                    ParMap.class.$init$(this);
                    return;
                }
            }
                    }
;
                }

                public static void $init$(ParMapLike parmaplike)
                {
                }
            }


        private scala.collection.parallel.ParMap filtered$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                filtered = (scala.collection.parallel.ParMap)$outer.filter(new Serializable() {

                    public final boolean apply(Tuple2 kv)
                    {
                        return BoxesRunTime.unboxToBoolean($outer._fld1.apply(kv._1()));
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                    }

                    public static final long serialVersionUID = 0L;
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
                            return;
                        }
                    }
                }
);
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return filtered;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public GenericParMapCompanion mapCompanion()
        {
            return ParMap.class.mapCompanion(this);
        }

        public scala.collection.parallel.ParMap empty()
        {
            return ParMap.class.empty(this);
        }

        public String stringPrefix()
        {
            return ParMap.class.stringPrefix(this);
        }

        public scala.collection.parallel.ParMap updated(Object key, Object value)
        {
            return ParMap.class.updated(this, key, value);
        }

        public Object _mthdefault(Object key)
        {
            return class._mthdefault(this, key);
        }

        public Object apply(Object key)
        {
            return class.apply(this, key);
        }

        public Object getOrElse(Object key, Function0 default)
        {
            return class.getOrElse(this, key, default);
        }

        public boolean isDefinedAt(Object key)
        {
            return class.isDefinedAt(this, key);
        }

        public IterableSplitter keysIterator()
        {
            return class.keysIterator(this);
        }

        public IterableSplitter valuesIterator()
        {
            return class.valuesIterator(this);
        }

        public scala.collection.parallel.ParSet keySet()
        {
            return class.keySet(this);
        }

        public ParIterable keys()
        {
            return class.keys(this);
        }

        public ParIterable values()
        {
            return class.values(this);
        }

        public scala.collection.parallel.ParMap filterKeys(Function1 p)
        {
            return class.filterKeys(this, p);
        }

        public scala.collection.parallel.ParMap mapValues(Function1 f)
        {
            return class.mapValues(this, f);
        }

        public GenericCompanion companion()
        {
            return ParIterable.class.companion(this);
        }

        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
        {
            return scala$collection$parallel$ParIterableLike$$_tasksupport;
        }

        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
        {
            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
        }

        private ParIterableLike.ScanNode. ScanNode$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(ScanNode$module == null)
                ScanNode$module = new ParIterableLike.ScanNode.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanNode$module;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanNode. ScanNode()
        {
            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
        }

        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(ScanLeaf$module == null)
                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanLeaf$module;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanLeaf. ScanLeaf()
        {
            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
        }

        public void initTaskSupport()
        {
            ParIterableLike.class.initTaskSupport(this);
        }

        public TaskSupport tasksupport()
        {
            return ParIterableLike.class.tasksupport(this);
        }

        public void tasksupport_$eq(TaskSupport ts)
        {
            ParIterableLike.class.tasksupport_$eq(this, ts);
        }

        public ParIterable repr()
        {
            return ParIterableLike.class.repr(this);
        }

        public final boolean isTraversableAgain()
        {
            return ParIterableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return ParIterableLike.class.hasDefiniteSize(this);
        }

        public boolean isEmpty()
        {
            return ParIterableLike.class.isEmpty(this);
        }

        public boolean nonEmpty()
        {
            return ParIterableLike.class.nonEmpty(this);
        }

        public Object head()
        {
            return ParIterableLike.class.head(this);
        }

        public Option headOption()
        {
            return ParIterableLike.class.headOption(this);
        }

        public ParIterable tail()
        {
            return ParIterableLike.class.tail(this);
        }

        public Object last()
        {
            return ParIterableLike.class.last(this);
        }

        public Option lastOption()
        {
            return ParIterableLike.class.lastOption(this);
        }

        public ParIterable init()
        {
            return ParIterableLike.class.init(this);
        }

        public Splitter iterator()
        {
            return ParIterableLike.class.iterator(this);
        }

        public ParIterable par()
        {
            return ParIterableLike.class.par(this);
        }

        public boolean isStrictSplitterCollection()
        {
            return ParIterableLike.class.isStrictSplitterCollection(this);
        }

        public Combiner reuse(Option oldc, Combiner newc)
        {
            return ParIterableLike.class.reuse(this, oldc, newc);
        }

        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
        {
            return ParIterableLike.class.task2ops(this, tsk);
        }

        public ParIterableLike.NonDivisible wrap(Function0 body)
        {
            return ParIterableLike.class.wrap(this, body);
        }

        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
        {
            return ParIterableLike.class.delegatedSignalling2ops(this, it);
        }

        public ParIterableLike.BuilderOps builder2ops(Builder cb)
        {
            return ParIterableLike.class.builder2ops(this, cb);
        }

        public CanBuildFrom bf2seq(CanBuildFrom bf)
        {
            return ParIterableLike.class.bf2seq(this, bf);
        }

        public ParIterable sequentially(Function1 b)
        {
            return ParIterableLike.class.sequentially(this, b);
        }

        public String mkString(String start, String sep, String end)
        {
            return ParIterableLike.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return ParIterableLike.class.mkString(this, sep);
        }

        public String mkString()
        {
            return ParIterableLike.class.mkString(this);
        }

        public String toString()
        {
            return ParIterableLike.class.toString(this);
        }

        public boolean canEqual(Object other)
        {
            return ParIterableLike.class.canEqual(this, other);
        }

        public Object reduce(Function2 op)
        {
            return ParIterableLike.class.reduce(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return ParIterableLike.class.reduceOption(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return ParIterableLike.class.fold(this, z, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return ParIterableLike.class.aggregate(this, z, seqop, combop);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return ParIterableLike.class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return ParIterableLike.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return ParIterableLike.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return ParIterableLike.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return ParIterableLike.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return ParIterableLike.class.reduceRightOption(this, op);
        }

        public int count(Function1 p)
        {
            return ParIterableLike.class.count(this, p);
        }

        public Object sum(Numeric num)
        {
            return ParIterableLike.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return ParIterableLike.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return ParIterableLike.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return ParIterableLike.class.max(this, ord);
        }

        public Object maxBy(Function1 f, Ordering cmp)
        {
            return ParIterableLike.class.maxBy(this, f, cmp);
        }

        public Object minBy(Function1 f, Ordering cmp)
        {
            return ParIterableLike.class.minBy(this, f, cmp);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return ParIterableLike.class.map(this, f, bf);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return ParIterableLike.class.collect(this, pf, bf);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return ParIterableLike.class.flatMap(this, f, bf);
        }

        public boolean forall(Function1 pred)
        {
            return ParIterableLike.class.forall(this, pred);
        }

        public boolean exists(Function1 pred)
        {
            return ParIterableLike.class.exists(this, pred);
        }

        public Option find(Function1 pred)
        {
            return ParIterableLike.class.find(this, pred);
        }

        public CombinerFactory combinerFactory()
        {
            return ParIterableLike.class.combinerFactory(this);
        }

        public CombinerFactory combinerFactory(Function0 cbf)
        {
            return ParIterableLike.class.combinerFactory(this, cbf);
        }

        public ParIterable filter(Function1 pred)
        {
            return ParIterableLike.class.filter(this, pred);
        }

        public ParIterable filterNot(Function1 pred)
        {
            return ParIterableLike.class.filterNot(this, pred);
        }

        public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
        {
            return ParIterableLike.class.$plus$plus(this, that, bf);
        }

        public Tuple2 partition(Function1 pred)
        {
            return ParIterableLike.class.partition(this, pred);
        }

        public ParMap groupBy(Function1 f)
        {
            return ParIterableLike.class.groupBy(this, f);
        }

        public ParIterable take(int n)
        {
            return ParIterableLike.class.take(this, n);
        }

        public ParIterable drop(int n)
        {
            return ParIterableLike.class.drop(this, n);
        }

        public ParIterable slice(int unc_from, int unc_until)
        {
            return ParIterableLike.class.slice(this, unc_from, unc_until);
        }

        public Tuple2 splitAt(int n)
        {
            return ParIterableLike.class.splitAt(this, n);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scan(this, z, op, bf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scanRight(this, z, op, bf);
        }

        public ParIterable takeWhile(Function1 pred)
        {
            return ParIterableLike.class.takeWhile(this, pred);
        }

        public Tuple2 span(Function1 pred)
        {
            return ParIterableLike.class.span(this, pred);
        }

        public ParIterable dropWhile(Function1 pred)
        {
            return ParIterableLike.class.dropWhile(this, pred);
        }

        public void copyToArray(Object xs)
        {
            ParIterableLike.class.copyToArray(this, xs);
        }

        public void copyToArray(Object xs, int start)
        {
            ParIterableLike.class.copyToArray(this, xs, start);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            ParIterableLike.class.copyToArray(this, xs, start, len);
        }

        public boolean sameElements(GenIterable that)
        {
            return ParIterableLike.class.sameElements(this, that);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return ParIterableLike.class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return ParIterableLike.class.zipWithIndex(this, bf);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return ParIterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Object toParCollection(Function0 cbf)
        {
            return ParIterableLike.class.toParCollection(this, cbf);
        }

        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toParMap(this, cbf, ev);
        }

        public ParIterableView view()
        {
            return ParIterableLike.class.view(this);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return ParIterableLike.class.toArray(this, evidence$1);
        }

        public List toList()
        {
            return ParIterableLike.class.toList(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return ParIterableLike.class.toIndexedSeq(this);
        }

        public Stream toStream()
        {
            return ParIterableLike.class.toStream(this);
        }

        public Iterator toIterator()
        {
            return ParIterableLike.class.toIterator(this);
        }

        public Buffer toBuffer()
        {
            return ParIterableLike.class.toBuffer(this);
        }

        public GenTraversable toTraversable()
        {
            return ParIterableLike.class.toTraversable(this);
        }

        public ParIterable toIterable()
        {
            return ParIterableLike.class.toIterable(this);
        }

        public ParSeq toSeq()
        {
            return ParIterableLike.class.toSeq(this);
        }

        public ParSet toSet()
        {
            return ParIterableLike.class.toSet(this);
        }

        public ParMap toMap(scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toMap(this, ev);
        }

        public Vector toVector()
        {
            return ParIterableLike.class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return ParIterableLike.class.to(this, cbf);
        }

        public int scanBlockSize()
        {
            return ParIterableLike.class.scanBlockSize(this);
        }

        public Object $div$colon(Object z, Function2 op)
        {
            return ParIterableLike.class.$div$colon(this, z, op);
        }

        public Object $colon$bslash(Object z, Function2 op)
        {
            return ParIterableLike.class.$colon$bslash(this, z, op);
        }

        public String debugInformation()
        {
            return ParIterableLike.class.debugInformation(this);
        }

        public Seq brokenInvariants()
        {
            return ParIterableLike.class.brokenInvariants(this);
        }

        public ArrayBuffer debugBuffer()
        {
            return ParIterableLike.class.debugBuffer(this);
        }

        public void debugclear()
        {
            ParIterableLike.class.debugclear(this);
        }

        public ArrayBuffer debuglog(String s)
        {
            return ParIterableLike.class.debuglog(this, s);
        }

        public void printDebugBuffer()
        {
            ParIterableLike.class.printDebugBuffer(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public Combiner newCombiner()
        {
            return scala.collection.generic.GenericParMapTemplate.class.newCombiner(this);
        }

        public Combiner genericMapCombiner()
        {
            return scala.collection.generic.GenericParMapTemplate.class.genericMapCombiner(this);
        }

        public Builder newBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
        }

        public Combiner genericBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
        }

        public Combiner genericCombiner()
        {
            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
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

        public int hashCode()
        {
            return scala.collection.GenMapLike.class.hashCode(this);
        }

        public boolean equals(Object that)
        {
            return scala.collection.GenMapLike.class.equals(this, that);
        }

        /**
         * @deprecated Method $div$colon$bslash is deprecated
         */

        public Object $div$colon$bslash(Object z, Function2 op)
        {
            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
        }

        private scala.collection.parallel.ParMap filtered()
        {
            return bitmap$0 ? filtered : filtered$lzycompute();
        }

        public void foreach(Function1 f)
        {
            $outer.foreach(new Serializable(f) {

                public final Object apply(Tuple2 kv)
                {
                    return BoxesRunTime.unboxToBoolean($outer._fld1.apply(kv._1())) ? f$3.apply(kv) : BoxedUnit.UNIT;
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final .anon._cls1 $outer;
                private final Function1 f$3;

                    public 
                    {
                        if(.anon._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls1.this;
                            this.f$3 = f$3;
                            super();
                            return;
                        }
                    }
            }
);
        }

        public IterableSplitter splitter()
        {
            return filtered().splitter();
        }

        public boolean contains(Object key)
        {
            return $outer.contains(key) && BoxesRunTime.unboxToBoolean(p$1.apply(key));
        }

        public Option get(Object key)
        {
            return ((Option) (BoxesRunTime.unboxToBoolean(p$1.apply(key)) ? $outer.get(key) : None$.MODULE$));
        }

        public scala.collection.Map seq()
        {
            return ((MapLike)$outer.seq()).filterKeys(p$1);
        }

        public int size()
        {
            return filtered().size();
        }

        public scala.collection.parallel.ParMap $plus(Tuple2 kv)
        {
            return ((scala.collection.parallel.ParMap)((ParIterableLike)ParMap$.MODULE$.apply(Nil$.MODULE$)).$plus$plus(this, ParMap$.MODULE$.canBuildFrom())).$plus(kv);
        }

        public scala.collection.parallel.ParMap $minus(Object key)
        {
            return (scala.collection.parallel.ParMap)((GenMapLike)((ParIterableLike)ParMap$.MODULE$.apply(Nil$.MODULE$)).$plus$plus(this, ParMap$.MODULE$.canBuildFrom())).$minus(key);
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

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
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

        public volatile GenMap updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile Object $minus(Object key)
        {
            return $minus(key);
        }

        public volatile GenMap $plus(Tuple2 kv)
        {
            return $plus(kv);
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

        private scala.collection.parallel.ParMap filtered;
        private final ParMapLike $outer;
        public final Function1 p$1;
        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
        private volatile boolean bitmap$0;
        private volatile ParIterableLike.ScanNode. ScanNode$module;
        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;

            public 
            {
                if(ParMapLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParMapLike.this;
                    this.p$1 = p$1;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.GenMapLike.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.generic.GenericParMapTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    class..init.(this);
                    ParMap.class.$init$(this);
                    return;
                }
            }
    }

}
