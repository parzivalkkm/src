// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParMap.scala

package scala.collection.parallel;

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
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterator;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.DelegatedSignalling;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericParMapCompanion;
import scala.collection.generic.GenericParMapTemplate;
import scala.collection.generic.GenericParTemplate;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.parallel.immutable.ParSet;
import scala.collection.parallel.mutable.ParHashMap;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;

// Referenced classes of package scala.collection.parallel:
//            ParIterable, ParMapLike, ParIterableLike, TaskSupport, 
//            IterableSplitter, ParSet, Splitter, Combiner, 
//            CombinerFactory, ParIterableView, ParSeq, ParMap$

public interface ParMap
    extends GenMap, GenericParMapTemplate, ParIterable, ParMapLike
{
    public static abstract class WithDefault
        implements ParMap
    {
        private class class
        {

            public static GenericParMapCompanion mapCompanion(ParMap $this)
            {
                return ParMap$.MODULE$;
            }

            public static ParMap empty(ParMap $this)
            {
                return new ParHashMap();
            }

            public static String stringPrefix(ParMap $this)
            {
                return "ParMap";
            }

            public static ParMap updated(ParMap $this, Object key, Object value)
            {
                return $this.$plus(new Tuple2(key, value));
            }

            public static void $init$(ParMap parmap)
            {
            }
        }


        public GenericParMapCompanion mapCompanion()
        {
            return class.mapCompanion(this);
        }

        public ParMap empty()
        {
            return class.empty(this);
        }

        public String stringPrefix()
        {
            return class.stringPrefix(this);
        }

        public ParMap updated(Object key, Object value)
        {
            return class.updated(this, key, value);
        }

        public Object apply(Object key)
        {
            return ParMapLike.class.apply(this, key);
        }

        public Object getOrElse(Object key, Function0 default)
        {
            return ParMapLike.class.getOrElse(this, key, default);
        }

        public boolean contains(Object key)
        {
            return ParMapLike.class.contains(this, key);
        }

        public boolean isDefinedAt(Object key)
        {
            return ParMapLike.class.isDefinedAt(this, key);
        }

        public IterableSplitter keysIterator()
        {
            return ParMapLike.class.keysIterator(this);
        }

        public IterableSplitter valuesIterator()
        {
            return ParMapLike.class.valuesIterator(this);
        }

        public scala.collection.parallel.ParSet keySet()
        {
            return ParMapLike.class.keySet(this);
        }

        public ParIterable keys()
        {
            return ParMapLike.class.keys(this);
        }

        public ParIterable values()
        {
            return ParMapLike.class.values(this);
        }

        public ParMap filterKeys(Function1 p)
        {
            return ParMapLike.class.filterKeys(this, p);
        }

        public ParMap mapValues(Function1 f)
        {
            return ParMapLike.class.mapValues(this, f);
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
            WithDefault withdefault = this;
            JVM INSTR monitorenter ;
            if(ScanNode$module == null)
                ScanNode$module = new ParIterableLike.ScanNode.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanNode$module;
            withdefault;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanNode. ScanNode()
        {
            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
        }

        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
        {
            WithDefault withdefault = this;
            JVM INSTR monitorenter ;
            if(ScanLeaf$module == null)
                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanLeaf$module;
            withdefault;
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

        public void foreach(Function1 f)
        {
            ParIterableLike.class.foreach(this, f);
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

        public scala.collection.parallel.immutable.ParMap groupBy(Function1 f)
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

        public scala.collection.parallel.immutable.ParMap toMap(scala.Predef..less.colon.less ev)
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

        public int size()
        {
            return underlying.size();
        }

        public Option get(Object key)
        {
            return underlying.get(key);
        }

        public IterableSplitter splitter()
        {
            return underlying.splitter();
        }

        public Object _mthdefault(Object key)
        {
            return d.apply(key);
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

        private final ParMap underlying;
        private final Function1 d;
        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
        private volatile ParIterableLike.ScanNode. ScanNode$module;
        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;

        public WithDefault(ParMap underlying, Function1 d)
        {
            this.underlying = underlying;
            this.d = d;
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
            ParMapLike.class.$init$(this);
            class..init.(this);
        }
    }


    public abstract GenericParMapCompanion mapCompanion();

    public abstract ParMap empty();

    public abstract String stringPrefix();

    public abstract ParMap updated(Object obj, Object obj1);

    public abstract ParMap $plus(Tuple2 tuple2);
}
