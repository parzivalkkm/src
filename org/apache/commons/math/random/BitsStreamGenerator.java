// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitsStreamGenerator.java

package org.apache.commons.math.random;

import org.apache.commons.math.MathRuntimeException;

// Referenced classes of package org.apache.commons.math.random:
//            RandomGenerator

public abstract class BitsStreamGenerator
    implements RandomGenerator
{

    public BitsStreamGenerator()
    {
        nextGaussian = (0.0D / 0.0D);
    }

    public abstract void setSeed(int i);

    public abstract void setSeed(int ai[]);

    public abstract void setSeed(long l);

    protected abstract int next(int i);

    public boolean nextBoolean()
    {
        return next(1) != 0;
    }

    public void nextBytes(byte bytes[])
    {
        int i = 0;
        for(int iEnd = bytes.length - 3; i < iEnd; i += 4)
        {
            int random = next(32);
            bytes[i] = (byte)(random & 0xff);
            bytes[i + 1] = (byte)(random >> 8 & 0xff);
            bytes[i + 2] = (byte)(random >> 16 & 0xff);
            bytes[i + 3] = (byte)(random >> 24 & 0xff);
        }

        for(int random = next(32); i < bytes.length; random >>= 8)
            bytes[i++] = (byte)(random & 0xff);

    }

    public double nextDouble()
    {
        long high = (long)next(26) << 26;
        int low = next(26);
        return (double)(high | (long)low) * 2.2204460492503131E-016D;
    }

    public float nextFloat()
    {
        return (float)next(23) * 1.192093E-007F;
    }

    public double nextGaussian()
    {
        double random;
        if(Double.isNaN(nextGaussian))
        {
            double x = nextDouble();
            double y = nextDouble();
            double alpha = 6.2831853071795862D * x;
            double r = Math.sqrt(-2D * Math.log(y));
            random = r * Math.cos(alpha);
            nextGaussian = r * Math.sin(alpha);
        } else
        {
            random = nextGaussian;
            nextGaussian = (0.0D / 0.0D);
        }
        return random;
    }

    public int nextInt()
    {
        return next(32);
    }

    public int nextInt(int n)
        throws IllegalArgumentException
    {
        if(n < 1)
            throw MathRuntimeException.createIllegalArgumentException("upper bound must be positive ({0})", new Object[] {
                Integer.valueOf(n)
            });
        int mask = n;
        mask |= mask >> 1;
        mask |= mask >> 2;
        mask |= mask >> 4;
        mask |= mask >> 8;
        mask |= mask >> 16;
        int random;
        do
            random = next(32) & mask;
        while(random >= n);
        return random;
    }

    public long nextLong()
    {
        long high = (long)next(32) << 32;
        long low = (long)next(32) & 0xffffffffL;
        return high | low;
    }

    private double nextGaussian;
}
