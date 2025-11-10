// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParHashMap.scala

package scala.collection.parallel.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.LowPriorityImplicits;
import scala.None$;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Predef$;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.Tuple3;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.Map;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.DelegatedSignalling;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericParMapCompanion;
import scala.collection.generic.GenericParTemplate;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.IndexedSeq$;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.DefaultEntry;
import scala.collection.mutable.HashEntry;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.HashTable;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.CombinerFactory;
import scala.collection.parallel.IterableSplitter;
import scala.collection.parallel.ParIterable;
import scala.collection.parallel.ParIterableLike;
import scala.collection.parallel.ParIterableView;
import scala.collection.parallel.ParMap;
import scala.collection.parallel.ParMapLike;
import scala.collection.parallel.ParSeq;
import scala.collection.parallel.ParSet;
import scala.collection.parallel.Splitter;
import scala.collection.parallel.TaskSupport;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction0;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.RichInt$;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParMap, ParHashTable, ParHashMap$, ParHashMapCombiner$, 
//            ParIterable, ParMapLike, ParSeq, ParHashMapCombiner

public class ParHashMap
    implements scala.collection.parallel.mutable.ParMap, ParHashTable, Serializable
{
    public class ParHashMapIterator extends ParHashTable.EntryIterator
    {

        public Tuple2 entry2item(DefaultEntry entry)
        {
            return new Tuple2(entry.key(), entry.value());
        }

        public ParHashMapIterator newIterator(int idxFrom, int idxUntil, int totalSz, DefaultEntry es)
        {
            return scala$collection$parallel$mutable$ParHashMap$ParHashMapIterator$$$outer(). new ParHashMapIterator(idxFrom, idxUntil, totalSz, es);
        }

        public ParHashMap scala$collection$parallel$mutable$ParHashMap$ParHashMapIterator$$$outer()
        {
            return (ParHashMap)$outer;
        }

        public volatile IterableSplitter newIterator(int idxFrom, int idxUntil, int totalSize, HashEntry es)
        {
            return newIterator(idxFrom, idxUntil, totalSize, (DefaultEntry)es);
        }

        public volatile Object entry2item(HashEntry e)
        {
            return entry2item((DefaultEntry)e);
        }

        public ParHashMapIterator(int start, int untilIdx, int totalSize, DefaultEntry e)
        {
            super(ParHashMap.this, start, untilIdx, totalSize, e);
        }
    }


    public static CanCombineFrom canBuildFrom()
    {
        return ParHashMap$.MODULE$.canBuildFrom();
    }

    public static void iters_$eq(int i)
    {
        ParHashMap$.MODULE$.iters_$eq(i);
    }

    public static int iters()
    {
        return ParHashMap$.MODULE$.iters();
    }

    public boolean alwaysInitSizeMap()
    {
        return ParHashTable.class.alwaysInitSizeMap(this);
    }

    public int _loadFactor()
    {
        return _loadFactor;
    }

    public void _loadFactor_$eq(int x$1)
    {
        _loadFactor = x$1;
    }

    public HashEntry[] table()
    {
        return table;
    }

    public void table_$eq(HashEntry x$1[])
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

    public int tableSizeSeed()
    {
        return scala.collection.mutable.HashTable.class.tableSizeSeed(this);
    }

    public int initialSize()
    {
        return scala.collection.mutable.HashTable.class.initialSize(this);
    }

    public void init(ObjectInputStream in, Function0 readEntry)
    {
        scala.collection.mutable.HashTable.class.init(this, in, readEntry);
    }

    public void serializeTo(ObjectOutputStream out, Function1 writeEntry)
    {
        scala.collection.mutable.HashTable.class.serializeTo(this, out, writeEntry);
    }

    public HashEntry findEntry(Object key)
    {
        return scala.collection.mutable.HashTable.class.findEntry(this, key);
    }

    public void addEntry(HashEntry e)
    {
        scala.collection.mutable.HashTable.class.addEntry(this, e);
    }

    public HashEntry findOrAddEntry(Object key, Object value)
    {
        return scala.collection.mutable.HashTable.class.findOrAddEntry(this, key, value);
    }

    public HashEntry removeEntry(Object key)
    {
        return scala.collection.mutable.HashTable.class.removeEntry(this, key);
    }

    public Iterator entriesIterator()
    {
        return scala.collection.mutable.HashTable.class.entriesIterator(this);
    }

    public void foreachEntry(Function1 f)
    {
        scala.collection.mutable.HashTable.class.foreachEntry(this, f);
    }

    public void clearTable()
    {
        scala.collection.mutable.HashTable.class.clearTable(this);
    }

    public void nnSizeMapAdd(int h)
    {
        scala.collection.mutable.HashTable.class.nnSizeMapAdd(this, h);
    }

    public void nnSizeMapRemove(int h)
    {
        scala.collection.mutable.HashTable.class.nnSizeMapRemove(this, h);
    }

    public void nnSizeMapReset(int tableLength)
    {
        scala.collection.mutable.HashTable.class.nnSizeMapReset(this, tableLength);
    }

    public final int totalSizeMapBuckets()
    {
        return scala.collection.mutable.HashTable.class.totalSizeMapBuckets(this);
    }

    public int calcSizeMapSize(int tableLength)
    {
        return scala.collection.mutable.HashTable.class.calcSizeMapSize(this, tableLength);
    }

    public void sizeMapInit(int tableLength)
    {
        scala.collection.mutable.HashTable.class.sizeMapInit(this, tableLength);
    }

    public void sizeMapInitAndRebuild()
    {
        scala.collection.mutable.HashTable.class.sizeMapInitAndRebuild(this);
    }

    public void printSizeMap()
    {
        scala.collection.mutable.HashTable.class.printSizeMap(this);
    }

    public void sizeMapDisable()
    {
        scala.collection.mutable.HashTable.class.sizeMapDisable(this);
    }

    public boolean isSizeMapDefined()
    {
        return scala.collection.mutable.HashTable.class.isSizeMapDefined(this);
    }

    public boolean elemEquals(Object key1, Object key2)
    {
        return scala.collection.mutable.HashTable.class.elemEquals(this, key1, key2);
    }

    public final int index(int hcode)
    {
        return scala.collection.mutable.HashTable.class.index(this, hcode);
    }

    public void initWithContents(scala.collection.mutable.HashTable.Contents c)
    {
        scala.collection.mutable.HashTable.class.initWithContents(this, c);
    }

    public scala.collection.mutable.HashTable.Contents hashTableContents()
    {
        return scala.collection.mutable.HashTable.class.hashTableContents(this);
    }

    public final int sizeMapBucketBitSize()
    {
        return scala.collection.mutable.HashTable.HashUtils.class.sizeMapBucketBitSize(this);
    }

    public final int sizeMapBucketSize()
    {
        return scala.collection.mutable.HashTable.HashUtils.class.sizeMapBucketSize(this);
    }

    public int elemHashCode(Object key)
    {
        return scala.collection.mutable.HashTable.HashUtils.class.elemHashCode(this, key);
    }

    public final int improve(int hcode, int seed)
    {
        return scala.collection.mutable.HashTable.HashUtils.class.improve(this, hcode, seed);
    }

    public scala.collection.parallel.mutable.ParMap updated(Object key, Object value)
    {
        return ParMap.class.updated(this, key, value);
    }

    public scala.collection.parallel.mutable.ParMap withDefault(Function1 d)
    {
        return ParMap.class.withDefault(this, d);
    }

    public scala.collection.parallel.mutable.ParMap withDefaultValue(Object d)
    {
        return ParMap.class.withDefaultValue(this, d);
    }

    public scala.collection.parallel.mutable.ParMap $plus(Tuple2 kv)
    {
        return ParMapLike.class.$plus(this, kv);
    }

    public scala.collection.parallel.mutable.ParMap $minus(Object key)
    {
        return ParMapLike.class.$minus(this, key);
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

    public GenericCompanion companion()
    {
        return ParIterable.class.companion(this);
    }

    public scala.collection.parallel.mutable.ParIterable toIterable()
    {
        return ParIterable.class.toIterable(this);
    }

    public scala.collection.parallel.mutable.ParSeq toSeq()
    {
        return ParIterable.class.toSeq(this);
    }

    public Object _mthdefault(Object key)
    {
        return scala.collection.parallel.ParMapLike.class._mthdefault(this, key);
    }

    public Object apply(Object key)
    {
        return scala.collection.parallel.ParMapLike.class.apply(this, key);
    }

    public Object getOrElse(Object key, Function0 default)
    {
        return scala.collection.parallel.ParMapLike.class.getOrElse(this, key, default);
    }

    public boolean contains(Object key)
    {
        return scala.collection.parallel.ParMapLike.class.contains(this, key);
    }

    public boolean isDefinedAt(Object key)
    {
        return scala.collection.parallel.ParMapLike.class.isDefinedAt(this, key);
    }

    public IterableSplitter keysIterator()
    {
        return scala.collection.parallel.ParMapLike.class.keysIterator(this);
    }

    public IterableSplitter valuesIterator()
    {
        return scala.collection.parallel.ParMapLike.class.valuesIterator(this);
    }

    public ParSet keySet()
    {
        return scala.collection.parallel.ParMapLike.class.keySet(this);
    }

    public ParIterable keys()
    {
        return scala.collection.parallel.ParMapLike.class.keys(this);
    }

    public ParIterable values()
    {
        return scala.collection.parallel.ParMapLike.class.values(this);
    }

    public ParMap filterKeys(Function1 p)
    {
        return scala.collection.parallel.ParMapLike.class.filterKeys(this, p);
    }

    public ParMap mapValues(Function1 f)
    {
        return scala.collection.parallel.ParMapLike.class.mapValues(this, f);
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
        ParHashMap parhashmap = this;
        JVM INSTR monitorenter ;
        if(ScanNode$module == null)
            ScanNode$module = new scala.collection.parallel.ParIterableLike.ScanNode.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanNode$module;
        parhashmap;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.parallel.ParIterableLike.ScanNode. ScanNode()
    {
        return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
    }

    private scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
    {
        ParHashMap parhashmap = this;
        JVM INSTR monitorenter ;
        if(ScanLeaf$module == null)
            ScanLeaf$module = new scala.collection.parallel.ParIterableLike.ScanLeaf.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanLeaf$module;
        parhashmap;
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

    public Splitter iterator()
    {
        return scala.collection.parallel.ParIterableLike.class.iterator(this);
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

    public scala.collection.parallel.immutable.ParMap groupBy(Function1 f)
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

    public scala.collection.parallel.immutable.ParMap toMap(scala.Predef..less.colon.less ev)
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

    public String debugInformation()
    {
        return scala.collection.parallel.ParIterableLike.class.debugInformation(this);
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

    public GenericParMapCompanion mapCompanion()
    {
        return ParHashMap$.MODULE$;
    }

    public ParHashMap empty()
    {
        return new ParHashMap();
    }

    public ParHashMapCombiner newCombiner()
    {
        return ParHashMapCombiner$.MODULE$.apply();
    }

    public HashMap seq()
    {
        return new HashMap(hashTableContents());
    }

    public ParHashMapIterator splitter()
    {
        return new ParHashMapIterator(1, table().length, size(), (DefaultEntry)table()[0]);
    }

    public int size()
    {
        return tableSize();
    }

    public void clear()
    {
        clearTable();
    }

    public Option get(Object key)
    {
        DefaultEntry e = (DefaultEntry)findEntry(key);
        return ((Option) (e != null ? new Some(e.value()) : None$.MODULE$));
    }

    public Option put(Object key, Object value)
    {
        DefaultEntry e = (DefaultEntry)findOrAddEntry(key, value);
        if(e != null) goto _L2; else goto _L1
_L1:
        None$.MODULE$;
          goto _L3
_L2:
        Object v;
        v = e.value();
        e.value_$eq(value);
        new Some(v);
_L3:
        return;
    }

    public void update(Object key, Object value)
    {
        put(key, value);
    }

    public Option remove(Object key)
    {
        DefaultEntry e = (DefaultEntry)removeEntry(key);
        return ((Option) (e == null ? None$.MODULE$ : new Some(e.value())));
    }

    public ParHashMap $plus$eq(Tuple2 kv)
    {
        DefaultEntry e = (DefaultEntry)findOrAddEntry(kv._1(), kv._2());
        if(e != null)
            e.value_$eq(kv._2());
        return this;
    }

    public ParHashMap $minus$eq(Object key)
    {
        removeEntry(key);
        return this;
    }

    public String stringPrefix()
    {
        return "ParHashMap";
    }

    public DefaultEntry createNewEntry(Object key, Object value)
    {
        return new DefaultEntry(key, value);
    }

    private void writeObject(ObjectOutputStream out)
    {
        serializeTo(out, new Serializable(out) {

            public final void apply(DefaultEntry entry)
            {
                out$1.writeObject(entry.key());
                out$1.writeObject(entry.value());
            }

            public final volatile Object apply(Object v1)
            {
                apply((DefaultEntry)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ObjectOutputStream out$1;

            public 
            {
                this.out$1 = out$1;
                super();
            }
        }
);
    }

    private void readObject(ObjectInputStream in)
    {
        init(in, new Serializable(in) {

            public final DefaultEntry apply()
            {
                return $outer.createNewEntry(in$1.readObject(), in$1.readObject());
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final ParHashMap $outer;
            private final ObjectInputStream in$1;

            public 
            {
                if(ParHashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParHashMap.this;
                    this.in$1 = in$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public Seq brokenInvariants()
    {
        Predef$ predef$ = Predef$.MODULE$;
        IndexedSeq buckets = (IndexedSeq)RichInt$.MODULE$.until$extension0(0, table().length / sizeMapBucketSize()).map(new Serializable() {

            public final List apply(int i)
            {
                return $outer.scala$collection$parallel$mutable$ParHashMap$$checkBucket(i);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final ParHashMap $outer;

            public 
            {
                if(ParHashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParHashMap.this;
                    super();
                    return;
                }
            }
        }
, IndexedSeq$.MODULE$.canBuildFrom());
        Predef$ predef$1 = Predef$.MODULE$;
        IndexedSeq elems = (IndexedSeq)RichInt$.MODULE$.until$extension0(0, table().length).map(new Serializable() {

            public final List apply(int i)
            {
                return $outer.scala$collection$parallel$mutable$ParHashMap$$checkEntry(i);
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final ParHashMap $outer;

            public 
            {
                if(ParHashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParHashMap.this;
                    super();
                    return;
                }
            }
        }
, IndexedSeq$.MODULE$.canBuildFrom());
        return (Seq)((TraversableLike)buckets.flatMap(new Serializable() {

            public final List apply(List x)
            {
                return x;
            }

            public final volatile Object apply(Object v1)
            {
                return apply((List)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, IndexedSeq$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)elems.flatMap(new Serializable() {

            public final List apply(List x)
            {
                return x;
            }

            public final volatile Object apply(Object v1)
            {
                return apply((List)v1);
            }

            public static final long serialVersionUID = 0L;

        }
, IndexedSeq$.MODULE$.canBuildFrom()), IndexedSeq$.MODULE$.canBuildFrom());
    }

    public List scala$collection$parallel$mutable$ParHashMap$$checkBucket(int i)
    {
        int expected = sizemap()[i];
        int j = i * sizeMapBucketSize();
        Predef$ predef$ = Predef$.MODULE$;
        int found = BoxesRunTime.unboxToInt(RichInt$.MODULE$.until$extension0(j, (i + 1) * sizeMapBucketSize()).foldLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

            public final int apply(int acc, int c)
            {
                return apply$mcIII$sp(acc, c);
            }

            public int apply$mcIII$sp(int acc, int c)
            {
                return acc + $outer.scala$collection$parallel$mutable$ParHashMap$$count$1($outer.table()[c]);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2)));
            }

            public static final long serialVersionUID = 0L;
            private final ParHashMap $outer;

            public 
            {
                if(ParHashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParHashMap.this;
                    super();
                    return;
                }
            }
        }
));
        return ((List) (found == expected ? Nil$.MODULE$ : List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new String[] {
            (new StringBuilder()).append("Found ").append(BoxesRunTime.boxToInteger(found)).append(" elements, while sizemap showed ").append(BoxesRunTime.boxToInteger(expected)).toString()
        })))));
    }

    public List scala$collection$parallel$mutable$ParHashMap$$checkEntry(int i)
    {
        return check$1(table()[i], i);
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

    public volatile Object $minus(Object key)
    {
        return $minus(key);
    }

    public volatile GenMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile ParMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile GenMap updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile ParMap updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile HashEntry createNewEntry(Object key, Object value)
    {
        return createNewEntry(key, value);
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile scala.collection.parallel.mutable.ParMapLike $minus$eq(Object key)
    {
        return $minus$eq(key);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile scala.collection.parallel.mutable.ParMapLike $plus$eq(Tuple2 kv)
    {
        return $plus$eq(kv);
    }

    public volatile IterableSplitter splitter()
    {
        return splitter();
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile Map seq()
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

    public volatile scala.collection.mutable.Map seq()
    {
        return seq();
    }

    public volatile Combiner newCombiner()
    {
        return newCombiner();
    }

    public volatile ParMap empty()
    {
        return empty();
    }

    public volatile scala.collection.parallel.mutable.ParMap empty()
    {
        return empty();
    }

    public final int scala$collection$parallel$mutable$ParHashMap$$count$1(HashEntry e)
    {
        return e != null ? 1 + scala$collection$parallel$mutable$ParHashMap$$count$1((HashEntry)e.next()) : 0;
    }

    private final List check$1(HashEntry e, int i$1)
    {
_L5:
        if(e != null) goto _L2; else goto _L1
_L1:
        Nil$.MODULE$;
          goto _L3
_L2:
        if(index(elemHashCode(e.key())) != i$1)
            break; /* Loop/switch isn't completed */
        e = (HashEntry)e.next();
        if(true) goto _L5; else goto _L4
_L4:
        String s = (new StringBuilder()).append("Element ").append(e.key()).append(" at ").append(BoxesRunTime.boxToInteger(i$1)).append(" with ").append(BoxesRunTime.boxToInteger(elemHashCode(e.key()))).append(" maps to ").append(BoxesRunTime.boxToInteger(index(elemHashCode(e.key())))).toString();
        check$1((HashEntry)e.next(), i$1).$colon$colon(s);
_L3:
        return;
    }

    public ParHashMap(scala.collection.mutable.HashTable.Contents contents)
    {
        scala.collection.GenTraversableOnce.class.$init$(this);
        scala.collection.Parallelizable.class.$init$(this);
        scala.collection.GenMapLike.class.$init$(this);
        scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
        scala.collection.GenTraversable.class.$init$(this);
        scala.collection.GenIterable.class.$init$(this);
        scala.collection.generic.GenericParTemplate.class.$init$(this);
        scala.collection.generic.GenericParMapTemplate.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
        scala.collection.parallel.ParIterableLike.class.$init$(this);
        scala.collection.parallel.ParIterable.class.$init$(this);
        scala.collection.parallel.ParMapLike.class.$init$(this);
        scala.collection.parallel.ParMap.class.$init$(this);
        ParIterable.class.$init$(this);
        scala.collection.generic.Growable.class.$init$(this);
        scala.collection.generic.Shrinkable.class.$init$(this);
        scala.collection.mutable.Cloneable.class.$init$(this);
        ParMapLike.class.$init$(this);
        ParMap.class.$init$(this);
        scala.collection.mutable.HashTable.HashUtils.class.$init$(this);
        scala.collection.mutable.HashTable.class.$init$(this);
        ParHashTable.class.$init$(this);
        initWithContents(contents);
    }

    public ParHashMap()
    {
        this(null);
    }

    public static final long serialVersionUID = 1L;
    private transient int _loadFactor;
    private transient HashEntry table[];
    private transient int tableSize;
    private transient int threshold;
    private transient int sizemap[];
    private transient int seedvalue;
    private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
    private volatile scala.collection.parallel.ParIterableLike.ScanNode. ScanNode$module;
    private volatile scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$module;
}
