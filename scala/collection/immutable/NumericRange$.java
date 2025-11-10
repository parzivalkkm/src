// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumericRange.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.IterableLike;
import scala.collection.TraversableOnce;
import scala.collection.generic.GenMapFactory;
import scala.collection.mutable.StringBuilder;
import scala.math.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            List$, Map$, Map, NumericRange

public final class NumericRange$
    implements Serializable
{

    public int count(Object start, Object end, Object step, boolean isInclusive, Integral num)
    {
        boolean posStep;
        Object zero;
        boolean upward;
        zero = num.zero();
        upward = num.lt(start, end);
        posStep = num.gt(step, zero);
        if(step != zero ? step != null ? (step instanceof Number) ? BoxesRunTime.equalsNumObject((Number)step, zero) : (step instanceof Character) ? BoxesRunTime.equalsCharObject((Character)step, zero) : step.equals(zero) : false : true)
            throw new IllegalArgumentException("step cannot be 0.");
        if(start != end ? start != null ? (start instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)start, end) : (start instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)start, end) : !start.equals(end) : true : false) goto _L2; else goto _L1
_L1:
        isInclusive ? 1 : 0;
          goto _L3
_L2:
        if(upward == posStep) goto _L5; else goto _L4
_L4:
        false;
          goto _L3
_L5:
        long longCount;
        Object diff = num.minus(end, start);
        long jumps = num.toLong(num.quot(diff, step));
        Object remainder = num.rem(diff, step);
        longCount = jumps + (long)(isInclusive || (zero != remainder ? zero != null ? (zero instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)zero, remainder) : (zero instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)zero, remainder) : !zero.equals(remainder) : true : false) ? 1 : 0);
        boolean isOverflow = longCount == 0L && num.lt(num.plus(start, step), end) == upward;
        if(longCount > 0x7fffffffL || longCount < 0L || isOverflow)
        {
            String word = isInclusive ? "to" : "until";
            String descr = List$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                start, word, end, "by", step
            })))).mkString(" ");
            throw new IllegalArgumentException((new StringBuilder()).append(descr).append(": seqs cannot contain more than Int.MaxValue elements.").toString());
        }
        (int)longCount;
