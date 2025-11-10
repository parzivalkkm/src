// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigReal.java

package org.apache.commons.math.util;

import java.io.Serializable;
import java.math.*;
import org.apache.commons.math.Field;
import org.apache.commons.math.FieldElement;

// Referenced classes of package org.apache.commons.math.util:
//            BigRealField

public class BigReal
    implements FieldElement, Comparable, Serializable
{

    public BigReal(BigDecimal val)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = val;
    }

    public BigReal(BigInteger val)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(val);
    }

    public BigReal(BigInteger unscaledVal, int scale)
    {
        roundingMode = RoundingMode.HALF_UP;
        this.scale = 64;
        d = new BigDecimal(unscaledVal, scale);
    }

    public BigReal(BigInteger unscaledVal, int scale, MathContext mc)
    {
        roundingMode = RoundingMode.HALF_UP;
        this.scale = 64;
        d = new BigDecimal(unscaledVal, scale, mc);
    }

    public BigReal(BigInteger val, MathContext mc)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(val, mc);
    }

    public BigReal(char in[])
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(in);
    }

    public BigReal(char in[], int offset, int len)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(in, offset, len);
    }

    public BigReal(char in[], int offset, int len, MathContext mc)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(in, offset, len, mc);
    }

    public BigReal(char in[], MathContext mc)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(in, mc);
    }

    public BigReal(double val)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(val);
    }

    public BigReal(double val, MathContext mc)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(val, mc);
    }

    public BigReal(int val)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(val);
    }

    public BigReal(int val, MathContext mc)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(val, mc);
    }

    public BigReal(long val)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(val);
    }

    public BigReal(long val, MathContext mc)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(val, mc);
    }

    public BigReal(String val)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(val);
    }

    public BigReal(String val, MathContext mc)
    {
        roundingMode = RoundingMode.HALF_UP;
        scale = 64;
        d = new BigDecimal(val, mc);
    }

    public RoundingMode getRoundingMode()
    {
        return roundingMode;
    }

    public void setRoundingMode(RoundingMode roundingMode)
    {
        this.roundingMode = roundingMode;
    }

    public int getScale()
    {
        return scale;
    }

    public void setScale(int scale)
    {
        this.scale = scale;
    }

    public BigReal add(BigReal a)
    {
        return new BigReal(d.add(a.d));
    }

    public BigReal subtract(BigReal a)
    {
        return new BigReal(d.subtract(a.d));
    }

    public BigReal divide(BigReal a)
        throws ArithmeticException
    {
        return new BigReal(d.divide(a.d, scale, roundingMode));
    }

    public BigReal multiply(BigReal a)
    {
        return new BigReal(d.multiply(a.d));
    }

    public int compareTo(BigReal a)
    {
        return d.compareTo(a.d);
    }

    public double doubleValue()
    {
        return d.doubleValue();
    }

    public BigDecimal bigDecimalValue()
    {
        return d;
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof BigReal)
            return d.equals(((BigReal)other).d);
        else
            return false;
    }

    public int hashCode()
    {
        return d.hashCode();
    }

    public Field getField()
    {
        return BigRealField.getInstance();
    }

    public volatile Object divide(Object x0)
        throws ArithmeticException
    {
        return divide((BigReal)x0);
    }

    public volatile Object multiply(Object x0)
    {
        return multiply((BigReal)x0);
    }

    public volatile Object subtract(Object x0)
    {
        return subtract((BigReal)x0);
    }

    public volatile Object add(Object x0)
    {
        return add((BigReal)x0);
    }

    public volatile int compareTo(Object x0)
    {
        return compareTo((BigReal)x0);
    }

    public static final BigReal ZERO;
    public static final BigReal ONE;
    private static final long serialVersionUID = 0x452ca010a807f22eL;
    private final BigDecimal d;
    private RoundingMode roundingMode;
    private int scale;

    static 
    {
        ZERO = new BigReal(BigDecimal.ZERO);
        ONE = new BigReal(BigDecimal.ONE);
    }
}
