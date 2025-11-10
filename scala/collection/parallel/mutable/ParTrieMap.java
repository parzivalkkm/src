// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParTrieMap.scala

package scala.collection.parallel.mutable;

import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Predef$;
import scala.Serializable;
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
import scala.collection.Seq$;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.concurrent.BasicNode;
import scala.collection.concurrent.CNode;
import scala.collection.concurrent.INode;
import scala.collection.concurrent.LNode;
import scala.collection.concurrent.MainNode;
import scala.collection.concurrent.SNode;
import scala.collection.concurrent.TNode;
import scala.collection.concurrent.TrieMap;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.DelegatedSignalling;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericParMapCompanion;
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
import scala.collection.parallel.Task;
import scala.collection.parallel.TaskSupport;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParMap, ParTrieMapCombiner, ParTrieMap$, ParTrieMapSplitter, 
//            ParIterable, ParMapLike, ParSeq

public final class ParTrieMap
    implements scala.collection.parallel.mutable.ParMap, ParTrieMapCombiner, Serializable
{
    public class Size
        implements Task
    {

        public Throwable throwable()
        {
            return throwable;
        }

        public void throwable_$eq(Throwable x$1)
        {
            throwable = x$1;
        }

        public Object repr()
        {
            return scala.collection.parallel.Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            scala.collection.parallel.Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            scala.collection.parallel.Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            scala.collection.parallel.Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            scala.collection.parallel.Task.class.mergeThrowables(this, that);
        }

        public void signalAbort()
        {
            scala.collection.parallel.Task.class.signalAbort(this);
        }

        public int result()
        {
            return result;
        }

        public void result_$eq(int x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            int sz;
label0:
            {
                sz = 0;
                int i = offset;
                int until = offset + howmany;
                BasicNode basicnode;
                do
                {
                    if(i >= until)
                        break label0;
                    basicnode = array[i];
                    if(basicnode instanceof SNode)
                    {
                        sz++;
                    } else
                    {
                        if(!(basicnode instanceof INode))
                            break;
                        INode inode = (INode)basicnode;
                        sz += inode.cachedSize(scala$collection$parallel$mutable$ParTrieMap$Size$$$outer().scala$collection$parallel$mutable$ParTrieMap$$ctrie());
                    }
                    i++;
                } while(true);
                throw new MatchError(basicnode);
            }
            result_$eq(sz);
        }

        public Seq split()
        {
            int fp = howmany / 2;
            return (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Size[] {
                scala$collection$parallel$mutable$ParTrieMap$Size$$$outer(). new Size(offset, fp, array), scala$collection$parallel$mutable$ParTrieMap$Size$$$outer(). new Size(offset + fp, howmany - fp, array)
            })));
        }

        public boolean shouldSplitFurther()
        {
            return howmany > 1;
        }

        public void merge(Size that)
        {
            result_$eq(result() + that.result());
        }

        public ParTrieMap scala$collection$parallel$mutable$ParTrieMap$Size$$$outer()
        {
            return $outer;
        }

        public volatile void merge(Object that)
        {
            merge((Size)that);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq(BoxesRunTime.unboxToInt(x$1));
        }

        public volatile Object result()
        {
            return BoxesRunTime.boxToInteger(result());
        }

        private final int offset;
        private final int howmany;
        private final BasicNode array[];
        private int result;
        public final ParTrieMap $outer;
        private volatile Throwable throwable;

        public Size(int offset, int howmany, BasicNode array[])
        {
            this.offset = offset;
            this.howmany = howmany;
            this.array = array;
            if(ParTrieMap.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParTrieMap.this;
                super();
                scala.collection.parallel.Task.class.$init$(this);
                result = -1;
                return;
            }
        }
    }


    public static CanCombineFrom canBuildFrom()
    {
        return ParTrieMap$.MODULE$.canBuildFrom();
    }

    public Combiner combine(Combiner other)
    {
        return ParTrieMapCombiner.class.combine(this, other);
    }

    public boolean canBeShared()
    {
        return ParTrieMapCombiner.class.canBeShared(this);
    }

    public TaskSupport _combinerTaskSupport()
    {
        return _combinerTaskSupport;
    }

    public void _combinerTaskSupport_$eq(TaskSupport x$1)
    {
        _combinerTaskSupport = x$1;
    }

    public TaskSupport combinerTaskSupport()
    {
        return scala.collection.parallel.Combiner.class.combinerTaskSupport(this);
    }

    public void combinerTaskSupport_$eq(TaskSupport cts)
    {
        scala.collection.parallel.Combiner.class.combinerTaskSupport_$eq(this, cts);
    }

    public Object resultWithTaskSupport()
    {
        return scala.collection.parallel.Combiner.class.resultWithTaskSupport(this);
    }

    public void sizeHint(int size)
    {
        scala.collection.mutable.Builder.class.sizeHint(this, size);
    }

    public void sizeHint(TraversableLike coll)
    {
        scala.collection.mutable.Builder.class.sizeHint(this, coll);
    }

    public void sizeHint(TraversableLike coll, int delta)
    {
        scala.collection.mutable.Builder.class.sizeHint(this, coll, delta);
    }

    public void sizeHintBounded(int size, TraversableLike boundingColl)
    {
        scala.collection.mutable.Builder.class.sizeHintBounded(this, size, boundingColl);
    }

    public Builder mapResult(Function1 f)
    {
        return scala.collection.mutable.Builder.class.mapResult(this, f);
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
        ParTrieMap partriemap = this;
        JVM INSTR monitorenter ;
        if(ScanNode$module == null)
            ScanNode$module = new scala.collection.parallel.ParIterableLike.ScanNode.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanNode$module;
        partriemap;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.parallel.ParIterableLike.ScanNode. ScanNode()
    {
        return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
    }

    private scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
    {
        ParTrieMap partriemap = this;
        JVM INSTR monitorenter ;
        if(ScanLeaf$module == null)
            ScanLeaf$module = new scala.collection.parallel.ParIterableLike.ScanLeaf.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanLeaf$module;
        partriemap;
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

    public TrieMap scala$collection$parallel$mutable$ParTrieMap$$ctrie()
    {
        return scala$collection$parallel$mutable$ParTrieMap$$ctrie;
    }

    public GenericParMapCompanion mapCompanion()
    {
        return ParTrieMap$.MODULE$;
    }

    public ParTrieMap empty()
    {
        return ParTrieMap$.MODULE$.empty();
    }

    public Combiner newCombiner()
    {
        return ParTrieMap$.MODULE$.newCombiner();
    }

    public TrieMap seq()
    {
        return scala$collection$parallel$mutable$ParTrieMap$$ctrie();
    }

    public ParTrieMapSplitter splitter()
    {
        return new ParTrieMapSplitter(0, (TrieMap)scala$collection$parallel$mutable$ParTrieMap$$ctrie().readOnlySnapshot(), true);
    }

    public void clear()
    {
        scala$collection$parallel$mutable$ParTrieMap$$ctrie().clear();
    }

    public ParTrieMap result()
    {
        return this;
    }

    public Option get(Object key)
    {
        return scala$collection$parallel$mutable$ParTrieMap$$ctrie().get(key);
    }

    public Option put(Object key, Object value)
    {
        return scala$collection$parallel$mutable$ParTrieMap$$ctrie().put(key, value);
    }

    public void update(Object key, Object value)
    {
        scala$collection$parallel$mutable$ParTrieMap$$ctrie().update(key, value);
    }

    public Option remove(Object key)
    {
        return scala$collection$parallel$mutable$ParTrieMap$$ctrie().remove(key);
    }

    public ParTrieMap $plus$eq(Tuple2 kv)
    {
        scala$collection$parallel$mutable$ParTrieMap$$ctrie().$plus$eq(kv);
        return this;
    }

    public ParTrieMap $minus$eq(Object key)
    {
        scala$collection$parallel$mutable$ParTrieMap$$ctrie().$minus$eq(key);
        return this;
    }

    public int size()
    {
        MainNode r;
label0:
        {
            INode in = scala$collection$parallel$mutable$ParTrieMap$$ctrie().readRoot(scala$collection$parallel$mutable$ParTrieMap$$ctrie().readRoot$default$1());
            r = in.gcasRead(scala$collection$parallel$mutable$ParTrieMap$$ctrie());
            int i;
            if(r instanceof TNode)
            {
                TNode tnode = (TNode)r;
                i = tnode.cachedSize(scala$collection$parallel$mutable$ParTrieMap$$ctrie());
            } else
            if(r instanceof LNode)
            {
                LNode lnode = (LNode)r;
                i = lnode.cachedSize(scala$collection$parallel$mutable$ParTrieMap$$ctrie());
            } else
            {
                if(!(r instanceof CNode))
                    break label0;
                CNode cnode = (CNode)r;
                tasksupport().executeAndWaitResult(new Size(0, cnode.array().length, cnode.array()));
                i = cnode.cachedSize(scala$collection$parallel$mutable$ParTrieMap$$ctrie());
            }
            return i;
        }
        throw new MatchError(r);
    }

    public String stringPrefix()
    {
        return "ParTrieMap";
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

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile Object result()
    {
        return result();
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

    public volatile ParMap empty()
    {
        return empty();
    }

    public volatile scala.collection.parallel.mutable.ParMap empty()
    {
        return empty();
    }

    public ParTrieMap(TrieMap ctrie)
    {
        scala$collection$parallel$mutable$ParTrieMap$$ctrie = ctrie;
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
        scala.collection.mutable.Builder.class.$init$(this);
        scala.collection.parallel.Combiner.class.$init$(this);
        ParTrieMapCombiner.class.$init$(this);
    }

    public ParTrieMap()
    {
        this(new TrieMap());
    }

    private final TrieMap scala$collection$parallel$mutable$ParTrieMap$$ctrie;
    private volatile transient TaskSupport _combinerTaskSupport;
    private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
    private volatile scala.collection.parallel.ParIterableLike.ScanNode. ScanNode$module;
    private volatile scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$module;
}
