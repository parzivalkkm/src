// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigDecimal.scala

package scala.math;

import java.math.BigDecimal;
import java.math.MathContext;
import scala.Predef$;
import scala.Serializable;
import scala.collection.immutable.NumericRange;
import scala.collection.immutable.Range;
import scala.collection.mutable.ArrayOps;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.math:
//            BigDecimal, BigInt$, BigInt

public final class BigDecimal$
    implements Serializable
{

    private scala.math.BigDecimal[] cache$lzycompute()
    {
        BigDecimal$ bigdecimal$ = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            cache = new scala.math.BigDecimal[(maxCached() - minCached()) + 1];
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return cache;
        bigdecimal$;
        JVM INSTR monitorexit ;
        throw ;
    }

    private int minCached()
    {
        return minCached;
    }

    private int maxCached()
    {
        return maxCached;
    }

    public MathContext defaultMathContext()
    {
        return defaultMathContext;
    }

    /**
     * @deprecated Method MinLong is deprecated
     */

    public scala.math.BigDecimal MinLong()
    {
        return MinLong;
    }

    /**
     * @deprecated Method MaxLong is deprecated
     */

    public scala.math.BigDecimal MaxLong()
    {
        return MaxLong;
    }

    private scala.math.BigDecimal[] cache()
    {
        return bitmap$0 ? cache : cache$lzycompute();
    }

    public scala.math.BigDecimal valueOf(double d)
    {
        return apply(BigDecimal.valueOf(d));
    }

    public scala.math.BigDecimal valueOf(double d, MathContext mc)
    {
        return apply(BigDecimal.valueOf(d), mc);
    }

    public scala.math.BigDecimal apply(int i)
    {
        return apply(i, defaultMathContext());
    }

    public scala.math.BigDecimal apply(int i, MathContext mc)
    {
        mc;
        MathContext mathcontext = defaultMathContext();
        if(mc != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(mathcontext == null) goto _L4; else goto _L3
_L2:
        mathcontext;
        equals();
        JVM INSTR ifeq 92;
           goto _L4 _L3
_L4:
        if(minCached() > i || i > maxCached()) goto _L3; else goto _L5
_L5:
        scala.math.BigDecimal n;
        int offset = i - minCached();
        n = cache()[offset];
        if(n == null)
        {
            n = new scala.math.BigDecimal(BigDecimal.valueOf(i), mc);
            cache()[offset] = n;
        }
        n;
          goto _L6
_L3:
        new scala.math.BigDecimal(BigDecimal.valueOf(i), mc);
_L6:
        return;
    }

    public scala.math.BigDecimal apply(long l)
    {
        return (long)minCached() > l || l > (long)maxCached() ? new scala.math.BigDecimal(BigDecimal.valueOf(l), defaultMathContext()) : apply((int)l);
    }

    public scala.math.BigDecimal apply(long l, MathContext mc)
    {
        return new scala.math.BigDecimal(new BigDecimal(l, mc), mc);
    }

    public scala.math.BigDecimal apply(long unscaledVal, int scale)
    {
        return apply(BigInt$.MODULE$.apply(unscaledVal), scale);
    }

    public scala.math.BigDecimal apply(long unscaledVal, int scale, MathContext mc)
    {
        return apply(BigInt$.MODULE$.apply(unscaledVal), scale, mc);
    }

    public scala.math.BigDecimal apply(double d)
    {
        return apply(d, defaultMathContext());
    }

    public scala.math.BigDecimal apply(double d, MathContext mc)
    {
        return new scala.math.BigDecimal(new BigDecimal(Double.toString(d), mc), mc);
    }

    public scala.math.BigDecimal apply(char x[])
    {
        return apply(x, defaultMathContext());
    }

    public scala.math.BigDecimal apply(char x[], MathContext mc)
    {
        return new scala.math.BigDecimal(new BigDecimal(Predef$.MODULE$.charArrayOps(x).mkString(), mc), mc);
    }

    public scala.math.BigDecimal apply(String x)
    {
        return apply(x, defaultMathContext());
    }

    public scala.math.BigDecimal apply(String x, MathContext mc)
    {
        return new scala.math.BigDecimal(new BigDecimal(x, mc), mc);
    }

    public scala.math.BigDecimal apply(BigInt x)
    {
        return apply(x, defaultMathContext());
    }

    public scala.math.BigDecimal apply(BigInt x, MathContext mc)
    {
        return new scala.math.BigDecimal(new BigDecimal(x.bigInteger(), mc), mc);
    }

    public scala.math.BigDecimal apply(BigInt unscaledVal, int scale)
    {
        return apply(unscaledVal, scale, defaultMathContext());
    }

    public scala.math.BigDecimal apply(BigInt unscaledVal, int scale, MathContext mc)
    {
        return new scala.math.BigDecimal(new BigDecimal(unscaledVal.bigInteger(), scale, mc), mc);
    }

    public scala.math.BigDecimal apply(BigDecimal bd)
    {
        return apply(bd, defaultMathContext());
    }

    public scala.math.BigDecimal apply(BigDecimal bd, MathContext mc)
    {
        return new scala.math.BigDecimal(bd, mc);
    }

    public scala.math.BigDecimal int2bigDecimal(int i)
    {
        return apply(i);
    }

    public scala.math.BigDecimal long2bigDecimal(long l)
    {
        return apply(l);
    }

    public scala.math.BigDecimal double2bigDecimal(double d)
    {
        return valueOf(d, defaultMathContext());
    }

    public scala.math.BigDecimal javaBigDecimal2bigDecimal(BigDecimal x)
    {
        return apply(x);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private BigDecimal$()
    {
        defaultMathContext = MathContext.DECIMAL128;
    }

    public static final BigDecimal$ MODULE$ = this;
    private final int minCached = -512;
    private final int maxCached = 512;
    private final MathContext defaultMathContext;
    private final scala.math.BigDecimal MinLong = new scala.math.BigDecimal(BigDecimal.valueOf(0x8000000000000000L), defaultMathContext());
    private final scala.math.BigDecimal MaxLong = new scala.math.BigDecimal(BigDecimal.valueOf(0x7fffffffffffffffL), defaultMathContext());
    private scala.math.BigDecimal cache[];
    private volatile boolean bitmap$0;

    static 
    {
        new BigDecimal$();
    }

    // Unreferenced inner class scala/math/BigDecimal$$anonfun$to$1

/* anonymous class */
    public class anonfun.to._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final scala.collection.immutable.NumericRange.Inclusive apply(scala.math.BigDecimal x$3)
        {
            return $outer.to(end$2, x$3);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((scala.math.BigDecimal)v1);
        }

        public static final long serialVersionUID = 0L;
        private final scala.math.BigDecimal $outer;
        private final scala.math.BigDecimal end$2;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.end$2 = end$2;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/math/BigDecimal$$anonfun$until$1

/* anonymous class */
    public class anonfun.until._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final scala.collection.immutable.NumericRange.Exclusive apply(scala.math.BigDecimal x$2)
        {
            return $outer.until(end$1, x$2);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((scala.math.BigDecimal)v1);
        }

        public static final long serialVersionUID = 0L;
        private final scala.math.BigDecimal $outer;
        private final scala.math.BigDecimal end$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.end$1 = end$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/math/BigDecimal$$anonfun$isValidInt$1

/* anonymous class */
    public class anonfun.isValidInt._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            $outer.toIntExact();
        }

        public void apply$mcV$sp()
        {
            $outer.toIntExact();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final scala.math.BigDecimal $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/math/BigDecimal$$anonfun$isValidByte$1

/* anonymous class */
    public class anonfun.isValidByte._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            $outer.toByteExact();
        }

        public void apply$mcV$sp()
        {
            $outer.toByteExact();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final scala.math.BigDecimal $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/math/BigDecimal$$anonfun$isValidLong$1

/* anonymous class */
    public class anonfun.isValidLong._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            $outer.toLongExact();
        }

        public void apply$mcV$sp()
        {
            $outer.toLongExact();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final scala.math.BigDecimal $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/math/BigDecimal$$anonfun$isValidShort$1

/* anonymous class */
    public class anonfun.isValidShort._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            $outer.toShortExact();
        }

        public void apply$mcV$sp()
        {
            $outer.toShortExact();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final scala.math.BigDecimal $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
