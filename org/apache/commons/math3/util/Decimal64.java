// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decimal64.java

package org.apache.commons.math3.util;

import org.apache.commons.math3.Field;
import org.apache.commons.math3.RealFieldElement;
import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.util:
//            Decimal64Field, FastMath, MathArrays

public class Decimal64 extends Number
    implements RealFieldElement, Comparable
{

    public Decimal64(double x)
    {
        value = x;
    }

    public Field getField()
    {
        return Decimal64Field.getInstance();
    }

    public Decimal64 add(Decimal64 a)
    {
        return new Decimal64(value + a.value);
    }

    public Decimal64 subtract(Decimal64 a)
    {
        return new Decimal64(value - a.value);
    }

    public Decimal64 negate()
    {
        return new Decimal64(-value);
    }

    public Decimal64 multiply(Decimal64 a)
    {
        return new Decimal64(value * a.value);
    }

    public Decimal64 multiply(int n)
    {
        return new Decimal64((double)n * value);
    }

    public Decimal64 divide(Decimal64 a)
    {
        return new Decimal64(value / a.value);
    }

    public Decimal64 reciprocal()
    {
        return new Decimal64(1.0D / value);
    }

    public byte byteValue()
    {
        return (byte)(int)value;
    }

    public short shortValue()
    {
        return (short)(int)value;
    }

    public int intValue()
    {
        return (int)value;
    }

    public long longValue()
    {
        return (long)value;
    }

    public float floatValue()
    {
        return (float)value;
    }

    public double doubleValue()
    {
        return value;
    }

    public int compareTo(Decimal64 o)
    {
        return Double.compare(value, o.value);
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof Decimal64)
        {
            Decimal64 that = (Decimal64)obj;
            return Double.doubleToLongBits(value) == Double.doubleToLongBits(that.value);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        long v = Double.doubleToLongBits(value);
        return (int)(v ^ v >>> 32);
    }

    public String toString()
    {
        return Double.toString(value);
    }

    public boolean isInfinite()
    {
        return Double.isInfinite(value);
    }

    public boolean isNaN()
    {
        return Double.isNaN(value);
    }

    public double getReal()
    {
        return value;
    }

    public Decimal64 add(double a)
    {
        return new Decimal64(value + a);
    }

    public Decimal64 subtract(double a)
    {
        return new Decimal64(value - a);
    }

    public Decimal64 multiply(double a)
    {
        return new Decimal64(value * a);
    }

    public Decimal64 divide(double a)
    {
        return new Decimal64(value / a);
    }

    public Decimal64 remainder(double a)
    {
        return new Decimal64(FastMath.IEEEremainder(value, a));
    }

    public Decimal64 remainder(Decimal64 a)
    {
        return new Decimal64(FastMath.IEEEremainder(value, a.value));
    }

    public Decimal64 abs()
    {
        return new Decimal64(FastMath.abs(value));
    }

    public Decimal64 ceil()
    {
        return new Decimal64(FastMath.ceil(value));
    }

    public Decimal64 floor()
    {
        return new Decimal64(FastMath.floor(value));
    }

    public Decimal64 rint()
    {
        return new Decimal64(FastMath.rint(value));
    }

    public long round()
    {
        return FastMath.round(value);
    }

    public Decimal64 signum()
    {
        return new Decimal64(FastMath.signum(value));
    }

    public Decimal64 copySign(Decimal64 sign)
    {
        return new Decimal64(FastMath.copySign(value, sign.value));
    }

    public Decimal64 copySign(double sign)
    {
        return new Decimal64(FastMath.copySign(value, sign));
    }

    public Decimal64 scalb(int n)
    {
        return new Decimal64(FastMath.scalb(value, n));
    }

    public Decimal64 hypot(Decimal64 y)
    {
        return new Decimal64(FastMath.hypot(value, y.value));
    }

    public Decimal64 sqrt()
    {
        return new Decimal64(FastMath.sqrt(value));
    }

    public Decimal64 cbrt()
    {
        return new Decimal64(FastMath.cbrt(value));
    }

    public Decimal64 rootN(int n)
    {
        if(value < 0.0D)
            return new Decimal64(-FastMath.pow(-value, 1.0D / (double)n));
        else
            return new Decimal64(FastMath.pow(value, 1.0D / (double)n));
    }

    public Decimal64 pow(double p)
    {
        return new Decimal64(FastMath.pow(value, p));
    }

    public Decimal64 pow(int n)
    {
        return new Decimal64(FastMath.pow(value, n));
    }

    public Decimal64 pow(Decimal64 e)
    {
        return new Decimal64(FastMath.pow(value, e.value));
    }

    public Decimal64 exp()
    {
        return new Decimal64(FastMath.exp(value));
    }

    public Decimal64 expm1()
    {
        return new Decimal64(FastMath.expm1(value));
    }

    public Decimal64 log()
    {
        return new Decimal64(FastMath.log(value));
    }

    public Decimal64 log1p()
    {
        return new Decimal64(FastMath.log1p(value));
    }

    public Decimal64 log10()
    {
        return new Decimal64(FastMath.log10(value));
    }

    public Decimal64 cos()
    {
        return new Decimal64(FastMath.cos(value));
    }

    public Decimal64 sin()
    {
        return new Decimal64(FastMath.sin(value));
    }

    public Decimal64 tan()
    {
        return new Decimal64(FastMath.tan(value));
    }

    public Decimal64 acos()
    {
        return new Decimal64(FastMath.acos(value));
    }

    public Decimal64 asin()
    {
        return new Decimal64(FastMath.asin(value));
    }

    public Decimal64 atan()
    {
        return new Decimal64(FastMath.atan(value));
    }

    public Decimal64 atan2(Decimal64 x)
    {
        return new Decimal64(FastMath.atan2(value, x.value));
    }

    public Decimal64 cosh()
    {
        return new Decimal64(FastMath.cosh(value));
    }

    public Decimal64 sinh()
    {
        return new Decimal64(FastMath.sinh(value));
    }

    public Decimal64 tanh()
    {
        return new Decimal64(FastMath.tanh(value));
    }

    public Decimal64 acosh()
    {
        return new Decimal64(FastMath.acosh(value));
    }

    public Decimal64 asinh()
    {
        return new Decimal64(FastMath.asinh(value));
    }

    public Decimal64 atanh()
    {
        return new Decimal64(FastMath.atanh(value));
    }

    public Decimal64 linearCombination(Decimal64 a[], Decimal64 b[])
        throws DimensionMismatchException
    {
        if(a.length != b.length)
            throw new DimensionMismatchException(a.length, b.length);
        double aDouble[] = new double[a.length];
        double bDouble[] = new double[b.length];
        for(int i = 0; i < a.length; i++)
        {
            aDouble[i] = a[i].value;
            bDouble[i] = b[i].value;
        }

        return new Decimal64(MathArrays.linearCombination(aDouble, bDouble));
    }

    public Decimal64 linearCombination(double a[], Decimal64 b[])
        throws DimensionMismatchException
    {
        if(a.length != b.length)
            throw new DimensionMismatchException(a.length, b.length);
        double bDouble[] = new double[b.length];
        for(int i = 0; i < a.length; i++)
            bDouble[i] = b[i].value;

        return new Decimal64(MathArrays.linearCombination(a, bDouble));
    }

    public Decimal64 linearCombination(Decimal64 a1, Decimal64 b1, Decimal64 a2, Decimal64 b2)
    {
        return new Decimal64(MathArrays.linearCombination(a1.value, b1.value, a2.value, b2.value));
    }

    public Decimal64 linearCombination(double a1, Decimal64 b1, double a2, Decimal64 b2)
    {
        return new Decimal64(MathArrays.linearCombination(a1, b1.value, a2, b2.value));
    }

    public Decimal64 linearCombination(Decimal64 a1, Decimal64 b1, Decimal64 a2, Decimal64 b2, Decimal64 a3, Decimal64 b3)
    {
        return new Decimal64(MathArrays.linearCombination(a1.value, b1.value, a2.value, b2.value, a3.value, b3.value));
    }

    public Decimal64 linearCombination(double a1, Decimal64 b1, double a2, Decimal64 b2, double a3, Decimal64 b3)
    {
        return new Decimal64(MathArrays.linearCombination(a1, b1.value, a2, b2.value, a3, b3.value));
    }

    public Decimal64 linearCombination(Decimal64 a1, Decimal64 b1, Decimal64 a2, Decimal64 b2, Decimal64 a3, Decimal64 b3, Decimal64 a4, 
            Decimal64 b4)
    {
        return new Decimal64(MathArrays.linearCombination(a1.value, b1.value, a2.value, b2.value, a3.value, b3.value, a4.value, b4.value));
    }

    public Decimal64 linearCombination(double a1, Decimal64 b1, double a2, Decimal64 b2, double a3, Decimal64 b3, double a4, Decimal64 b4)
    {
        return new Decimal64(MathArrays.linearCombination(a1, b1.value, a2, b2.value, a3, b3.value, a4, b4.value));
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3, double x4, Object x5, double x6, Object x7)
    {
        return linearCombination(x0, (Decimal64)x1, x2, (Decimal64)x3, x4, (Decimal64)x5, x6, (Decimal64)x7);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3, Object x4, Object x5, Object x6, 
            Object x7)
    {
        return linearCombination((Decimal64)x0, (Decimal64)x1, (Decimal64)x2, (Decimal64)x3, (Decimal64)x4, (Decimal64)x5, (Decimal64)x6, (Decimal64)x7);
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3, double x4, Object x5)
    {
        return linearCombination(x0, (Decimal64)x1, x2, (Decimal64)x3, x4, (Decimal64)x5);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3, Object x4, Object x5)
    {
        return linearCombination((Decimal64)x0, (Decimal64)x1, (Decimal64)x2, (Decimal64)x3, (Decimal64)x4, (Decimal64)x5);
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3)
    {
        return linearCombination(x0, (Decimal64)x1, x2, (Decimal64)x3);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3)
    {
        return linearCombination((Decimal64)x0, (Decimal64)x1, (Decimal64)x2, (Decimal64)x3);
    }

    public volatile Object linearCombination(double x0[], Object x1[])
        throws DimensionMismatchException
    {
        return linearCombination(x0, (Decimal64[])x1);
    }

    public volatile Object linearCombination(Object x0[], Object x1[])
        throws DimensionMismatchException
    {
        return linearCombination((Decimal64[])x0, (Decimal64[])x1);
    }

    public volatile Object atanh()
    {
        return atanh();
    }

    public volatile Object asinh()
    {
        return asinh();
    }

    public volatile Object acosh()
    {
        return acosh();
    }

    public volatile Object tanh()
    {
        return tanh();
    }

    public volatile Object sinh()
    {
        return sinh();
    }

    public volatile Object cosh()
    {
        return cosh();
    }

    public volatile Object atan2(Object x0)
        throws DimensionMismatchException
    {
        return atan2((Decimal64)x0);
    }

    public volatile Object atan()
    {
        return atan();
    }

    public volatile Object asin()
    {
        return asin();
    }

    public volatile Object acos()
    {
        return acos();
    }

    public volatile Object tan()
    {
        return tan();
    }

    public volatile Object sin()
    {
        return sin();
    }

    public volatile Object cos()
    {
        return cos();
    }

    public volatile Object log1p()
    {
        return log1p();
    }

    public volatile Object log()
    {
        return log();
    }

    public volatile Object expm1()
    {
        return expm1();
    }

    public volatile Object exp()
    {
        return exp();
    }

    public volatile Object pow(Object x0)
        throws DimensionMismatchException
    {
        return pow((Decimal64)x0);
    }

    public volatile Object pow(int x0)
    {
        return pow(x0);
    }

    public volatile Object pow(double x0)
    {
        return pow(x0);
    }

    public volatile Object rootN(int x0)
    {
        return rootN(x0);
    }

    public volatile Object cbrt()
    {
        return cbrt();
    }

    public volatile Object sqrt()
    {
        return sqrt();
    }

    public volatile Object reciprocal()
    {
        return reciprocal();
    }

    public volatile Object hypot(Object x0)
        throws DimensionMismatchException
    {
        return hypot((Decimal64)x0);
    }

    public volatile Object scalb(int x0)
    {
        return scalb(x0);
    }

    public volatile Object copySign(double x0)
    {
        return copySign(x0);
    }

    public volatile Object copySign(Object x0)
    {
        return copySign((Decimal64)x0);
    }

    public volatile Object signum()
    {
        return signum();
    }

    public volatile Object rint()
    {
        return rint();
    }

    public volatile Object floor()
    {
        return floor();
    }

    public volatile Object ceil()
    {
        return ceil();
    }

    public volatile Object abs()
    {
        return abs();
    }

    public volatile Object remainder(Object x0)
        throws DimensionMismatchException
    {
        return remainder((Decimal64)x0);
    }

    public volatile Object remainder(double x0)
    {
        return remainder(x0);
    }

    public volatile Object divide(double x0)
    {
        return divide(x0);
    }

    public volatile Object multiply(double x0)
    {
        return multiply(x0);
    }

    public volatile Object subtract(double x0)
    {
        return subtract(x0);
    }

    public volatile Object add(double x0)
    {
        return add(x0);
    }

    public volatile Object divide(Object x0)
        throws NullArgumentException, MathArithmeticException
    {
        return divide((Decimal64)x0);
    }

    public volatile Object multiply(Object x0)
        throws NullArgumentException
    {
        return multiply((Decimal64)x0);
    }

    public volatile Object multiply(int x0)
    {
        return multiply(x0);
    }

    public volatile Object negate()
    {
        return negate();
    }

    public volatile Object subtract(Object x0)
        throws NullArgumentException
    {
        return subtract((Decimal64)x0);
    }

    public volatile Object add(Object x0)
        throws NullArgumentException
    {
        return add((Decimal64)x0);
    }

    public volatile int compareTo(Object x0)
    {
        return compareTo((Decimal64)x0);
    }

    public static final Decimal64 ZERO = new Decimal64(0.0D);
    public static final Decimal64 ONE = new Decimal64(1.0D);
    public static final Decimal64 NEGATIVE_INFINITY = new Decimal64((-1.0D / 0.0D));
    public static final Decimal64 POSITIVE_INFINITY = new Decimal64((1.0D / 0.0D));
    public static final Decimal64 NAN = new Decimal64((0.0D / 0.0D));
    private static final long serialVersionUID = 0x13302a3L;
    private final double value;

}
