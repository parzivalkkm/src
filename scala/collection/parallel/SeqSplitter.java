// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemainsIterator.scala

package scala.collection.parallel;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.collection.parallel.immutable.Repetition;
import scala.collection.parallel.immutable.package$;
import scala.collection.parallel.mutable.ParArray;
import scala.collection.parallel.mutable.ParArray$;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel:
//            IterableSplitter, AugmentedSeqIterator, PreciseSplitter, Combiner, 
//            ParIterable, RemainsIterator, ParSeqLike

public interface SeqSplitter
    extends IterableSplitter, AugmentedSeqIterator, PreciseSplitter
{
    public class Taken extends IterableSplitter.Taken
        implements SeqSplitter
    {

        public Seq splitWithSignalling()
        {
            return class.splitWithSignalling(this);
        }

        public Seq psplitWithSignalling(Seq sizes)
        {
            return class.psplitWithSignalling(this, sizes);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public SeqSplitter take(int n)
        {
            return class.take(this, n);
        }

        public SeqSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParSeq(SeqSplitter that)
        {
            return class.appendParSeq(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public SeqSplitter reverse()
        {
            return class.reverse(this);
        }

        public Patched patchParSeq(int from, SeqSplitter patchElems, int replaced)
        {
            return class.patchParSeq(this, from, patchElems, replaced);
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

        public SeqSplitter dup()
        {
            return (SeqSplitter)super.dup();
        }

        public Seq split()
        {
            return super.split();
        }

        public Seq psplit(Seq sizes)
        {
            return takeSeq(scala$collection$parallel$SeqSplitter$Taken$$$outer().psplit(sizes), new Serializable() {

                public final SeqSplitter apply(SeqSplitter p, int n)
                {
                    return p.take(n);
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return apply((SeqSplitter)v1, BoxesRunTime.unboxToInt(v2));
                }

                public static final long serialVersionUID = 0L;

            }
);
        }

        public SeqSplitter scala$collection$parallel$SeqSplitter$Taken$$$outer()
        {
            return (SeqSplitter)$outer;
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

        public Taken(int tk)
        {
            super(SeqSplitter.this, tk);
            AugmentedSeqIterator.class.$init$(this);
            class..init.(this);
        }
    }

    public class Mapped extends IterableSplitter.Mapped
        implements SeqSplitter
    {

        public Seq splitWithSignalling()
        {
            return class.splitWithSignalling(this);
        }

        public Seq psplitWithSignalling(Seq sizes)
        {
            return class.psplitWithSignalling(this, sizes);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public SeqSplitter take(int n)
        {
            return class.take(this, n);
        }

        public SeqSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParSeq(SeqSplitter that)
        {
            return class.appendParSeq(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public SeqSplitter reverse()
        {
            return class.reverse(this);
        }

        public Patched patchParSeq(int from, SeqSplitter patchElems, int replaced)
        {
            return class.patchParSeq(this, from, patchElems, replaced);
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

        public SeqSplitter dup()
        {
            return (SeqSplitter)super.dup();
        }

        public Seq split()
        {
            return super.split();
        }

        public Seq psplit(Seq sizes)
        {
            return (Seq)scala$collection$parallel$SeqSplitter$Mapped$$$outer().psplit(sizes).map(new Serializable() {

                public final Mapped apply(SeqSplitter x$10)
                {
                    return x$10.map($outer.f);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((SeqSplitter)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Mapped $outer;

                public 
                {
                    if(Mapped.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Mapped.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public SeqSplitter scala$collection$parallel$SeqSplitter$Mapped$$$outer()
        {
            return (SeqSplitter)$outer;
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

        public final Function1 scala$collection$parallel$SeqSplitter$Mapped$$f;

        public Mapped(Function1 f)
        {
            scala$collection$parallel$SeqSplitter$Mapped$$f = f;
            super(SeqSplitter.this, f);
            AugmentedSeqIterator.class.$init$(this);
            class..init.(this);
        }
    }

    public class Zipped extends IterableSplitter.Zipped
        implements SeqSplitter
    {

        public Seq splitWithSignalling()
        {
            return class.splitWithSignalling(this);
        }

        public Seq psplitWithSignalling(Seq sizes)
        {
            return class.psplitWithSignalling(this, sizes);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public SeqSplitter take(int n)
        {
            return class.take(this, n);
        }

        public SeqSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParSeq(SeqSplitter that)
        {
            return class.appendParSeq(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public SeqSplitter reverse()
        {
            return class.reverse(this);
        }

        public Patched patchParSeq(int from, SeqSplitter patchElems, int replaced)
        {
            return class.patchParSeq(this, from, patchElems, replaced);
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

        public SeqSplitter dup()
        {
            return (SeqSplitter)super.dup();
        }

        public Seq split()
        {
            return super.split();
        }

        public Seq psplit(Seq szs)
        {
            return (Seq)((TraversableLike)scala$collection$parallel$SeqSplitter$Zipped$$$outer().psplit(szs).zip(that().psplit(szs), Seq$.MODULE$.canBuildFrom())).map(new Serializable() {

                public final Zipped apply(Tuple2 p)
                {
                    return ((SeqSplitter)p._1()).zipParSeq((SeqSplitter)p._2());
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
        }

        public SeqSplitter scala$collection$parallel$SeqSplitter$Zipped$$$outer()
        {
            return (SeqSplitter)$outer;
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

        public Zipped(SeqSplitter ti)
        {
            super(SeqSplitter.this, ti);
            AugmentedSeqIterator.class.$init$(this);
            class..init.(this);
        }
    }

    public class Patched
        implements SeqSplitter
    {

        public Seq splitWithSignalling()
        {
            return class.splitWithSignalling(this);
        }

        public Seq psplitWithSignalling(Seq sizes)
        {
            return class.psplitWithSignalling(this, sizes);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public SeqSplitter take(int n)
        {
            return class.take(this, n);
        }

        public SeqSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParSeq(SeqSplitter that)
        {
            return class.appendParSeq(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public SeqSplitter reverse()
        {
            return class.reverse(this);
        }

        public Patched patchParSeq(int from, SeqSplitter patchElems, int replaced)
        {
            return class.patchParSeq(this, from, patchElems, replaced);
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

        public boolean hasNext()
        {
            return trio.hasNext();
        }

        public Object next()
        {
            return trio.next();
        }

        public int remaining()
        {
            return trio.remaining();
        }

        public Patched dup()
        {
            return scala$collection$parallel$SeqSplitter$Patched$$$outer().dup().patchParSeq(from, patch, replaced);
        }

        public Seq split()
        {
            return trio.split();
        }

        public Seq psplit(Seq sizes)
        {
            return trio.psplit(sizes);
        }

        public SeqSplitter scala$collection$parallel$SeqSplitter$Patched$$$outer()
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

        private final int from;
        private final SeqSplitter patch;
        private final int replaced;
        private final Appended trio;
        public final SeqSplitter $outer;
        private Signalling signalDelegate;

        public Patched(int from, SeqSplitter patch, int replaced)
        {
            this.from = from;
            this.patch = patch;
            this.replaced = replaced;
            if(SeqSplitter.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = SeqSplitter.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
                RemainsIterator.class.$init$(this);
                AugmentedIterableIterator.class.$init$(this);
                scala.collection.generic.DelegatedSignalling.class.$init$(this);
                IterableSplitter.class.$init$(this);
                AugmentedSeqIterator.class.$init$(this);
                class..init.(this);
                signalDelegate_$eq(SeqSplitter.this.signalDelegate());
                Seq pits;
                trio = ((SeqSplitter)(pits = SeqSplitter.this.psplit(Predef$.MODULE$.wrapIntArray(new int[] {
                    from, replaced, SeqSplitter.this.remaining() - from - replaced
                }))).apply(0)).appendParSeq(patch).appendParSeq((SeqSplitter)pits.apply(2));
                return;
            }
        }
    }

    public class Appended extends IterableSplitter.Appended
        implements SeqSplitter
    {

        public Seq splitWithSignalling()
        {
            return class.splitWithSignalling(this);
        }

        public Seq psplitWithSignalling(Seq sizes)
        {
            return class.psplitWithSignalling(this, sizes);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public SeqSplitter take(int n)
        {
            return class.take(this, n);
        }

        public SeqSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParSeq(SeqSplitter that)
        {
            return class.appendParSeq(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public SeqSplitter reverse()
        {
            return class.reverse(this);
        }

        public Patched patchParSeq(int from, SeqSplitter patchElems, int replaced)
        {
            return class.patchParSeq(this, from, patchElems, replaced);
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

        public SeqSplitter dup()
        {
            return (SeqSplitter)super.dup();
        }

        public Seq split()
        {
            return super.split();
        }

        public Seq psplit(Seq sizes)
        {
            if(!firstNonEmpty()) goto _L2; else goto _L1
_L1:
            BooleanRef appendMiddle;
            Tuple2 tuple2_3;
            int selfrem = scala$collection$parallel$SeqSplitter$Appended$$$outer().remaining();
            appendMiddle = new BooleanRef(false);
            Seq szcum = (Seq)sizes.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$11, int x$12)
                {
                    return x$11 + x$12;
                }

                public int apply$mcIII$sp(int x$11, int x$12)
                {
                    return x$11 + x$12;
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2)));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
            Seq splitsizes = (Seq)((TraversableLike)sizes.zip((GenIterable)((IterableLike)szcum.init()).zip((GenIterable)szcum.tail(), Seq$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom())).flatMap(new Serializable(selfrem, appendMiddle) {

                public final Seq apply(Tuple2 t)
                {
                    if(t == null || t._2() == null) goto _L2; else goto _L1
_L1:
                    int from;
                    int until;
                    int sz;
                    Tuple3 tuple3 = new Tuple3(BoxesRunTime.boxToInteger(t._1$mcI$sp()), BoxesRunTime.boxToInteger(((Tuple2)t._2())._1$mcI$sp()), BoxesRunTime.boxToInteger(((Tuple2)t._2())._2$mcI$sp()));
                    sz = BoxesRunTime.unboxToInt(tuple3._1());
                    from = BoxesRunTime.unboxToInt(tuple3._2());
                    until = BoxesRunTime.unboxToInt(tuple3._3());
                    if(from >= selfrem$1 || until <= selfrem$1) goto _L4; else goto _L3
_L3:
                    appendMiddle$1.elem = true;
                    (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapIntArray(new int[] {
                        selfrem$1 - from, until - selfrem$1
                    }));
                      goto _L5
_L4:
                    (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapIntArray(new int[] {
                        sz
                    }));
_L5:
                    return;
_L2:
                    throw new MatchError(t);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final int selfrem$1;
                private final BooleanRef appendMiddle$1;

                public 
                {
                    this.selfrem$1 = selfrem$1;
                    this.appendMiddle$1 = appendMiddle$1;
                    super();
                }
            }
, Seq$.MODULE$.canBuildFrom());
            tuple2_3 = ((TraversableLike)splitsizes.zip((GenIterable)szcum.init(), Seq$.MODULE$.canBuildFrom())).span(new Serializable(selfrem) {

                public final boolean apply(Tuple2 x$14)
                {
                    return x$14._2$mcI$sp() < selfrem$1;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;
                private final int selfrem$1;

                public 
                {
                    this.selfrem$1 = selfrem$1;
                    super();
                }
            }
);
            if(tuple2_3 == null) goto _L4; else goto _L3
_L3:
            Tuple2 tuple2_2;
            Tuple2 tuple2 = new Tuple2(tuple2_3._1(), tuple2_3._2());
            Seq selfszfrom = (Seq)tuple2._1();
            Seq thatszfrom = (Seq)tuple2._2();
            tuple2_2 = new Tuple2(selfszfrom.map(new Serializable() {

                public final int apply(Tuple2 x$16)
                {
                    return x$16._1$mcI$sp();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToInteger(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()), thatszfrom.map(new Serializable() {

                public final int apply(Tuple2 x$17)
                {
                    return x$17._1$mcI$sp();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToInteger(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()));
            if(tuple2_2 == null) goto _L6; else goto _L5
_L5:
            Seq selfs;
            Seq thats;
            Tuple2 tuple2_1 = new Tuple2(tuple2_2._1(), tuple2_2._2());
            Seq selfsizes = (Seq)tuple2_1._1();
            Seq thatsizes = (Seq)tuple2_1._2();
            selfs = scala$collection$parallel$SeqSplitter$Appended$$$outer().psplit(selfsizes);
            thats = ((SeqSplitter)that()).psplit(thatsizes);
            appendMiddle.elem ? (Seq)((TraversableLike)((TraversableLike)selfs.init()).$plus$plus(Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Appended[] {
                ((SeqSplitter)selfs.last()).appendParSeq((SeqSplitter)thats.head())
            }))), Seq$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)thats.tail(), Seq$.MODULE$.canBuildFrom()) : (Seq)selfs.$plus$plus(thats, Seq$.MODULE$.canBuildFrom());
              goto _L7
_L6:
            throw new MatchError(tuple2_2);
_L4:
            throw new MatchError(tuple2_3);
_L2:
            ((SeqSplitter)curr()).psplit(sizes);
_L7:
            return;
        }

        public SeqSplitter scala$collection$parallel$SeqSplitter$Appended$$$outer()
        {
            return (SeqSplitter)$outer;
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

        public Appended(SeqSplitter it)
        {
            super(SeqSplitter.this, it);
            AugmentedSeqIterator.class.$init$(this);
            class..init.(this);
        }
    }

    public class ZippedAll extends IterableSplitter.ZippedAll
        implements SeqSplitter
    {
        private class class
        {

            public static Seq splitWithSignalling(SeqSplitter $this)
            {
                Seq pits = $this.split();
                pits.foreach($this. new Serializable() {

                    public final void apply(SeqSplitter x$8)
                    {
                        x$8.signalDelegate_$eq($outer.signalDelegate());
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((SeqSplitter)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final SeqSplitter $outer;

            public 
            {
                if(SeqSplitter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SeqSplitter.this;
                    super();
                    return;
                }
            }
                }
);
                return pits;
            }

            public static Seq psplitWithSignalling(SeqSplitter $this, Seq sizes)
            {
                Seq pits = $this.psplit(sizes);
                pits.foreach($this. new Serializable() {

                    public final void apply(SeqSplitter x$9)
                    {
                        x$9.signalDelegate_$eq($outer.signalDelegate());
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((SeqSplitter)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final SeqSplitter $outer;

            public 
            {
                if(SeqSplitter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SeqSplitter.this;
                    super();
                    return;
                }
            }
                }
);
                return pits;
            }

            public static Taken newTaken(SeqSplitter $this, int until)
            {
                return $this. new Taken(until);
            }

            public static SeqSplitter take(SeqSplitter $this, int n)
            {
                return $this.newTaken(n);
            }

            public static SeqSplitter slice(SeqSplitter $this, int from1, int until1)
            {
                return (SeqSplitter)$this.newSliceInternal($this.newTaken(until1), from1);
            }

            public static Mapped map(SeqSplitter $this, Function1 f)
            {
                return $this. new Mapped(f);
            }

            public static Appended appendParSeq(SeqSplitter $this, SeqSplitter that)
            {
                return $this. new Appended(that);
            }

            public static Zipped zipParSeq(SeqSplitter $this, SeqSplitter that)
            {
                return $this. new Zipped(that);
            }

            public static ZippedAll zipAllParSeq(SeqSplitter $this, SeqSplitter that, Object thisElem, Object thatElem)
            {
                return $this. new ZippedAll(that, thisElem, thatElem);
            }

            public static SeqSplitter reverse(SeqSplitter $this)
            {
                ParArray pa = (ParArray)ParArray$.MODULE$.fromTraversables(Predef$.MODULE$.genericWrapArray(new GenTraversableOnce[] {
                    $this
                })).reverse();
                return $this. new scala.collection.parallel.mutable.ParArray.ParArrayIterator(pa) {

                    public SeqSplitter reverse()
                    {
                        return $outer;
                    }

                    private final SeqSplitter $outer;

            public 
            {
                if(SeqSplitter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SeqSplitter.this;
                    super(pa$1, pa$1.ParArrayIterator().$lessinit$greater$default$1(), pa$1.ParArrayIterator().$lessinit$greater$default$2(), pa$1.ParArrayIterator().$lessinit$greater$default$3());
                    return;
                }
            }
                }
;
            }

            public static Patched patchParSeq(SeqSplitter $this, int from, SeqSplitter patchElems, int replaced)
            {
                return $this. new Patched(from, patchElems, replaced);
            }

            public static void $init$(SeqSplitter seqsplitter)
            {
            }
        }


        public Seq splitWithSignalling()
        {
            return class.splitWithSignalling(this);
        }

        public Seq psplitWithSignalling(Seq sizes)
        {
            return class.psplitWithSignalling(this, sizes);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public SeqSplitter take(int n)
        {
            return class.take(this, n);
        }

        public SeqSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParSeq(SeqSplitter that)
        {
            return class.appendParSeq(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public SeqSplitter reverse()
        {
            return class.reverse(this);
        }

        public Patched patchParSeq(int from, SeqSplitter patchElems, int replaced)
        {
            return class.patchParSeq(this, from, patchElems, replaced);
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

        public SeqSplitter dup()
        {
            return (SeqSplitter)super.dup();
        }

        private Tuple2 patchem()
        {
            int selfrem = scala$collection$parallel$SeqSplitter$ZippedAll$$$outer().remaining();
            int thatrem = that().remaining();
            SeqSplitter thisit = ((SeqSplitter) (selfrem >= thatrem ? scala$collection$parallel$SeqSplitter$ZippedAll$$$outer() : ((SeqSplitter) (scala$collection$parallel$SeqSplitter$ZippedAll$$$outer().appendParSeq(package$.MODULE$.repetition(thiselem(), thatrem - selfrem).splitter())))));
            SeqSplitter thatit = ((SeqSplitter) (selfrem <= thatrem ? that() : ((SeqSplitter) (that().appendParSeq(package$.MODULE$.repetition(thatelem(), selfrem - thatrem).splitter())))));
            return new Tuple2(thisit, thatit);
        }

        public Seq split()
        {
            Tuple2 tuple2_1 = patchem();
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                SeqSplitter thisit = (SeqSplitter)tuple2._1();
                SeqSplitter thatit = (SeqSplitter)tuple2._2();
                Zipped zipped = thisit.zipParSeq(thatit);
                return zipped.split();
            } else
            {
                throw new MatchError(tuple2_1);
            }
        }

        public Seq psplit(Seq sizes)
        {
            Tuple2 tuple2_1 = patchem();
            if(tuple2_1 != null)
            {
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                SeqSplitter thisit = (SeqSplitter)tuple2._1();
                SeqSplitter thatit = (SeqSplitter)tuple2._2();
                Zipped zipped = thisit.zipParSeq(thatit);
                return zipped.psplit(sizes);
            } else
            {
                throw new MatchError(tuple2_1);
            }
        }

        public SeqSplitter scala$collection$parallel$SeqSplitter$ZippedAll$$$outer()
        {
            return (SeqSplitter)$outer;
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

        public ZippedAll(SeqSplitter ti, Object thise, Object thate)
        {
            super(SeqSplitter.this, ti, thise, thate);
            AugmentedSeqIterator.class.$init$(this);
            class..init.(this);
        }
    }


    public abstract SeqSplitter dup();

    public abstract Seq split();

    public abstract Seq psplit(Seq seq);

    public abstract Seq splitWithSignalling();

    public abstract Seq psplitWithSignalling(Seq seq);

    public abstract int remaining();

    public abstract Taken newTaken(int i);

    public abstract SeqSplitter take(int i);

    public abstract SeqSplitter slice(int i, int j);

    public abstract Mapped map(Function1 function1);

    public abstract Appended appendParSeq(SeqSplitter seqsplitter);

    public abstract Zipped zipParSeq(SeqSplitter seqsplitter);

    public abstract ZippedAll zipAllParSeq(SeqSplitter seqsplitter, Object obj, Object obj1);

    public abstract SeqSplitter reverse();

    public abstract Patched patchParSeq(int i, SeqSplitter seqsplitter, int j);
}
