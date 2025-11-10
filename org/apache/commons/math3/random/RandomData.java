// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomData.java

package org.apache.commons.math3.random;

import java.util.Collection;
import org.apache.commons.math3.exception.*;

/**
 * @deprecated Interface RandomData is deprecated
 */

public interface RandomData
{

    public abstract String nextHexString(int i)
        throws NotStrictlyPositiveException;

    public abstract int nextInt(int i, int j)
        throws NumberIsTooLargeException;

    public abstract long nextLong(long l, long l1)
        throws NumberIsTooLargeException;

    public abstract String nextSecureHexString(int i)
        throws NotStrictlyPositiveException;

    public abstract int nextSecureInt(int i, int j)
        throws NumberIsTooLargeException;

    public abstract long nextSecureLong(long l, long l1)
        throws NumberIsTooLargeException;

    public abstract long nextPoisson(double d)
        throws NotStrictlyPositiveException;

    public abstract double nextGaussian(double d, double d1)
        throws NotStrictlyPositiveException;

    public abstract double nextExponential(double d)
        throws NotStrictlyPositiveException;

    public abstract double nextUniform(double d, double d1)
        throws NumberIsTooLargeException, NotFiniteNumberException, NotANumberException;

    public abstract double nextUniform(double d, double d1, boolean flag)
        throws NumberIsTooLargeException, NotFiniteNumberException, NotANumberException;

    public abstract int[] nextPermutation(int i, int j)
        throws NumberIsTooLargeException, NotStrictlyPositiveException;

    public abstract Object[] nextSample(Collection collection, int i)
        throws NumberIsTooLargeException, NotStrictlyPositiveException;
}
