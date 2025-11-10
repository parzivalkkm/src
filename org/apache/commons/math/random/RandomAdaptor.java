// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomAdaptor.java

package org.apache.commons.math.random;

import java.util.Random;

// Referenced classes of package org.apache.commons.math.random:
//            RandomGenerator

public class RandomAdaptor extends Random
    implements RandomGenerator
{

    private RandomAdaptor()
    {
        randomGenerator = null;
    }

    public RandomAdaptor(RandomGenerator randomGenerator)
    {
        this.randomGenerator = null;
        this.randomGenerator = randomGenerator;
    }

    public static Random createAdaptor(RandomGenerator randomGenerator)
    {
        return new RandomAdaptor(randomGenerator);
    }

    public boolean nextBoolean()
    {
        return randomGenerator.nextBoolean();
    }

    public void nextBytes(byte bytes[])
    {
        randomGenerator.nextBytes(bytes);
    }

    public double nextDouble()
    {
        return randomGenerator.nextDouble();
    }

    public float nextFloat()
    {
        return randomGenerator.nextFloat();
    }

    public double nextGaussian()
    {
        return randomGenerator.nextGaussian();
    }

    public int nextInt()
    {
        return randomGenerator.nextInt();
    }

    public int nextInt(int n)
    {
        return randomGenerator.nextInt(n);
    }

    public long nextLong()
    {
        return randomGenerator.nextLong();
    }

    public void setSeed(int seed)
    {
        if(randomGenerator != null)
            randomGenerator.setSeed(seed);
    }

    public void setSeed(int seed[])
    {
        if(randomGenerator != null)
            randomGenerator.setSeed(seed);
    }

    public void setSeed(long seed)
    {
        if(randomGenerator != null)
            randomGenerator.setSeed(seed);
    }

    private static final long serialVersionUID = 0x20029f8358de5c39L;
    private RandomGenerator randomGenerator;
}
