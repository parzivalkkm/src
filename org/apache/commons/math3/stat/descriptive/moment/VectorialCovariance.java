// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VectorialCovariance.java

package org.apache.commons.math3.stat.descriptive.moment;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.linear.MatrixUtils;
import org.apache.commons.math3.linear.RealMatrix;

public class VectorialCovariance
    implements Serializable
{

    public VectorialCovariance(int dimension, boolean isBiasCorrected)
    {
        sums = new double[dimension];
        productsSums = new double[(dimension * (dimension + 1)) / 2];
        n = 0L;
        this.isBiasCorrected = isBiasCorrected;
    }

    public void increment(double v[])
        throws DimensionMismatchException
    {
        if(v.length != sums.length)
            throw new DimensionMismatchException(v.length, sums.length);
        int k = 0;
        for(int i = 0; i < v.length; i++)
        {
            sums[i] += v[i];
            for(int j = 0; j <= i; j++)
                productsSums[k++] += v[i] * v[j];

        }

        n++;
    }

    public RealMatrix getResult()
    {
        int dimension = sums.length;
        RealMatrix result = MatrixUtils.createRealMatrix(dimension, dimension);
        if(n > 1L)
        {
            double c = 1.0D / (double)(n * (isBiasCorrected ? n - 1L : n));
            int k = 0;
            for(int i = 0; i < dimension; i++)
            {
                for(int j = 0; j <= i; j++)
                {
                    double e = c * ((double)n * productsSums[k++] - sums[i] * sums[j]);
                    result.setEntry(i, j, e);
                    result.setEntry(j, i, e);
                }

            }

        }
        return result;
    }

    public long getN()
    {
        return n;
    }

    public void clear()
    {
        n = 0L;
        Arrays.fill(sums, 0.0D);
        Arrays.fill(productsSums, 0.0D);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (isBiasCorrected ? 1231 : '\u04D5');
        result = 31 * result + (int)(n ^ n >>> 32);
        result = 31 * result + Arrays.hashCode(productsSums);
        result = 31 * result + Arrays.hashCode(sums);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof VectorialCovariance))
            return false;
        VectorialCovariance other = (VectorialCovariance)obj;
        if(isBiasCorrected != other.isBiasCorrected)
            return false;
        if(n != other.n)
            return false;
        if(!Arrays.equals(productsSums, other.productsSums))
            return false;
        return Arrays.equals(sums, other.sums);
    }

    private static final long serialVersionUID = 0x392765e4037ab55eL;
    private final double sums[];
    private final double productsSums[];
    private final boolean isBiasCorrected;
    private long n;
}
