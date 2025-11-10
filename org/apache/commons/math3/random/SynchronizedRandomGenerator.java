// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedRandomGenerator.java

package org.apache.commons.math3.random;


// Referenced classes of package org.apache.commons.math3.random:
//            RandomGenerator

public class SynchronizedRandomGenerator
    implements RandomGenerator
{

    public SynchronizedRandomGenerator(RandomGenerator rng)
    {
        wrapped = rng;
    }

    public synchronized void setSeed(int seed)
    {
        wrapped.setSeed(seed);
    }

    public synchronized void setSeed(int seed[])
    {
        wrapped.setSeed(seed);
    }

    public synchronized void setSeed(long seed)
    {
        wrapped.setSeed(seed);
    }

    public synchronized void nextBytes(byte bytes[])
    {
        wrapped.nextBytes(bytes);
    }

    public synchronized int nextInt()
    {
        return wrapped.nextInt();
    }

    public synchronized int nextInt(int n)
    {
        return wrapped.nextInt(n);
    }

    public synchronized long nextLong()
    {
        return wrapped.nextLong();
    }

    public synchronized boolean nextBoolean()
    {
        return wrapped.nextBoolean();
    }

    public synchronized float nextFloat()
    {
        return wrapped.nextFloat();
    }

    public synchronized double nextDouble()
    {
        return wrapped.nextDouble();
    }

    public synchronized double nextGaussian()
    {
        return wrapped.nextGaussian();
    }

    private final RandomGenerator wrapped;
}
