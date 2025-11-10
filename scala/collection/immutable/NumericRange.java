// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumericRange.scala

package scala.collection.immutable;

import scala.Function1;
import scala.Serializable;
import scala.collection.*;
import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.Buffer;
import scala.collection.parallel.Combiner;
import scala.math.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            IndexedSeq, NumericRange$, Nil$, Map, 
//            Range$, Seq, Traversable, Iterable

public abstract class NumericRange extends AbstractSeq
    implements scala.collection.immutable.IndexedSeq, Serializable
{
    public static class Inclusive extends NumericRange
    {

        public Inclusive copy(Object start, Object end, Object step)
        {
            return NumericRange$.MODULE$.inclusive(start, end, step, num);
        }

        public Exclusive exclusive()
        {
            return NumericRange$.MODULE$.apply(start(), end(), step(), num);
        }

        public volatile NumericRange copy(Object start, Object end, Object step)
        {
            return copy(start, end, step);
        }

        private final Integral num;

        public Inclusive(Object start, Object end, Object step, Integral num)
        {
            this.num = num;
            super(start, end, step, true, num);
        }
    }

    public static class Exclusive extends NumericRange
    {

        public Exclusive copy(Object start, Object end, Object step)
        {
            return NumericRange$.MODULE$.apply(start, end, step, num);
        }

        public Inclusive inclusive()
        {
            return NumericRange$.MODULE$.inclusive(start(), end(), step(), num);
        }

        public volatile NumericRange copy(Object start, Object end, Object step)
        {
            return copy(start, end, step);
        }

        private final Integral num;

        public Exclusive(Object start, Object end, Object step, Integral num)
        {
            this.num = num;
            super(start, end, step, false, num);
        }
    }


    public static Inclusive inclusive(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return NumericRange$.MODULE$.inclusive(obj, obj1, obj2, integral);
    }

    private int numRangeElements$lzycompute()
    {
        NumericRange numericrange = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 1) == 0)
        {
            numRangeElements = NumericRange$.MODULE$.count(start(), end(), step(), isInclusive(), num);
            bitmap$0 = (byte)(bitmap$0 | 1);
        }
        this;
        JVM INSTR monitorexit ;
        return numRangeElements;
        numericrange;
        JVM INSTR monitorexit ;
        throw ;
    }

    private Object last$lzycompute()
    {
        NumericRange numericrange = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 2) == 0)
        {
            last = length() != 0 ? locationAfterN(length() - 1) : Nil$.MODULE$.last();
            bitmap$0 = (byte)(bitmap$0 | 2);
        }
        this;
        JVM INSTR monitorexit ;
        return last;
        numericrange;
        JVM INSTR monitorexit ;
        throw ;
    }

    private int hashCode$lzycompute()
    {
        NumericRange numericrange = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 4) == 0)
        {
            hashCode = scala.collection.IndexedSeqLike.class.hashCode(this);
            bitmap$0 = (byte)(bitmap$0 | 4);
        }
        this;
        JVM INSTR monitorexit ;
        return hashCode;
        numericrange;
        JVM INSTR monitorexit ;
        throw ;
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

    public scala.collection.immutable.Seq toSeq()
    {
        return Seq.class.toSeq(this);
    }

    public Combiner parCombiner()
    {
        return Seq.class.parCombiner(this);
    }

    public Object start()
    {
        return start;
    }

    public Object end()
    {
        return end;
    }

    public Object step()
    {
        return step;
    }

    public boolean isInclusive()
    {
        return isInclusive;
    }

    private int numRangeElements()
    {
        return (byte)(bitmap$0 & 1) != 0 ? numRangeElements : numRangeElements$lzycompute();
    }

    public int length()
    {
        return numRangeElements();
    }

    public boolean isEmpty()
    {
        return length() == 0;
    }

    public Object last()
    {
        return (byte)(bitmap$0 & 2) != 0 ? last : last$lzycompute();
    }

    public NumericRange by(Object newStep)
    {
        return copy(start(), end(), newStep);
    }

    public abstract NumericRange copy(Object obj, Object obj1, Object obj2);

    public void foreach(Function1 f)
    {
        int count = 0;
        Object current = start();
        for(; count < length(); count++)
        {
            f.apply(current);
            current = num.mkNumericOps(current).$plus(step());
        }

    }

    private int skipCount(Function1 p)
    {
        Object current = start();
        int counted;
        for(counted = 0; counted < length() && BoxesRunTime.unboxToBoolean(p.apply(current)); current = num.mkNumericOps(current).$plus(step()))
            counted++;

        return counted;
    }

    private boolean isWithinBoundaries(Object elem)
    {
        return !isEmpty() && (num.mkOrderingOps(step()).$greater(num.zero()) && num.mkOrderingOps(start()).$less$eq(elem) && num.mkOrderingOps(elem).$less$eq(last()) || num.mkOrderingOps(step()).$less(num.zero()) && num.mkOrderingOps(last()).$less$eq(elem) && num.mkOrderingOps(elem).$less$eq(start()));
    }

    private Object locationAfterN(int n)
    {
        return num.mkNumericOps(start()).$plus(num.mkNumericOps(step()).$times(num.fromInt(n)));
    }

    private Exclusive newEmptyRange(Object value)
    {
        return NumericRange$.MODULE$.apply(value, value, step(), num);
    }

    public final NumericRange take(int n)
    {
        return ((NumericRange) (n > 0 && length() != 0 ? n < length() ? new Inclusive(start(), locationAfterN(n - 1), step(), num) : this : newEmptyRange(start())));
    }

    public final NumericRange drop(int n)
    {
        return ((NumericRange) (n > 0 && length() != 0 ? n < length() ? copy(locationAfterN(n), end(), step()) : newEmptyRange(end()) : this));
    }

    public Object apply(int idx)
    {
        if(idx < 0 || idx >= length())
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
        else
            return locationAfterN(idx);
    }

    public Object min(Ordering ord)
    {
        return ord != NumericRange$.MODULE$.defaultOrdering().apply(num) ? scala.collection.TraversableOnce.class.min(this, ord) : num.signum(step()) <= 0 ? last() : start();
    }

    public Object max(Ordering ord)
    {
        return ord != NumericRange$.MODULE$.defaultOrdering().apply(num) ? scala.collection.TraversableOnce.class.max(this, ord) : num.signum(step()) <= 0 ? start() : last();
    }

    public NumericRange mapRange(Function1 fm, Integral unum)
    {
        return new NumericRange(fm, unum, this) {

            private NumericRange underlyingRange$lzycompute()
            {
                .anon._cls1 _lcls1 = this;
                JVM INSTR monitorenter ;
                if(!bitmap$0)
                {
                    underlyingRange = self$1;
                    bitmap$0 = true;
                }
                this;
                JVM INSTR monitorexit ;
                self$1 = null;
                return underlyingRange;
                _lcls1;
                JVM INSTR monitorexit ;
                throw ;
            }

            public NumericRange copy(Object start, Object end, Object step)
            {
                return ((NumericRange) (isInclusive() ? NumericRange$.MODULE$.inclusive(start, end, step, unum$1) : NumericRange$.MODULE$.apply(start, end, step, unum$1)));
            }

            private NumericRange underlyingRange()
            {
                return bitmap$0 ? underlyingRange : underlyingRange$lzycompute();
            }

            public void foreach(Function1 f)
            {
                underlyingRange().foreach(new Serializable(f) {

                    public final Object apply(Object x)
                    {
                        return f$1.apply($outer._fld1.apply(x));
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anon._cls1 $outer;
                    private final Function1 f$1;

                    public 
                    {
                        if(.anon._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls1.this;
                            this.f$1 = f$1;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public boolean isEmpty()
            {
                return underlyingRange().isEmpty();
            }

            public Object apply(int idx)
            {
                return fm$1.apply(underlyingRange().apply(idx));
            }

            public boolean containsTyped(Object el)
            {
                return underlyingRange().exists(new Serializable(el) {

                    public final boolean apply(Object x)
                    {
                        Object obj;
                        Object obj1;
                        Object obj2 = $outer._fld1.apply(x);
                        obj1 = el$1;
                        obj = obj2;
                        return obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return BoxesRunTime.boxToBoolean(apply(v1));
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anon._cls1 $outer;
                    private final Object el$1;

                    public 
                    {
                        if(.anon._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls1.this;
                            this.el$1 = el$1;
                            super();
                            return;
                        }
                    }
                }
);
            }

            public volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            private NumericRange underlyingRange;
            public final Function1 fm$1;
            private final Integral unum$1;
            private final NumericRange self$1;
            private volatile boolean bitmap$0;

            public 
            {
                this.fm$1 = fm$1;
                this.unum$1 = unum$1;
                this.self$1 = self$1;
                super(fm$1.apply(start()), fm$1.apply(end()), fm$1.apply(step()), isInclusive(), unum$1);
            }
        }
;
    }

    public boolean containsTyped(Object x)
    {
        if(!isWithinBoundaries(x)) goto _L2; else goto _L1
_L1:
        Object obj;
        Object obj1;
        Object obj2;
        obj2 = num.mkNumericOps(num.mkNumericOps(x).$minus(start())).$percent(step());
        obj1 = num.zero();
        obj = obj2;
        if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L2; else goto _L3
_L3:
        true;
          goto _L4
_L2:
        false;
_L4:
        return;
    }

    public boolean contains(Object x)
    {
        containsTyped(x);
          goto _L1
        JVM INSTR pop ;
        false;
_L1:
        return;
    }

    public final Object sum(Numeric num)
    {
        return isEmpty() ? this.num.fromInt(0) : numRangeElements() != 1 ? this.num.mkNumericOps(this.num.mkNumericOps(this.num.fromInt(numRangeElements())).$times(this.num.mkNumericOps(head()).$plus(last()))).$div(this.num.fromInt(2)) : head();
    }

    public int hashCode()
    {
        return (byte)(bitmap$0 & 4) != 0 ? hashCode : hashCode$lzycompute();
    }

    public boolean equals(Object other)
    {
        boolean flag;
        Object obj4;
        Object obj5;
label0:
        {
label1:
            {
label2:
                {
                    if(!(other instanceof NumericRange))
                        break label1;
                    NumericRange numericrange = (NumericRange)other;
                    if(!numericrange.canEqual(this) || length() != numericrange.length())
                        break label2;
                    if(length() != 0)
                    {
                        Object obj;
                        Object obj1;
                        obj4 = start();
                        obj1 = numericrange.start();
                        obj = obj4;
                        if(obj4 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false)
                            break label2;
                        Object obj2;
                        Object obj3;
                        obj5 = last();
                        obj3 = numericrange.last();
                        obj2 = obj5;
                        if(obj5 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, obj3) : !obj2.equals(obj3) : true : false)
                            break label2;
                    }
                    flag = true;
                    break label0;
                }
                flag = false;
                break label0;
            }
            flag = scala.collection.GenSeqLike.class.equals(this, other);
        }
        return flag;
    }

    public String toString()
    {
        String endStr = length() <= Range$.MODULE$.MAX_PRINT() ? ")" : ", ... )";
        return take(Range$.MODULE$.MAX_PRINT()).mkString("NumericRange(", ", ", endStr);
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

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Seq toSeq()
    {
        return toSeq();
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

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public final volatile Object drop(int n)
    {
        return drop(n);
    }

    public final volatile Object take(int n)
    {
        return take(n);
    }

    public NumericRange(Object start, Object end, Object step, boolean isInclusive, Integral num)
    {
        this.start = start;
        this.end = end;
        this.step = step;
        this.isInclusive = isInclusive;
        this.num = num;
        super();
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Seq.class.$init$(this);
        scala.collection.IndexedSeqLike.class.$init$(this);
        scala.collection.IndexedSeq.class.$init$(this);
        IndexedSeq.class.$init$(this);
    }

    private final Object start;
    private final Object end;
    private final Object step;
    private final boolean isInclusive;
    private final Integral num;
    private int numRangeElements;
    private Object last;
    private int hashCode;
    private volatile byte bitmap$0;
}
