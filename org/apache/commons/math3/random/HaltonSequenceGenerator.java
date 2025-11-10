// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HaltonSequenceGenerator.java

package org.apache.commons.math3.random;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.random:
//            RandomVectorGenerator

public class HaltonSequenceGenerator
    implements RandomVectorGenerator
{

    public HaltonSequenceGenerator(int dimension)
        throws OutOfRangeException
    {
        this(dimension, PRIMES, WEIGHTS);
    }

    public HaltonSequenceGenerator(int dimension, int bases[], int weights[])
        throws NullArgumentException, OutOfRangeException, DimensionMismatchException
    {
        count = 0;
        MathUtils.checkNotNull(bases);
        if(dimension < 1 || dimension > bases.length)
            throw new OutOfRangeException(Integer.valueOf(dimension), Integer.valueOf(1), Integer.valueOf(PRIMES.length));
        if(weights != null && weights.length != bases.length)
        {
            throw new DimensionMismatchException(weights.length, bases.length);
        } else
        {
            this.dimension = dimension;
            base = (int[])bases.clone();
            weight = weights != null ? (int[])weights.clone() : null;
            count = 0;
            return;
        }
    }

    public double[] nextVector()
    {
        double v[] = new double[dimension];
        for(int i = 0; i < dimension; i++)
        {
            int index = count;
            double f = 1.0D / (double)base[i];
            int j = 0;
            while(index > 0) 
            {
                int digit = scramble(i, j, base[i], index % base[i]);
                v[i] += f * (double)digit;
                index /= base[i];
                f /= base[i];
            }
        }

        count++;
        return v;
    }

    protected int scramble(int i, int j, int b, int digit)
    {
        return weight == null ? digit : (weight[i] * digit) % b;
    }

    public double[] skipTo(int index)
        throws NotPositiveException
    {
        count = index;
        return nextVector();
    }

    public int getNextIndex()
    {
        return count;
    }

    private static final int PRIMES[] = {
        2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 
        31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 
        73, 79, 83, 89, 97, 101, 103, 107, 109, 113, 
        127, 131, 137, 139, 149, 151, 157, 163, 167, 173
    };
    private static final int WEIGHTS[] = {
        1, 2, 3, 3, 8, 11, 12, 14, 7, 18, 
        12, 13, 17, 18, 29, 14, 18, 43, 41, 44, 
        40, 30, 47, 65, 71, 28, 40, 60, 79, 89, 
        56, 50, 52, 61, 108, 56, 66, 63, 60, 66
    };
    private final int dimension;
    private int count;
    private final int base[];
    private final int weight[];

}
