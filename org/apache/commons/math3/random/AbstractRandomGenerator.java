// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractRandomGenerator.java

package org.apache.commons.math3.random;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.random:
//            RandomGenerator

public abstract class AbstractRandomGenerator
    implements RandomGenerator
{

    public AbstractRandomGenerator()
    {
        cachedNormalDeviate = (0.0D / 0.0D);
    }

    public void clear()
    {
        cachedNormalDeviate = (0.0D / 0.0D);
    }

    public void setSeed(int seed)
    {
        setSeed(seed);
    }

    public void setSeed(int seed[])
    {
        long prime = 0xfffffffbL;
        long combined = 0L;
        int arr$[] = seed;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            int s = arr$[i$];
            combined = combined * 0xfffffffbL + (long)s;
        }

        setSeed(combined);
    }

    public abstract void setSeed(long l);

    public void nextBytes(byte bytes[])
    {
        for(int bytesOut = 0; bytesOut < bytes.length;)
        {
            int randInt = nextInt();
            int i = 0;
            while(i < 3) 
            {
                if(i > 0)
                    randInt >>= 8;
                bytes[bytesOut++] = (byte)randInt;
                if(bytesOut == bytes.length)
                    return;
                i++;
            }
        }

    }

    public int nextInt()
    {
        return (int)((2D * nextDouble() - 1.0D) * 2147483647D);
    }

    public int nextInt(int n)
    {
        if(n <= 0)
        {
            throw new NotStrictlyPositiveException(Integer.valueOf(n));
        } else
        {
            int result = (int)(nextDouble() * (double)n);
            return result >= n ? n - 1 : result;
        }
    }

    public long nextLong()
    {
        return (long)((2D * nextDouble() - 1.0D) * 9.2233720368547758E+018D);
    }

    public boolean nextBoolean()
    {
        return nextDouble() <= 0.5D;
    }

    public float nextFloat()
    {
        return (float)nextDouble();
    }

    public abstract double nextDouble();

    public double nextGaussian()
    {
        if(!Double.isNaN(cachedNormalDeviate))
        {
            double dev = cachedNormalDeviate;
            cachedNormalDeviate = (0.0D / 0.0D);
            return dev;
        }
        double v1 = 0.0D;
        double v2 = 0.0D;
        double s;
        for(s = 1.0D; s >= 1.0D; s = v1 * v1 + v2 * v2)
        {
            v1 = 2D * nextDouble() - 1.0D;
            v2 = 2D * nextDouble() - 1.0D;
        }

        if(s != 0.0D)
            s = FastMath.sqrt((-2D * FastMath.log(s)) / s);
        cachedNormalDeviate = v2 * s;
        return v1 * s;
    }

    private double cachedNormalDeviate;
}
