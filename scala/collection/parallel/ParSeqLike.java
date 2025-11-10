// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSeqLike.scala

package scala.collection.parallel;

import java.util.concurrent.atomic.AtomicInteger;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.collection.parallel.immutable.ParMap;
import scala.collection.parallel.immutable.ParSet;
import scala.collection.parallel.immutable.Repetition;
import scala.collection.parallel.mutable.ParArray$;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel:
//            ParIterableLike, SeqSplitter, PreciseSplitter, ParSeq, 
//            ParSeqView, IterableSplitter, CombinerFactory, package$, 
//            Combiner, Task, ParIterable, RemainsIterator, 
//            ParIterableViewLike, ParSeqViewLike, TaskSupport, ParIterableView, 
//            Splitter, TraversableOps

public interface ParSeqLike
    extends GenSeqLike, ParIterableLike
{
    public class Zip
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return ParIterableLike.StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public SeqSplitter pit()
        {
            return pit;
        }

        public SeqSplitter otherpit()
        {
            return otherpit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().zip2combiner(otherpit(), cf.apply()));
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            return package$.MODULE$.unsupported();
        }

        public Seq split()
        {
            int fp = len / 2;
            int sp = len - len / 2;
            Seq pits = pit().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                fp, sp
            }));
            Seq opits = otherpit().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                fp, sp
            }));
            return (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Zip[] {
                scala$collection$parallel$ParSeqLike$Zip$$$outer(). new Zip(fp, cf, (SeqSplitter)pits.apply(0), (SeqSplitter)opits.apply(0)), scala$collection$parallel$ParSeqLike$Zip$$$outer(). new Zip(sp, cf, (SeqSplitter)pits.apply(1), (SeqSplitter)opits.apply(1))
            })));
        }

        public void merge(Zip that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParSeqLike scala$collection$parallel$ParSeqLike$Zip$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$Zip$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$Zip$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Zip)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile IterableSplitter pit()
        {
            return pit();
        }

        private final int len;
        private final CombinerFactory cf;
        private final SeqSplitter pit;
        private final SeqSplitter otherpit;
        private volatile Combiner result;
        public final ParSeqLike $outer;
        private volatile Throwable throwable;

        public Zip(int len, CombinerFactory cf, SeqSplitter pit, SeqSplitter otherpit)
        {
            this.len = len;
            this.cf = cf;
            this.pit = pit;
            this.otherpit = otherpit;
            if(ParSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = null;
                return;
            }
        }
    }

    public class Reverse
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return ParIterableLike.Accessor.class.split(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return ParIterableLike.StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public SeqSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().reverse2combiner(scala$collection$parallel$ParSeqLike$Reverse$$$outer().reuse(prev, (Combiner)cbf.apply())));
        }

        public Reverse newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParSeqLike$Reverse$$$outer(). new Reverse(cbf, scala$collection$parallel$ParSeqLike$Reverse$$$outer().down(p));
        }

        public void merge(Reverse that)
        {
            result_$eq(that.result().combine(result()));
        }

        public ParSeqLike scala$collection$parallel$ParSeqLike$Reverse$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$Reverse$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$Reverse$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Reverse)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile IterableSplitter pit()
        {
            return pit();
        }

        private final Function0 cbf;
        private final SeqSplitter pit;
        private volatile Combiner result;
        public final ParSeqLike $outer;
        private volatile Throwable throwable;

        public Reverse(Function0 cbf, SeqSplitter pit)
        {
            this.cbf = cbf;
            this.pit = pit;
            if(ParSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = null;
                return;
            }
        }
    }

    public class Updated
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public SeqSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().updated2combiner(scala$collection$parallel$ParSeqLike$Updated$$pos, scala$collection$parallel$ParSeqLike$Updated$$elem, scala$collection$parallel$ParSeqLike$Updated$$pbf.apply()));
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            return package$.MODULE$.unsupported();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            return (Seq)((TraversableLike)pits.zip((GenIterable)pits.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$26, SeqSplitter x$27)
                {
                    return x$26 + x$27.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (SeqSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$6)
                {
                    boolean flag;
                    if(check$ifrefutable$6 != null)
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
).map(new Serializable() {

                public final Updated apply(Tuple2 x$28)
                {
                    if(x$28 != null)
                        return $outer.outer(). new Updated($outer.pos - x$28._2$mcI$sp(), $outer.elem, $outer.pbf, (SeqSplitter)x$28._1());
                    else
                        throw new MatchError(x$28);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Updated $outer;

                public 
                {
                    if(Updated.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Updated.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(Updated that)
        {
            result_$eq(result().combine(that.result()));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParSeqLike scala$collection$parallel$ParSeqLike$Updated$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$Updated$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$Updated$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Updated)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile IterableSplitter pit()
        {
            return pit();
        }

        public final int scala$collection$parallel$ParSeqLike$Updated$$pos;
        public final Object scala$collection$parallel$ParSeqLike$Updated$$elem;
        public final CombinerFactory scala$collection$parallel$ParSeqLike$Updated$$pbf;
        private final SeqSplitter pit;
        private volatile Combiner result;
        public final ParSeqLike $outer;
        private volatile Throwable throwable;

        public Updated(int pos, Object elem, CombinerFactory pbf, SeqSplitter pit)
        {
            scala$collection$parallel$ParSeqLike$Updated$$pos = pos;
            scala$collection$parallel$ParSeqLike$Updated$$elem = elem;
            scala$collection$parallel$ParSeqLike$Updated$$pbf = pbf;
            this.pit = pit;
            if(ParSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = null;
                return;
            }
        }
    }

    public abstract class Elements
        implements SeqSplitter, BufferedIterator
    {

        public BufferedIterator buffered()
        {
            return scala.collection.BufferedIterator.class.buffered(this);
        }

        public Seq splitWithSignalling()
        {
            return SeqSplitter.class.splitWithSignalling(this);
        }

        public Seq psplitWithSignalling(Seq sizes)
        {
            return SeqSplitter.class.psplitWithSignalling(this, sizes);
        }

        public SeqSplitter.Taken newTaken(int until)
        {
            return SeqSplitter.class.newTaken(this, until);
        }

        public SeqSplitter take(int n)
        {
            return SeqSplitter.class.take(this, n);
        }

        public SeqSplitter slice(int from1, int until1)
        {
            return SeqSplitter.class.slice(this, from1, until1);
        }

        public SeqSplitter.Mapped map(Function1 f)
        {
            return SeqSplitter.class.map(this, f);
        }

        public SeqSplitter.Appended appendParSeq(SeqSplitter that)
        {
            return SeqSplitter.class.appendParSeq(this, that);
        }

        public SeqSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return SeqSplitter.class.zipParSeq(this, that);
        }

        public SeqSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return SeqSplitter.class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public SeqSplitter reverse()
        {
            return SeqSplitter.class.reverse(this);
        }

        public SeqSplitter.Patched patchParSeq(int from, SeqSplitter patchElems, int replaced)
        {
            return SeqSplitter.class.patchParSeq(this, from, patchElems, replaced);
        }

        public int prefixLength(Function1 pred)
        {
            return AugmentedSeqIterator.class.prefixLength(this, pred);
        }

        public int indexWhere(Function1 pred)
        {
            return AugmentedSeqIterator.class.indexWhere(this, pred);
        }

        public int lastIndexWhere(Function1 pred)
        {
            return AugmentedSeqIterator.class.lastIndexWhere(this, pred);
        }

        public boolean corresponds(Function2 corr, Iterator that)
        {
            return AugmentedSeqIterator.class.corresponds(this, corr, that);
        }

        public Combiner reverse2combiner(Combiner cb)
        {
            return AugmentedSeqIterator.class.reverse2combiner(this, cb);
        }

        public Combiner reverseMap2combiner(Function1 f, Combiner cb)
        {
            return AugmentedSeqIterator.class.reverseMap2combiner(this, f, cb);
        }

        public Combiner updated2combiner(int index, Object elem, Combiner cb)
        {
            return AugmentedSeqIterator.class.updated2combiner(this, index, elem, cb);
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

        public IterableSplitter.Taken newSliceInternal(IterableSplitter.Taken it, int from1)
        {
            return IterableSplitter.class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter.Appended appendParIterable(IterableSplitter that)
        {
            return IterableSplitter.class.appendParIterable(this, that);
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

        public int indexOf(Object elem)
        {
            return scala.collection.Iterator.class.indexOf(this, elem);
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

        public Set toSet()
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

        public int end()
        {
            return end;
        }

        public int scala$collection$parallel$ParSeqLike$Elements$$i()
        {
            return scala$collection$parallel$ParSeqLike$Elements$$i;
        }

        private void scala$collection$parallel$ParSeqLike$Elements$$i_$eq(int x$1)
        {
            scala$collection$parallel$ParSeqLike$Elements$$i = x$1;
        }

        public boolean hasNext()
        {
            return scala$collection$parallel$ParSeqLike$Elements$$i() < end();
        }

        public Object next()
        {
            if(scala$collection$parallel$ParSeqLike$Elements$$i() >= end()) goto _L2; else goto _L1
_L1:
            Object x;
            x = scala$collection$parallel$ParSeqLike$Elements$$$outer().apply(scala$collection$parallel$ParSeqLike$Elements$$i());
            scala$collection$parallel$ParSeqLike$Elements$$i_$eq(scala$collection$parallel$ParSeqLike$Elements$$i() + 1);
            x;
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        public Object head()
        {
            return scala$collection$parallel$ParSeqLike$Elements$$$outer().apply(scala$collection$parallel$ParSeqLike$Elements$$i());
        }

        public final int remaining()
        {
            return end() - scala$collection$parallel$ParSeqLike$Elements$$i();
        }

        public Elements dup()
        {
            return new Elements() {

            }
;
        }

        public Seq split()
        {
            return psplit(Predef$.MODULE$.wrapIntArray(new int[] {
                remaining() / 2, remaining() - remaining() / 2
            }));
        }

        public Seq psplit(Seq sizes)
        {
            Seq incr = (Seq)sizes.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$1, int x$2)
                {
                    return x$1 + x$2;
                }

                public int apply$mcIII$sp(int x$1, int x$2)
                {
                    return x$1 + x$2;
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2)));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
            return (Seq)((TraversableLike)((IterableLike)incr.init()).zip((GenIterable)incr.tail(), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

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
).map(new Serializable() {

                public final Elements apply(Tuple2 x$3)
                {
                    if(x$3 != null)
                        return new Elements(x$3) {

                        public 
                        {
                            int i = outer.start + x1$1._2$mcI$sp();
                            Predef$ predef$ = Predef$.MODULE$;
                            super(outer.outer(), outer.start + x1$1._1$mcI$sp(), RichInt$.MODULE$.min$extension(i, outer.end()));
                        }
                        }
;
                    else
                        throw new MatchError(x$3);
                }

                public Elements scala$collection$parallel$ParSeqLike$Elements$$anonfun$$$outer()
                {
                    return $outer;
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                public final Elements $outer;

                public 
                {
                    if(Elements.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Elements.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public String toString()
        {
            return (new StringBuilder()).append("Elements(").append(BoxesRunTime.boxToInteger(scala$collection$parallel$ParSeqLike$Elements$$start)).append(", ").append(BoxesRunTime.boxToInteger(end())).append(")").toString();
        }

        public ParSeqLike scala$collection$parallel$ParSeqLike$Elements$$$outer()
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

        public volatile IterableSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return zipAllParSeq(that, thisElem, thatElem);
        }

        public volatile IterableSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return zipParSeq(that);
        }

        public volatile Iterator map(Function1 f)
        {
            return map(f);
        }

        public volatile IterableSplitter.Mapped map(Function1 f)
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

        public volatile IterableSplitter.Taken newTaken(int until)
        {
            return newTaken(until);
        }

        public volatile IterableSplitter dup()
        {
            return dup();
        }

        public volatile SeqSplitter dup()
        {
            return dup();
        }

        public final int scala$collection$parallel$ParSeqLike$Elements$$start;
        private final int end;
        private int scala$collection$parallel$ParSeqLike$Elements$$i;
        public final ParSeqLike $outer;
        private Signalling signalDelegate;

        public Elements(int start, int end)
        {
            scala$collection$parallel$ParSeqLike$Elements$$start = start;
            this.end = end;
            if(ParSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqLike.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
                RemainsIterator.class.$init$(this);
                AugmentedIterableIterator.class.$init$(this);
                scala.collection.generic.DelegatedSignalling.class.$init$(this);
                IterableSplitter.class.$init$(this);
                AugmentedSeqIterator.class.$init$(this);
                SeqSplitter.class.$init$(this);
                scala.collection.BufferedIterator.class.$init$(this);
                scala$collection$parallel$ParSeqLike$Elements$$i = start;
                return;
            }
        }
    }

    public interface Accessor
        extends ParIterableLike.Accessor
    {

        public abstract SeqSplitter pit();
    }

    public class IndexWhere
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public SeqSplitter pit()
        {
            return pit;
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
            if(from < pit().indexFlag())
            {
                int r = pit().indexWhere(scala$collection$parallel$ParSeqLike$IndexWhere$$pred);
                if(r != -1)
                {
                    result_$eq(from + r);
                    pit().setIndexFlagIfLesser(from);
                }
            }
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            return package$.MODULE$.unsupported();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            return (Seq)((TraversableLike)pits.zip((GenIterable)pits.scanLeft(BoxesRunTime.boxToInteger(from), new Serializable() {

                public final int apply(int x$19, SeqSplitter x$20)
                {
                    return x$19 + x$20.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (SeqSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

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
).map(new Serializable() {

                public final IndexWhere apply(Tuple2 x$21)
                {
                    if(x$21 != null)
                        return $outer.outer(). new IndexWhere($outer.pred, x$21._2$mcI$sp(), (SeqSplitter)x$21._1());
                    else
                        throw new MatchError(x$21);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final IndexWhere $outer;

                public 
                {
                    if(IndexWhere.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = IndexWhere.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(IndexWhere that)
        {
            this;
            if(result() != -1) goto _L2; else goto _L1
_L1:
            that.result();
              goto _L3
_L2:
            if(that.result() == -1) goto _L5; else goto _L4
_L4:
            int i;
            i = result();
            Predef$ predef$ = Predef$.MODULE$;
            RichInt$.MODULE$.min$extension(i, that.result());
              goto _L3
_L5:
            result();
_L3:
            result_$eq();
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParSeqLike scala$collection$parallel$ParSeqLike$IndexWhere$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$IndexWhere$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$IndexWhere$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((IndexWhere)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq(BoxesRunTime.unboxToInt(x$1));
        }

        public volatile Object result()
        {
            return BoxesRunTime.boxToInteger(result());
        }

        public volatile IterableSplitter pit()
        {
            return pit();
        }

        public final Function1 scala$collection$parallel$ParSeqLike$IndexWhere$$pred;
        private final int from;
        private final SeqSplitter pit;
        private volatile int result;
        public final ParSeqLike $outer;
        private volatile Throwable throwable;

        public IndexWhere(Function1 pred, int from, SeqSplitter pit)
        {
            scala$collection$parallel$ParSeqLike$IndexWhere$$pred = pred;
            this.from = from;
            this.pit = pit;
            if(ParSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = -1;
                return;
            }
        }
    }

    public class ReverseMap
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return ParIterableLike.Accessor.class.split(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return ParIterableLike.StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public SeqSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().reverseMap2combiner(f, (Combiner)pbf.apply()));
        }

        public ReverseMap newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParSeqLike$ReverseMap$$$outer(). new ReverseMap(f, pbf, scala$collection$parallel$ParSeqLike$ReverseMap$$$outer().down(p));
        }

        public void merge(ReverseMap that)
        {
            result_$eq(that.result().combine(result()));
        }

        public ParSeqLike scala$collection$parallel$ParSeqLike$ReverseMap$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$ReverseMap$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$ReverseMap$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((ReverseMap)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile IterableSplitter pit()
        {
            return pit();
        }

        private final Function1 f;
        private final Function0 pbf;
        private final SeqSplitter pit;
        private volatile Combiner result;
        public final ParSeqLike $outer;
        private volatile Throwable throwable;

        public ReverseMap(Function1 f, Function0 pbf, SeqSplitter pit)
        {
            this.f = f;
            this.pbf = pbf;
            this.pit = pit;
            if(ParSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = null;
                return;
            }
        }
    }

    public interface Transformer
        extends Accessor, ParIterableLike.Transformer
    {
    }

    public class Corresponds
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public SeqSplitter pit()
        {
            return pit;
        }

        public SeqSplitter otherpit()
        {
            return otherpit;
        }

        public boolean result()
        {
            return result;
        }

        public void result_$eq(boolean x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            if(!pit().isAborted())
            {
                result_$eq(pit().corresponds(scala$collection$parallel$ParSeqLike$Corresponds$$corr, otherpit()));
                if(!result())
                    pit().abort();
            }
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            return package$.MODULE$.unsupported();
        }

        public Seq split()
        {
            int fp = pit().remaining() / 2;
            int sp = pit().remaining() - fp;
            return (Seq)((TraversableLike)pit().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                fp, sp
            })).zip(otherpit().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                fp, sp
            })), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$7)
                {
                    boolean flag;
                    if(check$ifrefutable$7 != null)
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
).map(new Serializable() {

                public final Corresponds apply(Tuple2 x$29)
                {
                    if(x$29 != null)
                        return $outer.outer(). new Corresponds($outer.corr, (SeqSplitter)x$29._1(), (SeqSplitter)x$29._2());
                    else
                        throw new MatchError(x$29);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Corresponds $outer;

                public 
                {
                    if(Corresponds.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Corresponds.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(Corresponds that)
        {
            result_$eq(result() && that.result());
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParSeqLike scala$collection$parallel$ParSeqLike$Corresponds$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$Corresponds$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$Corresponds$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Corresponds)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq(BoxesRunTime.unboxToBoolean(x$1));
        }

        public volatile Object result()
        {
            return BoxesRunTime.boxToBoolean(result());
        }

        public volatile IterableSplitter pit()
        {
            return pit();
        }

        public final Function2 scala$collection$parallel$ParSeqLike$Corresponds$$corr;
        private final SeqSplitter pit;
        private final SeqSplitter otherpit;
        private volatile boolean result;
        public final ParSeqLike $outer;
        private volatile Throwable throwable;

        public Corresponds(Function2 corr, SeqSplitter pit, SeqSplitter otherpit)
        {
            scala$collection$parallel$ParSeqLike$Corresponds$$corr = corr;
            this.pit = pit;
            this.otherpit = otherpit;
            if(ParSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = true;
                return;
            }
        }
    }

    public class SameElements
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public SeqSplitter pit()
        {
            return pit;
        }

        public SeqSplitter otherpit()
        {
            return otherpit;
        }

        public boolean result()
        {
            return result;
        }

        public void result_$eq(boolean x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            if(!pit().isAborted())
            {
                result_$eq(pit().sameElements(otherpit()));
                if(!result())
                    pit().abort();
            }
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            return package$.MODULE$.unsupported();
        }

        public Seq split()
        {
            int fp = pit().remaining() / 2;
            int sp = pit().remaining() - fp;
            return (Seq)((TraversableLike)pit().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                fp, sp
            })).zip(otherpit().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                fp, sp
            })), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$5)
                {
                    boolean flag;
                    if(check$ifrefutable$5 != null)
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
).map(new Serializable() {

                public final SameElements apply(Tuple2 x$25)
                {
                    if(x$25 != null)
                        return $outer.outer(). new SameElements((SeqSplitter)x$25._1(), (SeqSplitter)x$25._2());
                    else
                        throw new MatchError(x$25);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final SameElements $outer;

                public 
                {
                    if(SameElements.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = SameElements.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(SameElements that)
        {
            result_$eq(result() && that.result());
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParSeqLike scala$collection$parallel$ParSeqLike$SameElements$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$SameElements$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$SameElements$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((SameElements)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq(BoxesRunTime.unboxToBoolean(x$1));
        }

        public volatile Object result()
        {
            return BoxesRunTime.boxToBoolean(result());
        }

        public volatile IterableSplitter pit()
        {
            return pit();
        }

        private final SeqSplitter pit;
        private final SeqSplitter otherpit;
        private volatile boolean result;
        public final ParSeqLike $outer;
        private volatile Throwable throwable;

        public SameElements(SeqSplitter pit, SeqSplitter otherpit)
        {
            this.pit = pit;
            this.otherpit = otherpit;
            if(ParSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = true;
                return;
            }
        }
    }

    public class SegmentLength
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public SeqSplitter pit()
        {
            return pit;
        }

        public Tuple2 result()
        {
            return result;
        }

        public void result_$eq(Tuple2 x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            if(scala$collection$parallel$ParSeqLike$SegmentLength$$from < pit().indexFlag())
            {
                int itsize = pit().remaining();
                int seglen = pit().prefixLength(scala$collection$parallel$ParSeqLike$SegmentLength$$pred);
                result_$eq(new scala.Tuple2.mcIZ.sp(seglen, itsize == seglen));
                if(!result()._2$mcZ$sp())
                    pit().setIndexFlagIfLesser(scala$collection$parallel$ParSeqLike$SegmentLength$$from);
            } else
            {
                result_$eq(new scala.Tuple2.mcIZ.sp(0, false));
            }
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            throw new UnsupportedOperationException();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            return (Seq)((TraversableLike)pits.zip((GenIterable)pits.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$16, SeqSplitter x$17)
                {
                    return x$16 + x$17.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (SeqSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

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
).map(new Serializable() {

                public final SegmentLength apply(Tuple2 x$18)
                {
                    if(x$18 != null)
                        return $outer.outer(). new SegmentLength($outer.pred, $outer.from + x$18._2$mcI$sp(), (SeqSplitter)x$18._1());
                    else
                        throw new MatchError(x$18);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final SegmentLength $outer;

                public 
                {
                    if(SegmentLength.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = SegmentLength.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(SegmentLength that)
        {
            if(result()._2$mcZ$sp())
                result_$eq(new scala.Tuple2.mcIZ.sp(result()._1$mcI$sp() + that.result()._1$mcI$sp(), that.result()._2$mcZ$sp()));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParSeqLike scala$collection$parallel$ParSeqLike$SegmentLength$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$SegmentLength$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$SegmentLength$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((SegmentLength)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Tuple2)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile IterableSplitter pit()
        {
            return pit();
        }

        public final Function1 scala$collection$parallel$ParSeqLike$SegmentLength$$pred;
        public final int scala$collection$parallel$ParSeqLike$SegmentLength$$from;
        private final SeqSplitter pit;
        private volatile Tuple2 result;
        public final ParSeqLike $outer;
        private volatile Throwable throwable;

        public SegmentLength(Function1 pred, int from, SeqSplitter pit)
        {
            scala$collection$parallel$ParSeqLike$SegmentLength$$pred = pred;
            scala$collection$parallel$ParSeqLike$SegmentLength$$from = from;
            this.pit = pit;
            if(ParSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = null;
                return;
            }
        }
    }

    public class LastIndexWhere
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public SeqSplitter pit()
        {
            return pit;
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
            if(pos > pit().indexFlag())
            {
                int r = pit().lastIndexWhere(scala$collection$parallel$ParSeqLike$LastIndexWhere$$pred);
                if(r != -1)
                {
                    result_$eq(pos + r);
                    pit().setIndexFlagIfGreater(pos);
                }
            }
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            return package$.MODULE$.unsupported();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            return (Seq)((TraversableLike)pits.zip((GenIterable)pits.scanLeft(BoxesRunTime.boxToInteger(pos), new Serializable() {

                public final int apply(int x$22, SeqSplitter x$23)
                {
                    return x$22 + x$23.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (SeqSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$4)
                {
                    boolean flag;
                    if(check$ifrefutable$4 != null)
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
).map(new Serializable() {

                public final LastIndexWhere apply(Tuple2 x$24)
                {
                    if(x$24 != null)
                        return $outer.outer(). new LastIndexWhere($outer.pred, x$24._2$mcI$sp(), (SeqSplitter)x$24._1());
                    else
                        throw new MatchError(x$24);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final LastIndexWhere $outer;

                public 
                {
                    if(LastIndexWhere.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = LastIndexWhere.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(LastIndexWhere that)
        {
            this;
            if(result() != -1) goto _L2; else goto _L1
_L1:
            that.result();
              goto _L3
_L2:
            if(that.result() == -1) goto _L5; else goto _L4
_L4:
            int i;
            i = result();
            Predef$ predef$ = Predef$.MODULE$;
            RichInt$.MODULE$.max$extension(i, that.result());
              goto _L3
_L5:
            result();
_L3:
            result_$eq();
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParSeqLike scala$collection$parallel$ParSeqLike$LastIndexWhere$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$LastIndexWhere$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParSeqLike$LastIndexWhere$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((LastIndexWhere)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq(BoxesRunTime.unboxToInt(x$1));
        }

        public volatile Object result()
        {
            return BoxesRunTime.boxToInteger(result());
        }

        public volatile IterableSplitter pit()
        {
            return pit();
        }

        public final Function1 scala$collection$parallel$ParSeqLike$LastIndexWhere$$pred;
        private final int pos;
        private final SeqSplitter pit;
        private volatile int result;
        public final ParSeqLike $outer;
        private volatile Throwable throwable;

        public LastIndexWhere(Function1 pred, int pos, SeqSplitter pit)
        {
            scala$collection$parallel$ParSeqLike$LastIndexWhere$$pred = pred;
            this.pos = pos;
            this.pit = pit;
            if(ParSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = -1;
                return;
            }
        }
    }


    public abstract Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract SeqSplitter splitter();

    public abstract PreciseSplitter iterator();

    public abstract int size();

    public abstract int segmentLength(Function1 function1, int i);

    public abstract int indexWhere(Function1 function1, int i);

    public abstract int lastIndexWhere(Function1 function1, int i);

    public abstract ParSeq reverse();

    public abstract Object reverseMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract boolean startsWith(GenSeq genseq, int i);

    public abstract boolean sameElements(GenIterable geniterable);

    public abstract boolean endsWith(GenSeq genseq);

    public abstract Object patch(int i, GenSeq genseq, int j, CanBuildFrom canbuildfrom);

    public abstract Object updated(int i, Object obj, CanBuildFrom canbuildfrom);

    public abstract Object $plus$colon(Object obj, CanBuildFrom canbuildfrom);

    public abstract Object $colon$plus(Object obj, CanBuildFrom canbuildfrom);

    public abstract Object padTo(int i, Object obj, CanBuildFrom canbuildfrom);

    public abstract Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract boolean corresponds(GenSeq genseq, Function2 function2);

    public abstract ParSeq diff(GenSeq genseq);

    public abstract ParSeq intersect(GenSeq genseq);

    public abstract ParSeq distinct();

    public abstract String toString();

    public abstract ParSeq toSeq();

    public abstract ParSeqView view();

    public abstract SeqSplitter down(IterableSplitter iterablesplitter);

    // Unreferenced inner class scala/collection/parallel/ParSeqLike$$anon$4

/* anonymous class */
    public class .anon._cls4 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/parallel/ParSeqLike$$anon$5

/* anonymous class */
    public class .anon._cls5 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/parallel/ParSeqLike$$anon$6

/* anonymous class */
    public class .anon._cls6 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/parallel/ParSeqLike$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements ParSeqView
    {
            private class class
            {

                public static PreciseSplitter iterator(ParSeqLike $this)
                {
                    return $this.splitter();
                }

                public static int size(ParSeqLike $this)
                {
                    return $this.length();
                }

                public static int segmentLength(ParSeqLike $this, Function1 p, int from)
                {
                    if(from < $this.length()) goto _L2; else goto _L1
_L1:
                    0;
                      goto _L3
_L2:
                    int realfrom;
                    DefaultSignalling ctx;
                    realfrom = from >= 0 ? from : 0;
                    ctx = $this. new AtomicIndexFlag()     public class .anon._cls4 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }
;
                    ((AtomicIndexFlag)ctx).setIndexFlag(0x7fffffff);
                    ((Tuple2)$this.tasksupport().executeAndWaitResult($this. new SegmentLength(p, 0, (SeqSplitter)$this.delegatedSignalling2ops((DelegatedSignalling)$this.splitter().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                        realfrom, $this.length() - realfrom
                    })).apply(1)).assign(ctx))))._1$mcI$sp();
_L3:
                    return;
                }

                public static int indexWhere(ParSeqLike $this, Function1 p, int from)
                {
                    if(from < $this.length()) goto _L2; else goto _L1
_L1:
                    -1;
                      goto _L3
_L2:
                    int realfrom;
                    DefaultSignalling ctx;
                    realfrom = from >= 0 ? from : 0;
                    ctx = $this. new AtomicIndexFlag()     public class .anon._cls5 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }
;
                    ((AtomicIndexFlag)ctx).setIndexFlag(0x7fffffff);
                    BoxesRunTime.unboxToInt($this.tasksupport().executeAndWaitResult($this. new IndexWhere(p, realfrom, (SeqSplitter)$this.delegatedSignalling2ops((DelegatedSignalling)$this.splitter().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                        realfrom, $this.length() - realfrom
                    })).apply(1)).assign(ctx))));
_L3:
                    return;
                }

                public static int lastIndexWhere(ParSeqLike $this, Function1 p, int end)
                {
                    if(end >= 0) goto _L2; else goto _L1
_L1:
                    -1;
                      goto _L3
_L2:
                    int until;
                    DefaultSignalling ctx;
                    until = end < $this.length() ? end + 1 : $this.length();
                    ctx = $this. new AtomicIndexFlag()     public class .anon._cls6 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }
;
                    ((AtomicIndexFlag)ctx).setIndexFlag(0x80000000);
                    BoxesRunTime.unboxToInt($this.tasksupport().executeAndWaitResult($this. new LastIndexWhere(p, 0, (SeqSplitter)$this.delegatedSignalling2ops((DelegatedSignalling)$this.splitter().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                        until, $this.length() - until
                    })).apply(0)).assign(ctx))));
_L3:
                    return;
                }

                public static ParSeq reverse(ParSeqLike $this)
                {
                    return (ParSeq)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new Reverse($this. new Serializable() {

                        public final Combiner apply()
                        {
                            return $outer.newCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    super();
                    return;
                }
            }
                    }
, $this.splitter())).mapResult($this. new Serializable() {

                        public final ParSeq apply(Combiner x$4)
                        {
                            return (ParSeq)x$4.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static Object reverseMap(ParSeqLike $this, Function1 f, CanBuildFrom bf)
                {
                    return $this.builder2ops(bf.apply($this.repr())).isCombiner() ? $this.tasksupport().executeAndWaitResult($this.task2ops($this. new ReverseMap(f, $this. new Serializable(bf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(bf$1.apply($outer.repr())).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;
                        private final CanBuildFrom bf$1;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.bf$1 = bf$1;
                    super();
                    return;
                }
            }
                    }
, $this.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$5)
                        {
                            return x$5.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)) : package$.MODULE$.setTaskSupport(((SeqLike)$this.seq()).reverseMap(f, $this.bf2seq(bf)), $this.tasksupport());
                }

                public static boolean startsWith(ParSeqLike $this, GenSeq that, int offset)
                {
                    return BoxesRunTime.unboxToBoolean(package$.MODULE$.traversable2ops(that).ifParSeq($this. new Serializable(offset) {

                        public final boolean apply(ParSeq pthat)
                        {
                            DefaultSignalling ctx;
                            return offset$1 >= 0 && offset$1 < $outer.length() ? pthat.length() != 0 ? pthat.length() <= $outer.length() - offset$1 ? BoxesRunTime.unboxToBoolean($outer.tasksupport().executeAndWaitResult($outer. new SameElements((SeqSplitter)$outer.delegatedSignalling2ops((DelegatedSignalling)$outer.splitter().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                                offset$1, pthat.length()
                            })).apply(1)).assign(ctx = new DefaultSignalling() {

                            }
), pthat.splitter()))) : false : true : offset$1 == $outer.length() && pthat.length() == 0;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply((ParSeq)v1));
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;
                        private final int offset$1;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.offset$1 = offset$1;
                    super();
                    return;
                }
            }
                    }
).otherwise($this. new Serializable(that, offset) {

                        public final boolean apply()
                        {
                            return apply$mcZ$sp();
                        }

                        public boolean apply$mcZ$sp()
                        {
                            return ((SeqLike)$outer.seq()).startsWith(that$2, offset$1);
                        }

                        public final volatile Object apply()
                        {
                            return BoxesRunTime.boxToBoolean(apply());
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;
                        private final GenSeq that$2;
                        private final int offset$1;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.that$2 = that$2;
                    this.offset$1 = offset$1;
                    super();
                    return;
                }
            }
                    }
));
                }

                public static boolean sameElements(ParSeqLike $this, GenIterable that)
                {
                    return BoxesRunTime.unboxToBoolean(package$.MODULE$.traversable2ops(that).ifParSeq($this. new Serializable() {

                        public final boolean apply(ParSeq pthat)
                        {
                            DefaultSignalling ctx = new DefaultSignalling() {

                            }
;
                            return $outer.length() == pthat.length() && BoxesRunTime.unboxToBoolean($outer.tasksupport().executeAndWaitResult($outer. new SameElements((SeqSplitter)$outer.delegatedSignalling2ops($outer.splitter()).assign(ctx), pthat.splitter())));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply((ParSeq)v1));
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    super();
                    return;
                }
            }
                    }
).otherwise($this. new Serializable(that) {

                        public final boolean apply()
                        {
                            return $outer.seq().sameElements(that$3);
                        }

                        public boolean apply$mcZ$sp()
                        {
                            return $outer.seq().sameElements(that$3);
                        }

                        public final volatile Object apply()
                        {
                            return BoxesRunTime.boxToBoolean(apply());
                        }

                        public static final long serialVersionUID = 0L;
                        public final ParSeqLike $outer;
                        public final GenIterable that$3;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.that$3 = that$3;
                    super();
                    return;
                }
            }
                    }
));
                }

                public static boolean endsWith(ParSeqLike $this, GenSeq that)
                {
                    return BoxesRunTime.unboxToBoolean(package$.MODULE$.traversable2ops(that).ifParSeq($this. new Serializable(that) {

                        public final boolean apply(ParSeq pthat)
                        {
                            if(that$4.length() != 0) goto _L2; else goto _L1
_L1:
                            true;
                              goto _L3
_L2:
                            if(that$4.length() <= $outer.length()) goto _L5; else goto _L4
_L4:
                            false;
                              goto _L3
_L5:
                            DefaultSignalling ctx;
                            int tlen;
                            ctx = new DefaultSignalling() {

                            }
;
                            tlen = that$4.length();
                            BoxesRunTime.unboxToBoolean($outer.tasksupport().executeAndWaitResult($outer. new SameElements((SeqSplitter)$outer.delegatedSignalling2ops((DelegatedSignalling)$outer.splitter().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                                $outer.length() - tlen, tlen
                            })).apply(1)).assign(ctx), pthat.splitter())));
_L3:
                            return;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply((ParSeq)v1));
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;
                        private final GenSeq that$4;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.that$4 = that$4;
                    super();
                    return;
                }
            }
                    }
).otherwise($this. new Serializable(that) {

                        public final boolean apply()
                        {
                            return ((SeqLike)$outer.seq()).endsWith(that$4);
                        }

                        public boolean apply$mcZ$sp()
                        {
                            return ((SeqLike)$outer.seq()).endsWith(that$4);
                        }

                        public final volatile Object apply()
                        {
                            return BoxesRunTime.boxToBoolean(apply());
                        }

                        public static final long serialVersionUID = 0L;
                        public final ParSeqLike $outer;
                        public final GenSeq that$4;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.that$4 = that$4;
                    super();
                    return;
                }
            }
                    }
));
                }

                public static Object patch(ParSeqLike $this, int from, GenSeq patch, int replaced, CanBuildFrom bf)
                {
                    int realreplaced;
                    Predef$ predef$ = Predef$.MODULE$;
                    realreplaced = RichInt$.MODULE$.min$extension(replaced, $this.length() - from);
                    if(!package$.MODULE$.traversable2ops(patch).isParSeq() || !$this.builder2ops(bf.apply($this.repr())).isCombiner() || ($this.size() - realreplaced) + patch.size() <= package$.MODULE$.MIN_FOR_COPY()) goto _L2; else goto _L1
_L1:
                    ParIterableLike.Copy copystart;
                    ParIterableLike.NonDivisible copymiddle;
                    ParIterableLike.Copy copyend;
                    ParSeq that = package$.MODULE$.traversable2ops(patch).asParSeq();
                    Seq pits = $this.splitter().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                        from, replaced, $this.length() - from - realreplaced
                    }));
                    CombinerFactory cfactory = $this.combinerFactory($this. new Serializable(bf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(bf$2.apply($outer.repr())).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;
                        private final CanBuildFrom bf$2;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.bf$2 = bf$2;
                    super();
                    return;
                }
            }
                    }
);
                    copystart = new ParIterableLike.Copy($this, cfactory, (IterableSplitter)pits.apply(0));
                    copymiddle = $this.wrap($this. new Serializable(that, cfactory) {

                        public final Combiner apply()
                        {
                            ParIterableLike.Copy tsk = new ParIterableLike.Copy(that$1, cfactory$1, that$1.splitter());
                            return (Combiner)$outer.tasksupport().executeAndWaitResult(tsk);
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;
                        private final ParSeq that$1;
                        private final CombinerFactory cfactory$1;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.that$1 = that$1;
                    this.cfactory$1 = cfactory$1;
                    super();
                    return;
                }
            }
                    }
);
                    copyend = new ParIterableLike.Copy($this, cfactory, (IterableSplitter)pits.apply(2));
                    $this.tasksupport().executeAndWaitResult($this.task2ops($this.task2ops($this.task2ops(copystart).parallel(copymiddle, $this. new Serializable() {

                        public final Combiner apply(Combiner x$6, Combiner x$7)
                        {
                            return x$6.combine(x$7);
                        }

                        public final volatile Object apply(Object v1, Object v2)
                        {
                            return apply((Combiner)v1, (Combiner)v2);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)).parallel(copyend, $this. new Serializable() {

                        public final Combiner apply(Combiner x$8, Combiner x$9)
                        {
                            return x$8.combine(x$9);
                        }

                        public final volatile Object apply(Object v1, Object v2)
                        {
                            return apply((Combiner)v1, (Combiner)v2);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$10)
                        {
                            return x$10.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                      goto _L3
_L2:
                    patch_sequential($this, from, patch.seq(), replaced, bf);
_L3:
                    return;
                }

                private static Object patch_sequential(ParSeqLike $this, int fromarg, Seq patch, int r, CanBuildFrom bf)
                {
                    Predef$ predef$ = Predef$.MODULE$;
                    int from = RichInt$.MODULE$.max$extension(0, fromarg);
                    Builder b = bf.apply($this.repr());
                    Predef$ predef$1 = Predef$.MODULE$;
                    int i = RichInt$.MODULE$.min$extension(r, $this.length() - from);
                    Predef$ predef$2 = Predef$.MODULE$;
                    int repl = RichInt$.MODULE$.max$extension(i, 0);
                    Seq pits = $this.splitter().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                        from, repl, $this.length() - from - repl
                    }));
                    b.$plus$plus$eq((TraversableOnce)pits.apply(0));
                    b.$plus$plus$eq(patch);
                    b.$plus$plus$eq((TraversableOnce)pits.apply(2));
                    return package$.MODULE$.setTaskSupport(b.result(), $this.tasksupport());
                }

                public static Object updated(ParSeqLike $this, int index, Object elem, CanBuildFrom bf)
                {
                    return $this.builder2ops(bf.apply($this.repr())).isCombiner() ? $this.tasksupport().executeAndWaitResult($this.task2ops($this. new Updated(index, elem, $this.combinerFactory($this. new Serializable(bf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(bf$3.apply($outer.repr())).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;
                        private final CanBuildFrom bf$3;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.bf$3 = bf$3;
                    super();
                    return;
                }
            }
                    }
), $this.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$11)
                        {
                            return x$11.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)) : package$.MODULE$.setTaskSupport(((SeqLike)$this.seq()).updated(index, elem, $this.bf2seq(bf)), $this.tasksupport());
                }

                public static Object $plus$colon(ParSeqLike $this, Object elem, CanBuildFrom bf)
                {
                    return $this.patch(0, (GenSeq)ParArray$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        elem
                    })))), 0, bf);
                }

                public static Object $colon$plus(ParSeqLike $this, Object elem, CanBuildFrom bf)
                {
                    return $this.patch($this.length(), (GenSeq)ParArray$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        elem
                    })))), 0, bf);
                }

                public static Object padTo(ParSeqLike $this, int len, Object elem, CanBuildFrom bf)
                {
                    return $this.length() >= len ? $this.patch($this.length(), Nil$.MODULE$, 0, bf) : $this.patch($this.length(), new Repetition(elem, len - $this.length()), 0, bf);
                }

                public static Object zip(ParSeqLike $this, GenIterable that, CanBuildFrom bf)
                {
                    if(!$this.builder2ops(bf.apply($this.repr())).isCombiner() || !package$.MODULE$.traversable2ops(that).isParSeq()) goto _L2; else goto _L1
_L1:
                    int i;
                    ParSeq thatseq;
                    thatseq = package$.MODULE$.traversable2ops(that).asParSeq();
                    i = $this.length();
                    Predef$ predef$ = Predef$.MODULE$;
                    $this.tasksupport().executeAndWaitResult($this.task2ops($this. new Zip(RichInt$.MODULE$.min$extension(i, thatseq.length()), $this.combinerFactory($this. new Serializable(bf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(bf$4.apply($outer.repr())).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;
                        private final CanBuildFrom bf$4;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.bf$4 = bf$4;
                    super();
                    return;
                }
            }
                    }
), $this.splitter(), thatseq.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$12)
                        {
                            return x$12.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                      goto _L3
_L2:
                    $this.scala$collection$parallel$ParSeqLike$$super$zip(that, bf);
_L3:
                    return;
                }

                public static boolean corresponds(ParSeqLike $this, GenSeq that, Function2 p)
                {
                    return BoxesRunTime.unboxToBoolean(package$.MODULE$.traversable2ops(that).ifParSeq($this. new Serializable(p) {

                        public final boolean apply(ParSeq pthat)
                        {
                            DefaultSignalling ctx = new DefaultSignalling() {

                            }
;
                            return $outer.length() == pthat.length() && BoxesRunTime.unboxToBoolean($outer.tasksupport().executeAndWaitResult($outer. new Corresponds(p$1, (SeqSplitter)$outer.delegatedSignalling2ops($outer.splitter()).assign(ctx), pthat.splitter())));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply((ParSeq)v1));
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;
                        private final Function2 p$1;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.p$1 = p$1;
                    super();
                    return;
                }
            }
                    }
).otherwise($this. new Serializable(that, p) {

                        public final boolean apply()
                        {
                            return apply$mcZ$sp();
                        }

                        public boolean apply$mcZ$sp()
                        {
                            return ((SeqLike)$outer.seq()).corresponds(that$5, p$1);
                        }

                        public final volatile Object apply()
                        {
                            return BoxesRunTime.boxToBoolean(apply());
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqLike $outer;
                        private final GenSeq that$5;
                        private final Function2 p$1;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    this.that$5 = that$5;
                    this.p$1 = p$1;
                    super();
                    return;
                }
            }
                    }
));
                }

                public static ParSeq diff(ParSeqLike $this, GenSeq that)
                {
                    return (ParSeq)$this.sequentially($this. new Serializable(that) {

                        public final Seq apply(Seq x$13)
                        {
                            return (Seq)x$13.diff(that$6);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Seq)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final GenSeq that$6;

            public 
            {
                this.that$6 = that$6;
                super();
            }
                    }
);
                }

                public static ParSeq intersect(ParSeqLike $this, GenSeq that)
                {
                    return (ParSeq)$this.sequentially($this. new Serializable(that) {

                        public final Seq apply(Seq x$14)
                        {
                            return (Seq)x$14.intersect(that$7);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Seq)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final GenSeq that$7;

            public 
            {
                this.that$7 = that$7;
                super();
            }
                    }
);
                }

                public static ParSeq distinct(ParSeqLike $this)
                {
                    return (ParSeq)$this.sequentially($this. new Serializable() {

                        public final Seq apply(Seq x$15)
                        {
                            return (Seq)x$15.distinct();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Seq)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                }

                public static String toString(ParSeqLike $this)
                {
                    return $this.seq().mkString((new StringBuilder()).append($this.stringPrefix()).append("(").toString(), ", ", ")");
                }

                public static ParSeq toSeq(ParSeqLike $this)
                {
                    return (ParSeq)$this;
                }

                public static ParSeqView view(ParSeqLike $this)
                {
                    return $this. new ParSeqView()     public class .anon._cls1
        implements ParSeqView
    {;
                }

                public static SeqSplitter down(ParSeqLike $this, IterableSplitter p)
                {
                    return (SeqSplitter)p;
                }

                public static void $init$(ParSeqLike parseqlike)
                {
                }
            }


        private ParSeq underlying$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                underlying = (ParSeq)$outer.repr();
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return underlying;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParSeqViewLike.Transformed newPrepended(Object elem)
        {
            return ParSeqViewLike.class.newPrepended(this, elem);
        }

        public ParSeqViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return ParSeqViewLike.class.newSliced(this, _endpoints);
        }

        public ParSeqViewLike.Transformed newAppended(GenTraversable that)
        {
            return ParSeqViewLike.class.newAppended(this, that);
        }

        public ParSeqViewLike.Transformed newForced(Function0 xs)
        {
            return ParSeqViewLike.class.newForced(this, xs);
        }

        public ParSeqViewLike.Transformed newMapped(Function1 f)
        {
            return ParSeqViewLike.class.newMapped(this, f);
        }

        public ParSeqViewLike.Transformed newZipped(GenIterable that)
        {
            return ParSeqViewLike.class.newZipped(this, that);
        }

        public ParSeqViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return ParSeqViewLike.class.newZippedAll(this, that, _thisElem, _thatElem);
        }

        public ParSeqViewLike.Transformed newReversed()
        {
            return ParSeqViewLike.class.newReversed(this);
        }

        public ParSeqViewLike.Transformed newPatched(int _from, GenSeq _patch, int _replaced)
        {
            return ParSeqViewLike.class.newPatched(this, _from, _patch, _replaced);
        }

        public ParSeqView slice(int from, int until)
        {
            return ParSeqViewLike.class.slice(this, from, until);
        }

        public ParSeqView take(int n)
        {
            return ParSeqViewLike.class.take(this, n);
        }

        public ParSeqView drop(int n)
        {
            return ParSeqViewLike.class.drop(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return ParSeqViewLike.class.splitAt(this, n);
        }

        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.$plus$plus(this, xs, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.$colon$plus(this, elem, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.map(this, f, bf);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return ParSeqViewLike.class.zipWithIndex(this, bf);
        }

        public ParSeqView reverse()
        {
            return ParSeqViewLike.class.reverse(this);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.reverseMap(this, f, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.updated(this, index, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.padTo(this, len, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.$plus$colon(this, elem, bf);
        }

        public Object patch(int from, GenSeq patch, int replace, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.patch(this, from, patch, replace, bf);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.collect(this, pf, bf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParSeqViewLike.class.scanRight(this, z, op, bf);
        }

        public ParMap groupBy(Function1 f)
        {
            return ParSeqViewLike.class.groupBy(this, f);
        }

        public Object force(CanBuildFrom bf)
        {
            return ParSeqViewLike.class.force(this, bf);
        }

        public GenericCompanion companion()
        {
            return ParSeq.class.companion(this);
        }

        public String toString()
        {
            return ParSeq.class.toString(this);
        }

        public String stringPrefix()
        {
            return ParSeq.class.stringPrefix(this);
        }

        public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
        {
            return ParIterableViewLike.class.zip(this, that, bf);
        }

        public PreciseSplitter iterator()
        {
            return class.iterator(this);
        }

        public int size()
        {
            return class.size(this);
        }

        public int segmentLength(Function1 p, int from)
        {
            return class.segmentLength(this, p, from);
        }

        public int indexWhere(Function1 p, int from)
        {
            return class.indexWhere(this, p, from);
        }

        public int lastIndexWhere(Function1 p, int end)
        {
            return class.lastIndexWhere(this, p, end);
        }

        public boolean startsWith(GenSeq that, int offset)
        {
            return class.startsWith(this, that, offset);
        }

        public boolean sameElements(GenIterable that)
        {
            return class.sameElements(this, that);
        }

        public boolean endsWith(GenSeq that)
        {
            return class.endsWith(this, that);
        }

        public boolean corresponds(GenSeq that, Function2 p)
        {
            return class.corresponds(this, that, p);
        }

        public ParSeq diff(GenSeq that)
        {
            return class.diff(this, that);
        }

        public ParSeq intersect(GenSeq that)
        {
            return class.intersect(this, that);
        }

        public ParSeq distinct()
        {
            return class.distinct(this);
        }

        public ParSeq toSeq()
        {
            return class.toSeq(this);
        }

        public ParSeqView view()
        {
            return class.view(this);
        }

        public SeqSplitter down(IterableSplitter p)
        {
            return class.down(this, p);
        }

        public void foreach(Function1 f)
        {
            ParIterableViewLike.class.foreach(this, f);
        }

        public Combiner newCombiner()
        {
            return ParIterableViewLike.class.newCombiner(this);
        }

        public ParSeq thisParSeq()
        {
            return ParIterableViewLike.class.thisParSeq(this);
        }

        public ParIterableView filter(Function1 p)
        {
            return ParIterableViewLike.class.filter(this, p);
        }

        public ParIterableView filterNot(Function1 p)
        {
            return ParIterableViewLike.class.filterNot(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return ParIterableViewLike.class.partition(this, p);
        }

        public ParIterableView takeWhile(Function1 p)
        {
            return ParIterableViewLike.class.takeWhile(this, p);
        }

        public ParIterableView dropWhile(Function1 p)
        {
            return ParIterableViewLike.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return ParIterableViewLike.class.span(this, p);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return ParIterableViewLike.class.flatMap(this, f, bf);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Nothing$ newDroppedWhile(Function1 p)
        {
            return ParIterableViewLike.class.newDroppedWhile(this, p);
        }

        public Nothing$ newTakenWhile(Function1 p)
        {
            return ParIterableViewLike.class.newTakenWhile(this, p);
        }

        public Nothing$ newFlatMapped(Function1 f)
        {
            return ParIterableViewLike.class.newFlatMapped(this, f);
        }

        public Nothing$ newFiltered(Function1 p)
        {
            return ParIterableViewLike.class.newFiltered(this, p);
        }

        public ParIterableViewLike.Transformed newForcedTryParIterable(Function0 xs)
        {
            return ParIterableViewLike.class.newForcedTryParIterable(this, xs);
        }

        public ParIterableViewLike.Transformed newAppendedTryParIterable(GenTraversable that)
        {
            return ParIterableViewLike.class.newAppendedTryParIterable(this, that);
        }

        public ParIterableViewLike.Transformed newZippedTryParSeq(GenIterable that)
        {
            return ParIterableViewLike.class.newZippedTryParSeq(this, that);
        }

        public ParIterableViewLike.Transformed newZippedAllTryParSeq(GenIterable that, Object thisElem, Object thatElem)
        {
            return ParIterableViewLike.class.newZippedAllTryParSeq(this, that, thisElem, thatElem);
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

        public Object scan(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scan(this, z, op, bf);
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

        public Object toParCollection(Function0 cbf)
        {
            return ParIterableLike.class.toParCollection(this, cbf);
        }

        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toParMap(this, cbf, ev);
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

        public Combiner genericBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
        }

        public Combiner genericCombiner()
        {
            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
        }

        public String viewToString()
        {
            return scala.collection.GenTraversableViewLike.class.viewToString(this);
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

        public ParSeq underlying()
        {
            return bitmap$0 ? underlying : underlying$lzycompute();
        }

        public String viewIdentifier()
        {
            return "";
        }

        public String viewIdString()
        {
            return "";
        }

        public int length()
        {
            return $outer.length();
        }

        public Object apply(int idx)
        {
            return $outer.apply(idx);
        }

        public SeqView seq()
        {
            return ((SeqLike)$outer.seq()).view();
        }

        public SeqSplitter splitter()
        {
            return $outer.splitter();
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

        public volatile GenIterable toIterable()
        {
            return toIterable();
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

        public volatile Object dropWhile(Function1 pred)
        {
            return dropWhile(pred);
        }

        public volatile ParIterable dropWhile(Function1 pred)
        {
            return dropWhile(pred);
        }

        public volatile Object takeWhile(Function1 pred)
        {
            return takeWhile(pred);
        }

        public volatile ParIterable takeWhile(Function1 pred)
        {
            return takeWhile(pred);
        }

        public volatile Object filterNot(Function1 pred)
        {
            return filterNot(pred);
        }

        public volatile ParIterable filterNot(Function1 pred)
        {
            return filterNot(pred);
        }

        public volatile Object filter(Function1 pred)
        {
            return filter(pred);
        }

        public volatile ParIterable filter(Function1 pred)
        {
            return filter(pred);
        }

        public volatile ParIterableView view()
        {
            return view();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile Iterator iterator()
        {
            return iterator();
        }

        public volatile Splitter iterator()
        {
            return iterator();
        }

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile Object reverse()
        {
            return reverse();
        }

        public volatile ParSeq reverse()
        {
            return reverse();
        }

        public volatile Object drop(int n)
        {
            return drop(n);
        }

        public volatile ParIterable drop(int n)
        {
            return drop(n);
        }

        public volatile ParIterableView drop(int n)
        {
            return drop(n);
        }

        public volatile Object take(int n)
        {
            return take(n);
        }

        public volatile ParIterable take(int n)
        {
            return take(n);
        }

        public volatile ParIterableView take(int n)
        {
            return take(n);
        }

        public volatile Object slice(int unc_from, int unc_until)
        {
            return slice(unc_from, unc_until);
        }

        public volatile ParIterable slice(int unc_from, int unc_until)
        {
            return slice(unc_from, unc_until);
        }

        public volatile ParIterableView slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return newZippedAll(that, _thisElem, _thatElem);
        }

        public volatile ParIterableViewLike.Transformed newZipped(GenIterable that)
        {
            return newZipped(that);
        }

        public volatile ParIterableViewLike.Transformed newMapped(Function1 f)
        {
            return newMapped(f);
        }

        public volatile ParIterableViewLike.Transformed newForced(Function0 xs)
        {
            return newForced(xs);
        }

        public volatile ParIterableViewLike.Transformed newAppended(GenTraversable that)
        {
            return newAppended(that);
        }

        public volatile ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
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

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile Iterable seq()
        {
            return seq();
        }

        public volatile Object underlying()
        {
            return underlying();
        }

        public volatile Parallel underlying()
        {
            return underlying();
        }

        private ParSeq underlying;
        private final ParSeqLike $outer;
        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
        private volatile boolean bitmap$0;
        private volatile ParIterableLike.ScanNode. ScanNode$module;
        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;

            public 
            {
                if(ParSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    class..init.(this);
                    ParSeq.class.$init$(this);
                    ParSeqViewLike.class.$init$(this);
                    return;
                }
            }
    }

}
