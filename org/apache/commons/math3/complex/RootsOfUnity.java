// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RootsOfUnity.java

package org.apache.commons.math3.complex;

import java.io.Serializable;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;

public class RootsOfUnity
    implements Serializable
{

    public RootsOfUnity()
    {
        omegaCount = 0;
        omegaReal = null;
        omegaImaginaryCounterClockwise = null;
        omegaImaginaryClockwise = null;
        isCounterClockWise = true;
    }

    public synchronized boolean isCounterClockWise()
        throws MathIllegalStateException
    {
        if(omegaCount == 0)
            throw new MathIllegalStateException(LocalizedFormats.ROOTS_OF_UNITY_NOT_COMPUTED_YET, new Object[0]);
        else
            return isCounterClockWise;
    }

    public synchronized void computeRoots(int n)
        throws ZeroException
    {
        if(n == 0)
            throw new ZeroException(LocalizedFormats.CANNOT_COMPUTE_0TH_ROOT_OF_UNITY, new Object[0]);
        isCounterClockWise = n > 0;
        int absN = FastMath.abs(n);
        if(absN == omegaCount)
            return;
        double t = 6.2831853071795862D / (double)absN;
        double cosT = FastMath.cos(t);
        double sinT = FastMath.sin(t);
        omegaReal = new double[absN];
        omegaImaginaryCounterClockwise = new double[absN];
        omegaImaginaryClockwise = new double[absN];
        omegaReal[0] = 1.0D;
        omegaImaginaryCounterClockwise[0] = 0.0D;
        omegaImaginaryClockwise[0] = 0.0D;
        for(int i = 1; i < absN; i++)
        {
            omegaReal[i] = omegaReal[i - 1] * cosT - omegaImaginaryCounterClockwise[i - 1] * sinT;
            omegaImaginaryCounterClockwise[i] = omegaReal[i - 1] * sinT + omegaImaginaryCounterClockwise[i - 1] * cosT;
            omegaImaginaryClockwise[i] = -omegaImaginaryCounterClockwise[i];
        }

        omegaCount = absN;
    }

    public synchronized double getReal(int k)
        throws MathIllegalStateException, MathIllegalArgumentException
    {
        if(omegaCount == 0)
            throw new MathIllegalStateException(LocalizedFormats.ROOTS_OF_UNITY_NOT_COMPUTED_YET, new Object[0]);
        if(k < 0 || k >= omegaCount)
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_RANGE_ROOT_OF_UNITY_INDEX, Integer.valueOf(k), Integer.valueOf(0), Integer.valueOf(omegaCount - 1));
        else
            return omegaReal[k];
    }

    public synchronized double getImaginary(int k)
        throws MathIllegalStateException, OutOfRangeException
    {
        if(omegaCount == 0)
            throw new MathIllegalStateException(LocalizedFormats.ROOTS_OF_UNITY_NOT_COMPUTED_YET, new Object[0]);
        if(k < 0 || k >= omegaCount)
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_RANGE_ROOT_OF_UNITY_INDEX, Integer.valueOf(k), Integer.valueOf(0), Integer.valueOf(omegaCount - 1));
        else
            return isCounterClockWise ? omegaImaginaryCounterClockwise[k] : omegaImaginaryClockwise[k];
    }

    public synchronized int getNumberOfRoots()
    {
        return omegaCount;
    }

    private static final long serialVersionUID = 0x1330289L;
    private int omegaCount;
    private double omegaReal[];
    private double omegaImaginaryCounterClockwise[];
    private double omegaImaginaryClockwise[];
    private boolean isCounterClockWise;
}
