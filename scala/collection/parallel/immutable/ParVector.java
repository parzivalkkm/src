// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParVector.scala

package scala.collection.parallel.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.collection.parallel.*;
import scala.math.*;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel.immutable:
//            ParSeq, ParVector$, ParIterable, ParMap, 
//            ParSet

public class ParVector
    implements scala.collection.parallel.immutable.ParSeq, Serializable
{
    public class ParVectorIterator extends VectorIterator
        implements SeqSplitter
    {

        public Seq splitWithSignalling()
        {
            return scala.collection.parallel.SeqSplitter.class.splitWithSignalling(this);
        }

        public Seq psplitWithSignalling(Seq sizes)
        {
            return scala.collection.parallel.SeqSplitter.class.psplitWithSignalling(this, sizes);
        }

        public scala.collection.parallel.SeqSplitter.Taken newTaken(int until)
        {
            return scala.collection.parallel.SeqSplitter.class.newTaken(this, until);
        }

        public SeqSplitter take(int n)
        {
            return scala.collection.parallel.SeqSplitter.class.take(this, n);
        }

        public SeqSplitter slice(int from1, int until1)
        {
            return scala.collection.parallel.SeqSplitter.class.slice(this, from1, until1);
        }

        public scala.collection.parallel.SeqSplitter.Mapped map(Function1 f)
        {
            return scala.collection.parallel.SeqSplitter.class.map(this, f);
        }

        public scala.collection.parallel.SeqSplitter.Appended appendParSeq(SeqSplitter that)
        {
            return scala.collection.parallel.SeqSplitter.class.appendParSeq(this, that);
        }

        public scala.collection.parallel.SeqSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return scala.collection.parallel.SeqSplitter.class.zipParSeq(this, that);
        }

        public scala.collection.parallel.SeqSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return scala.collection.parallel.SeqSplitter.class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public SeqSplitter reverse()
        {
            return scala.collection.parallel.SeqSplitter.class.reverse(this);
        }

        public scala.collection.parallel.SeqSplitter.Patched patchParSeq(int from, SeqSplitter patchElems, int replaced)
        {
            return scala.collection.parallel.SeqSplitter.class.patchParSeq(this, from, patchElems, replaced);
        }

        public int prefixLength(Function1 pred)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.prefixLength(this, pred);
        }

        public int indexWhere(Function1 pred)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.indexWhere(this, pred);
        }

        public int lastIndexWhere(Function1 pred)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.lastIndexWhere(this, pred);
        }

        public boolean corresponds(Function2 corr, Iterator that)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.corresponds(this, corr, that);
        }

        public Combiner reverse2combiner(Combiner cb)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.reverse2combiner(this, cb);
        }

        public Combiner reverseMap2combiner(Function1 f, Combiner cb)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.reverseMap2combiner(this, f, cb);
        }

        public Combiner updated2combiner(int index, Object elem, Combiner cb)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.updated2combiner(this, index, elem, cb);
        }

        public Signalling signalDelegate()
        {
            return signalDelegate;
        }

        public void signalDelegate_$eq(Signalling x$1)
        {
            signalDelegate = x$1;
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return scala.collection.parallel.IterableSplitter.class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return scala.collection.parallel.IterableSplitter.class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return scala.collection.parallel.IterableSplitter.class.debugInformation(this);
        }

        public scala.collection.parallel.IterableSplitter.Taken newSliceInternal(scala.collection.parallel.IterableSplitter.Taken it, int from1)
        {
            return scala.collection.parallel.IterableSplitter.class.newSliceInternal(this, it, from1);
        }

        public scala.collection.parallel.IterableSplitter.Appended appendParIterable(IterableSplitter that)
        {
            return scala.collection.parallel.IterableSplitter.class.appendParIterable(this, that);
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
            return scala.collection.parallel.AugmentedIterableIterator.class.count(this, p);
        }

        public Object reduce(Function2 op)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.reduce(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.fold(this, z, op);
        }

        public Object sum(Numeric num)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.max(this, ord);
        }

        public void copyToArray(Object array, int from, int len)
        {
            scala.collection.parallel.AugmentedIterableIterator.class.copyToArray(this, array, from, len);
        }

        public Object reduceLeft(int howmany, Function2 op)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.reduceLeft(this, howmany, op);
        }

        public Combiner map2combiner(Function1 f, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.map2combiner(this, f, cb);
        }

        public Combiner collect2combiner(PartialFunction pf, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.collect2combiner(this, pf, cb);
        }

        public Combiner flatmap2combiner(Function1 f, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.flatmap2combiner(this, f, cb);
        }

        public Builder copy2builder(Builder b)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.copy2builder(this, b);
        }

        public Combiner filter2combiner(Function1 pred, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.filter2combiner(this, pred, cb);
        }

        public Combiner filterNot2combiner(Function1 pred, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.filterNot2combiner(this, pred, cb);
        }

        public Tuple2 partition2combiners(Function1 pred, Combiner btrue, Combiner bfalse)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.partition2combiners(this, pred, btrue, bfalse);
        }

        public Combiner take2combiner(int n, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.take2combiner(this, n, cb);
        }

        public Combiner drop2combiner(int n, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.drop2combiner(this, n, cb);
        }

        public Combiner slice2combiner(int from, int until, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.slice2combiner(this, from, until, cb);
        }

        public Tuple2 splitAt2combiners(int at, Combiner before, Combiner after)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.splitAt2combiners(this, at, before, after);
        }

        public Tuple2 takeWhile2combiner(Function1 p, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.takeWhile2combiner(this, p, cb);
        }

        public Tuple2 span2combiners(Function1 p, Combiner before, Combiner after)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.span2combiners(this, p, before, after);
        }

        public void scanToArray(Object z, Function2 op, Object array, int from)
        {
            scala.collection.parallel.AugmentedIterableIterator.class.scanToArray(this, z, op, array, from);
        }

        public Combiner scanToCombiner(Object startValue, Function2 op, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.scanToCombiner(this, startValue, op, cb);
        }

        public Combiner scanToCombiner(int howmany, Object startValue, Function2 op, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.scanToCombiner(this, howmany, startValue, op, cb);
        }

        public Combiner zip2combiner(RemainsIterator otherpit, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.zip2combiner(this, otherpit, cb);
        }

        public Combiner zipAll2combiner(RemainsIterator that, Object thiselem, Object thatelem, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.zipAll2combiner(this, that, thiselem, thatelem, cb);
        }

        public boolean isRemainingCheap()
        {
            return scala.collection.parallel.RemainsIterator.class.isRemainingCheap(this);
        }

        public int remaining()
        {
            return remainingElementCount();
        }

        public SeqSplitter dup()
        {
            return (new ParVector(remainingVector())).splitter();
        }

        public Seq split()
        {
            int rem = remaining();
            return rem < 2 ? (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new ParVectorIterator[] {
                this
            }))) : psplit(Predef$.MODULE$.wrapIntArray(new int[] {
                rem / 2, rem - rem / 2
            }));
        }

        public Seq psplit(Seq sizes)
        {
            ObjectRef remvector = new ObjectRef(remainingVector());
            ArrayBuffer splitted = new ArrayBuffer();
            sizes.foreach(new Serializable(remvector, splitted) {

                public final void apply(int sz)
                {
                    apply$mcVI$sp(sz);
                }

                public void apply$mcVI$sp(int sz)
                {
                    splitted$1.$plus$eq(((Vector)remvector$1.elem).take(sz));
                    remvector$1.elem = ((Vector)remvector$1.elem).drop(sz);
                }

                public final volatile Object apply(Object v1)
                {
                    apply(BoxesRunTime.unboxToInt(v1));
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final ObjectRef remvector$1;
                private final ArrayBuffer splitted$1;

                public 
                {
                    this.remvector$1 = remvector$1;
                    this.splitted$1 = splitted$1;
                    super();
                }
            }
);
            return (Seq)splitted.map(new Serializable() {

                public final ParVectorIterator apply(Vector v)
                {
                    return (ParVectorIterator)(new ParVector(v)).splitter();
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Vector)v1);
                }

                public static final long serialVersionUID = 0L;

            }
, ArrayBuffer$.MODULE$.canBuildFrom());
        }

        public ParVector scala$collection$parallel$immutable$ParVector$ParVectorIterator$$$outer()
        {
            return $outer;
        }

        public volatile scala.collection.parallel.IterableSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return zipAllParSeq(that, thisElem, thatElem);
        }

        public volatile scala.collection.parallel.IterableSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return zipParSeq(that);
        }

        public volatile Iterator map(Function1 f)
        {
            return map(f);
        }

        public volatile scala.collection.parallel.IterableSplitter.Mapped map(Function1 f)
        {
            return map(f);
        }

        public volatile Iterator slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile IterableSplitter slice(int from1, int until1)
        {
            return slice(from1, until1);
        }

        public volatile Iterator take(int n)
        {
            return take(n);
        }

        public volatile IterableSplitter take(int n)
        {
            return take(n);
        }

        public volatile scala.collection.parallel.IterableSplitter.Taken newTaken(int until)
        {
            return newTaken(until);
        }

        public volatile IterableSplitter dup()
        {
            return dup();
        }

        public final ParVector $outer;
        private Signalling signalDelegate;

        public ParVectorIterator(int _start, int _end)
        {
            if(ParVector.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParVector.this;
                super(_start, _end);
                scala.collection.parallel.RemainsIterator.class.$init$(this);
                scala.collection.parallel.AugmentedIterableIterator.class.$init$(this);
                scala.collection.generic.DelegatedSignalling.class.$init$(this);
                scala.collection.parallel.IterableSplitter.class.$init$(this);
                scala.collection.parallel.AugmentedSeqIterator.class.$init$(this);
                scala.collection.parallel.SeqSplitter.class.$init$(this);
                return;
            }
        }
    }


    public static CanCombineFrom canBuildFrom()
    {
        return ParVector$.MODULE$.canBuildFrom();
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return ParVector$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return ParVector$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return ParVector$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return ParVector$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return ParVector$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return ParVector$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return ParVector$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return ParVector$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return ParVector$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return ParVector$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return ParVector$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return ParVector$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return ParVector$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return ParVector$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return ParVector$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return ParVector$.MODULE$.empty();
    }

    public scala.collection.parallel.immutable.ParSeq toSeq()
    {
        return ParSeq.class.toSeq(this);
    }

    public scala.collection.parallel.immutable.ParIterable toIterable()
    {
        return ParIterable.class.toIterable(this);
    }

    public String toString()
    {
        return scala.collection.parallel.ParSeq.class.toString(this);
    }

    public String stringPrefix()
    {
        return scala.collection.parallel.ParSeq.class.stringPrefix(this);
    }

    public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.zip(this, that, bf);
    }

    public PreciseSplitter iterator()
    {
        return scala.collection.parallel.ParSeqLike.class.iterator(this);
    }

    public int size()
    {
        return scala.collection.parallel.ParSeqLike.class.size(this);
    }

    public int segmentLength(Function1 p, int from)
    {
        return scala.collection.parallel.ParSeqLike.class.segmentLength(this, p, from);
    }

    public int indexWhere(Function1 p, int from)
    {
        return scala.collection.parallel.ParSeqLike.class.indexWhere(this, p, from);
    }

    public int lastIndexWhere(Function1 p, int end)
    {
        return scala.collection.parallel.ParSeqLike.class.lastIndexWhere(this, p, end);
    }

    public ParSeq reverse()
    {
        return scala.collection.parallel.ParSeqLike.class.reverse(this);
    }

    public Object reverseMap(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.reverseMap(this, f, bf);
    }

    public boolean startsWith(GenSeq that, int offset)
    {
        return scala.collection.parallel.ParSeqLike.class.startsWith(this, that, offset);
    }

    public boolean sameElements(GenIterable that)
    {
        return scala.collection.parallel.ParSeqLike.class.sameElements(this, that);
    }

    public boolean endsWith(GenSeq that)
    {
        return scala.collection.parallel.ParSeqLike.class.endsWith(this, that);
    }

    public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.patch(this, from, patch, replaced, bf);
    }

    public Object updated(int index, Object elem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.updated(this, index, elem, bf);
    }

    public Object $plus$colon(Object elem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.$plus$colon(this, elem, bf);
    }

    public Object $colon$plus(Object elem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.$colon$plus(this, elem, bf);
    }

    public Object padTo(int len, Object elem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.padTo(this, len, elem, bf);
    }

    public Object zip(GenIterable that, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.zip(this, that, bf);
    }

    public boolean corresponds(GenSeq that, Function2 p)
    {
        return scala.collection.parallel.ParSeqLike.class.corresponds(this, that, p);
    }

    public ParSeq diff(GenSeq that)
    {
        return scala.collection.parallel.ParSeqLike.class.diff(this, that);
    }

    public ParSeq intersect(GenSeq that)
    {
        return scala.collection.parallel.ParSeqLike.class.intersect(this, that);
    }

    public ParSeq distinct()
    {
        return scala.collection.parallel.ParSeqLike.class.distinct(this);
    }

    public ParSeqView view()
    {
        return scala.collection.parallel.ParSeqLike.class.view(this);
    }

    public SeqSplitter down(IterableSplitter p)
    {
        return scala.collection.parallel.ParSeqLike.class.down(this, p);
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
        ParVector parvector = this;
        JVM INSTR monitorenter ;
        if(ScanNode$module == null)
            ScanNode$module = new scala.collection.parallel.ParIterableLike.ScanNode.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanNode$module;
        parvector;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.parallel.ParIterableLike.ScanNode. ScanNode()
    {
        return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
    }

    private scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
    {
        ParVector parvector = this;
        JVM INSTR monitorenter ;
        if(ScanLeaf$module == null)
            ScanLeaf$module = new scala.collection.parallel.ParIterableLike.ScanLeaf.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanLeaf$module;
        parvector;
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

    public ParSet toSet()
    {
        return scala.collection.parallel.ParIterableLike.class.toSet(this);
    }

    public ParMap toMap(scala.Predef..less.colon.less ev)
    {
        return scala.collection.parallel.ParIterableLike.class.toMap(this, ev);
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

    public Object union(GenSeq that, CanBuildFrom bf)
    {
        return scala.collection.GenSeqLike.class.union(this, that, bf);
    }

    public int hashCode()
    {
        return scala.collection.GenSeqLike.class.hashCode(this);
    }

    public boolean equals(Object that)
    {
        return scala.collection.GenSeqLike.class.equals(this, that);
    }

    /**
     * @deprecated Method $div$colon$bslash is deprecated
     */

    public Object $div$colon$bslash(Object z, Function2 op)
    {
        return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
    }

    public ParVector$ companion()
    {
        return ParVector$.MODULE$;
    }

    public Object apply(int idx)
    {
        return vector.apply(idx);
    }

    public int length()
    {
        return vector.length();
    }

    public SeqSplitter splitter()
    {
        ParVectorIterator pit = new ParVectorIterator(vector.startIndex(), vector.endIndex());
        vector.initIterator(pit);
        return pit;
    }

    public Vector seq()
    {
        return vector;
    }

    public Vector toVector()
    {
        return vector;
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

    public volatile ParIterableView view()
    {
        return view();
    }

    public volatile Object distinct()
    {
        return distinct();
    }

    public volatile Object intersect(GenSeq that)
    {
        return intersect(that);
    }

    public volatile Object diff(GenSeq that)
    {
        return diff(that);
    }

    public volatile Object reverse()
    {
        return reverse();
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    public volatile Splitter iterator()
    {
        return iterator();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile ParIterable toIterable()
    {
        return toIterable();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile ParSeq toSeq()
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

    public volatile Seq seq()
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

    public volatile GenericCompanion companion()
    {
        return companion();
    }

    public ParVector(Vector vector)
    {
        this.vector = vector;
        super();
        scala.collection.GenTraversableOnce.class.$init$(this);
        scala.collection.Parallelizable.class.$init$(this);
        scala.collection.GenSeqLike.class.$init$(this);
        scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
        scala.collection.GenTraversable.class.$init$(this);
        scala.collection.GenIterable.class.$init$(this);
        scala.collection.GenSeq.class.$init$(this);
        scala.collection.generic.GenericParTemplate.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
        scala.collection.parallel.ParIterableLike.class.$init$(this);
        scala.collection.parallel.ParIterable.class.$init$(this);
        scala.collection.parallel.ParSeqLike.class.$init$(this);
        scala.collection.parallel.ParSeq.class.$init$(this);
        ParIterable.class.$init$(this);
        ParSeq.class.$init$(this);
    }

    public ParVector()
    {
        this((Vector)Vector$.MODULE$.apply(Nil$.MODULE$));
    }

    private final Vector vector;
    private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
    private volatile scala.collection.parallel.ParIterableLike.ScanNode. ScanNode$module;
    private volatile scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$module;
}
