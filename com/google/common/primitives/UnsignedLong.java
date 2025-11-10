// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsignedLong.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.math.BigInteger;

// Referenced classes of package com.google.common.primitives:
//            UnsignedLongs, Longs

public final class UnsignedLong extends Number
    implements Comparable, Serializable
{

    private UnsignedLong(long value)
    {
        this.value = value;
    }

    public static UnsignedLong fromLongBits(long bits)
    {
        return new UnsignedLong(bits);
    }

    public static UnsignedLong valueOf(long value)
    {
        Preconditions.checkArgument(value >= 0L, "value (%s) is outside the range for an unsigned long value", value);
        return fromLongBits(value);
    }

    public static UnsignedLong valueOf(BigInteger value)
    {
        Preconditions.checkNotNull(value);
        Preconditions.checkArgument(value.signum() >= 0 && value.bitLength() <= 64, "value (%s) is outside the range for an unsigned long value", value);
        return fromLongBits(value.longValue());
    }

    public static UnsignedLong valueOf(String string)
    {
        return valueOf(string, 10);
    }

    public static UnsignedLong valueOf(String string, int radix)
    {
        return fromLongBits(UnsignedLongs.parseUnsignedLong(string, radix));
    }

    public UnsignedLong plus(UnsignedLong val)
    {
        return fromLongBits(value + ((UnsignedLong)Preconditions.checkNotNull(val)).value);
    }

    public UnsignedLong minus(UnsignedLong val)
    {
        return fromLongBits(value - ((UnsignedLong)Preconditions.checkNotNull(val)).value);
    }

    public UnsignedLong times(UnsignedLong val)
    {
        return fromLongBits(value * ((UnsignedLong)Preconditions.checkNotNull(val)).value);
    }

    public UnsignedLong dividedBy(UnsignedLong val)
    {
        return fromLongBits(UnsignedLongs.divide(value, ((UnsignedLong)Preconditions.checkNotNull(val)).value));
    }

    public UnsignedLong mod(UnsignedLong val)
    {
        return fromLongBits(UnsignedLongs.remainder(value, ((UnsignedLong)Preconditions.checkNotNull(val)).value));
    }

    public int intValue()
    {
        return (int)value;
    }

    public long longValue()
    {
        return value;
    }

    public float floatValue()
    {
        float fValue = value & 0x7fffffffffffffffL;
        if(value < 0L)
            fValue += 9.223372E+018F;
        return fValue;
    }

    public double doubleValue()
    {
        double dValue = value & 0x7fffffffffffffffL;
        if(value < 0L)
            dValue += 9.2233720368547758E+018D;
        return dValue;
    }

    public BigInteger bigIntegerValue()
    {
        BigInteger bigInt = BigInteger.valueOf(value & 0x7fffffffffffffffL);
        if(value < 0L)
            bigInt = bigInt.setBit(63);
        return bigInt;
    }

    public int compareTo(UnsignedLong o)
    {
        Preconditions.checkNotNull(o);
        return UnsignedLongs.compare(value, o.value);
    }

    public int hashCode()
    {
        return Longs.hashCode(value);
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof UnsignedLong)
        {
            UnsignedLong other = (UnsignedLong)obj;
            return value == other.value;
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return UnsignedLongs.toString(value);
    }

    public String toString(int radix)
    {
        return UnsignedLongs.toString(value, radix);
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((UnsignedLong)obj);
    }

    private static final long UNSIGNED_MASK = 0x7fffffffffffffffL;
    public static final UnsignedLong ZERO = new UnsignedLong(0L);
    public static final UnsignedLong ONE = new UnsignedLong(1L);
    public static final UnsignedLong MAX_VALUE = new UnsignedLong(-1L);
    private final long value;

}
