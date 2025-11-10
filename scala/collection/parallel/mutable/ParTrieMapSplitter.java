// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParTrieMap.scala

package scala.collection.parallel.mutable;

import scala.*;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.concurrent.TrieMap;
import scala.collection.concurrent.TrieMapIterator;
import scala.collection.generic.Signalling;
import scala.collection.mutable.Builder;
import scala.collection.parallel.*;
import scala.math.Numeric;
import scala.math.Ordering;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParTrieMap

public class ParTrieMapSplitter extends TrieMapIterator
    implements IterableSplitter
{

    private int totalsize$lzycompute()
    {
        ParTrieMapSplitter partriemapsplitter = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            totalsize = ct.par().size();
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return totalsize;
        partriemapsplitter;
        JVM INSTR monitorexit ;
        throw ;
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
        return scala.collection.parallel.IterableSplitter.class.splitWithSignalling(this);
    }

    public String buildString(Function1 closure)
    {
        return scala.collection.parallel.IterableSplitter.class.buildString(this, closure);
    }

    public String debugInformation()
    {
        return scala.collection.parallel.IterableSplitter.class.debugInformation(this);
    }

    public scala.collection.parallel.IterableSplitter.Taken newTaken(int until)
    {
        return scala.collection.parallel.IterableSplitter.class.newTaken(this, until);
    }

    public scala.collection.parallel.IterableSplitter.Taken newSliceInternal(scala.collection.parallel.IterableSplitter.Taken it, int from1)
    {
        return scala.collection.parallel.IterableSplitter.class.newSliceInternal(this, it, from1);
    }

    public IterableSplitter take(int n)
    {
        return scala.collection.parallel.IterableSplitter.class.take(this, n);
    }

    public IterableSplitter slice(int from1, int until1)
    {
        return scala.collection.parallel.IterableSplitter.class.slice(this, from1, until1);
    }

    public scala.collection.parallel.IterableSplitter.Mapped map(Function1 f)
    {
        return scala.collection.parallel.IterableSplitter.class.map(this, f);
    }

    public scala.collection.parallel.IterableSplitter.Appended appendParIterable(IterableSplitter that)
    {
        return scala.collection.parallel.IterableSplitter.class.appendParIterable(this, that);
    }

    public scala.collection.parallel.IterableSplitter.Zipped zipParSeq(SeqSplitter that)
    {
        return scala.collection.parallel.IterableSplitter.class.zipParSeq(this, that);
    }

    public scala.collection.parallel.IterableSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
    {
        return scala.collection.parallel.IterableSplitter.class.zipAllParSeq(this, that, thisElem, thatElem);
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

    public int totalsize()
    {
        return bitmap$0 ? totalsize : totalsize$lzycompute();
    }

    public int iterated()
    {
        return iterated;
    }

    public void iterated_$eq(int x$1)
    {
        iterated = x$1;
    }

    public ParTrieMapSplitter newIterator(int _lev, TrieMap _ct, boolean _mustInit)
    {
        return new ParTrieMapSplitter(_lev, _ct, _mustInit);
    }

    public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
    {
        int maxsplits = 3 + Integer.highestOneBit(parallelismLevel);
        return level() < maxsplits;
    }

    public ParTrieMapSplitter dup()
    {
        ParTrieMapSplitter it = newIterator(0, ct, false);
        dupTo(it);
        it.iterated_$eq(iterated());
        return it;
    }

    public Tuple2 next()
    {
        iterated_$eq(iterated() + 1);
        return super.next();
    }

    public Seq split()
    {
        return subdivide();
    }

    public boolean isRemainingCheap()
    {
        return false;
    }

    public int remaining()
    {
        return totalsize() - iterated();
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

    public volatile IterableSplitter dup()
    {
        return dup();
    }

    public volatile TrieMapIterator newIterator(int _lev, TrieMap _ct, boolean _mustInit)
    {
        return newIterator(_lev, _ct, _mustInit);
    }

    public ParTrieMapSplitter(int lev, TrieMap ct, boolean mustInit)
    {
        this.ct = ct;
        super(lev, ct, mustInit);
        scala.collection.parallel.RemainsIterator.class.$init$(this);
        scala.collection.parallel.AugmentedIterableIterator.class.$init$(this);
        scala.collection.generic.DelegatedSignalling.class.$init$(this);
        scala.collection.parallel.IterableSplitter.class.$init$(this);
        iterated = 0;
    }

    private final TrieMap ct;
    private int totalsize;
    private int iterated;
    private Signalling signalDelegate;
    private volatile boolean bitmap$0;
}
