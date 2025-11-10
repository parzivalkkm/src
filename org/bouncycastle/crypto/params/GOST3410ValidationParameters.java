// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;


public class GOST3410ValidationParameters
{

    public GOST3410ValidationParameters(int i, int j)
    {
        x0 = i;
        c = j;
    }

    public GOST3410ValidationParameters(long l, long l1)
    {
        x0L = l;
        cL = l1;
    }

    public int getC()
    {
        return c;
    }

    public int getX0()
    {
        return x0;
    }

    public long getCL()
    {
        return cL;
    }

    public long getX0L()
    {
        return x0L;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof GOST3410ValidationParameters))
            return false;
        GOST3410ValidationParameters gost3410validationparameters = (GOST3410ValidationParameters)obj;
        if(gost3410validationparameters.c != c)
            return false;
        if(gost3410validationparameters.x0 != x0)
            return false;
        if(gost3410validationparameters.cL != cL)
            return false;
        return gost3410validationparameters.x0L == x0L;
    }

    public int hashCode()
    {
        return x0 ^ c ^ (int)x0L ^ (int)(x0L >> 32) ^ (int)cL ^ (int)(cL >> 32);
    }

    private int x0;
    private int c;
    private long x0L;
    private long cL;
}
