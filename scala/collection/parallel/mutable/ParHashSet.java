// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashSet.scala

package scala.collection.parallel.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Serializable;
import scala.Tuple2;
import scala.Tuple3;
import scala.collection.DebugUtils$;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenSetLike;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.Set;
import scala.collection.Traversable;
import scala.collection.TraversableOnce;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.DelegatedSignalling;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericParTemplate;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.FlatHashTable;
import scala.collection.mutable.HashSet;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.CombinerFactory;
import scala.collection.parallel.IterableSplitter;
import scala.collection.parallel.ParIterable;
import scala.collection.parallel.ParIterableLike;
import scala.collection.parallel.ParIterableView;
import scala.collection.parallel.ParSeq;
import scala.collection.parallel.ParSet;
import scala.collection.parallel.ParSetLike;
import scala.collection.parallel.Splitter;
import scala.collection.parallel.TaskSupport;
import scala.collection.parallel.immutable.ParMap;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParSet, ParFlatHashTable, ParHashSet$, ParIterable, 
//            ParSetLike, ParSeq

public class ParHashSet
    implements scala.collection.parallel.mutable.ParSet, ParFlatHashTable, Serializable
{
    public class ParHashSetIterator extends ParFlatHashTable.ParFlatHashTableIterator
    {

        public ParHashSetIterator newIterator(int start, int until, int total)
        {
            return scala$collection$parallel$mutable$ParHashSet$ParHashSetIterator$$$outer(). new ParHashSetIterator(start, until, total);
        }

        public ParHashSet scala$collection$parallel$mutable$ParHashSet$ParHashSetIterator$$$outer()
        {
            return (ParHashSet)$outer;
        }

        public volatile IterableSplitter newIterator(int index, int until, int totalsize)
        {
            return newIterator(index, until, totalsize);
        }

        public ParHashSetIterator(int start, int iteratesUntil, int totalElements)
        {
            super(ParHashSet.this, start, iteratesUntil, totalElements);
        }
    }


    public static CanCombineFrom canBuildFrom()
    {
        return ParHashSet$.MODULE$.canBuildFrom();
    }

    public static CanBuildFrom setCanBuildFrom()
    {
        return ParHashSet$.MODULE$.setCanBuildFrom();
    }

    public boolean alwaysInitSizeMap()
    {
        return ParFlatHashTable.class.alwaysInitSizeMap(this);
    }

    public int _loadFactor()
    {
        return _loadFactor;
    }

    public void _loadFactor_$eq(int x$1)
    {
        _loadFactor = x$1;
    }

    public Object[] table()
    {
        return table;
    }

    public void table_$eq(Object x$1[])
    {
        table = x$1;
    }

    public int tableSize()
    {
        return tableSize;
    }

    public void tableSize_$eq(int x$1)
    {
        tableSize = x$1;
    }

    public int threshold()
    {
        return threshold;
    }

    public void threshold_$eq(int x$1)
    {
        threshold = x$1;
    }

    public int[] sizemap()
    {
        return sizemap;
    }

    public void sizemap_$eq(int x$1[])
    {
        sizemap = x$1;
    }

    public int seedvalue()
    {
        return seedvalue;
    }

    public void seedvalue_$eq(int x$1)
    {
        seedvalue = x$1;
    }

    public int capacity(int expectedSize)
    {
        return scala.collection.mutable.FlatHashTable.class.capacity(this, expectedSize);
    }

    public int initialSize()
    {
        return scala.collection.mutable.FlatHashTable.class.initialSize(this);
    }

    public int randomSeed()
    {
        return scala.collection.mutable.FlatHashTable.class.randomSeed(this);
    }

    public int tableSizeSeed()
    {
        return scala.collection.mutable.FlatHashTable.class.tableSizeSeed(this);
    }

    public void init(ObjectInputStream in, Function1 f)
    {
        scala.collection.mutable.FlatHashTable.class.init(this, in, f);
    }

    public void serializeTo(ObjectOutputStream out)
    {
        scala.collection.mutable.FlatHashTable.class.serializeTo(this, out);
    }

    public Option findEntry(Object elem)
    {
        return scala.collection.mutable.FlatHashTable.class.findEntry(this, elem);
    }

    public boolean containsEntry(Object elem)
    {
        return scala.collection.mutable.FlatHashTable.class.containsEntry(this, elem);
    }

    public boolean addEntry(Object elem)
    {
        return scala.collection.mutable.FlatHashTable.class.addEntry(this, elem);
    }

    public Option removeEntry(Object elem)
    {
        return scala.collection.mutable.FlatHashTable.class.removeEntry(this, elem);
    }

    public void nnSizeMapAdd(int h)
    {
        scala.collection.mutable.FlatHashTable.class.nnSizeMapAdd(this, h);
    }

    public void nnSizeMapRemove(int h)
    {
        scala.collection.mutable.FlatHashTable.class.nnSizeMapRemove(this, h);
    }

    public void nnSizeMapReset(int tableLength)
    {
        scala.collection.mutable.FlatHashTable.class.nnSizeMapReset(this, tableLength);
    }

    public final int totalSizeMapBuckets()
    {
        return scala.collection.mutable.FlatHashTable.class.totalSizeMapBuckets(this);
    }

    public int calcSizeMapSize(int tableLength)
    {
        return scala.collection.mutable.FlatHashTable.class.calcSizeMapSize(this, tableLength);
    }

    public void sizeMapInit(int tableLength)
    {
        scala.collection.mutable.FlatHashTable.class.sizeMapInit(this, tableLength);
    }

    public void sizeMapInitAndRebuild()
    {
        scala.collection.mutable.FlatHashTable.class.sizeMapInitAndRebuild(this);
    }

    public void printSizeMap()
    {
        scala.collection.mutable.FlatHashTable.class.printSizeMap(this);
    }

    public void printContents()
    {
        scala.collection.mutable.FlatHashTable.class.printContents(this);
    }

    public void sizeMapDisable()
    {
        scala.collection.mutable.FlatHashTable.class.sizeMapDisable(this);
    }

    public boolean isSizeMapDefined()
    {
        return scala.collection.mutable.FlatHashTable.class.isSizeMapDefined(this);
    }

    public final int index(int hcode)
    {
        return scala.collection.mutable.FlatHashTable.class.index(this, hcode);
    }

    public void clearTable()
    {
        scala.collection.mutable.FlatHashTable.class.clearTable(this);
    }

    public scala.collection.mutable.FlatHashTable.Contents hashTableContents()
    {
        return scala.collection.mutable.FlatHashTable.class.hashTableContents(this);
    }

    public void initWithContents(scala.collection.mutable.FlatHashTable.Contents c)
    {
        scala.collection.mutable.FlatHashTable.class.initWithContents(this, c);
    }

    public final int sizeMapBucketBitSize()
    {
        return scala.collection.mutable.FlatHashTable.HashUtils.class.sizeMapBucketBitSize(this);
    }

    public final int sizeMapBucketSize()
    {
        return scala.collection.mutable.FlatHashTable.HashUtils.class.sizeMapBucketSize(this);
    }

    public int elemHashCode(Object elem)
    {
        return scala.collection.mutable.FlatHashTable.HashUtils.class.elemHashCode(this, elem);
    }

    public final int improve(int hcode, int seed)
    {
        return scala.collection.mutable.FlatHashTable.HashUtils.class.improve(this, hcode, seed);
    }

    public scala.collection.parallel.mutable.ParSet $plus(Object elem)
    {
        return ParSetLike.class.$plus(this, elem);
    }

    public scala.collection.parallel.mutable.ParSet $minus(Object elem)
    {
        return ParSetLike.class.$minus(this, elem);
    }

    public Object scala$collection$mutable$Cloneable$$super$clone()
    {
        return super.clone();
    }

    public Object clone()
    {
        return scala.collection.mutable.Cloneable.class.clone(this);
    }

    public Shrinkable $minus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Shrinkable.class.$minus$eq(this, elem1, elem2, elems);
    }

    public Shrinkable $minus$minus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Shrinkable.class.$minus$minus$eq(this, xs);
    }

    public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
    }

    public Growable $plus$plus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
    }

    public ParSet union(GenSet that)
    {
        return scala.collection.parallel.ParSetLike.class.union(this, that);
    }

    public ParSet diff(GenSet that)
    {
        return scala.collection.parallel.ParSetLike.class.diff(this, that);
    }

    public scala.collection.parallel.mutable.ParIterable toIterable()
    {
        return ParIterable.class.toIterable(this);
    }

    public scala.collection.parallel.mutable.ParSeq toSeq()
    {
        return ParIterable.class.toSeq(this);
    }

    public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
    {
        return scala$collection$parallel$ParIterableLike$$_tasksupport;
    }

    public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
    {
        scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
    }

    private scala.collection.parallel.ParIterableLike.ScanNode. ScanNode$lzycompute()
    {
        ParHashSet parhashset = this;
        JVM INSTR monitorenter ;
        if(ScanNode$module == null)
            ScanNode$module = new scala.collection.parallel.ParIterableLike.ScanNode.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanNode$module;
        parhashset;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.parallel.ParIterableLike.ScanNode. ScanNode()
    {
        return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
    }

    private scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
    {
        ParHashSet parhashset = this;
        JVM INSTR monitorenter ;
        if(ScanLeaf$module == null)
            ScanLeaf$module = new scala.collection.parallel.ParIterableLike.ScanLeaf.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanLeaf$module;
        parhashset;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf()
    {
        return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
    }

    public void initTaskSupport()
    {
        scala.collection.parallel.ParIterableLike.class.initTaskSupport(this);
    }

    public TaskSupport tasksupport()
    {
        return scala.collection.parallel.ParIterableLike.class.tasksupport(this);
    }

    public void tasksupport_$eq(TaskSupport ts)
    {
        scala.collection.parallel.ParIterableLike.class.tasksupport_$eq(this, ts);
    }

    public ParIterable repr()
    {
        return scala.collection.parallel.ParIterableLike.class.repr(this);
    }

    public final boolean isTraversableAgain()
    {
        return scala.collection.parallel.ParIterableLike.class.isTraversableAgain(this);
    }

    public boolean hasDefiniteSize()
    {
        return scala.collection.parallel.ParIterableLike.class.hasDefiniteSize(this);
    }

    public boolean isEmpty()
    {
        return scala.collection.parallel.ParIterableLike.class.isEmpty(this);
    }

    public boolean nonEmpty()
    {
        return scala.collection.parallel.ParIterableLike.class.nonEmpty(this);
    }

    public Object head()
    {
        return scala.collection.parallel.ParIterableLike.class.head(this);
    }

    public Option headOption()
    {
        return scala.collection.parallel.ParIterableLike.class.headOption(this);
    }

    public ParIterable tail()
    {
        return scala.collection.parallel.ParIterableLike.class.tail(this);
    }

    public Object last()
    {
        return scala.collection.parallel.ParIterableLike.class.last(this);
    }

    public Option lastOption()
    {
        return scala.collection.parallel.ParIterableLike.class.lastOption(this);
    }

    public ParIterable init()
    {
        return scala.collection.parallel.ParIterableLike.class.init(this);
    }

    public ParIterable par()
    {
        return scala.collection.parallel.ParIterableLike.class.par(this);
    }

    public boolean isStrictSplitterCollection()
    {
        return scala.collection.parallel.ParIterableLike.class.isStrictSplitterCollection(this);
    }

    public Combiner reuse(Option oldc, Combiner newc)
    {
        return scala.collection.parallel.ParIterableLike.class.reuse(this, oldc, newc);
    }

    public scala.collection.parallel.ParIterableLike.TaskOps task2ops(scala.collection.parallel.ParIterableLike.StrictSplitterCheckTask tsk)
    {
        return scala.collection.parallel.ParIterableLike.class.task2ops(this, tsk);
    }

    public scala.collection.parallel.ParIterableLike.NonDivisible wrap(Function0 body)
    {
        return scala.collection.parallel.ParIterableLike.class.wrap(this, body);
    }

    public scala.collection.parallel.ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
    {
        return scala.collection.parallel.ParIterableLike.class.delegatedSignalling2ops(this, it);
    }

    public scala.collection.parallel.ParIterableLike.BuilderOps builder2ops(Builder cb)
    {
        return scala.collection.parallel.ParIterableLike.class.builder2ops(this, cb);
    }

    public CanBuildFrom bf2seq(CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.bf2seq(this, bf);
    }

    public ParIterable sequentially(Function1 b)
    {
        return scala.collection.parallel.ParIterableLike.class.sequentially(this, b);
    }

    public String mkString(String start, String sep, String end)
    {
        return scala.collection.parallel.ParIterableLike.class.mkString(this, start, sep, end);
    }

    public String mkString(String sep)
    {
        return scala.collection.parallel.ParIterableLike.class.mkString(this, sep);
    }

    public String mkString()
    {
        return scala.collection.parallel.ParIterableLike.class.mkString(this);
    }

    public String toString()
    {
        return scala.collection.parallel.ParIterableLike.class.toString(this);
    }

    public boolean canEqual(Object other)
    {
        return scala.collection.parallel.ParIterableLike.class.canEqual(this, other);
    }

    public Object reduce(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduce(this, op);
    }

    public Option reduceOption(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceOption(this, op);
    }

    public Object fold(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.fold(this, z, op);
    }

    public Object aggregate(Object z, Function2 seqop, Function2 combop)
    {
        return scala.collection.parallel.ParIterableLike.class.aggregate(this, z, seqop, combop);
    }

    public Object foldLeft(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.foldLeft(this, z, op);
    }

    public Object foldRight(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.foldRight(this, z, op);
    }

    public Object reduceLeft(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceLeft(this, op);
    }

    public Object reduceRight(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceRight(this, op);
    }

    public Option reduceLeftOption(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceLeftOption(this, op);
    }

    public Option reduceRightOption(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceRightOption(this, op);
    }

    public void foreach(Function1 f)
    {
        scala.collection.parallel.ParIterableLike.class.foreach(this, f);
    }

    public int count(Function1 p)
    {
        return scala.collection.parallel.ParIterableLike.class.count(this, p);
    }

    public Object sum(Numeric num)
    {
        return scala.collection.parallel.ParIterableLike.class.sum(this, num);
    }

    public Object product(Numeric num)
    {
        return scala.collection.parallel.ParIterableLike.class.product(this, num);
    }

    public Object min(Ordering ord)
    {
        return scala.collection.parallel.ParIterableLike.class.min(this, ord);
    }

    public Object max(Ordering ord)
    {
        return scala.collection.parallel.ParIterableLike.class.max(this, ord);
    }

    public Object maxBy(Function1 f, Ordering cmp)
    {
        return scala.collection.parallel.ParIterableLike.class.maxBy(this, f, cmp);
    }

    public Object minBy(Function1 f, Ordering cmp)
    {
        return scala.collection.parallel.ParIterableLike.class.minBy(this, f, cmp);
    }

    public Object map(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.map(this, f, bf);
    }

    public Object collect(PartialFunction pf, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.collect(this, pf, bf);
    }

    public Object flatMap(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.flatMap(this, f, bf);
    }

    public boolean forall(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.forall(this, pred);
    }

    public boolean exists(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.exists(this, pred);
    }

    public Option find(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.find(this, pred);
    }

    public CombinerFactory combinerFactory()
    {
        return scala.collection.parallel.ParIterableLike.class.combinerFactory(this);
    }

    public CombinerFactory combinerFactory(Function0 cbf)
    {
        return scala.collection.parallel.ParIterableLike.class.combinerFactory(this, cbf);
    }

    public ParIterable filter(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.filter(this, pred);
    }

    public ParIterable filterNot(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.filterNot(this, pred);
    }

    public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.$plus$plus(this, that, bf);
    }

    public Tuple2 partition(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.partition(this, pred);
    }

    public ParMap groupBy(Function1 f)
    {
        return scala.collection.parallel.ParIterableLike.class.groupBy(this, f);
    }

    public ParIterable take(int n)
    {
        return scala.collection.parallel.ParIterableLike.class.take(this, n);
    }

    public ParIterable drop(int n)
    {
        return scala.collection.parallel.ParIterableLike.class.drop(this, n);
    }

    public ParIterable slice(int unc_from, int unc_until)
    {
        return scala.collection.parallel.ParIterableLike.class.slice(this, unc_from, unc_until);
    }

    public Tuple2 splitAt(int n)
    {
        return scala.collection.parallel.ParIterableLike.class.splitAt(this, n);
    }

    public Object scan(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.scan(this, z, op, bf);
    }

    public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.scanLeft(this, z, op, bf);
    }

    public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.scanRight(this, z, op, bf);
    }

    public ParIterable takeWhile(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.takeWhile(this, pred);
    }

    public Tuple2 span(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.span(this, pred);
    }

    public ParIterable dropWhile(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.dropWhile(this, pred);
    }

    public void copyToArray(Object xs)
    {
        scala.collection.parallel.ParIterableLike.class.copyToArray(this, xs);
    }

    public void copyToArray(Object xs, int start)
    {
        scala.collection.parallel.ParIterableLike.class.copyToArray(this, xs, start);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        scala.collection.parallel.ParIterableLike.class.copyToArray(this, xs, start, len);
    }

    public boolean sameElements(GenIterable that)
    {
        return scala.collection.parallel.ParIterableLike.class.sameElements(this, that);
    }

    public Object zip(GenIterable that, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.zip(this, that, bf);
    }

    public Object zipWithIndex(CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.zipWithIndex(this, bf);
    }

    public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
    }

    public Object toParCollection(Function0 cbf)
    {
        return scala.collection.parallel.ParIterableLike.class.toParCollection(this, cbf);
    }

    public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
    {
        return scala.collection.parallel.ParIterableLike.class.toParMap(this, cbf, ev);
    }

    public ParIterableView view()
    {
        return scala.collection.parallel.ParIterableLike.class.view(this);
    }

    public Object toArray(ClassTag evidence$1)
    {
        return scala.collection.parallel.ParIterableLike.class.toArray(this, evidence$1);
    }

    public List toList()
    {
        return scala.collection.parallel.ParIterableLike.class.toList(this);
    }

    public IndexedSeq toIndexedSeq()
    {
        return scala.collection.parallel.ParIterableLike.class.toIndexedSeq(this);
    }

    public Stream toStream()
    {
        return scala.collection.parallel.ParIterableLike.class.toStream(this);
    }

    public Iterator toIterator()
    {
        return scala.collection.parallel.ParIterableLike.class.toIterator(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.parallel.ParIterableLike.class.toBuffer(this);
    }

    public GenTraversable toTraversable()
    {
        return scala.collection.parallel.ParIterableLike.class.toTraversable(this);
    }

    public scala.collection.parallel.immutable.ParSet toSet()
    {
        return scala.collection.parallel.ParIterableLike.class.toSet(this);
    }

    public ParMap toMap(scala.Predef..less.colon.less ev)
    {
        return scala.collection.parallel.ParIterableLike.class.toMap(this, ev);
    }

    public Vector toVector()
    {
        return scala.collection.parallel.ParIterableLike.class.toVector(this);
    }

    public Object to(CanBuildFrom cbf)
    {
        return scala.collection.parallel.ParIterableLike.class.to(this, cbf);
    }

    public int scanBlockSize()
    {
        return scala.collection.parallel.ParIterableLike.class.scanBlockSize(this);
    }

    public Object $div$colon(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.$div$colon(this, z, op);
    }

    public Object $colon$bslash(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.$colon$bslash(this, z, op);
    }

    public Seq brokenInvariants()
    {
        return scala.collection.parallel.ParIterableLike.class.brokenInvariants(this);
    }

    public ArrayBuffer debugBuffer()
    {
        return scala.collection.parallel.ParIterableLike.class.debugBuffer(this);
    }

    public void debugclear()
    {
        scala.collection.parallel.ParIterableLike.class.debugclear(this);
    }

    public ArrayBuffer debuglog(String s)
    {
        return scala.collection.parallel.ParIterableLike.class.debuglog(this, s);
    }

    public void printDebugBuffer()
    {
        scala.collection.parallel.ParIterableLike.class.printDebugBuffer(this);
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

    public ParHashSet$ companion()
    {
        return ParHashSet$.MODULE$;
    }

    public ParHashSet empty()
    {
        return new ParHashSet();
    }

    public ParHashSetIterator iterator()
    {
        return splitter();
    }

    public int size()
    {
        return tableSize();
    }

    public void clear()
    {
        clearTable();
    }

    public HashSet seq()
    {
        return new HashSet(hashTableContents());
    }

    public ParHashSet $plus$eq(Object elem)
    {
        addEntry(elem);
        return this;
    }

    public ParHashSet $minus$eq(Object elem)
    {
        removeEntry(elem);
        return this;
    }

    public String stringPrefix()
    {
        return "ParHashSet";
    }

    public boolean contains(Object elem)
    {
        return containsEntry(elem);
    }

    public ParHashSetIterator splitter()
    {
        return new ParHashSetIterator(0, table().length, size());
    }

    private void writeObject(ObjectOutputStream s)
    {
        serializeTo(s);
    }

    private void readObject(ObjectInputStream in)
    {
        init(in, new Serializable() {

            public final void apply(Object obj)
            {
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public String debugInformation()
    {
        return DebugUtils$.MODULE$.buildString(new Serializable() {

            public final void apply(Function1 append)
            {
                append.apply("Parallel flat hash table set");
                append.apply((new StringBuilder()).append("No. elems: ").append(BoxesRunTime.boxToInteger($outer.tableSize())).toString());
                append.apply((new StringBuilder()).append("Table length: ").append(BoxesRunTime.boxToInteger($outer.table().length)).toString());
                append.apply("Table: ");
                append.apply(DebugUtils$.MODULE$.arrayString(((Object) ($outer.table())), 0, $outer.table().length));
                append.apply("Sizemap: ");
                append.apply(DebugUtils$.MODULE$.arrayString($outer.sizemap(), 0, $outer.sizemap().length));
            }

            public final volatile Object apply(Object v1)
            {
                apply((Function1)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ParHashSet $outer;

            public 
            {
                if(ParHashSet.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParHashSet.this;
                    super();
                    return;
                }
            }
        }
);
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

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile ParSeq toSeq()
    {
        return toSeq();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile ParIterable toIterable()
    {
        return toIterable();
    }

    public volatile Object diff(GenSet that)
    {
        return diff(that);
    }

    public volatile Object union(GenSet that)
    {
        return union(that);
    }

    public volatile Object $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Object $plus(Object elem)
    {
        return $plus(elem);
    }

    public volatile IterableSplitter splitter()
    {
        return splitter();
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile scala.collection.parallel.mutable.ParSetLike $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile scala.collection.parallel.mutable.ParSetLike $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile Set seq()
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

    public volatile scala.collection.mutable.Set seq()
    {
        return seq();
    }

    public volatile Splitter iterator()
    {
        return iterator();
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    public volatile GenSet empty()
    {
        return empty();
    }

    public volatile ParSet empty()
    {
        return empty();
    }

    public volatile scala.collection.parallel.mutable.ParSet empty()
    {
        return empty();
    }

    public volatile GenericCompanion companion()
    {
        return companion();
    }

    public ParHashSet(scala.collection.mutable.FlatHashTable.Contents contents)
    {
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
        scala.collection.parallel.ParIterableLike.class.$init$(this);
        scala.collection.parallel.ParIterable.class.$init$(this);
        ParIterable.class.$init$(this);
        scala.collection.parallel.ParSetLike.class.$init$(this);
        scala.collection.parallel.ParSet.class.$init$(this);
        scala.collection.generic.Growable.class.$init$(this);
        scala.collection.generic.Shrinkable.class.$init$(this);
        scala.collection.mutable.Cloneable.class.$init$(this);
        ParSetLike.class.$init$(this);
        ParSet.class.$init$(this);
        scala.collection.mutable.FlatHashTable.HashUtils.class.$init$(this);
        scala.collection.mutable.FlatHashTable.class.$init$(this);
        ParFlatHashTable.class.$init$(this);
        initWithContents(contents);
    }

    public ParHashSet()
    {
        this(null);
    }

    public static final long serialVersionUID = 1L;
    private transient int _loadFactor;
    private transient Object table[];
    private transient int tableSize;
    private transient int threshold;
    private transient int sizemap[];
    private transient int seedvalue;
    private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
    private volatile scala.collection.parallel.ParIterableLike.ScanNode. ScanNode$module;
    private volatile scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$module;
}
