// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UniformRandomGenerator.java

package org.apache.commons.math.random;


// Referenced classes of package org.apache.commons.math.random:
//            NormalizedRandomGenerator, RandomGenerator

public class UniformRandomGenerator
    implements NormalizedRandomGenerator
{

    public UniformRandomGenerator(RandomGenerator generator)
    {
        this.generator = generator;
    }

    public double nextNormalizedDouble()
    {
        return SQRT3 * (2D * generator.nextDouble() - 1.0D);
    }

    private static final long serialVersionUID = 0x15c73f25b6d344abL;
    private static final double SQRT3 = Math.sqrt(3D);
    private final RandomGenerator generator;

}
