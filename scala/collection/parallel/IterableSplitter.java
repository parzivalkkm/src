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
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel:
//            AugmentedIterableIterator, Splitter, ParIterable, SeqSplitter, 
//            Combiner, RemainsIterator, package$

public interface IterableSplitter
    extends AugmentedIterableIterator, Splitter, DelegatedSignalling
{
    public class Taken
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
            return class.splitWithSignalling(this);
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return class.debugInformation(this);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public Taken newSliceInternal(Taken it, int from1)
        {
            return class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter take(int n)
        {
            return class.take(this, n);
        }

        public IterableSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParIterable(IterableSplitter that)
        {
            return class.appendParIterable(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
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

        public int remaining()
        {
            return remaining;
        }

        public void remaining_$eq(int x$1)
        {
            remaining = x$1;
        }

        public boolean hasNext()
        {
            return remaining() > 0;
        }

        public Object next()
        {
            remaining_$eq(remaining() - 1);
            return scala$collection$parallel$IterableSplitter$Taken$$$outer().next();
        }

        public IterableSplitter dup()
        {
            return scala$collection$parallel$IterableSplitter$Taken$$$outer().dup().take(taken);
        }

        public Seq split()
        {
            return takeSeq(scala$collection$parallel$IterableSplitter$Taken$$$outer().split(), new Serializable() {

                public final IterableSplitter apply(IterableSplitter p, int n)
                {
                    return p.take(n);
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return apply((IterableSplitter)v1, BoxesRunTime.unboxToInt(v2));
                }

                public static final long serialVersionUID = 0L;

            }
);
        }

        public Seq takeSeq(Seq sq, Function2 taker)
        {
            Seq sizes = (Seq)sq.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$2, IterableSplitter x$3)
                {
                    return x$2 + x$3.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (IterableSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
            Seq shortened = (Seq)((TraversableLike)sq.zip((GenIterable)((IterableLike)sizes.init()).zip((GenIterable)sizes.tail(), Seq$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$1)
                {
                    boolean flag;
                    if(check$ifrefutable$1 != null && check$ifrefutable$1._2() != null)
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
).map(new Serializable(taker) {

                public final IterableSplitter apply(Tuple2 x$4)
                {
                    if(x$4 != null && x$4._2() != null)
                        return ((Tuple2)x$4._2())._2$mcI$sp() >= $outer.remaining() ? (IterableSplitter)taker$1.apply(x$4._1(), BoxesRunTime.boxToInteger($outer.remaining() - ((Tuple2)x$4._2())._1$mcI$sp())) : (IterableSplitter)x$4._1();
                    else
                        throw new MatchError(x$4);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Taken $outer;
                private final Function2 taker$1;

                public 
                {
                    if(Taken.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Taken.this;
                        this.taker$1 = taker$1;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
            return (Seq)shortened.filter(new Serializable() {

                public final boolean apply(IterableSplitter x$5)
                {
                    return x$5.remaining() > 0;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((IterableSplitter)v1));
                }

                public static final long serialVersionUID = 0L;

            }
);
        }

        public IterableSplitter scala$collection$parallel$IterableSplitter$Taken$$$outer()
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

        private final int taken;
        private int remaining;
        public final IterableSplitter $outer;
        private Signalling signalDelegate;

        public Taken(int taken)
        {
            this.taken = taken;
            if(IterableSplitter.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = IterableSplitter.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
                RemainsIterator.class.$init$(this);
                AugmentedIterableIterator.class.$init$(this);
                scala.collection.generic.DelegatedSignalling.class.$init$(this);
                class..init.(this);
                Predef$ predef$ = Predef$.MODULE$;
                remaining = RichInt$.MODULE$.min$extension(taken, IterableSplitter.this.remaining());
                return;
            }
        }
    }

    public class Mapped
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
            return class.splitWithSignalling(this);
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return class.debugInformation(this);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public Taken newSliceInternal(Taken it, int from1)
        {
            return class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter take(int n)
        {
            return class.take(this, n);
        }

        public IterableSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParIterable(IterableSplitter that)
        {
            return class.appendParIterable(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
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
            return scala$collection$parallel$IterableSplitter$Mapped$$$outer().hasNext();
        }

        public Object next()
        {
            return scala$collection$parallel$IterableSplitter$Mapped$$f.apply(scala$collection$parallel$IterableSplitter$Mapped$$$outer().next());
        }

        public int remaining()
        {
            return scala$collection$parallel$IterableSplitter$Mapped$$$outer().remaining();
        }

        public IterableSplitter dup()
        {
            return scala$collection$parallel$IterableSplitter$Mapped$$$outer().dup().map(scala$collection$parallel$IterableSplitter$Mapped$$f);
        }

        public Seq split()
        {
            return (Seq)scala$collection$parallel$IterableSplitter$Mapped$$$outer().split().map(new Serializable() {

                public final Mapped apply(IterableSplitter x$6)
                {
                    return x$6.map($outer.f);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((IterableSplitter)v1);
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

        public IterableSplitter scala$collection$parallel$IterableSplitter$Mapped$$$outer()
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

        public final Function1 scala$collection$parallel$IterableSplitter$Mapped$$f;
        public final IterableSplitter $outer;
        private Signalling signalDelegate;

        public Mapped(Function1 f)
        {
            scala$collection$parallel$IterableSplitter$Mapped$$f = f;
            if(IterableSplitter.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = IterableSplitter.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
                RemainsIterator.class.$init$(this);
                AugmentedIterableIterator.class.$init$(this);
                scala.collection.generic.DelegatedSignalling.class.$init$(this);
                class..init.(this);
                signalDelegate_$eq(IterableSplitter.this.signalDelegate());
                return;
            }
        }
    }

    public class Zipped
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
            return class.splitWithSignalling(this);
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return class.debugInformation(this);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public Taken newSliceInternal(Taken it, int from1)
        {
            return class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter take(int n)
        {
            return class.take(this, n);
        }

        public IterableSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParIterable(IterableSplitter that)
        {
            return class.appendParIterable(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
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

        public SeqSplitter that()
        {
            return that;
        }

        public boolean hasNext()
        {
            return scala$collection$parallel$IterableSplitter$Zipped$$$outer().hasNext() && that().hasNext();
        }

        public Tuple2 next()
        {
            return new Tuple2(scala$collection$parallel$IterableSplitter$Zipped$$$outer().next(), that().next());
        }

        public int remaining()
        {
            int i = scala$collection$parallel$IterableSplitter$Zipped$$$outer().remaining();
            Predef$ predef$ = Predef$.MODULE$;
            return RichInt$.MODULE$.min$extension(i, that().remaining());
        }

        public IterableSplitter dup()
        {
            return scala$collection$parallel$IterableSplitter$Zipped$$$outer().dup().zipParSeq(that());
        }

        public Seq split()
        {
            Seq selfs = scala$collection$parallel$IterableSplitter$Zipped$$$outer().split();
            Seq sizes = (Seq)selfs.map(new Serializable() {

                public final int apply(IterableSplitter x$7)
                {
                    return x$7.remaining();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToInteger(apply((IterableSplitter)v1));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
            Seq thats = that().psplit(sizes);
            return (Seq)((TraversableLike)selfs.zip(thats, Seq$.MODULE$.canBuildFrom())).map(new Serializable() {

                public final Zipped apply(Tuple2 p)
                {
                    return ((IterableSplitter)p._1()).zipParSeq((SeqSplitter)p._2());
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
        }

        public IterableSplitter scala$collection$parallel$IterableSplitter$Zipped$$$outer()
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

        public volatile Object next()
        {
            return next();
        }

        private final SeqSplitter that;
        public final IterableSplitter $outer;
        private Signalling signalDelegate;

        public Zipped(SeqSplitter that)
        {
            this.that = that;
            if(IterableSplitter.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = IterableSplitter.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
                RemainsIterator.class.$init$(this);
                AugmentedIterableIterator.class.$init$(this);
                scala.collection.generic.DelegatedSignalling.class.$init$(this);
                class..init.(this);
                signalDelegate_$eq(IterableSplitter.this.signalDelegate());
                return;
            }
        }
    }

    public class Appended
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
            return class.splitWithSignalling(this);
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return class.debugInformation(this);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public Taken newSliceInternal(Taken it, int from1)
        {
            return class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter take(int n)
        {
            return class.take(this, n);
        }

        public IterableSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParIterable(IterableSplitter that)
        {
            return class.appendParIterable(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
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

        public IterableSplitter that()
        {
            return that;
        }

        public IterableSplitter curr()
        {
            return curr;
        }

        public void curr_$eq(IterableSplitter x$1)
        {
            curr = x$1;
        }

        public boolean hasNext()
        {
            if(!curr().hasNext()) goto _L2; else goto _L1
_L1:
            true;
              goto _L3
_L2:
            if(curr() != scala$collection$parallel$IterableSplitter$Appended$$$outer()) goto _L5; else goto _L4
_L4:
            curr_$eq(that());
            curr().hasNext();
              goto _L3
_L5:
            false;
_L3:
            return;
        }

        public Object next()
        {
            if(curr() != scala$collection$parallel$IterableSplitter$Appended$$$outer()) goto _L2; else goto _L1
_L1:
            hasNext();
            curr().next();
              goto _L3
_L2:
            curr().next();
_L3:
            return;
        }

        public int remaining()
        {
            return curr() != scala$collection$parallel$IterableSplitter$Appended$$$outer() ? curr().remaining() : curr().remaining() + that().remaining();
        }

        public boolean firstNonEmpty()
        {
            return curr() == scala$collection$parallel$IterableSplitter$Appended$$$outer() && curr().hasNext();
        }

        public IterableSplitter dup()
        {
            return scala$collection$parallel$IterableSplitter$Appended$$$outer().dup().appendParIterable(that());
        }

        public Seq split()
        {
            return firstNonEmpty() ? (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new IterableSplitter[] {
                curr(), that()
            }))) : curr().split();
        }

        public IterableSplitter scala$collection$parallel$IterableSplitter$Appended$$$outer()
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

        private final IterableSplitter that;
        private IterableSplitter curr;
        public final IterableSplitter $outer;
        private Signalling signalDelegate;

        public Appended(IterableSplitter that)
        {
            this.that = that;
            if(IterableSplitter.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = IterableSplitter.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
                RemainsIterator.class.$init$(this);
                AugmentedIterableIterator.class.$init$(this);
                scala.collection.generic.DelegatedSignalling.class.$init$(this);
                class..init.(this);
                signalDelegate_$eq(IterableSplitter.this.signalDelegate());
                curr = IterableSplitter.this;
                return;
            }
        }
    }

    public class ZippedAll
        implements IterableSplitter
    {
        private class class
        {

            public static Seq splitWithSignalling(IterableSplitter $this)
            {
                Seq pits = $this.split();
                pits.foreach($this. new Serializable() {

                    public final void apply(IterableSplitter x$1)
                    {
                        x$1.signalDelegate_$eq($outer.signalDelegate());
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((IterableSplitter)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final IterableSplitter $outer;

            public 
            {
                if(IterableSplitter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableSplitter.this;
                    super();
                    return;
                }
            }
                }
);
                return pits;
            }

            public static boolean shouldSplitFurther(IterableSplitter $this, ParIterable coll, int parallelismLevel)
            {
                return $this.remaining() > package$.MODULE$.thresholdFromSize(coll.size(), parallelismLevel);
            }

            public static String buildString(IterableSplitter $this, Function1 closure)
            {
                ObjectRef output = new ObjectRef("");
                closure.apply($this. new Serializable(output) {

                    public final void apply(String s)
                    {
                        class.appendln._mth1($outer, s, output$1);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((String)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final IterableSplitter $outer;
                    private final ObjectRef output$1;

            public 
            {
                if(IterableSplitter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = IterableSplitter.this;
                    this.output$1 = output$1;
                    super();
                    return;
                }
            }
                }
);
                return (String)output.elem;
            }

            public static String debugInformation(IterableSplitter $this)
            {
                return (new StringBuilder()).append("Parallel iterator: ").append($this.getClass()).toString();
            }

            public static Taken newTaken(IterableSplitter $this, int until)
            {
                return $this. new Taken(until);
            }

            public static Taken newSliceInternal(IterableSplitter $this, Taken it, int from1)
            {
                for(int count = from1; count > 0 && it.hasNext(); count--)
                    it.next();

                return it;
            }

            public static IterableSplitter take(IterableSplitter $this, int n)
            {
                return $this.newTaken(n);
            }

            public static IterableSplitter slice(IterableSplitter $this, int from1, int until1)
            {
                return $this.newSliceInternal($this.newTaken(until1), from1);
            }

            public static Mapped map(IterableSplitter $this, Function1 f)
            {
                return $this. new Mapped(f);
            }

            public static Appended appendParIterable(IterableSplitter $this, IterableSplitter that)
            {
                return $this. new Appended(that);
            }

            public static Zipped zipParSeq(IterableSplitter $this, SeqSplitter that)
            {
                return $this. new Zipped(that);
            }

            public static ZippedAll zipAllParSeq(IterableSplitter $this, SeqSplitter that, Object thisElem, Object thatElem)
            {
                return $this. new ZippedAll(that, thisElem, thatElem);
            }

            public static final void appendln$1(IterableSplitter $this, String s, ObjectRef output$1)
            {
                output$1.elem = (new StringBuilder()).append((String)output$1.elem).append((new StringBuilder()).append(s).append("\n").toString()).toString();
            }

            public static void $init$(IterableSplitter $this)
            {
                $this.signalDelegate_$eq(IdleSignalling$.MODULE$);
            }
        }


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
            return class.splitWithSignalling(this);
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return class.debugInformation(this);
        }

        public Taken newTaken(int until)
        {
            return class.newTaken(this, until);
        }

        public Taken newSliceInternal(Taken it, int from1)
        {
            return class.newSliceInternal(this, it, from1);
        }

        public IterableSplitter take(int n)
        {
            return class.take(this, n);
        }

        public IterableSplitter slice(int from1, int until1)
        {
            return class.slice(this, from1, until1);
        }

        public Mapped map(Function1 f)
        {
            return class.map(this, f);
        }

        public Appended appendParIterable(IterableSplitter that)
        {
            return class.appendParIterable(this, that);
        }

        public Zipped zipParSeq(SeqSplitter that)
        {
            return class.zipParSeq(this, that);
        }

        public ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return class.zipAllParSeq(this, that, thisElem, thatElem);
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

        public SeqSplitter that()
        {
            return that;
        }

        public Object thiselem()
        {
            return thiselem;
        }

        public Object thatelem()
        {
            return thatelem;
        }

        public boolean hasNext()
        {
            return scala$collection$parallel$IterableSplitter$ZippedAll$$$outer().hasNext() || that().hasNext();
        }

        public Tuple2 next()
        {
            return scala$collection$parallel$IterableSplitter$ZippedAll$$$outer().hasNext() ? that().hasNext() ? new Tuple2(scala$collection$parallel$IterableSplitter$ZippedAll$$$outer().next(), that().next()) : new Tuple2(scala$collection$parallel$IterableSplitter$ZippedAll$$$outer().next(), thatelem()) : new Tuple2(thiselem(), that().next());
        }

        public int remaining()
        {
            int i = scala$collection$parallel$IterableSplitter$ZippedAll$$$outer().remaining();
            Predef$ predef$ = Predef$.MODULE$;
            return RichInt$.MODULE$.max$extension(i, that().remaining());
        }

        public IterableSplitter dup()
        {
            return scala$collection$parallel$IterableSplitter$ZippedAll$$$outer().dup().zipAllParSeq(that(), thiselem(), thatelem());
        }

        public Seq split()
        {
            int selfrem = scala$collection$parallel$IterableSplitter$ZippedAll$$$outer().remaining();
            int thatrem = that().remaining();
            IterableSplitter thisit = ((IterableSplitter) (selfrem >= thatrem ? scala$collection$parallel$IterableSplitter$ZippedAll$$$outer() : ((IterableSplitter) (scala$collection$parallel$IterableSplitter$ZippedAll$$$outer().appendParIterable(package$.MODULE$.repetition(thiselem(), thatrem - selfrem).splitter())))));
            SeqSplitter thatit = ((SeqSplitter) (selfrem <= thatrem ? that() : ((SeqSplitter) (that().appendParSeq(package$.MODULE$.repetition(thatelem(), selfrem - thatrem).splitter())))));
            Zipped zipped = thisit.zipParSeq(thatit);
            return zipped.split();
        }

        public IterableSplitter scala$collection$parallel$IterableSplitter$ZippedAll$$$outer()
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

        public volatile Object next()
        {
            return next();
        }

        private final SeqSplitter that;
        private final Object thiselem;
        private final Object thatelem;
        public final IterableSplitter $outer;
        private Signalling signalDelegate;

        public ZippedAll(SeqSplitter that, Object thiselem, Object thatelem)
        {
            this.that = that;
            this.thiselem = thiselem;
            this.thatelem = thatelem;
            if(IterableSplitter.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = IterableSplitter.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
                RemainsIterator.class.$init$(this);
                AugmentedIterableIterator.class.$init$(this);
                scala.collection.generic.DelegatedSignalling.class.$init$(this);
                class..init.(this);
                signalDelegate_$eq(IterableSplitter.this.signalDelegate());
                return;
            }
        }
    }


    public abstract Signalling signalDelegate();

    public abstract void signalDelegate_$eq(Signalling signalling);

    public abstract IterableSplitter dup();

    public abstract Seq split();

    public abstract Seq splitWithSignalling();

    public abstract boolean shouldSplitFurther(ParIterable pariterable, int i);

    public abstract int remaining();

    public abstract String buildString(Function1 function1);

    public abstract String debugInformation();

    public abstract Taken newTaken(int i);

    public abstract Taken newSliceInternal(Taken taken, int i);

    public abstract IterableSplitter take(int i);

    public abstract IterableSplitter slice(int i, int j);

    public abstract Mapped map(Function1 function1);

    public abstract Appended appendParIterable(IterableSplitter iterablesplitter);

    public abstract Zipped zipParSeq(SeqSplitter seqsplitter);

    public abstract ZippedAll zipAllParSeq(SeqSplitter seqsplitter, Object obj, Object obj1);
}
