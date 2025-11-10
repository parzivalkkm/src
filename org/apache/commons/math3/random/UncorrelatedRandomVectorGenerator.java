// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UncorrelatedRandomVectorGenerator.java

package org.apache.commons.math3.random;

import java.util.Arrays;
import org.apache.commons.math3.exception.DimensionMismatchException;

// Referenced classes of package org.apache.commons.math3.random:
//            RandomVectorGenerator, NormalizedRandomGenerator

public class UncorrelatedRandomVectorGenerator
    implements RandomVectorGenerator
{

    public UncorrelatedRandomVectorGenerator(double mean[], double standardDeviation[], NormalizedRandomGenerator generator)
    {
        if(mean.length != standardDeviation.length)
        {
            throw new DimensionMismatchException(mean.length, standardDeviation.length);
        } else
        {
            this.mean = (double[])mean.clone();
            this.standardDeviation = (double[])standardDeviation.clone();
            this.generator = generator;
            return;
        }
    }

    public UncorrelatedRandomVectorGenerator(int dimension, NormalizedRandomGenerator generator)
    {
        mean = new double[dimension];
        standardDeviation = new double[dimension];
        Arrays.fill(standardDeviation, 1.0D);
        this.generator = generator;
    }

    public double[] nextVector()
    {
        double random[] = new double[mean.length];
        for(int i = 0; i < random.length; i++)
            random[i] = mean[i] + standardDeviation[i] * generator.nextNormalizedDouble();

        return random;
    }

    private final NormalizedRandomGenerator generator;
    private final double mean[];
    private final double standardDeviation[];
}