_L3:
        return;
    }

    public NumericRange.Exclusive apply(Object start, Object end, Object step, Integral num)
    {
        return new NumericRange.Exclusive(start, end, step, num);
    }

    public NumericRange.Inclusive inclusive(Object start, Object end, Object step, Integral num)
    {
        return new NumericRange.Inclusive(start, end, step, num);
    }

    public Map defaultOrdering()
    {
        return defaultOrdering;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private NumericRange$()
    {
        MODULE$ = this;
        this;
        Map$.MODULE$;
        Predef$.MODULE$;
        Tuple2 atuple2[] = new Tuple2[9];
        atuple2;
        scala.math.Numeric.BigIntIsIntegral. 2 = scala.math.Numeric.BigIntIsIntegral..MODULE$;
        Predef$ predef$ = Predef$.MODULE$;
        scala.math.Ordering.BigInt. 3 = scala.math.Ordering.BigInt..MODULE$;
        scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
        atuple2[0] = new Tuple2(2, 3);
        atuple2;
_L3:
        1;
        if(false) goto _L2; else goto _L1
_L1:
        break MISSING_BLOCK_LABEL_72;
_L2:
        scala.math.Numeric.IntIsIntegral. 5;
        scala.math.Ordering.Int. 6;
        5 = scala.math.Numeric.IntIsIntegral..MODULE$;
        Predef$ predef$1 = Predef$.MODULE$;
        6 = scala.math.Ordering.Int..MODULE$;
        scala.Predef.ArrowAssoc. 4 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L3
        new Tuple2(5, 6);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_86;
_L4:
        2;
        break MISSING_BLOCK_LABEL_106;
        scala.math.Numeric.ShortIsIntegral. 8;
        scala.math.Ordering.Short. 9;
        8 = scala.math.Numeric.ShortIsIntegral..MODULE$;
        Predef$ predef$2 = Predef$.MODULE$;
        9 = scala.math.Ordering.Short..MODULE$;
        scala.Predef.ArrowAssoc. 7 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L4
        new Tuple2(8, 9);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_120;
_L5:
        3;
        break MISSING_BLOCK_LABEL_140;
        scala.math.Numeric.ByteIsIntegral. 11;
        scala.math.Ordering.Byte. 12;
        11 = scala.math.Numeric.ByteIsIntegral..MODULE$;
        Predef$ predef$3 = Predef$.MODULE$;
        12 = scala.math.Ordering.Byte..MODULE$;
        scala.Predef.ArrowAssoc. 10 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L5
        new Tuple2(11, 12);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_154;
_L6:
        4;
        break MISSING_BLOCK_LABEL_174;
        scala.math.Numeric.CharIsIntegral. 14;
        scala.math.Ordering.Char. 15;
        14 = scala.math.Numeric.CharIsIntegral..MODULE$;
        Predef$ predef$4 = Predef$.MODULE$;
        15 = scala.math.Ordering.Char..MODULE$;
        scala.Predef.ArrowAssoc. 13 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L6
        new Tuple2(14, 15);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_188;
_L7:
        5;
        break MISSING_BLOCK_LABEL_208;
        scala.math.Numeric.LongIsIntegral. 17;
        scala.math.Ordering.Long. 18;
        17 = scala.math.Numeric.LongIsIntegral..MODULE$;
        Predef$ predef$5 = Predef$.MODULE$;
        18 = scala.math.Ordering.Long..MODULE$;
        scala.Predef.ArrowAssoc. 16 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L7
        new Tuple2(17, 18);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        break MISSING_BLOCK_LABEL_223;
_L8:
        6;
        break MISSING_BLOCK_LABEL_243;
        scala.math.Numeric.FloatAsIfIntegral. 20;
        scala.math.Ordering.Float. 21;
        20 = scala.math.Numeric.FloatAsIfIntegral..MODULE$;
        Predef$ predef$6 = Predef$.MODULE$;
        21 = scala.math.Ordering.Float..MODULE$;
        scala.Predef.ArrowAssoc. 19 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L8
        new Tuple2(20, 21);
        JVM INSTR aastore ;
        JVM INSTR dup ;
          goto _L9
_L11:
        7;
          goto _L10
_L9:
        scala.math.Numeric.DoubleAsIfIntegral. 22;
        22 = scala.math.Numeric.DoubleAsIfIntegral..MODULE$;
        Predef$ predef$7 = Predef$.MODULE$;
          goto _L11
_L10:
        scala.Predef.ArrowAssoc..MODULE$.$minus$greater$extension(22, scala.math.Ordering.Double..MODULE$);
        JVM INSTR aastore ;
        JVM INSTR dup ;
        8;
        scala.Predef.ArrowAssoc..MODULE$.$minus$greater$extension(Predef$.MODULE$.any2ArrowAssoc(scala.math.Numeric.BigDecimalAsIfIntegral..MODULE$), scala.math.Ordering.BigDecimal..MODULE$);
        JVM INSTR aastore ;
        (Object[]);
        wrapRefArray();
        apply();
        (Map);
        defaultOrdering;
    }

    public static final NumericRange$ MODULE$;
    private final Map defaultOrdering;

    static 
    {
        new NumericRange$();
    }

    // Unreferenced inner class scala/collection/immutable/NumericRange$$anon$1

/* anonymous class */
    public class anon._cls1 extends NumericRange
    {

        private NumericRange underlyingRange$lzycompute()
        {
            anon._cls1 _lcls1 = this;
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
    public class anon._cls1 extends NumericRange
    {

        private NumericRange underlyingRange$lzycompute()
        {
            anon._cls1 _lcls1 = this;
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
            underlyingRange().foreach(new Serializable(f)                     return f$1.apply($outer._fld1.apply(x));
                }

                public static final long serialVersionUID = 0L;
                private final anon._cls1 $outer;
                private final Function1 f$1;

                    public 
                    {
                        if(anon._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anon._cls1.this;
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
                private final anon._cls1 $outer;
                private final Object el$1;

                    public 
                    {
                        if(anon._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = anon._cls1.this;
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
                super(fm$1.apply($outer.start()), fm$1.apply($outer.end()), fm$1.apply($outer.step()), $outer.isInclusive(), unum$1);
            }
    }

}
