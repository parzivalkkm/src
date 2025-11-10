// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleUtils.java

package com.google.common.math;

import com.google.common.base.Preconditions;
import java.math.BigInteger;

final class DoubleUtils
{

    private DoubleUtils()
    {
    }

    static double nextDown(double d)
    {
        return -Math.nextUp(-d);
    }

    static long getSignificand(double d)
    {
        Preconditions.checkArgument(isFinite(d), "not a normal value");
        int exponent = Math.getExponent(d);
        long bits = Double.doubleToRawLongBits(d);
        bits &= 0xfffffffffffffL;
        return exponent != -1023 ? bits | 0x10000000000000L : bits << 1;
    }

    static boolean isFinite(double d)
    {
        return Math.getExponent(d) <= 1023;
    }

    static boolean isNormal(double d)
    {
        return Math.getExponent(d) >= -1022;
    }

    static double scaleNormalize(double x)
    {
        long significand = Double.doubleToRawLongBits(x) & 0xfffffffffffffL;
        return Double.longBitsToDouble(significand | 0x3ff0000000000000L);
    }

    static double bigToDouble(BigInteger x)
    {
        BigInteger absX = x.abs();
        int exponent = absX.bitLength() - 1;
        if(exponent < 63)
            return (double)x.longValue();
        if(exponent > 1023)
        {
            return (double)x.signum() * (1.0D / 0.0D);
        } else
        {
            int shift = exponent - 52 - 1;
            long twiceSignifFloor = absX.shiftRight(shift).longValue();
            long signifFloor = twiceSignifFloor >> 1;
            signifFloor &= 0xfffffffffffffL;
            boolean increment = (twiceSignifFloor & 1L) != 0L && ((signifFloor & 1L) != 0L || absX.getLowestSetBit() < shift);
            long signifRounded = increment ? signifFloor + 1L : signifFloor;
            long bits = (long)(exponent + 1023) << 52;
            bits += signifRounded;
            bits |= (long)x.signum() & 0x8000000000000000L;
            return Double.longBitsToDouble(bits);
        }
    }

    static double ensureNonNegative(double value)
    {
        Preconditions.checkArgument(!Double.isNaN(value));
        if(value > 0.0D)
            return value;
        else
            return 0.0D;
    }

    static final long SIGNIFICAND_MASK = 0xfffffffffffffL;
    static final long EXPONENT_MASK = 0x7ff0000000000000L;
    static final long SIGN_MASK = 0x8000000000000000L;
    static final int SIGNIFICAND_BITS = 52;
    static final int EXPONENT_BIAS = 1023;
    static final long IMPLICIT_BIT = 0x10000000000000L;
    static final long ONE_BITS = 0x3ff0000000000000L;
}
