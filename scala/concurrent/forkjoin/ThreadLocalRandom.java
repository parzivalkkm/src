// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreadLocalRandom.java

package scala.concurrent.forkjoin;

import java.util.Random;

public class ThreadLocalRandom extends Random
{

    ThreadLocalRandom()
    {
        initialized = true;
    }

    public static ThreadLocalRandom current()
    {
        return (ThreadLocalRandom)localRandom.get();
    }

    public void setSeed(long seed)
    {
        if(initialized)
        {
            throw new UnsupportedOperationException();
        } else
        {
            rnd = (seed ^ 0x5deece66dL) & 0xffffffffffffL;
            return;
        }
    }

    protected int next(int bits)
    {
        rnd = rnd * 0x5deece66dL + 11L & 0xffffffffffffL;
        return (int)(rnd >>> 48 - bits);
    }

    public int nextInt(int least, int bound)
    {
        if(least >= bound)
            throw new IllegalArgumentException();
        else
            return nextInt(bound - least) + least;
    }

    public long nextLong(long n)
    {
        if(n <= 0L)
            throw new IllegalArgumentException("n must be positive");
        long offset = 0L;
        long nextn;
        for(; n >= 0x7fffffffL; n = nextn)
        {
            int bits = next(2);
            long half = n >>> 1;
            nextn = (bits & 2) != 0 ? n - half : half;
            if((bits & 1) == 0)
                offset += n - nextn;
        }

        return offset + (long)nextInt((int)n);
    }

    public long nextLong(long least, long bound)
    {
        if(least >= bound)
            throw new IllegalArgumentException();
        else
            return nextLong(bound - least) + least;
    }

    public double nextDouble(double n)
    {
        if(n <= 0.0D)
            throw new IllegalArgumentException("n must be positive");
        else
            return nextDouble() * n;
    }

    public double nextDouble(double least, double bound)
    {
        if(least >= bound)
            throw new IllegalArgumentException();
        else
            return nextDouble() * (bound - least) + least;
    }

    private static final long multiplier = 0x5deece66dL;
    private static final long addend = 11L;
    private static final long mask = 0xffffffffffffL;
    private long rnd;
    boolean initialized;
    private long pad0;
    private long pad1;
    private long pad2;
    private long pad3;
    private long pad4;
    private long pad5;
    private long pad6;
    private long pad7;
    private static final ThreadLocal localRandom = new ThreadLocal() {

        protected ThreadLocalRandom initialValue()
        {
            return new ThreadLocalRandom();
        }

        protected volatile Object initialValue()
        {
            return initialValue();
        }

    }
;
    private static final long serialVersionUID = 0xaeca4f167a867673L;

}
