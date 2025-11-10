// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathPreconditions.java

package com.google.common.math;

import java.math.BigInteger;
import java.math.RoundingMode;

final class MathPreconditions
{

    static int checkPositive(String role, int x)
    {
        if(x <= 0)
            throw new IllegalArgumentException((new StringBuilder()).append(role).append(" (").append(x).append(") must be > 0").toString());
        else
            return x;
    }

    static long checkPositive(String role, long x)
    {
        if(x <= 0L)
            throw new IllegalArgumentException((new StringBuilder()).append(role).append(" (").append(x).append(") must be > 0").toString());
        else
            return x;
    }

    static BigInteger checkPositive(String role, BigInteger x)
    {
        if(x.signum() <= 0)
            throw new IllegalArgumentException((new StringBuilder()).append(role).append(" (").append(x).append(") must be > 0").toString());
        else
            return x;
    }

    static int checkNonNegative(String role, int x)
    {
        if(x < 0)
            throw new IllegalArgumentException((new StringBuilder()).append(role).append(" (").append(x).append(") must be >= 0").toString());
        else
            return x;
    }

    static long checkNonNegative(String role, long x)
    {
        if(x < 0L)
            throw new IllegalArgumentException((new StringBuilder()).append(role).append(" (").append(x).append(") must be >= 0").toString());
        else
            return x;
    }

    static BigInteger checkNonNegative(String role, BigInteger x)
    {
        if(x.signum() < 0)
            throw new IllegalArgumentException((new StringBuilder()).append(role).append(" (").append(x).append(") must be >= 0").toString());
        else
            return x;
    }

    static double checkNonNegative(String role, double x)
    {
        if(x < 0.0D)
            throw new IllegalArgumentException((new StringBuilder()).append(role).append(" (").append(x).append(") must be >= 0").toString());
        else
            return x;
    }

    static void checkRoundingUnnecessary(boolean condition)
    {
        if(!condition)
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        else
            return;
    }

    static void checkInRangeForRoundingInputs(boolean condition, double input, RoundingMode mode)
    {
        if(!condition)
            throw new ArithmeticException((new StringBuilder()).append("rounded value is out of range for input ").append(input).append(" and rounding mode ").append(mode).toString());
        else
            return;
    }

    static void checkNoOverflow(boolean condition, String methodName, int a, int b)
    {
        if(!condition)
            throw new ArithmeticException((new StringBuilder()).append("overflow: ").append(methodName).append("(").append(a).append(", ").append(b).append(")").toString());
        else
            return;
    }

    static void checkNoOverflow(boolean condition, String methodName, long a, long b)
    {
        if(!condition)
            throw new ArithmeticException((new StringBuilder()).append("overflow: ").append(methodName).append("(").append(a).append(", ").append(b).append(")").toString());
        else
            return;
    }

    private MathPreconditions()
    {
    }
}
