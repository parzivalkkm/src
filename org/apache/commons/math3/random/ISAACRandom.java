// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ISAACRandom.java

package org.apache.commons.math3.random;

import java.io.Serializable;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.random:
//            BitsStreamGenerator

public class ISAACRandom extends BitsStreamGenerator
    implements Serializable
{

    public ISAACRandom()
    {
        rsl = new int[256];
        mem = new int[256];
        arr = new int[8];
        setSeed(System.currentTimeMillis() + (long)System.identityHashCode(this));
    }

    public ISAACRandom(long seed)
    {
        rsl = new int[256];
        mem = new int[256];
        arr = new int[8];
        setSeed(seed);
    }

    public ISAACRandom(int seed[])
    {
        rsl = new int[256];
        mem = new int[256];
        arr = new int[8];
        setSeed(seed);
    }

    public void setSeed(int seed)
    {
        setSeed(new int[] {
            seed
        });
    }

    public void setSeed(long seed)
    {
        setSeed(new int[] {
            (int)(seed >>> 32), (int)(seed & 0xffffffffL)
        });
    }

    public void setSeed(int seed[])
    {
        if(seed == null)
        {
            setSeed(System.currentTimeMillis() + (long)System.identityHashCode(this));
            return;
        }
        int seedLen = seed.length;
        int rslLen = rsl.length;
        System.arraycopy(seed, 0, rsl, 0, FastMath.min(seedLen, rslLen));
        if(seedLen < rslLen)
        {
            for(int j = seedLen; j < rslLen; j++)
            {
                long k = rsl[j - seedLen];
                rsl[j] = (int)(0x6c078965L * (k ^ k >> 30) + (long)j & 0xffffffffL);
            }

        }
        initState();
    }

    protected int next(int bits)
    {
        if(count < 0)
        {
            isaac();
            count = 255;
        }
        return rsl[count--] >>> 32 - bits;
    }

    private void isaac()
    {
        isaacI = 0;
        isaacJ = 128;
        isaacB += ++isaacC;
        while(isaacI < 128) 
            isaac2();
        for(isaacJ = 0; isaacJ < 128;)
            isaac2();

    }

    private void isaac2()
    {
        isaacX = mem[isaacI];
        isaacA ^= isaacA << 13;
        isaacA += mem[isaacJ++];
        isaac3();
        isaacX = mem[isaacI];
        isaacA ^= isaacA >>> 6;
        isaacA += mem[isaacJ++];
        isaac3();
        isaacX = mem[isaacI];
        isaacA ^= isaacA << 2;
        isaacA += mem[isaacJ++];
        isaac3();
        isaacX = mem[isaacI];
        isaacA ^= isaacA >>> 16;
        isaacA += mem[isaacJ++];
        isaac3();
    }

    private void isaac3()
    {
        mem[isaacI] = mem[(isaacX & 0x3fc) >> 2] + isaacA + isaacB;
        isaacB = mem[(mem[isaacI] >> 8 & 0x3fc) >> 2] + isaacX;
        rsl[isaacI++] = isaacB;
    }

    private void initState()
    {
        isaacA = 0;
        isaacB = 0;
        isaacC = 0;
        for(int j = 0; j < arr.length; j++)
            arr[j] = 0x9e3779b9;

        for(int j = 0; j < 4; j++)
            shuffle();

        for(int j = 0; j < 256; j += 8)
        {
            arr[0] += rsl[j];
            arr[1] += rsl[j + 1];
            arr[2] += rsl[j + 2];
            arr[3] += rsl[j + 3];
            arr[4] += rsl[j + 4];
            arr[5] += rsl[j + 5];
            arr[6] += rsl[j + 6];
            arr[7] += rsl[j + 7];
            shuffle();
            setState(j);
        }

        for(int j = 0; j < 256; j += 8)
        {
            arr[0] += mem[j];
            arr[1] += mem[j + 1];
            arr[2] += mem[j + 2];
            arr[3] += mem[j + 3];
            arr[4] += mem[j + 4];
            arr[5] += mem[j + 5];
            arr[6] += mem[j + 6];
            arr[7] += mem[j + 7];
            shuffle();
            setState(j);
        }

        isaac();
        count = 255;
        clear();
    }

    private void shuffle()
    {
        arr[0] ^= arr[1] << 11;
        arr[3] += arr[0];
        arr[1] += arr[2];
        arr[1] ^= arr[2] >>> 2;
        arr[4] += arr[1];
        arr[2] += arr[3];
        arr[2] ^= arr[3] << 8;
        arr[5] += arr[2];
        arr[3] += arr[4];
        arr[3] ^= arr[4] >>> 16;
        arr[6] += arr[3];
        arr[4] += arr[5];
        arr[4] ^= arr[5] << 10;
        arr[7] += arr[4];
        arr[5] += arr[6];
        arr[5] ^= arr[6] >>> 4;
        arr[0] += arr[5];
        arr[6] += arr[7];
        arr[6] ^= arr[7] << 8;
        arr[1] += arr[6];
        arr[7] += arr[0];
        arr[7] ^= arr[0] >>> 9;
        arr[2] += arr[7];
        arr[0] += arr[1];
    }

    private void setState(int start)
    {
        mem[start] = arr[0];
        mem[start + 1] = arr[1];
        mem[start + 2] = arr[2];
        mem[start + 3] = arr[3];
        mem[start + 4] = arr[4];
        mem[start + 5] = arr[5];
        mem[start + 6] = arr[6];
        mem[start + 7] = arr[7];
    }

    private static final long serialVersionUID = 0x6524e169b7df8ea0L;
    private static final int SIZE_L = 8;
    private static final int SIZE = 256;
    private static final int H_SIZE = 128;
    private static final int MASK = 1020;
    private static final int GLD_RATIO = 0x9e3779b9;
    private final int rsl[];
    private final int mem[];
    private int count;
    private int isaacA;
    private int isaacB;
    private int isaacC;
    private final int arr[];
    private int isaacX;
    private int isaacI;
    private int isaacJ;
}
