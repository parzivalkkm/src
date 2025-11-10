// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel:
//            IterableSplitter, ParIterable, SeqSplitter, Combiner, 
//            RemainsIterator

public class BufferSplitter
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

    public ArrayBuffer scala$collection$parallel$BufferSplitter$$buffer()
    {
        return scala$collection$parallel$BufferSplitter$$buffer;
    }

    public int scala$collection$parallel$BufferSplitter$$index()
    {
        return scala$collection$parallel$BufferSplitter$$index;
    }

    private void scala$collection$parallel$BufferSplitter$$index_$eq(int x$1)
    {
        scala$collection$parallel$BufferSplitter$$index = x$1;
    }

    public int scala$collection$parallel$BufferSplitter$$until()
    {
        return scala$collection$parallel$BufferSplitter$$until;
    }

    public boolean hasNext()
    {
        return scala$collection$parallel$BufferSplitter$$index() < scala$collection$parallel$BufferSplitter$$until();
    }

    public Object next()
    {
        Object r = scala$collection$parallel$BufferSplitter$$buffer().apply(scala$collection$parallel$BufferSplitter$$index());
        scala$collection$parallel$BufferSplitter$$index_$eq(scala$collection$parallel$BufferSplitter$$index() + 1);
        return r;
    }

    public int remaining()
    {
        return scala$collection$parallel$BufferSplitter$$until() - scala$collection$parallel$BufferSplitter$$index();
    }

    public BufferSplitter dup()
    {
        return new BufferSplitter(scala$collection$parallel$BufferSplitter$$buffer(), scala$collection$parallel$BufferSplitter$$index(), scala$collection$parallel$BufferSplitter$$until(), signalDelegate());
    }

    public Seq split()
    {
        if(remaining() <= 1) goto _L2; else goto _L1
_L1:
        int divsz = (scala$collection$parallel$BufferSplitter$$until() - scala$collection$parallel$BufferSplitter$$index()) / 2;
        (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new BufferSplitter[] {
            new BufferSplitter(scala$collection$parallel$BufferSplitter$$buffer(), scala$collection$parallel$BufferSplitter$$index(), scala$collection$parallel$BufferSplitter$$index() + divsz, signalDelegate()), new BufferSplitter(scala$collection$parallel$BufferSplitter$$buffer(), scala$collection$parallel$BufferSplitter$$index() + divsz, scala$collection$parallel$BufferSplitter$$until(), signalDelegate())
        })));
          goto _L3
_L2:
        (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new BufferSplitter[] {
            this
        })));
_L3:
        return;
    }

    public String debugInformation()
    {
        return buildString(new Serializable() {

            public final void apply(Function1 append)
            {
                append.apply("---------------");
                append.apply("Buffer iterator");
                append.apply((new StringBuilder()).append("buffer: ").append($outer.scala$collection$parallel$BufferSplitter$$buffer()).toString());
                append.apply((new StringBuilder()).append("index: ").append(BoxesRunTime.boxToInteger($outer.scala$collection$parallel$BufferSplitter$$index())).toString());
                append.apply((new StringBuilder()).append("until: ").append(BoxesRunTime.boxToInteger($outer.scala$collection$parallel$BufferSplitter$$until())).toString());
                append.apply("---------------");
            }

            public final volatile Object apply(Object v1)
            {
                apply((Function1)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final BufferSplitter $outer;

            public 
            {
                if(BufferSplitter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BufferSplitter.this;
                    super();
                    return;
                }
            }
        }
);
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

    public volatile IterableSplitter dup()
    {
        return dup();
    }

    public BufferSplitter(ArrayBuffer buffer, int index, int until, Signalling _sigdel)
    {
        scala$collection$parallel$BufferSplitter$$buffer = buffer;
        scala$collection$parallel$BufferSplitter$$index = index;
        scala$collection$parallel$BufferSplitter$$until = until;
        super();
        scala.collection.GenTraversableOnce.class.$init$(this);
        scala.collection.TraversableOnce.class.$init$(this);
        scala.collection.Iterator.class.$init$(this);
        RemainsIterator.class.$init$(this);
        AugmentedIterableIterator.class.$init$(this);
        scala.collection.generic.DelegatedSignalling.class.$init$(this);
        IterableSplitter.class.$init$(this);
        signalDelegate_$eq(_sigdel);
    }

    private final ArrayBuffer scala$collection$parallel$BufferSplitter$$buffer;
    private int scala$collection$parallel$BufferSplitter$$index;
    private final int scala$collection$parallel$BufferSplitter$$until;
    private Signalling signalDelegate;
}
