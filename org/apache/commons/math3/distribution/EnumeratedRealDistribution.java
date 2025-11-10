// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumeratedRealDistribution.java

package org.apache.commons.math3.distribution;

import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.Pair;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution, EnumeratedDistribution

public class EnumeratedRealDistribution extends AbstractRealDistribution
{

    public EnumeratedRealDistribution(double singletons[], double probabilities[])
        throws DimensionMismatchException, NotPositiveException, MathArithmeticException, NotFiniteNumberException, NotANumberException
    {
        this(((RandomGenerator) (new Well19937c())), singletons, probabilities);
    }

    public EnumeratedRealDistribution(RandomGenerator rng, double singletons[], double probabilities[])
        throws DimensionMismatchException, NotPositiveException, MathArithmeticException, NotFiniteNumberException, NotANumberException
    {
        super(rng);
        if(singletons.length != probabilities.length)
            throw new DimensionMismatchException(probabilities.length, singletons.length);
        List samples = new ArrayList(singletons.length);
        for(int i = 0; i < singletons.length; i++)
            samples.add(new Pair(Double.valueOf(singletons[i]), Double.valueOf(probabilities[i])));

        innerDistribution = new EnumeratedDistribution(rng, samples);
    }

    public double probability(double x)
    {
        return innerDistribution.probability(Double.valueOf(x));
    }

    public double density(double x)
    {
        return probability(x);
    }

    public double cumulativeProbability(double x)
    {
        double probability = 0.0D;
        Iterator i$ = innerDistribution.getPmf().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Pair sample = (Pair)i$.next();
            if(((Double)sample.getKey()).doubleValue() <= x)
                probability += ((Double)sample.getValue()).doubleValue();
        } while(true);
        return probability;
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        double probability = 0.0D;
        double x = getSupportLowerBound();
        Iterator i$ = innerDistribution.getPmf().iterator();
label0:
        do
        {
            Pair sample;
            do
            {
                if(!i$.hasNext())
                    break label0;
                sample = (Pair)i$.next();
            } while(((Double)sample.getValue()).doubleValue() == 0.0D);
            probability += ((Double)sample.getValue()).doubleValue();
            x = ((Double)sample.getKey()).doubleValue();
        } while(probability < p);
        return x;
    }

    public double getNumericalMean()
    {
        double mean = 0.0D;
        for(Iterator i$ = innerDistribution.getPmf().iterator(); i$.hasNext();)
        {
            Pair sample = (Pair)i$.next();
            mean += ((Double)sample.getValue()).doubleValue() * ((Double)sample.getKey()).doubleValue();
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
            mean += ((Double)sample.getValue()).doubleValue() * ((Double)sample.getKey()).doubleValue();
            meanOfSquares += ((Double)sample.getValue()).doubleValue() * ((Double)sample.getKey()).doubleValue() * ((Double)sample.getKey()).doubleValue();
        }

        return meanOfSquares - mean * mean;
    }

    public double getSupportLowerBound()
    {
        double min = (1.0D / 0.0D);
        Iterator i$ = innerDistribution.getPmf().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Pair sample = (Pair)i$.next();
            if(((Double)sample.getKey()).doubleValue() < min && ((Double)sample.getValue()).doubleValue() > 0.0D)
                min = ((Double)sample.getKey()).doubleValue();
        } while(true);
        return min;
    }

    public double getSupportUpperBound()
    {
        double max = (-1.0D / 0.0D);
        Iterator i$ = innerDistribution.getPmf().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Pair sample = (Pair)i$.next();
            if(((Double)sample.getKey()).doubleValue() > max && ((Double)sample.getValue()).doubleValue() > 0.0D)
                max = ((Double)sample.getKey()).doubleValue();
        } while(true);
        return max;
    }

    public boolean isSupportLowerBoundInclusive()
    {
        return true;
    }

    public boolean isSupportUpperBoundInclusive()
    {
        return true;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    public double sample()
    {
        return ((Double)innerDistribution.sample()).doubleValue();
    }

    private static final long serialVersionUID = 0x1332a04L;
    protected final EnumeratedDistribution innerDistribution;
}
