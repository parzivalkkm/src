// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PriorityQueue.scala

package scala.collection.mutable;

import java.util.NoSuchElementException;
import scala.Cloneable;
import scala.Function1;
import scala.Function2;
import scala.Option;
import scala.Predef$;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.collection.AbstractIterator;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSeqLike;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.IndexedSeq;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.collection.SeqView;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericOrderedCompanion;
import scala.collection.generic.GenericOrderedTraversableTemplate;
import scala.collection.generic.Growable;
import scala.collection.immutable.List;
import scala.collection.immutable.Range;
import scala.collection.immutable.Range$;
import scala.math.Ordering;
import scala.math.PartialOrdering;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            AbstractIterable, Builder, PriorityQueue$, ResizableArray, 
//            Queue, AbstractSeq, IndexedSeqLike, IndexedSeq, 
//            IndexedSeqView, Buffer, Traversable, Iterable, 
//            Seq

public class PriorityQueue extends AbstractIterable
    implements GenericOrderedTraversableTemplate, Builder, Serializable, Cloneable
{
    public class ResizableArrayAccess extends AbstractSeq
        implements ResizableArray
    {

        public Object[] array()
        {
            return array;
        }

        public void array_$eq(Object x$1[])
        {
            array = x$1;
        }

        public int size0()
        {
            return size0;
        }

        public void size0_$eq(int x$1)
        {
            size0 = x$1;
        }

        public GenericCompanion companion()
        {
            return ResizableArray.class.companion(this);
        }

        public int initialSize()
        {
            return ResizableArray.class.initialSize(this);
        }

        public int length()
        {
            return ResizableArray.class.length(this);
        }

        public Object apply(int idx)
        {
            return ResizableArray.class.apply(this, idx);
        }

        public void update(int idx, Object elem)
        {
            ResizableArray.class.update(this, idx, elem);
        }

        public void foreach(Function1 f)
        {
            ResizableArray.class.foreach(this, f);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            ResizableArray.class.copyToArray(this, xs, start, len);
        }

        public void reduceToSize(int sz)
        {
            ResizableArray.class.reduceToSize(this, sz);
        }

        public void ensureSize(int n)
        {
            ResizableArray.class.ensureSize(this, n);
        }

        public void swap(int a, int b)
        {
            ResizableArray.class.swap(this, a, b);
        }

        public void copy(int m, int n, int len)
        {
            ResizableArray.class.copy(this, m, n, len);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$reduceLeft(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeft(this, op);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$reduceRight(Function2 op)
        {
            return scala.collection.IterableLike.class.reduceRight(this, op);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$zip(GenIterable that, CanBuildFrom bf)
        {
            return scala.collection.IterableLike.class.zip(this, that, bf);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$head()
        {
            return scala.collection.IterableLike.class.head(this);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$tail()
        {
            return scala.collection.TraversableLike.class.tail(this);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$last()
        {
            return scala.collection.TraversableLike.class.last(this);
        }

        public Object scala$collection$IndexedSeqOptimized$$super$init()
        {
            return scala.collection.TraversableLike.class.init(this);
        }

        public boolean scala$collection$IndexedSeqOptimized$$super$sameElements(GenIterable that)
        {
            return scala.collection.IterableLike.class.sameElements(this, that);
        }

        public boolean scala$collection$IndexedSeqOptimized$$super$endsWith(GenSeq that)
        {
            return scala.collection.SeqLike.class.endsWith(this, that);
        }

        public boolean isEmpty()
        {
            return scala.collection.IndexedSeqOptimized.class.isEmpty(this);
        }

        public boolean forall(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.exists(this, p);
        }

        public Option find(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.find(this, p);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return scala.collection.IndexedSeqOptimized.class.reduceRight(this, op);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return scala.collection.IndexedSeqOptimized.class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return scala.collection.IndexedSeqOptimized.class.zipWithIndex(this, bf);
        }

        public Object slice(int from, int until)
        {
            return scala.collection.IndexedSeqOptimized.class.slice(this, from, until);
        }

        public Object head()
        {
            return scala.collection.IndexedSeqOptimized.class.head(this);
        }

        public Object tail()
        {
            return scala.collection.IndexedSeqOptimized.class.tail(this);
        }

        public Object last()
        {
            return scala.collection.IndexedSeqOptimized.class.last(this);
        }

        public Object init()
        {
            return scala.collection.IndexedSeqOptimized.class.init(this);
        }

        public Object take(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.take(this, n);
        }

        public Object drop(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.drop(this, n);
        }

        public Object takeRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.takeRight(this, n);
        }

        public Object dropRight(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.dropRight(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return scala.collection.IndexedSeqOptimized.class.splitAt(this, n);
        }

        public Object takeWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.takeWhile(this, p);
        }

        public Object dropWhile(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.IndexedSeqOptimized.class.span(this, p);
        }

        public boolean sameElements(GenIterable that)
        {
            return scala.collection.IndexedSeqOptimized.class.sameElements(this, that);
        }

        public int lengthCompare(int len)
        {
            return scala.collection.IndexedSeqOptimized.class.lengthCompare(this, len);
        }

        public int segmentLength(Function1 p, int from)
        {
            return scala.collection.IndexedSeqOptimized.class.segmentLength(this, p, from);
        }

        public int indexWhere(Function1 p, int from)
        {
            return scala.collection.IndexedSeqOptimized.class.indexWhere(this, p, from);
        }

        public int lastIndexWhere(Function1 p, int end)
        {
            return scala.collection.IndexedSeqOptimized.class.lastIndexWhere(this, p, end);
        }

        public Object reverse()
        {
            return scala.collection.IndexedSeqOptimized.class.reverse(this);
        }

        public Iterator reverseIterator()
        {
            return scala.collection.IndexedSeqOptimized.class.reverseIterator(this);
        }

        public boolean startsWith(GenSeq that, int offset)
        {
            return scala.collection.IndexedSeqOptimized.class.startsWith(this, that, offset);
        }

        public boolean endsWith(GenSeq that)
        {
            return scala.collection.IndexedSeqOptimized.class.endsWith(this, that);
        }

        public scala.collection.mutable.IndexedSeq seq()
        {
            return IndexedSeq.class.seq(this);
        }

        public scala.collection.mutable.IndexedSeq thisCollection()
        {
            return IndexedSeqLike.class.thisCollection(this);
        }

        public scala.collection.mutable.IndexedSeq toCollection(Object repr)
        {
            return IndexedSeqLike.class.toCollection(this, repr);
        }

        public IndexedSeqView view()
        {
            return IndexedSeqLike.class.view(this);
        }

        public IndexedSeqView view(int from, int until)
        {
            return IndexedSeqLike.class.view(this, from, until);
        }

        public int hashCode()
        {
            return scala.collection.IndexedSeqLike.class.hashCode(this);
        }

        public Iterator iterator()
        {
            return scala.collection.IndexedSeqLike.class.iterator(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.IndexedSeqLike.class.toBuffer(this);
        }

        public int p_size0()
        {
            return size0();
        }

        public void p_size0_$eq(int s)
        {
            size0_$eq(s);
        }

        public Object[] p_array()
        {
            return array();
        }

        public void p_ensureSize(int n)
        {
            ResizableArray.class.ensureSize(this, n);
        }

        public void p_swap(int a, int b)
        {
            ResizableArray.class.swap(this, a, b);
        }

        public PriorityQueue scala$collection$mutable$PriorityQueue$ResizableArrayAccess$$$outer()
        {
            return $outer;
        }

        public volatile GenTraversable toTraversable()
        {
            return toTraversable();
        }

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile boolean isDefinedAt(Object x)
        {
            return isDefinedAt(BoxesRunTime.unboxToInt(x));
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile TraversableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile IterableView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile SeqView view(int from, int until)
        {
            return view(from, until);
        }

        public volatile TraversableView view()
        {
            return view();
        }

        public volatile IterableView view()
        {
            return view();
        }

        public volatile SeqView view()
        {
            return view();
        }

        public volatile Traversable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Iterable toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Seq toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile IndexedSeq toCollection(Object repr)
        {
            return toCollection(repr);
        }

        public volatile Traversable thisCollection()
        {
            return thisCollection();
        }

        public volatile Iterable thisCollection()
        {
            return thisCollection();
        }

        public volatile Seq thisCollection()
        {
            return thisCollection();
        }

        public volatile IndexedSeq thisCollection()
        {
            return thisCollection();
        }

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Traversable seq()
        {
            return seq();
        }

        public volatile Iterable seq()
        {
            return seq();
        }

        public volatile Seq seq()
        {
            return seq();
        }

        public volatile scala.collection.mutable.Traversable seq()
        {
            return seq();
        }

        public volatile scala.collection.mutable.Iterable seq()
        {
            return seq();
        }

        public volatile scala.collection.mutable.Seq seq()
        {
            return seq();
        }

        public volatile IndexedSeq seq()
        {
            return seq();
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public final PriorityQueue $outer;
        private Object array[];
        private int size0;

        public ResizableArrayAccess()
        {
            if(PriorityQueue.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PriorityQueue.this;
                super();
                scala.collection.IndexedSeqLike.class.$init$(this);
                scala.collection.IndexedSeq.class.$init$(this);
                IndexedSeqLike.class.$init$(this);
                IndexedSeq.class.$init$(this);
                scala.collection.IndexedSeqOptimized.class.$init$(this);
                ResizableArray.class.$init$(this);
                return;
            }
        }
    }


    public static CanBuildFrom canBuildFrom(Ordering ordering)
    {
        return PriorityQueue$.MODULE$.canBuildFrom(ordering);
    }

    public static Traversable apply(Seq seq, Ordering ordering)
    {
        return PriorityQueue$.MODULE$.apply(seq, ordering);
    }

    public static Traversable empty(Ordering ordering)
    {
        return PriorityQueue$.MODULE$.empty(ordering);
    }

    public void sizeHint(int size)
    {
        Builder.class.sizeHint(this, size);
    }

    public void sizeHint(TraversableLike coll)
    {
        Builder.class.sizeHint(this, coll);
    }

    public void sizeHint(TraversableLike coll, int delta)
    {
        Builder.class.sizeHint(this, coll, delta);
    }

    public void sizeHintBounded(int size, TraversableLike boundingColl)
    {
        Builder.class.sizeHintBounded(this, size, boundingColl);
    }

    public Builder mapResult(Function1 f)
    {
        return Builder.class.mapResult(this, f);
    }

    public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
    {
        return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
    }

    public Growable $plus$plus$eq(TraversableOnce xs)
    {
        return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
    }

    public Builder genericOrderedBuilder(Ordering ord)
    {
        return scala.collection.generic.GenericOrderedTraversableTemplate.class.genericOrderedBuilder(this, ord);
    }

    public Ordering ord()
    {
        return ord;
    }

    public PriorityQueue newBuilder()
    {
        return new PriorityQueue(ord());
    }

    public ResizableArrayAccess scala$collection$mutable$PriorityQueue$$resarr()
    {
        return scala$collection$mutable$PriorityQueue$$resarr;
    }

    public int length()
    {
        return scala$collection$mutable$PriorityQueue$$resarr().length() - 1;
    }

    public int size()
    {
        return length();
    }

    public boolean isEmpty()
    {
        return scala$collection$mutable$PriorityQueue$$resarr().p_size0() < 2;
    }

    public PriorityQueue repr()
    {
        return this;
    }

    public PriorityQueue result()
    {
        return this;
    }

    public PriorityQueue$ orderedCompanion()
    {
        return PriorityQueue$.MODULE$;
    }

    public Object scala$collection$mutable$PriorityQueue$$toA(Object x)
    {
        return x;
    }

    public void fixUp(Object as[], int m)
    {
        for(int k = m; k > 1 && ord().mkOrderingOps(scala$collection$mutable$PriorityQueue$$toA(as[k / 2])).$less(scala$collection$mutable$PriorityQueue$$toA(as[k])); k /= 2)
            scala$collection$mutable$PriorityQueue$$resarr().p_swap(k, k / 2);

    }

    public void fixDown(Object as[], int m, int n)
    {
        int j;
        for(int k = m; n >= 2 * k; k = j)
        {
            j = 2 * k;
            if(j < n && ord().mkOrderingOps(scala$collection$mutable$PriorityQueue$$toA(as[j])).$less(scala$collection$mutable$PriorityQueue$$toA(as[j + 1])))
                j++;
            if(ord().mkOrderingOps(scala$collection$mutable$PriorityQueue$$toA(as[k])).$greater$eq(scala$collection$mutable$PriorityQueue$$toA(as[j])))
                return;
            Object h = as[k];
            as[k] = as[j];
            as[j] = h;
        }

    }

    public PriorityQueue $plus$eq(Object elem)
    {
        scala$collection$mutable$PriorityQueue$$resarr().p_ensureSize(scala$collection$mutable$PriorityQueue$$resarr().p_size0() + 1);
        scala$collection$mutable$PriorityQueue$$resarr().p_array()[scala$collection$mutable$PriorityQueue$$resarr().p_size0()] = elem;
        fixUp(scala$collection$mutable$PriorityQueue$$resarr().p_array(), scala$collection$mutable$PriorityQueue$$resarr().p_size0());
        scala$collection$mutable$PriorityQueue$$resarr().eq(scala$collection$mutable$PriorityQueue$$resarr().p_size0() + 1);
        return this;
    }

    public PriorityQueue $plus$plus(GenTraversableOnce xs)
    {
        return (PriorityQueue)clone().$plus$plus$eq(xs.seq());
    }

    public void enqueue(Seq elems)
    {
        $plus$plus$eq(elems);
    }

    public Object dequeue()
    {
        if(scala$collection$mutable$PriorityQueue$$resarr().p_size0() > 1)
        {
            scala$collection$mutable$PriorityQueue$$resarr().eq(scala$collection$mutable$PriorityQueue$$resarr().p_size0() - 1);
            scala$collection$mutable$PriorityQueue$$resarr().p_swap(1, scala$collection$mutable$PriorityQueue$$resarr().p_size0());
            fixDown(scala$collection$mutable$PriorityQueue$$resarr().p_array(), 1, scala$collection$mutable$PriorityQueue$$resarr().p_size0() - 1);
            return scala$collection$mutable$PriorityQueue$$toA(scala$collection$mutable$PriorityQueue$$resarr().p_array()[scala$collection$mutable$PriorityQueue$$resarr().p_size0()]);
        } else
        {
            throw new NoSuchElementException("no element to remove from heap");
        }
    }

    public Object dequeueAll(CanBuildFrom bf)
    {
        Builder b = bf.apply();
        for(; nonEmpty(); b.$plus$eq(dequeue()));
        return b.result();
    }

    /**
     * @deprecated Method max is deprecated
     */

    public Object max()
    {
        if(scala$collection$mutable$PriorityQueue$$resarr().p_size0() > 1)
            return scala$collection$mutable$PriorityQueue$$toA(scala$collection$mutable$PriorityQueue$$resarr().p_array()[1]);
        else
            throw new NoSuchElementException("queue is empty");
    }

    public Object head()
    {
        if(scala$collection$mutable$PriorityQueue$$resarr().p_size0() > 1)
            return scala$collection$mutable$PriorityQueue$$toA(scala$collection$mutable$PriorityQueue$$resarr().p_array()[1]);
        else
            throw new NoSuchElementException("queue is empty");
    }

    public void clear()
    {
        scala$collection$mutable$PriorityQueue$$resarr().eq(1);
    }

    public Iterator iterator()
    {
        return new AbstractIterator() {

            private int i()
            {
                return i;
            }

            private void i_$eq(int x$1)
            {
                i = x$1;
            }

            public boolean hasNext()
            {
                return i() < $outer.scala$collection$mutable$PriorityQueue$$resarr().p_size0();
            }

            public Object next()
            {
                Object n = $outer.scala$collection$mutable$PriorityQueue$$resarr().p_array()[i()];
                i_$eq(i() + 1);
                return $outer.scala$collection$mutable$PriorityQueue$$toA(n);
            }

            private int i;
            private final PriorityQueue $outer;

            public 
            {
                if(PriorityQueue.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PriorityQueue.this;
                    super();
                    i = 1;
                    return;
                }
            }
        }
;
    }

    public PriorityQueue reverse()
    {
        PriorityQueue revq = new PriorityQueue(new Ordering() {

            public Some tryCompare(Object x, Object y)
            {
                return scala.math.Ordering.class.tryCompare(this, x, y);
            }

            public boolean lteq(Object x, Object y)
            {
                return scala.math.Ordering.class.lteq(this, x, y);
            }

            public boolean gteq(Object x, Object y)
            {
                return scala.math.Ordering.class.gteq(this, x, y);
            }

            public boolean lt(Object x, Object y)
            {
                return scala.math.Ordering.class.lt(this, x, y);
            }

            public boolean gt(Object x, Object y)
            {
                return scala.math.Ordering.class.gt(this, x, y);
            }

            public boolean equiv(Object x, Object y)
            {
                return scala.math.Ordering.class.equiv(this, x, y);
            }

            public Object max(Object x, Object y)
            {
                return scala.math.Ordering.class.max(this, x, y);
            }

            public Object min(Object x, Object y)
            {
                return scala.math.Ordering.class.min(this, x, y);
            }

            public Ordering reverse()
            {
                return scala.math.Ordering.class.reverse(this);
            }

            public Ordering on(Function1 f)
            {
                return scala.math.Ordering.class.on(this, f);
            }

            public scala.math.Ordering.Ops mkOrderingOps(Object lhs)
            {
                return scala.math.Ordering.class.mkOrderingOps(this, lhs);
            }

            public int compare(Object x, Object y)
            {
                return $outer.ord().compare(y, x);
            }

            public volatile PartialOrdering reverse()
            {
                return reverse();
            }

            public volatile Option tryCompare(Object x, Object y)
            {
                return tryCompare(x, y);
            }

            private final PriorityQueue $outer;

            public 
            {
                if(PriorityQueue.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PriorityQueue.this;
                    super();
                    scala.math.PartialOrdering.class.$init$(this);
                    scala.math.Ordering.class.$init$(this);
                    return;
                }
            }
        }
);
        Predef$ predef$ = Predef$.MODULE$;
        int i = scala$collection$mutable$PriorityQueue$$resarr().length();
        Range$ range$ = Range$.MODULE$;
        Serializable serializable;
        Range range;
        Range range1 = new Range(1, i, 1);
        serializable = new Serializable(revq) {

            public final PriorityQueue apply(int i)
            {
                return revq$1.$plus$eq($outer.scala$collection$mutable$PriorityQueue$$resarr().apply(i));
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            public final PriorityQueue $outer;
            public final PriorityQueue revq$1;

            public 
            {
                if(PriorityQueue.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PriorityQueue.this;
                    this.revq$1 = revq$1;
                    super();
                    return;
                }
            }
        }
;
        range = range1;
        if(range1.validateRangeBoundaries(serializable))
        {
            int i1 = range.start();
            int terminal1 = range.terminalElement();
            int step1 = range.step();
            for(; i1 != terminal1; i1 += step1)
            {
                int j = i1;
                revq.$plus$eq(scala$collection$mutable$PriorityQueue$$resarr().apply(j));
            }

        }
        return revq;
    }

    public Iterator reverseIterator()
    {
        return new AbstractIterator() {

            private int i()
            {
                return i;
            }

            private void i_$eq(int x$1)
            {
                i = x$1;
            }

            public boolean hasNext()
            {
                return i() >= 1;
            }

            public Object next()
            {
                Object n = $outer.scala$collection$mutable$PriorityQueue$$resarr().p_array()[i()];
                i_$eq(i() - 1);
                return $outer.scala$collection$mutable$PriorityQueue$$toA(n);
            }

            private int i;
            private final PriorityQueue $outer;

            public 
            {
                if(PriorityQueue.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PriorityQueue.this;
                    super();
                    i = scala$collection$mutable$PriorityQueue$$resarr().p_size0() - 1;
                    return;
                }
            }
        }
;
    }

    public int hashCode()
    {
        throw new UnsupportedOperationException("unsuitable as hash key");
    }

    public Queue toQueue()
    {
        return (Queue)(new Queue()).$plus$plus$eq(iterator());
    }

    public String toString()
    {
        return toList().mkString("PriorityQueue(", ", ", ")");
    }

    public List toList()
    {
        return iterator().toList();
    }

    public PriorityQueue clone()
    {
        return (PriorityQueue)(new PriorityQueue(ord())).$plus$plus$eq(iterator());
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile GenericOrderedCompanion orderedCompanion()
    {
        return orderedCompanion();
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Object repr()
    {
        return repr();
    }

    public volatile Builder newBuilder()
    {
        return newBuilder();
    }

    public PriorityQueue(Ordering ord)
    {
        this.ord = ord;
        super();
        scala.collection.generic.GenericOrderedTraversableTemplate.class.$init$(this);
        scala.collection.generic.Growable.class.$init$(this);
        Builder.class.$init$(this);
        scala$collection$mutable$PriorityQueue$$resarr().eq(scala$collection$mutable$PriorityQueue$$resarr().p_size0() + 1);
    }

    private final Ordering ord;
    private final ResizableArrayAccess scala$collection$mutable$PriorityQueue$$resarr = new ResizableArrayAccess();
}
