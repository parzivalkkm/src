// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractWell.java

package org.apache.commons.math3.random;

import java.io.Serializable;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.random:
//            BitsStreamGenerator

public abstract class AbstractWell extends BitsStreamGenerator
    implements Serializable
{

    protected AbstractWell(int k, int m1, int m2, int m3)
    {
        this(k, m1, m2, m3, ((int []) (null)));
    }

    protected AbstractWell(int k, int m1, int m2, int m3, int seed)
    {
        this(k, m1, m2, m3, new int[] {
            seed
        });
    }

    protected AbstractWell(int k, int m1, int m2, int m3, int seed[])
    {
        int w = 32;
        int r = ((k + 32) - 1) / 32;
        v = new int[r];
        index = 0;
        iRm1 = new int[r];
        iRm2 = new int[r];
        i1 = new int[r];
        i2 = new int[r];
        i3 = new int[r];
        for(int j = 0; j < r; j++)
        {
            iRm1[j] = ((j + r) - 1) % r;
            iRm2[j] = ((j + r) - 2) % r;
            i1[j] = (j + m1) % r;
            i2[j] = (j + m2) % r;
            i3[j] = (j + m3) % r;
        }

        setSeed(seed);
    }

    protected AbstractWell(int k, int m1, int m2, int m3, long seed)
    {
        this(k, m1, m2, m3, new int[] {
            (int)(seed >>> 32), (int)(seed & 0xffffffffL)
        });
    }

    public void setSeed(int seed)
    {
        setSeed(new int[] {
            seed
        });
    }

    public void setSeed(int seed[])
    {
        if(seed == null)
        {
            setSeed(System.currentTimeMillis() + (long)System.identityHashCode(this));
            return;
        }
        System.arraycopy(seed, 0, v, 0, FastMath.min(seed.length, v.length));
        if(seed.length < v.length)
        {
            for(int i = seed.length; i < v.length; i++)
            {
                long l = v[i - seed.length];
                v[i] = (int)(0x6c078965L * (l ^ l >> 30) + (long)i & 0xffffffffL);
            }

        }
        index = 0;
        clear();
    }

    public void setSeed(long seed)
    {
        setSeed(new int[] {
            (int)(seed >>> 32), (int)(seed & 0xffffffffL)
        });
    }

    protected abstract int next(int i);

    private static final long serialVersionUID = 0xf4a6f09d835f2654L;
    protected int index;
    protected final int v[];
    protected final int iRm1[];
    protected final int iRm2[];
    protected final int i1[];
    protected final int i2[];
    protected final int i3[];
}
