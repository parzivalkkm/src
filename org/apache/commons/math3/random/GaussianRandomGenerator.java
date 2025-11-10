// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GaussianRandomGenerator.java

package org.apache.commons.math3.random;


// Referenced classes of package org.apache.commons.math3.random:
//            NormalizedRandomGenerator, RandomGenerator

public class GaussianRandomGenerator
    implements NormalizedRandomGenerator
{

    public GaussianRandomGenerator(RandomGenerator generator)
    {
        this.generator = generator;
    }

    public double nextNormalizedDouble()
    {
        return generator.nextGaussian();
    }

    private final RandomGenerator generator;
}
