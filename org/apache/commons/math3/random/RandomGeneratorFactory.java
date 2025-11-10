// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomGeneratorFactory.java

package org.apache.commons.math3.random;

import java.util.Random;
import org.apache.commons.math3.exception.NotStrictlyPositiveException;

// Referenced classes of package org.apache.commons.math3.random:
//            RandomGenerator

public class RandomGeneratorFactory
{

    private RandomGeneratorFactory()
    {
    }

    public static RandomGenerator createRandomGenerator(Random rng)
    {
        return new RandomGenerator(rng) {

            public void setSeed(int seed)
            {
                rng.setSeed(seed);
            }

            public void setSeed(int seed[])
            {
                rng.setSeed(RandomGeneratorFactory.convertToLong(seed));
            }

            public void setSeed(long seed)
            {
                rng.setSeed(seed);
            }

            public void nextBytes(byte bytes[])
            {
                rng.nextBytes(bytes);
            }

            public int nextInt()
            {
                return rng.nextInt();
            }

            public int nextInt(int n)
            {
                if(n <= 0)
                    throw new NotStrictlyPositiveException(Integer.valueOf(n));
                else
                    return rng.nextInt(n);
            }

            public long nextLong()
            {
                return rng.nextLong();
            }

            public boolean nextBoolean()
            {
                return rng.nextBoolean();
            }

            public float nextFloat()
            {
                return rng.nextFloat();
            }

            public double nextDouble()
            {
                return rng.nextDouble();
            }

            public double nextGaussian()
            {
                return rng.nextGaussian();
            }

            final Random val$rng;

            
            {
                rng = random;
                super();
            }
        }
;
    }

    public static long convertToLong(int seed[])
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

        return combined;
    }
}
