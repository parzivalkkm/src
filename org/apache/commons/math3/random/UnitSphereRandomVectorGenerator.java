// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitSphereRandomVectorGenerator.java

package org.apache.commons.math3.random;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.random:
//            MersenneTwister, RandomVectorGenerator, RandomGenerator

public class UnitSphereRandomVectorGenerator
    implements RandomVectorGenerator
{

    public UnitSphereRandomVectorGenerator(int dimension, RandomGenerator rand)
    {
        this.dimension = dimension;
        this.rand = rand;
    }

    public UnitSphereRandomVectorGenerator(int dimension)
    {
        this(dimension, ((RandomGenerator) (new MersenneTwister())));
    }

    public double[] nextVector()
    {
        double v[] = new double[dimension];
        double normSq = 0.0D;
        for(int i = 0; i < dimension; i++)
        {
            double comp = rand.nextGaussian();
            v[i] = comp;
            normSq += comp * comp;
        }

        double f = 1.0D / FastMath.sqrt(normSq);
        for(int i = 0; i < dimension; i++)
            v[i] *= f;

        return v;
    }

    private final RandomGenerator rand;
    private final int dimension;
}
