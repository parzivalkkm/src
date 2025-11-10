// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Range.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.immutable.ParRange;
import scala.math.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.immutable:
//            IndexedSeq, Nil$, StringOps, StringLike, 
//            Range$, Traversable, Iterable, Seq, 
//            NumericRange$, NumericRange

public class Range extends AbstractSeq
    implements scala.collection.immutable.IndexedSeq, CustomParallelizable, Serializable
{
    public static class Int.
    {

        public NumericRange.Exclusive apply(int start, int end, int step)
        {
            return NumericRange$.MODULE$.apply(BoxesRunTime.boxToInteger(start), BoxesRunTime.boxToInteger(end), BoxesRunTime.boxToInteger(step), scala.math.Numeric.IntIsIntegral..MODULE$);
        }

        public NumericRange.Inclusive inclusive(int start, int end, int step)
        {
            return NumericRange$.MODULE$.inclusive(BoxesRunTime.boxToInteger(start), BoxesRunTime.boxToInteger(end), BoxesRunTime.boxToInteger(step), scala.math.Numeric.IntIsIntegral..MODULE$);
        }

        public static final Int. MODULE$ = this;

        static 
        {
            new Int.();
        }

        public Int.()
        {
        }
    }

    public static class Long.
    {

        public NumericRange.Exclusive apply(long start, long end, long step)
        {
            return NumericRange$.MODULE$.apply(BoxesRunTime.boxToLong(start), BoxesRunTime.boxToLong(end), BoxesRunTime.boxToLong(step), scala.math.Numeric.LongIsIntegral..MODULE$);
        }

        public NumericRange.Inclusive inclusive(long start, long end, long step)
        {
            return NumericRange$.MODULE$.inclusive(BoxesRunTime.boxToLong(start), BoxesRunTime.boxToLong(end), BoxesRunTime.boxToLong(step), scala.math.Numeric.LongIsIntegral..MODULE$);
        }

        public static final Long. MODULE$ = this;

        static 
        {
            new Long.();
        }

        public Long.()
        {
        }
    }

    public static class BigInt.
    {

        public NumericRange.Exclusive apply(BigInt start, BigInt end, BigInt step)
        {
            return NumericRange$.MODULE$.apply(start, end, step, scala.math.Numeric.BigIntIsIntegral..MODULE$);
        }

        public NumericRange.Inclusive inclusive(BigInt start, BigInt end, BigInt step)
        {
            return NumericRange$.MODULE$.inclusive(start, end, step, scala.math.Numeric.BigIntIsIntegral..MODULE$);
        }

        public static final BigInt. MODULE$ = this;

        static 
        {
            new BigInt.();
        }

        public BigInt.()
        {
        }
    }

    public static class Double.
    {

        public scala.math.Numeric.BigDecimalAsIfIntegral. bigDecAsIntegral()
        {
            return bigDecAsIntegral;
        }

        public scala.math.Numeric.DoubleAsIfIntegral. doubleAsIntegral()
        {
            return doubleAsIntegral;
        }

        public BigDecimal toBD(double x)
        {
            return BigDecimal$.MODULE$.valueOf(x);
        }

        public NumericRange apply(double start, double end, double step)
        {
            return BigDecimal..MODULE..apply(toBD(start), toBD(end), toBD(step)).mapRange(new Serializable() {

                public final double apply(BigDecimal x$1)
                {
                    return x$1.doubleValue();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToDouble(apply((BigDecimal)v1));
                }

                public static final long serialVersionUID = 0L;

            }
, doubleAsIntegral());
        }

        public NumericRange inclusive(double start, double end, double step)
        {
            return BigDecimal..MODULE..inclusive(toBD(start), toBD(end), toBD(step)).mapRange(new Serializable() {

                public final double apply(BigDecimal x$2)
                {
                    return x$2.doubleValue();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToDouble(apply((BigDecimal)v1));
                }

                public static final long serialVersionUID = 0L;

            }
, doubleAsIntegral());
        }

        public static final Double. MODULE$ = this;
        private final scala.math.Numeric.BigDecimalAsIfIntegral. bigDecAsIntegral;
        private final scala.math.Numeric.DoubleAsIfIntegral. doubleAsIntegral;

        static 
        {
            new Double.();
        }

        public Double.()
        {
            bigDecAsIntegral = scala.math.Numeric.BigDecimalAsIfIntegral..MODULE$;
            doubleAsIntegral = scala.math.Numeric.DoubleAsIfIntegral..MODULE$;
        }
    }

    public static class Partial
    {

        public Object by(Object x)
        {
            return f.apply(x);
        }

        private final Function1 f;

        public Partial(Function1 f)
        {
            this.f = f;
            super();
        }
    }

    public static class Inclusive extends Range
    {

        public boolean isInclusive()
        {
            return true;
        }

        public Range copy(int start, int end, int step)
        {
            return new Inclusive(start, end, step);
        }

        public Inclusive(int start, int end, int step)
        {
            super(start, end, step);
        }
    }

    public static class BigDecimal.
    {

        public scala.math.Numeric.BigDecimalAsIfIntegral. bigDecAsIntegral()
        {
            return bigDecAsIntegral;
        }

        public NumericRange.Exclusive apply(BigDecimal start, BigDecimal end, BigDecimal step)
        {
            return NumericRange$.MODULE$.apply(start, end, step, bigDecAsIntegral());
        }

        public NumericRange.Inclusive inclusive(BigDecimal start, BigDecimal end, BigDecimal step)
        {
            return NumericRange$.MODULE$.inclusive(start, end, step, bigDecAsIntegral());
        }

        public static final BigDecimal. MODULE$ = this;
        private final scala.math.Numeric.BigDecimalAsIfIntegral. bigDecAsIntegral;

        static 
        {
            new BigDecimal.();
        }

        public BigDecimal.()
        {
            bigDecAsIntegral = scala.math.Numeric.BigDecimalAsIfIntegral..MODULE$;
        }
    }


    public Combiner parCombiner()
    {
        return scala.collection.CustomParallelizable.class.parCombiner(this);
    }

    public GenericCompanion companion()
    {
        return IndexedSeq.class.companion(this);
    }

    public scala.collection.immutable.IndexedSeq toIndexedSeq()
    {
        return IndexedSeq.class.toIndexedSeq(this);
    }

    public scala.collection.immutable.IndexedSeq seq()
    {
        return IndexedSeq.class.seq(this);
    }

    public int hashCode()
    {
        return scala.collection.IndexedSeqLike.class.hashCode(this);
    }

    public IndexedSeq thisCollection()
    {
        return scala.collection.IndexedSeqLike.class.thisCollection(this);
    }

    public IndexedSeq toCollection(Object repr)
    {
        return scala.collection.IndexedSeqLike.class.toCollection(this, repr);
    }

    public Iterator iterator()
    {
        return scala.collection.IndexedSeqLike.class.iterator(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.IndexedSeqLike.class.toBuffer(this);
    }

    public int start()
    {
        return start;
    }

    public int end()
    {
        return end;
    }

    public int step()
    {
        return step;
    }

    public ParRange par()
    {
        return new ParRange(this);
    }

    private long gap()
    {
        return (long)end() - (long)start();
    }

    private boolean isExact()
    {
        return gap() % (long)step() == 0L;
    }

    private boolean hasStub()
    {
        return isInclusive() || !isExact();
    }

    private long longLength()
    {
        return gap() / (long)step() + (long)(hasStub() ? 1 : 0);
    }

    public final boolean isEmpty()
    {
        return isEmpty;
    }

    public final int numRangeElements()
    {
        return numRangeElements;
    }

    public final int lastElement()
    {
        return lastElement;
    }

    public final int terminalElement()
    {
        return terminalElement;
    }

    public int last()
    {
        return isEmpty() ? BoxesRunTime.unboxToInt(Nil$.MODULE$.last()) : lastElement();
    }

    public int min(Ordering ord)
    {
        return ord != scala.math.Ordering.Int..MODULE$ ? BoxesRunTime.unboxToInt(scala.collection.TraversableOnce.class.min(this, ord)) : step() <= 0 ? last() : start();
    }

    public int max(Ordering ord)
    {
        return ord != scala.math.Ordering.Int..MODULE$ ? BoxesRunTime.unboxToInt(scala.collection.TraversableOnce.class.max(this, ord)) : step() <= 0 ? start() : last();
    }

    public Range copy(int start, int end, int step)
    {
        return new Range(start, end, step);
    }

    public Range by(int step)
    {
        return copy(start(), end(), step);
    }

    public boolean isInclusive()
    {
        return false;
    }

    public int size()
    {
        return length();
    }

    public int length()
    {
        if(numRangeElements() < 0)
            throw fail();
        else
            return numRangeElements();
    }

    private String description()
    {
        Predef$ predef$ = Predef$.MODULE$;
        return (new StringOps("%d %s %d by %s")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            BoxesRunTime.boxToInteger(start()), isInclusive() ? "to" : "until", BoxesRunTime.boxToInteger(end()), BoxesRunTime.boxToInteger(step())
        }))));
    }

    private Nothing$ fail()
    {
        throw new IllegalArgumentException((new StringBuilder()).append(description()).append(": seqs cannot contain more than Int.MaxValue elements.").toString());
    }

    public void scala$collection$immutable$Range$$validateMaxLength()
    {
        if(numRangeElements() < 0)
            throw fail();
        else
            return;
    }

    public boolean validateRangeBoundaries(Function1 f)
    {
        scala$collection$immutable$Range$$validateMaxLength();
        if(start() != 0x80000000 || end() != 0x80000000) goto _L2; else goto _L1
_L1:
        int count = 0;
        for(int num = start(); count < numRangeElements(); num += step())
        {
            f.apply(BoxesRunTime.boxToInteger(num));
            count++;
        }

        if(true) goto _L3; else goto _L2
_L2:
        true;
          goto _L4
_L3:
        false;
_L4:
        return;
    }

    public final int apply(int idx)
    {
        return apply$mcII$sp(idx);
    }

    public final void foreach(Function1 f)
    {
        if(validateRangeBoundaries(f))
        {
            int i = start();
            int terminal = terminalElement();
            int step = step();
            for(; i != terminal; i += step)
                f.apply(BoxesRunTime.boxToInteger(i));

        }
    }

    public final Range take(int n)
    {
        return ((Range) (n > 0 && !isEmpty() ? n < numRangeElements() ? new Inclusive(start(), locationAfterN(n - 1), step()) : this : newEmptyRange(start())));
    }

    public final Range drop(int n)
    {
        return n > 0 && !isEmpty() ? n < numRangeElements() ? copy(locationAfterN(n), end(), step()) : newEmptyRange(end()) : this;
    }

    public final Range init()
    {
        Object _tmp = isEmpty() ? Nil$.MODULE$.init() : BoxedUnit.UNIT;
        return dropRight(1);
    }

    public final Range tail()
    {
        Object _tmp = isEmpty() ? Nil$.MODULE$.tail() : BoxedUnit.UNIT;
        return drop(1);
    }

    private int skipCount(Function1 p)
    {
        int current = start();
        int counted;
        for(counted = 0; counted < numRangeElements() && p.apply$mcZI$sp(current); current += step())
            counted++;

        return counted;
    }

    private boolean isWithinBoundaries(int elem)
    {
        return !isEmpty() && (step() > 0 && start() <= elem && elem <= last() || step() < 0 && last() <= elem && elem <= start());
    }

    private int locationAfterN(int n)
    {
        return start() + step() * n;
    }

    private Range newEmptyRange(int value)
    {
        return new Range(value, value, step());
    }

    public final Range takeWhile(Function1 p)
    {
        return take(skipCount(p));
    }

    public final Range dropWhile(Function1 p)
    {
        return drop(skipCount(p));
    }

    public final Tuple2 span(Function1 p)
    {
        return splitAt(skipCount(p));
    }

    public final Tuple2 splitAt(int n)
    {
        return new Tuple2(take(n), drop(n));
    }

    public final Range takeRight(int n)
    {
        return drop(numRangeElements() - n);
    }

    public final Range dropRight(int n)
    {
        return take(numRangeElements() - n);
    }

    public final Range reverse()
    {
        return ((Range) (isEmpty() ? this : new Inclusive(last(), start(), -step())));
    }

    public Range inclusive()
    {
        return ((Range) (isInclusive() ? this : new Inclusive(start(), end(), step())));
    }

    public final boolean contains(int x)
    {
        return isWithinBoundaries(x) && (x - start()) % step() == 0;
    }

    public final int sum(Numeric num)
    {
        return isEmpty() ? 0 : numRangeElements() != 1 ? (int)(((long)numRangeElements() * (long)(BoxesRunTime.unboxToInt(head()) + last())) / 2L) : BoxesRunTime.unboxToInt(head());
    }

    public Range toIterable()
    {
        return this;
    }

    public Range toSeq()
    {
        return this;
    }

    public boolean equals(Object other)
    {
        boolean flag;
        if(other instanceof Range)
        {
            Range range = (Range)other;
            flag = range.canEqual(this) && length() == range.length() && (isEmpty() || start() == range.start() && last() == range.last());
        } else
        {
            flag = scala.collection.GenSeqLike.class.equals(this, other);
        }
        return flag;
    }

    public String toString()
    {
        String endStr = numRangeElements() <= Range$.MODULE$.MAX_PRINT() ? ")" : ", ... )";
        return take(Range$.MODULE$.MAX_PRINT()).mkString("Range(", ", ", endStr);
    }

    public final void foreach$mVc$sp(Function1 f)
    {
        if(validateRangeBoundaries(f))
        {
            int i = start();
            int terminal = terminalElement();
            int step = step();
            for(; i != terminal; i += step)
                f.apply$mcVI$sp(i);

        }
    }

    public int apply$mcII$sp(int idx)
    {
        scala$collection$immutable$Range$$validateMaxLength();
        if(idx < 0 || idx >= numRangeElements())
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
        else
            return start() + step() * idx;
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile IterableView view(int from, int until)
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

    public volatile scala.collection.immutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Seq seq()
    {
        return seq();
    }

    public volatile IndexedSeq seq()
    {
        return seq();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Seq toSeq()
    {
        return toSeq();
    }

    public volatile scala.collection.immutable.Seq toSeq()
    {
        return toSeq();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile Iterable toIterable()
    {
        return toIterable();
    }

    public final volatile Object sum(Numeric num)
    {
        return BoxesRunTime.boxToInteger(sum(num));
    }

    public final volatile Object reverse()
    {
        return reverse();
    }

    public final volatile Object dropRight(int n)
    {
        return dropRight(n);
    }

    public final volatile Object takeRight(int n)
    {
        return takeRight(n);
    }

    public final volatile Object dropWhile(Function1 p)
    {
        return dropWhile(p);
    }

    public final volatile Object takeWhile(Function1 p)
    {
        return takeWhile(p);
    }

    public final volatile Object tail()
    {
        return tail();
    }

    public final volatile Object init()
    {
        return init();
    }

    public final volatile Object drop(int n)
    {
        return drop(n);
    }

    public final volatile Object take(int n)
    {
        return take(n);
    }

    public final volatile Object apply(Object v1)
    {
        return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1)));
    }

    public final volatile Object apply(int idx)
    {
        return BoxesRunTime.boxToInteger(apply(idx));
    }

    public volatile Object max(Ordering cmp)
    {
        return BoxesRunTime.boxToInteger(max(cmp));
    }

    public volatile Object min(Ordering cmp)
    {
        return BoxesRunTime.boxToInteger(min(cmp));
    }

    public volatile Object last()
    {
        return BoxesRunTime.boxToInteger(last());
    }

    public volatile Parallel par()
    {
        return par();
    }

    public Range(int start, int end, int step)
    {
        this.start = start;
        this.end = end;
        this.step = step;
        super();
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Seq.class.$init$(this);
        scala.collection.IndexedSeqLike.class.$init$(this);
        scala.collection.IndexedSeq.class.$init$(this);
        IndexedSeq.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
        isEmpty = start > end && step > 0 || start < end && step < 0 || start == end && !isInclusive();
        if(step == 0)
            throw new IllegalArgumentException("step cannot be 0.");
        long len;
        numRangeElements = isEmpty() ? 0 : (len = longLength()) <= 0x7fffffffL ? (int)len : -1;
        lastElement = start + (numRangeElements() - 1) * step;
        terminalElement = start + numRangeElements() * step;
    }

    public static final long serialVersionUID = 0x69bba354ab15320dL;
    private final int start;
    private final int end;
    private final int step;
    private final boolean isEmpty;
    private final int numRangeElements;
    private final int lastElement;
    private final int terminalElement;
}
