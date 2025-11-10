// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealFieldElement.java

package org.apache.commons.math3;

import org.apache.commons.math3.exception.DimensionMismatchException;

// Referenced classes of package org.apache.commons.math3:
//            FieldElement

public interface RealFieldElement
    extends FieldElement
{

    public abstract double getReal();

    public abstract Object add(double d);

    public abstract Object subtract(double d);

    public abstract Object multiply(double d);

    public abstract Object divide(double d);

    public abstract Object remainder(double d);

    public abstract Object remainder(Object obj)
        throws DimensionMismatchException;

    public abstract Object abs();

    public abstract Object ceil();

    public abstract Object floor();

    public abstract Object rint();

    public abstract long round();

    public abstract Object signum();

    public abstract Object copySign(Object obj);

    public abstract Object copySign(double d);

    public abstract Object scalb(int i);

    public abstract Object hypot(Object obj)
        throws DimensionMismatchException;

    public abstract Object reciprocal();

    public abstract Object sqrt();

    public abstract Object cbrt();

    public abstract Object rootN(int i);

    public abstract Object pow(double d);

    public abstract Object pow(int i);

    public abstract Object pow(Object obj)
        throws DimensionMismatchException;

    public abstract Object exp();

    public abstract Object expm1();

    public abstract Object log();

    public abstract Object log1p();

    public abstract Object cos();

    public abstract Object sin();

    public abstract Object tan();

    public abstract Object acos();

    public abstract Object asin();

    public abstract Object atan();

    public abstract Object atan2(Object obj)
        throws DimensionMismatchException;

    public abstract Object cosh();

    public abstract Object sinh();

    public abstract Object tanh();

    public abstract Object acosh();

    public abstract Object asinh();

    public abstract Object atanh();

    public abstract Object linearCombination(Object aobj[], Object aobj1[])
        throws DimensionMismatchException;

    public abstract Object linearCombination(double ad[], Object aobj[])
        throws DimensionMismatchException;

    public abstract Object linearCombination(Object obj, Object obj1, Object obj2, Object obj3);

    public abstract Object linearCombination(double d, Object obj, double d1, Object obj1);

    public abstract Object linearCombination(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5);

    public abstract Object linearCombination(double d, Object obj, double d1, Object obj1, double d2, Object obj2);

    public abstract Object linearCombination(Object obj, Object obj1, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, 
            Object obj7);

    public abstract Object linearCombination(double d, Object obj, double d1, Object obj1, double d2, Object obj2, double d3, Object obj3);
}
