// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigDecimal.scala

package scala.math;

import java.math.MathContext;
import scala.Array$;
import scala.Enumeration;
import scala.Function0;
import scala.MatchError;
import scala.None$;
import scala.Option;
import scala.Predef$;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.collection.SeqLike;
import scala.collection.immutable.NumericRange;
import scala.collection.immutable.Range;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.RichDouble$;
import scala.runtime.RichFloat$;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.math:
//            ScalaNumber, ScalaNumericConversions, BigDecimal$, ScalaNumericAnyConversions, 
//            BigInt

public class BigDecimal extends ScalaNumber
    implements ScalaNumericConversions, Serializable
{
    public static class RoundingMode. extends Enumeration
    {

        public scala.Enumeration.Value UP()
        {
            return UP;
        }

        public scala.Enumeration.Value DOWN()
        {
            return DOWN;
        }

        public scala.Enumeration.Value CEILING()
        {
            return CEILING;
        }

        public scala.Enumeration.Value FLOOR()
        {
            return FLOOR;
        }

        public scala.Enumeration.Value HALF_UP()
        {
            return HALF_UP;
        }

        public scala.Enumeration.Value HALF_DOWN()
        {
            return HALF_DOWN;
        }

        public scala.Enumeration.Value HALF_EVEN()
        {
            return HALF_EVEN;
        }

        public scala.Enumeration.Value UNNECESSARY()
        {
            return UNNECESSARY;
        }

        public static final RoundingMode. MODULE$ = this;
        private final scala.Enumeration.Value UP = Value();
        private final scala.Enumeration.Value DOWN = Value();
        private final scala.Enumeration.Value CEILING = Value();
        private final scala.Enumeration.Value FLOOR = Value();
        private final scala.Enumeration.Value HALF_UP = Value();
        private final scala.Enumeration.Value HALF_DOWN = Value();
        private final scala.Enumeration.Value HALF_EVEN = Value();
        private final scala.Enumeration.Value UNNECESSARY = Value();

        static 
        {
            new RoundingMode.();
        }

        public RoundingMode.()
        {
        }
    }


    public static BigDecimal javaBigDecimal2bigDecimal(java.math.BigDecimal bigdecimal)
    {
        return BigDecimal$.MODULE$.javaBigDecimal2bigDecimal(bigdecimal);
    }

    public static BigDecimal double2bigDecimal(double d)
    {
        return BigDecimal$.MODULE$.double2bigDecimal(d);
    }

    public static BigDecimal long2bigDecimal(long l)
    {
        return BigDecimal$.MODULE$.long2bigDecimal(l);
    }

    public static BigDecimal int2bigDecimal(int i)
    {
        return BigDecimal$.MODULE$.int2bigDecimal(i);
    }

    public static BigDecimal valueOf(double d, MathContext mathcontext)
    {
        return BigDecimal$.MODULE$.valueOf(d, mathcontext);
    }

    public static BigDecimal valueOf(double d)
    {
        return BigDecimal$.MODULE$.valueOf(d);
    }

    public static BigDecimal MaxLong()
    {
        return BigDecimal$.MODULE$.MaxLong();
    }

    public static BigDecimal MinLong()
    {
        return BigDecimal$.MODULE$.MinLong();
    }

    public static MathContext defaultMathContext()
    {
        return BigDecimal$.MODULE$.defaultMathContext();
    }

    public char toChar()
    {
        return ScalaNumericAnyConversions.class.toChar(this);
    }

    public byte toByte()
    {
        return ScalaNumericAnyConversions.class.toByte(this);
    }

    public short toShort()
    {
        return ScalaNumericAnyConversions.class.toShort(this);
    }

    public int toInt()
    {
        return ScalaNumericAnyConversions.class.toInt(this);
    }

    public long toLong()
    {
        return ScalaNumericAnyConversions.class.toLong(this);
    }

    public float toFloat()
    {
        return ScalaNumericAnyConversions.class.toFloat(this);
    }

    public double toDouble()
    {
        return ScalaNumericAnyConversions.class.toDouble(this);
    }

    public int unifiedPrimitiveHashcode()
    {
        return ScalaNumericAnyConversions.class.unifiedPrimitiveHashcode(this);
    }

    public boolean unifiedPrimitiveEquals(Object x)
    {
        return ScalaNumericAnyConversions.class.unifiedPrimitiveEquals(this, x);
    }

    public java.math.BigDecimal bigDecimal()
    {
        return bigDecimal;
    }

    public MathContext mc()
    {
        return mc;
    }

    private BigDecimal bigdec2BigDecimal(java.math.BigDecimal x)
    {
        return new BigDecimal(x, mc());
    }

    public int hashCode()
    {
        return isWhole() ? unifiedPrimitiveHashcode() : ScalaRunTime$.MODULE$.hash(doubleValue());
    }

    public boolean equals(Object that)
    {
        boolean flag;
label0:
        {
            if(that instanceof BigDecimal)
            {
                BigDecimal bigdecimal = (BigDecimal)that;
                flag = equals(bigdecimal);
                break label0;
            }
            if(that instanceof BigInt)
            {
                BigInt bigint = (BigInt)that;
                Option option;
                if(!(option = toBigIntExact()).isEmpty())
                {
                    BigInt bigint1 = (BigInt)option.get();
                    if(bigint.equals(bigint1))
                    {
                        flag = true;
                        break label0;
                    }
                }
                flag = false;
            } else
            if(that instanceof Double)
            {
                double d = BoxesRunTime.unboxToDouble(that);
                flag = isValidDouble() && toDouble() == d;
            } else
            if(that instanceof Float)
            {
                float f = BoxesRunTime.unboxToFloat(that);
                flag = isValidFloat() && toFloat() == f;
            } else
            {
                flag = isValidLong() && unifiedPrimitiveEquals(that);
            }
        }
        return flag;
    }

    public boolean isValidByte()
    {
        return noArithmeticException(new Serializable() {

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
            public final BigDecimal $outer;

            public 
            {
                if(BigDecimal.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BigDecimal.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public boolean isValidShort()
    {
        return noArithmeticException(new Serializable() {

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
            public final BigDecimal $outer;

            public 
            {
                if(BigDecimal.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BigDecimal.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public boolean isValidChar()
    {
        return isValidInt() && toIntExact() >= 0 && toIntExact() <= 65535;
    }

    public boolean isValidInt()
    {
        return noArithmeticException(new Serializable() {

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
            public final BigDecimal $outer;

            public 
            {
                if(BigDecimal.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BigDecimal.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public boolean isValidLong()
    {
        return noArithmeticException(new Serializable() {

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
            public final BigDecimal $outer;

            public 
            {
                if(BigDecimal.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BigDecimal.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public boolean isValidFloat()
    {
        float f = toFloat();
        Predef$ predef$ = Predef$.MODULE$;
        return !RichFloat$.MODULE$.isInfinity$extension(f) && bigDecimal().compareTo(new java.math.BigDecimal(f)) == 0;
    }

    public boolean isValidDouble()
    {
        double d = toDouble();
        Predef$ predef$ = Predef$.MODULE$;
        return !RichDouble$.MODULE$.isInfinity$extension(d) && bigDecimal().compareTo(new java.math.BigDecimal(d)) == 0;
    }

    private boolean noArithmeticException(Function0 body)
    {
        body.apply$mcV$sp();
        true;
          goto _L1
        JVM INSTR pop ;
        false;
_L1:
        return;
    }

    public boolean isWhole()
    {
        BigDecimal bigdecimal;
        BigDecimal bigdecimal1;
        BigDecimal bigdecimal2 = remainder(BigDecimal$.MODULE$.int2bigDecimal(1));
        bigdecimal1 = BigDecimal$.MODULE$.apply(0);
        bigdecimal = bigdecimal2;
        return bigdecimal2 != bigdecimal1 ? bigdecimal != null ? (bigdecimal instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)bigdecimal, bigdecimal1) : (bigdecimal instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)bigdecimal, bigdecimal1) : !bigdecimal.equals(bigdecimal1) : true : false;
    }

    public java.math.BigDecimal underlying()
    {
        return bigDecimal();
    }

    public boolean equals(BigDecimal that)
    {
        return compare(that) == 0;
    }

    public int compare(BigDecimal that)
    {
        return bigDecimal().compareTo(that.bigDecimal());
    }

    public boolean $less$eq(BigDecimal that)
    {
        return compare(that) <= 0;
    }

    public boolean $greater$eq(BigDecimal that)
    {
        return compare(that) >= 0;
    }

    public boolean $less(BigDecimal that)
    {
        return compare(that) < 0;
    }

    public boolean $greater(BigDecimal that)
    {
        return compare(that) > 0;
    }

    public BigDecimal $plus(BigDecimal that)
    {
        return bigdec2BigDecimal(bigDecimal().add(that.bigDecimal()));
    }

    public BigDecimal $minus(BigDecimal that)
    {
        return bigdec2BigDecimal(bigDecimal().subtract(that.bigDecimal()));
    }

    public BigDecimal $times(BigDecimal that)
    {
        return bigdec2BigDecimal(bigDecimal().multiply(that.bigDecimal(), mc()));
    }

    public BigDecimal $div(BigDecimal that)
    {
        return bigdec2BigDecimal(bigDecimal().divide(that.bigDecimal(), mc()));
    }

    public Tuple2 $div$percent(BigDecimal that)
    {
        java.math.BigDecimal abigdecimal[] = bigDecimal().divideAndRemainder(that.bigDecimal());
        Option option = Array$.MODULE$.unapplySeq(abigdecimal);
        if(!option.isEmpty() && option.get() != null && ((SeqLike)option.get()).lengthCompare(2) == 0)
            return new Tuple2(bigdec2BigDecimal((java.math.BigDecimal)((SeqLike)option.get()).apply(0)), bigdec2BigDecimal((java.math.BigDecimal)((SeqLike)option.get()).apply(1)));
        else
            throw new MatchError(abigdecimal);
    }

    public BigDecimal quot(BigDecimal that)
    {
        return bigdec2BigDecimal(bigDecimal().divideToIntegralValue(that.bigDecimal()));
    }

    public BigDecimal min(BigDecimal that)
    {
        return bigdec2BigDecimal(bigDecimal().min(that.bigDecimal()));
    }

    public BigDecimal max(BigDecimal that)
    {
        return bigdec2BigDecimal(bigDecimal().max(that.bigDecimal()));
    }

    public BigDecimal remainder(BigDecimal that)
    {
        return bigdec2BigDecimal(bigDecimal().remainder(that.bigDecimal()));
    }

    public BigDecimal $percent(BigDecimal that)
    {
        return remainder(that);
    }

    public BigDecimal pow(int n)
    {
        return bigdec2BigDecimal(bigDecimal().pow(n, mc()));
    }

    public BigDecimal unary_$minus()
    {
        return bigdec2BigDecimal(bigDecimal().negate());
    }

    public BigDecimal abs()
    {
        return bigdec2BigDecimal(bigDecimal().abs());
    }

    public int signum()
    {
        return bigDecimal().signum();
    }

    public int precision()
    {
        return bigDecimal().precision();
    }

    public BigDecimal round(MathContext mc)
    {
        return bigdec2BigDecimal(bigDecimal().round(mc));
    }

    public int scale()
    {
        return bigDecimal().scale();
    }

    public BigDecimal ulp()
    {
        return bigdec2BigDecimal(bigDecimal().ulp());
    }

    public BigDecimal apply(MathContext mc)
    {
        return BigDecimal$.MODULE$.apply(bigDecimal().toString(), mc);
    }

    public BigDecimal setScale(int scale)
    {
        return bigdec2BigDecimal(bigDecimal().setScale(scale));
    }

    public BigDecimal setScale(int scale, scala.Enumeration.Value mode)
    {
        return bigdec2BigDecimal(bigDecimal().setScale(scale, mode.id()));
    }

    public byte byteValue()
    {
        return (byte)intValue();
    }

    public short shortValue()
    {
        return (short)intValue();
    }

    public char charValue()
    {
        return (char)intValue();
    }

    public int intValue()
    {
        return bigDecimal().intValue();
    }

    public long longValue()
    {
        return bigDecimal().longValue();
    }

    public float floatValue()
    {
        return bigDecimal().floatValue();
    }

    public double doubleValue()
    {
        return bigDecimal().doubleValue();
    }

    public byte toByteExact()
    {
        return bigDecimal().byteValueExact();
    }

    public short toShortExact()
    {
        return bigDecimal().shortValueExact();
    }

    public int toIntExact()
    {
        return bigDecimal().intValueExact();
    }

    public long toLongExact()
    {
        return bigDecimal().longValueExact();
    }

    public scala.collection.immutable.Range.Partial until(BigDecimal end)
    {
        return new scala.collection.immutable.Range.Partial(new Serializable(end) {

            public final scala.collection.immutable.NumericRange.Exclusive apply(BigDecimal x$2)
            {
                return $outer.until(end$1, x$2);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((BigDecimal)v1);
            }

            public static final long serialVersionUID = 0L;
            private final BigDecimal $outer;
            private final BigDecimal end$1;

            public 
            {
                if(BigDecimal.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BigDecimal.this;
                    this.end$1 = end$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public scala.collection.immutable.NumericRange.Exclusive until(BigDecimal end, BigDecimal step)
    {
        return scala.collection.immutable.Range.BigDecimal..MODULE$.apply(this, end, step);
    }

    public scala.collection.immutable.Range.Partial to(BigDecimal end)
    {
        return new scala.collection.immutable.Range.Partial(new Serializable(end) {

            public final scala.collection.immutable.NumericRange.Inclusive apply(BigDecimal x$3)
            {
                return $outer.to(end$2, x$3);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((BigDecimal)v1);
            }

            public static final long serialVersionUID = 0L;
            private final BigDecimal $outer;
            private final BigDecimal end$2;

            public 
            {
                if(BigDecimal.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = BigDecimal.this;
                    this.end$2 = end$2;
                    super();
                    return;
                }
            }
        }
);
    }

    public scala.collection.immutable.NumericRange.Inclusive to(BigDecimal end, BigDecimal step)
    {
        return scala.collection.immutable.Range.BigDecimal..MODULE$.inclusive(this, end, step);
    }

    public BigInt toBigInt()
    {
        return new BigInt(bigDecimal().toBigInteger());
    }

    public Option toBigIntExact()
    {
        new Some(new BigInt(bigDecimal().toBigIntegerExact()));
          goto _L1
        JVM INSTR pop ;
        None$.MODULE$;
_L1:
        return;
    }

    public String toString()
    {
        return bigDecimal().toString();
    }

    public volatile Object underlying()
    {
        return underlying();
    }

    public BigDecimal(java.math.BigDecimal bigDecimal, MathContext mc)
    {
        this.bigDecimal = bigDecimal;
        this.mc = mc;
        super();
        ScalaNumericAnyConversions.class.$init$(this);
    }

    public BigDecimal(java.math.BigDecimal bigDecimal)
    {
        this(bigDecimal, BigDecimal$.MODULE$.defaultMathContext());
    }

    private final java.math.BigDecimal bigDecimal;
    private final MathContext mc;
}
