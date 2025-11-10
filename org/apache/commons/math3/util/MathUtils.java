// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathUtils.java

package org.apache.commons.math3.util;

import java.util.Arrays;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.util:
//            FastMath

public final class MathUtils
{

    private MathUtils()
    {
    }

    public static int hash(double value)
    {
        return (new Double(value)).hashCode();
    }

    public static boolean equals(double x, double y)
    {
        return (new Double(x)).equals(new Double(y));
    }

    public static int hash(double value[])
    {
        return Arrays.hashCode(value);
    }

    public static double normalizeAngle(double a, double center)
    {
        return a - 6.2831853071795862D * FastMath.floor(((a + 3.1415926535897931D) - center) / 6.2831853071795862D);
    }

    public static double reduce(double a, double period, double offset)
    {
        double p = FastMath.abs(period);
        return a - p * FastMath.floor((a - offset) / p) - offset;
    }

    public static byte copySign(byte magnitude, byte sign)
        throws MathArithmeticException
    {
        if(magnitude >= 0 && sign >= 0 || magnitude < 0 && sign < 0)
            return magnitude;
        if(sign >= 0 && magnitude == -128)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        else
            return (byte)(-magnitude);
    }

    public static short copySign(short magnitude, short sign)
        throws MathArithmeticException
    {
        if(magnitude >= 0 && sign >= 0 || magnitude < 0 && sign < 0)
            return magnitude;
        if(sign >= 0 && magnitude == -32768)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        else
            return (short)(-magnitude);
    }

    public static int copySign(int magnitude, int sign)
        throws MathArithmeticException
    {
        if(magnitude >= 0 && sign >= 0 || magnitude < 0 && sign < 0)
            return magnitude;
        if(sign >= 0 && magnitude == 0x80000000)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        else
            return -magnitude;
    }

    public static long copySign(long magnitude, long sign)
        throws MathArithmeticException
    {
        if(magnitude >= 0L && sign >= 0L || magnitude < 0L && sign < 0L)
            return magnitude;
        if(sign >= 0L && magnitude == 0x8000000000000000L)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        else
            return -magnitude;
    }

    public static void checkFinite(double x)
        throws NotFiniteNumberException
    {
        if(Double.isInfinite(x) || Double.isNaN(x))
            throw new NotFiniteNumberException(Double.valueOf(x), new Object[0]);
        else
            return;
    }

    public static void checkFinite(double val[])
        throws NotFiniteNumberException
    {
        for(int i = 0; i < val.length; i++)
        {
            double x = val[i];
            if(Double.isInfinite(x) || Double.isNaN(x))
                throw new NotFiniteNumberException(LocalizedFormats.ARRAY_ELEMENT, Double.valueOf(x), new Object[] {
                    Integer.valueOf(i)
                });
        }

    }

    public static transient void checkNotNull(Object o, Localizable pattern, Object args[])
        throws NullArgumentException
    {
        if(o == null)
            throw new NullArgumentException(pattern, args);
        else
            return;
    }

    public static void checkNotNull(Object o)
        throws NullArgumentException
    {
        if(o == null)
            throw new NullArgumentException();
        else
            return;
    }

    public static final double TWO_PI = 6.2831853071795862D;
    public static final double PI_SQUARED = 9.869604401089358D;
}
