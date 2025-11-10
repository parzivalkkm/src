// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UniformIntegerDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractIntegerDistribution

public class UniformIntegerDistribution extends AbstractIntegerDistribution
{

    public UniformIntegerDistribution(int lower, int upper)
        throws NumberIsTooLargeException
    {
        this(((RandomGenerator) (new Well19937c())), lower, upper);
    }

    public UniformIntegerDistribution(RandomGenerator rng, int lower, int upper)
        throws NumberIsTooLargeException
    {
        super(rng);
        if(lower > upper)
        {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, Integer.valueOf(lower), Integer.valueOf(upper), true);
        } else
        {
            this.lower = lower;
            this.upper = upper;
            return;
        }
    }

    public double probability(int x)
    {
        if(x < lower || x > upper)
            return 0.0D;
        else
            return 1.0D / (double)((upper - lower) + 1);
    }

    public double cumulativeProbability(int x)
    {
        if(x < lower)
            return 0.0D;
        if(x > upper)
            return 1.0D;
        else
            return ((double)(x - lower) + 1.0D) / ((double)(upper - lower) + 1.0D);
    }

    public double getNumericalMean()
    {
        return 0.5D * (double)(lower + upper);
    }

    public double getNumericalVariance()
    {
        double n = (upper - lower) + 1;
        return (n * n - 1.0D) / 12D;
    }

    public int getSupportLowerBound()
    {
        return lower;
    }

    public int getSupportUpperBound()
    {
        return upper;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    public int sample()
    {
        int max = (upper - lower) + 1;
        if(max <= 0)
        {
            int r;
            do
                r = random.nextInt();
            while(r < lower || r > upper);
            return r;
        } else
        {
            return lower + random.nextInt(max);
        }
    }

    private static final long serialVersionUID = 0x133022dL;
    private final int lower;
    private final int upper;
}
