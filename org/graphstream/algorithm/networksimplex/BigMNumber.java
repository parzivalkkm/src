// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigMNumber.java

package org.graphstream.algorithm.networksimplex;


class BigMNumber
{

    public BigMNumber()
    {
        set(0L, 0L);
    }

    public BigMNumber(long small)
    {
        set(small, 0L);
    }

    public void set(long small, long big)
    {
        this.small = small;
        this.big = big;
    }

    public void set(BigMNumber b)
    {
        set(b.small, b.big);
    }

    public void set(long small)
    {
        set(small, 0L);
    }

    public void plus(BigMNumber b)
    {
        small += b.small;
        big += b.big;
    }

    public void minus(BigMNumber b)
    {
        small -= b.small;
        big -= b.big;
    }

    public void minus()
    {
        small = -small;
        big = -big;
    }

    public void plusTimes(int multiplier, BigMNumber b)
    {
        small += (long)multiplier * b.small;
        big += (long)multiplier * b.big;
    }

    public boolean isNegative()
    {
        return big < 0L || big == 0L && small < 0L;
    }

    public boolean isInfinite()
    {
        return big != 0L;
    }

    public int compareTo(BigMNumber b)
    {
        if(big < b.big)
            return -1;
        if(big > b.big)
            return 1;
        if(small < b.small)
            return -1;
        return small <= b.small ? 0 : 1;
    }

    public long getSmall()
    {
        return small;
    }

    public String toString()
    {
        if(big == 0L)
            return (new StringBuilder()).append(small).append("").toString();
        String r = "";
        if(small != 0L)
        {
            r = (new StringBuilder()).append(r).append(small).toString();
            if(big > 0L)
                r = (new StringBuilder()).append(r).append("+").toString();
        }
        if(big == -1L)
            r = (new StringBuilder()).append(r).append("-").toString();
        else
        if(big != 1L)
            r = (new StringBuilder()).append(r).append(big).toString();
        r = (new StringBuilder()).append(r).append("M").toString();
        return r;
    }

    protected long small;
    protected long big;
}
