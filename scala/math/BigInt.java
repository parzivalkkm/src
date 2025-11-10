// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigInt.scala

package scala.math;

import java.math.BigInteger;
import scala.*;
import scala.collection.immutable.NumericRange;
import scala.collection.immutable.Range;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;
import scala.util.Random;

// Referenced classes of package scala.math:
//            ScalaNumber, ScalaNumericConversions, BigInt$, ScalaNumericAnyConversions, 
//            BigDecimal

public class BigInt extends ScalaNumber
    implements ScalaNumericConversions, Serializable
{

    public static BigInt javaBigInteger2bigInt(BigInteger biginteger)
    {
        return BigInt$.MODULE$.javaBigInteger2bigInt(biginteger);
    }

    public static BigInt long2bigInt(long l)
    {
        return BigInt$.MODULE$.long2bigInt(l);
    }

    public static BigInt int2bigInt(int i)
    {
        return BigInt$.MODULE$.int2bigInt(i);
    }

    public static BigInt probablePrime(int i, Random random)
    {
        return BigInt$.MODULE$.probablePrime(i, random);
    }

    public static BigInt apply(BigInteger biginteger)
    {
        return BigInt$.MODULE$.apply(biginteger);
    }

    public static BigInt apply(String s, int i)
    {
        return BigInt$.MODULE$.apply(s, i);
    }

    public static BigInt apply(String s)
    {
        return BigInt$.MODULE$.apply(s);
    }

    public static BigInt apply(int i, Random random)
    {
        return BigInt$.MODULE$.apply(i, random);
    }

    public static BigInt apply(int i, int j, Random random)
    {
        return BigInt$.MODULE$.apply(i, j, random);
    }

    public static BigInt apply(int i, byte abyte0[])
    {
        return BigInt$.MODULE$.apply(i, abyte0);
    }

    public static BigInt apply(byte abyte0[])
    {
        return BigInt$.MODULE$.apply(abyte0);
    }

    public static BigInt apply(long l)
    {
        return BigInt$.MODULE$.apply(l);
    }

    public static BigInt apply(int i)
    {
        return BigInt$.MODULE$.apply(i);
    }

    public static BigInt MaxLong()
    {
        return BigInt$.MODULE$.MaxLong();
    }

    public static BigInt MinLong()
    {
        return BigInt$.MODULE$.MinLong();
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

    public BigInteger bigInteger()
    {
        return bigInteger;
    }

    public int hashCode()
    {
        return isValidLong() ? unifiedPrimitiveHashcode() : ScalaRunTime$.MODULE$.hash(bigInteger());
    }

    public boolean equals(Object that)
    {
        boolean flag;
label0:
        {
            if(that instanceof BigInt)
            {
                BigInt bigint = (BigInt)that;
                flag = equals(bigint);
                break label0;
            }
            if(that instanceof BigDecimal)
            {
                BigDecimal bigdecimal = (BigDecimal)that;
                Option option;
                if(!(option = bigdecimal.toBigIntExact()).isEmpty())
                {
                    BigInt bigint1 = (BigInt)option.get();
                    if(equals(bigint1))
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
        return $greater$eq(BigInt$.MODULE$.int2bigInt(-128)) && $less$eq(BigInt$.MODULE$.int2bigInt(127));
    }

    public boolean isValidShort()
    {
        return $greater$eq(BigInt$.MODULE$.int2bigInt(-32768)) && $less$eq(BigInt$.MODULE$.int2bigInt(32767));
    }

    public boolean isValidChar()
    {
        return $greater$eq(BigInt$.MODULE$.int2bigInt(0)) && $less$eq(BigInt$.MODULE$.int2bigInt(65535));
    }

    public boolean isValidInt()
    {
        return $greater$eq(BigInt$.MODULE$.int2bigInt(0x80000000)) && $less$eq(BigInt$.MODULE$.int2bigInt(0x7fffffff));
    }

    public boolean isValidLong()
    {
        return $greater$eq(BigInt$.MODULE$.long2bigInt(0x8000000000000000L)) && $less$eq(BigInt$.MODULE$.long2bigInt(0x7fffffffffffffffL));
    }

    public boolean isValidFloat()
    {
        int bitLen = bitLength();
        if(bitLen <= 24) goto _L2; else goto _L1
_L1:
        int lowest = lowestSetBit();
        if(bitLen > 128 || lowest < bitLen - 24 || lowest >= 128) goto _L3; else goto _L2
_L2:
        if(bitLengthOverflow()) goto _L3; else goto _L4
_L4:
        true;
          goto _L5
_L3:
        false;
_L5:
        return;
    }

    public boolean isValidDouble()
    {
        int bitLen = bitLength();
        if(bitLen <= 53) goto _L2; else goto _L1
_L1:
        int lowest = lowestSetBit();
        if(bitLen > 1024 || lowest < bitLen - 53 || lowest >= 1024) goto _L3; else goto _L2
_L2:
        if(bitLengthOverflow()) goto _L3; else goto _L4
_L4:
        true;
          goto _L5
_L3:
        false;
_L5:
        return;
    }

    private boolean bitLengthOverflow()
    {
        BigInteger shifted = bigInteger().shiftRight(0x7fffffff);
        return shifted.signum() != 0 && !shifted.equals(BigInt$.MODULE$.scala$math$BigInt$$minusOne());
    }

    public boolean isWhole()
    {
        return true;
    }

    public BigInteger underlying()
    {
        return bigInteger();
    }

    public boolean equals(BigInt that)
    {
        return compare(that) == 0;
    }

    public int compare(BigInt that)
    {
        return bigInteger().compareTo(that.bigInteger());
    }

    public boolean $less$eq(BigInt that)
    {
        return compare(that) <= 0;
    }

    public boolean $greater$eq(BigInt that)
    {
        return compare(that) >= 0;
    }

    public boolean $less(BigInt that)
    {
        return compare(that) < 0;
    }

    public boolean $greater(BigInt that)
    {
        return compare(that) > 0;
    }

    public BigInt $plus(BigInt that)
    {
        return new BigInt(bigInteger().add(that.bigInteger()));
    }

    public BigInt $minus(BigInt that)
    {
        return new BigInt(bigInteger().subtract(that.bigInteger()));
    }

    public BigInt $times(BigInt that)
    {
        return new BigInt(bigInteger().multiply(that.bigInteger()));
    }

    public BigInt $div(BigInt that)
    {
        return new BigInt(bigInteger().divide(that.bigInteger()));
    }

    public BigInt $percent(BigInt that)
    {
        return new BigInt(bigInteger().remainder(that.bigInteger()));
    }

    public Tuple2 $div$percent(BigInt that)
    {
        BigInteger dr[] = bigInteger().divideAndRemainder(that.bigInteger());
        return new Tuple2(new BigInt(dr[0]), new BigInt(dr[1]));
    }

    public BigInt $less$less(int n)
    {
        return new BigInt(bigInteger().shiftLeft(n));
    }

    public BigInt $greater$greater(int n)
    {
        return new BigInt(bigInteger().shiftRight(n));
    }

    public BigInt $amp(BigInt that)
    {
        return new BigInt(bigInteger().and(that.bigInteger()));
    }

    public BigInt $bar(BigInt that)
    {
        return new BigInt(bigInteger().or(that.bigInteger()));
    }

    public BigInt $up(BigInt that)
    {
        return new BigInt(bigInteger().xor(that.bigInteger()));
    }

    public BigInt $amp$tilde(BigInt that)
    {
        return new BigInt(bigInteger().andNot(that.bigInteger()));
    }

    public BigInt gcd(BigInt that)
    {
        return new BigInt(bigInteger().gcd(that.bigInteger()));
    }

    public BigInt mod(BigInt that)
    {
        return new BigInt(bigInteger().mod(that.bigInteger()));
    }

    public BigInt min(BigInt that)
    {
        return new BigInt(bigInteger().min(that.bigInteger()));
    }

    public BigInt max(BigInt that)
    {
        return new BigInt(bigInteger().max(that.bigInteger()));
    }

    public BigInt pow(int exp)
    {
        return new BigInt(bigInteger().pow(exp));
    }

    public BigInt modPow(BigInt exp, BigInt m)
    {
        return new BigInt(bigInteger().modPow(exp.bigInteger(), m.bigInteger()));
    }

    public BigInt modInverse(BigInt m)
    {
        return new BigInt(bigInteger().modInverse(m.bigInteger()));
    }

    public BigInt unary_$minus()
    {
        return new BigInt(bigInteger().negate());
    }

    public BigInt abs()
    {
        return new BigInt(bigInteger().abs());
    }

    public int signum()
    {
        return bigInteger().signum();
    }

    /**
     * @deprecated Method $tilde is deprecated
     */

    public BigInt $tilde()
    {
        return unary_$tilde();
    }

    public BigInt unary_$tilde()
    {
        return new BigInt(bigInteger().not());
    }

    public boolean testBit(int n)
    {
        return bigInteger().testBit(n);
    }

    public BigInt setBit(int n)
    {
        return new BigInt(bigInteger().setBit(n));
    }

    public BigInt clearBit(int n)
    {
        return new BigInt(bigInteger().clearBit(n));
    }

    public BigInt flipBit(int n)
    {
        return new BigInt(bigInteger().flipBit(n));
    }

    public int lowestSetBit()
    {
        return bigInteger().getLowestSetBit();
    }

    public int bitLength()
    {
        return bigInteger().bitLength();
    }

    public int bitCount()
    {
        return bigInteger().bitCount();
    }

    public boolean isProbablePrime(int certainty)
    {
        return bigInteger().isProbablePrime(certainty);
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
        return bigInteger().intValue();
    }

    public long longValue()
    {
        return bigInteger().longValue();
    }

    public float floatValue()
    {
        return bigInteger().floatValue();
    }

    public double doubleValue()
    {
        return bigInteger().doubleValue();
    }

    public scala.collection.immutable.NumericRange.Exclusive until(BigInt end, BigInt step)
    {
        return scala.collection.immutable.Range.BigInt..MODULE$.apply(this, end, step);
    }

    public BigInt until$default$2()
    {
        return BigInt$.MODULE$.apply(1);
    }

    public scala.collection.immutable.NumericRange.Inclusive to(BigInt end, BigInt step)
    {
        return scala.collection.immutable.Range.BigInt..MODULE$.inclusive(this, end, step);
    }

    public BigInt to$default$2()
    {
        return BigInt$.MODULE$.apply(1);
    }

    public String toString()
    {
        return bigInteger().toString();
    }

    public String toString(int radix)
    {
        return bigInteger().toString(radix);
    }

    public byte[] toByteArray()
    {
        return bigInteger().toByteArray();
    }

    public volatile Object underlying()
    {
        return underlying();
    }

    public BigInt(BigInteger bigInteger)
    {
        this.bigInteger = bigInteger;
        super();
        ScalaNumericAnyConversions.class.$init$(this);
    }

    private final BigInteger bigInteger;
}
