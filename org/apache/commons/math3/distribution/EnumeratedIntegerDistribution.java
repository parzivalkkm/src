// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumeratedIntegerDistribution.java

package org.apache.commons.math3.distribution;

import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.Pair;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractIntegerDistribution, EnumeratedDistribution

public class EnumeratedIntegerDistribution extends AbstractIntegerDistribution
{

    public EnumeratedIntegerDistribution(int singletons[], double probabilities[])
        throws DimensionMismatchException, NotPositiveException, MathArithmeticException, NotFiniteNumberException, NotANumberException
    {
        this(((RandomGenerator) (new Well19937c())), singletons, probabilities);
    }

    public EnumeratedIntegerDistribution(RandomGenerator rng, int singletons[], double probabilities[])
        throws DimensionMismatchException, NotPositiveException, MathArithmeticException, NotFiniteNumberException, NotANumberException
    {
        super(rng);
        if(singletons.length != probabilities.length)
            throw new DimensionMismatchException(probabilities.length, singletons.length);
        List samples = new ArrayList(singletons.length);
        for(int i = 0; i < singletons.length; i++)
            samples.add(new Pair(Integer.valueOf(singletons[i]), Double.valueOf(probabilities[i])));

        innerDistribution = new EnumeratedDistribution(rng, samples);
    }

    public double probability(int x)
    {
        return innerDistribution.probability(Integer.valueOf(x));
    }

    public double cumulativeProbability(int x)
    {
        double probability = 0.0D;
        Iterator i$ = innerDistribution.getPmf().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Pair sample = (Pair)i$.next();
            if(((Integer)sample.getKey()).intValue() <= x)
                probability += ((Double)sample.getValue()).doubleValue();
        } while(true);
        return probability;
    }

    public double getNumericalMean()
    {
        double mean = 0.0D;
        for(Iterator i$ = innerDistribution.getPmf().iterator(); i$.hasNext();)
        {
            Pair sample = (Pair)i$.next();
            mean += ((Double)sample.getValue()).doubleValue() * (double)((Integer)sample.getKey()).intValue();
        }

        return mean;
    }

    public double getNumericalVariance()
    {
        double mean = 0.0D;
        double meanOfSquares = 0.0D;
        for(Iterator i$ = innerDistribution.getPmf().iterator(); i$.hasNext();)
        {
            Pair sample = (Pair)i$.next();
            mean += ((Double)sample.getValue()).doubleValue() * (double)((Integer)sample.getKey()).intValue();
            meanOfSquares += ((Double)sample.getValue()).doubleValue() * (double)((Integer)sample.getKey()).intValue() * (double)((Integer)sample.getKey()).intValue();
        }

        return meanOfSquares - mean * mean;
    }

    public int getSupportLowerBound()
    {
        int min = 0x7fffffff;
        Iterator i$ = innerDistribution.getPmf().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Pair sample = (Pair)i$.next();
            if(((Integer)sample.getKey()).intValue() < min && ((Double)sample.getValue()).doubleValue() > 0.0D)
                min = ((Integer)sample.getKey()).intValue();
        } while(true);
        return min;
    }

    public int getSupportUpperBound()
    {
        int max = 0x80000000;
        Iterator i$ = innerDistribution.getPmf().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Pair sample = (Pair)i$.next();
            if(((Integer)sample.getKey()).intValue() > max && ((Double)sample.getValue()).doubleValue() > 0.0D)
                max = ((Integer)sample.getKey()).intValue();
        } while(true);
        return max;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    public int sample()
    {
        return ((Integer)innerDistribution.sample()).intValue();
    }

    private static final long serialVersionUID = 0x1332a04L;
    protected final EnumeratedDistribution innerDistribution;
}
