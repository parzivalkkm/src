// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LcgRng.java

package fj;


// Referenced classes of package fj:
//            Rng, P2, P

public class LcgRng extends Rng
{

    public LcgRng()
    {
        this(System.currentTimeMillis());
    }

    public LcgRng(long s)
    {
        seed = Long.valueOf(s);
    }

    public long getSeed()
    {
        return seed.longValue();
    }

    public P2 nextInt()
    {
        P2 p = nextLong();
        int i = (int)((Long)p._2()).longValue();
        return P.p(p._1(), Integer.valueOf(i));
    }

    public P2 nextLong()
    {
        P2 p = nextLong(seed.longValue());
        return P.p(new LcgRng(((Long)p._1()).longValue()), p._2());
    }

    static P2 nextLong(long seed)
    {
        long newSeed = seed * 0x5deece66dL + 11L & 0xffffffffffffL;
        long n = Long.valueOf(newSeed >>> 16).longValue();
        return P.p(Long.valueOf(newSeed), Long.valueOf(n));
    }

    private final Long seed;
}
