// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMultivariateRealDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.distribution:
//            MultivariateRealDistribution

public abstract class AbstractMultivariateRealDistribution
    implements MultivariateRealDistribution
{

    protected AbstractMultivariateRealDistribution(RandomGenerator rng, int n)
    {
        random = rng;
        dimension = n;
    }

    public void reseedRandomGenerator(long seed)
    {
        random.setSeed(seed);
    }

    public int getDimension()
    {
        return dimension;
    }

    public abstract double[] sample();

    public double[][] sample(int sampleSize)
    {
        if(sampleSize <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, Integer.valueOf(sampleSize));
        double out[][] = new double[sampleSize][dimension];
        for(int i = 0; i < sampleSize; i++)
            out[i] = sample();

        return out;
    }

    protected final RandomGenerator random;
    private final int dimension;
}
