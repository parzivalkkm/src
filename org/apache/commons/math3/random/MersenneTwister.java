// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MersenneTwister.java

package org.apache.commons.math3.random;

import java.io.Serializable;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.random:
//            BitsStreamGenerator

public class MersenneTwister extends BitsStreamGenerator
    implements Serializable
{

    public MersenneTwister()
    {
        mt = new int[624];
        setSeed(System.currentTimeMillis() + (long)System.identityHashCode(this));
    }

    public MersenneTwister(int seed)
    {
        mt = new int[624];
        setSeed(seed);
    }

    public MersenneTwister(int seed[])
    {
        mt = new int[624];
        setSeed(seed);
    }

    public MersenneTwister(long seed)
    {
        mt = new int[624];
        setSeed(seed);
    }

    public void setSeed(int seed)
    {
        long longMT = seed;
        mt[0] = (int)longMT;
        for(mti = 1; mti < 624; mti++)
        {
            longMT = 0x6c078965L * (longMT ^ longMT >> 30) + (long)mti & 0xffffffffL;
            mt[mti] = (int)longMT;
        }

        clear();
    }

    public void setSeed(int seed[])
    {
        if(seed == null)
        {
            setSeed(System.currentTimeMillis() + (long)System.identityHashCode(this));
            return;
        }
        setSeed(0x12bd6aa);
        int i = 1;
        int j = 0;
        for(int k = FastMath.max(624, seed.length); k != 0; k--)
        {
            long l0 = (long)mt[i] & 0x7fffffffL | (mt[i] >= 0 ? 0L : 0x80000000L);
            long l1 = (long)mt[i - 1] & 0x7fffffffL | (mt[i - 1] >= 0 ? 0L : 0x80000000L);
            long l = (l0 ^ (l1 ^ l1 >> 30) * 0x19660dL) + (long)seed[j] + (long)j;
            mt[i] = (int)(l & 0xffffffffL);
            i++;
            j++;
            if(i >= 624)
            {
                mt[0] = mt[623];
                i = 1;
            }
            if(j >= seed.length)
                j = 0;
        }

        for(int k = 623; k != 0; k--)
        {
            long l0 = (long)mt[i] & 0x7fffffffL | (mt[i] >= 0 ? 0L : 0x80000000L);
            long l1 = (long)mt[i - 1] & 0x7fffffffL | (mt[i - 1] >= 0 ? 0L : 0x80000000L);
            long l = (l0 ^ (l1 ^ l1 >> 30) * 0x5d588b65L) - (long)i;
            mt[i] = (int)(l & 0xffffffffL);
            if(++i >= 624)
            {
                mt[0] = mt[623];
                i = 1;
            }
        }

        mt[0] = 0x80000000;
        clear();
    }

    public void setSeed(long seed)
    {
        setSeed(new int[] {
            (int)(seed >>> 32), (int)(seed & 0xffffffffL)
        });
    }

    protected int next(int bits)
    {
        int y;
        if(mti >= 624)
        {
            int mtNext = mt[0];
            for(int k = 0; k < 227; k++)
            {
                int mtCurr = mtNext;
                mtNext = mt[k + 1];
                y = mtCurr & 0x80000000 | mtNext & 0x7fffffff;
                mt[k] = mt[k + 397] ^ y >>> 1 ^ MAG01[y & 1];
            }

            for(int k = 227; k < 623; k++)
            {
                int mtCurr = mtNext;
                mtNext = mt[k + 1];
                y = mtCurr & 0x80000000 | mtNext & 0x7fffffff;
                mt[k] = mt[k + -227] ^ y >>> 1 ^ MAG01[y & 1];
            }

            y = mtNext & 0x80000000 | mt[0] & 0x7fffffff;
            mt[623] = mt[396] ^ y >>> 1 ^ MAG01[y & 1];
            mti = 0;
        }
        y = mt[mti++];
        y ^= y >>> 11;
        y ^= y << 7 & 0x9d2c5680;
        y ^= y << 15 & 0xefc60000;
        y ^= y >>> 18;
        return y >>> 32 - bits;
    }

    private static final long serialVersionUID = 0x7832beb90773fa2eL;
    private static final int N = 624;
    private static final int M = 397;
    private static final int MAG01[] = {
        0, 0x9908b0df
    };
    private int mt[];
    private int mti;

}
