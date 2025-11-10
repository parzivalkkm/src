// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MixtureMultivariateRealDistribution.java

package org.apache.commons.math3.distribution;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.Pair;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractMultivariateRealDistribution, MultivariateRealDistribution

public class MixtureMultivariateRealDistribution extends AbstractMultivariateRealDistribution
{

    public MixtureMultivariateRealDistribution(List components)
    {
        this(((RandomGenerator) (new Well19937c())), components);
    }

    public MixtureMultivariateRealDistribution(RandomGenerator rng, List components)
    {
        super(rng, ((MultivariateRealDistribution)((Pair)components.get(0)).getSecond()).getDimension());
        int numComp = components.size();
        int dim = getDimension();
        double weightSum = 0.0D;
        for(int i = 0; i < numComp; i++)
        {
            Pair comp = (Pair)components.get(i);
            if(((MultivariateRealDistribution)comp.getSecond()).getDimension() != dim)
                throw new DimensionMismatchException(((MultivariateRealDistribution)comp.getSecond()).getDimension(), dim);
            if(((Double)comp.getFirst()).doubleValue() < 0.0D)
                throw new NotPositiveException((Number)comp.getFirst());
            weightSum += ((Double)comp.getFirst()).doubleValue();
        }

        if(Double.isInfinite(weightSum))
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        distribution = new ArrayList();
        weight = new double[numComp];
        for(int i = 0; i < numComp; i++)
        {
            Pair comp = (Pair)components.get(i);
            weight[i] = ((Double)comp.getFirst()).doubleValue() / weightSum;
            distribution.add(comp.getSecond());
        }

    }

    public double density(double values[])
    {
        double p = 0.0D;
        for(int i = 0; i < weight.length; i++)
            p += weight[i] * ((MultivariateRealDistribution)distribution.get(i)).density(values);

        return p;
    }

    public double[] sample()
    {
        double vals[] = null;
        double randomValue = random.nextDouble();
        double sum = 0.0D;
        int i = 0;
        do
        {
            if(i >= weight.length)
                break;
            sum += weight[i];
            if(randomValue <= sum)
            {
                vals = ((MultivariateRealDistribution)distribution.get(i)).sample();
                break;
            }
            i++;
        } while(true);
        if(vals == null)
            vals = ((MultivariateRealDistribution)distribution.get(weight.length - 1)).sample();
        return vals;
    }

    public void reseedRandomGenerator(long seed)
    {
        super.reseedRandomGenerator(seed);
        for(int i = 0; i < distribution.size(); i++)
            ((MultivariateRealDistribution)distribution.get(i)).reseedRandomGenerator((long)(i + 1) + seed);

    }

    public List getComponents()
    {
        List list = new ArrayList(weight.length);
        for(int i = 0; i < weight.length; i++)
            list.add(new Pair(Double.valueOf(weight[i]), distribution.get(i)));

        return list;
    }

    private final double weight[];
    private final List distribution;
}
