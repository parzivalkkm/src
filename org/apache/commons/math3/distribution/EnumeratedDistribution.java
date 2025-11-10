// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumeratedDistribution.java

package org.apache.commons.math3.distribution;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.MathArrays;
import org.apache.commons.math3.util.Pair;

public class EnumeratedDistribution
    implements Serializable
{

    public EnumeratedDistribution(List pmf)
        throws NotPositiveException, MathArithmeticException, NotFiniteNumberException, NotANumberException
    {
        this(((RandomGenerator) (new Well19937c())), pmf);
    }

    public EnumeratedDistribution(RandomGenerator rng, List pmf)
        throws NotPositiveException, MathArithmeticException, NotFiniteNumberException, NotANumberException
    {
        random = rng;
        singletons = new ArrayList(pmf.size());
        double probs[] = new double[pmf.size()];
        for(int i = 0; i < pmf.size(); i++)
        {
            Pair sample = (Pair)pmf.get(i);
            singletons.add(sample.getKey());
            double p = ((Double)sample.getValue()).doubleValue();
            if(p < 0.0D)
                throw new NotPositiveException((Number)sample.getValue());
            if(Double.isInfinite(p))
                throw new NotFiniteNumberException(Double.valueOf(p), new Object[0]);
            if(Double.isNaN(p))
                throw new NotANumberException();
            probs[i] = p;
        }

        probabilities = MathArrays.normalizeArray(probs, 1.0D);
        cumulativeProbabilities = new double[probabilities.length];
        double sum = 0.0D;
        for(int i = 0; i < probabilities.length; i++)
        {
            sum += probabilities[i];
            cumulativeProbabilities[i] = sum;
        }

    }

    public void reseedRandomGenerator(long seed)
    {
        random.setSeed(seed);
    }

    double probability(Object x)
    {
        double probability = 0.0D;
        for(int i = 0; i < probabilities.length; i++)
            if(x == null && singletons.get(i) == null || x != null && x.equals(singletons.get(i)))
                probability += probabilities[i];

        return probability;
    }

    public List getPmf()
    {
        List samples = new ArrayList(probabilities.length);
        for(int i = 0; i < probabilities.length; i++)
            samples.add(new Pair(singletons.get(i), Double.valueOf(probabilities[i])));

        return samples;
    }

    public Object sample()
    {
        double randomValue = random.nextDouble();
        int index = Arrays.binarySearch(cumulativeProbabilities, randomValue);
        if(index < 0)
            index = -index - 1;
        if(index >= 0 && index < probabilities.length && randomValue < cumulativeProbabilities[index])
            return singletons.get(index);
        else
            return singletons.get(singletons.size() - 1);
    }

    public Object[] sample(int sampleSize)
        throws NotStrictlyPositiveException
    {
        if(sampleSize <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, Integer.valueOf(sampleSize));
        Object out[] = new Object[sampleSize];
        for(int i = 0; i < sampleSize; i++)
            out[i] = sample();

        return out;
    }

    public Object[] sample(int sampleSize, Object array[])
        throws NotStrictlyPositiveException
    {
        if(sampleSize <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, Integer.valueOf(sampleSize));
        if(array == null)
            throw new NullArgumentException(LocalizedFormats.INPUT_ARRAY, new Object[0]);
        Object out[];
        if(array.length < sampleSize)
        {
            Object unchecked[] = (Object[])(Object[])Array.newInstance(((Object) (array)).getClass().getComponentType(), sampleSize);
            out = unchecked;
        } else
        {
            out = array;
        }
        for(int i = 0; i < sampleSize; i++)
            out[i] = sample();

        return out;
    }

    private static final long serialVersionUID = 0x1330eacL;
    protected final RandomGenerator random;
    private final List singletons;
    private final double probabilities[];
    private final double cumulativeProbabilities[];
}
