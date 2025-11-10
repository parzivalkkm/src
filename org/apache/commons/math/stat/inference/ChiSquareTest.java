// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChiSquareTest.java

package org.apache.commons.math.stat.inference;

import org.apache.commons.math.MathException;

public interface ChiSquareTest
{

    public abstract double chiSquare(double ad[], long al[])
        throws IllegalArgumentException;

    public abstract double chiSquareTest(double ad[], long al[])
        throws IllegalArgumentException, MathException;

    public abstract boolean chiSquareTest(double ad[], long al[], double d)
        throws IllegalArgumentException, MathException;

    public abstract double chiSquare(long al[][])
        throws IllegalArgumentException;

    public abstract double chiSquareTest(long al[][])
        throws IllegalArgumentException, MathException;

    public abstract boolean chiSquareTest(long al[][], double d)
        throws IllegalArgumentException, MathException;
}
