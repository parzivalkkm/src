// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleInterval.java

package soot.jimple.spark.geom.dataRep;


public class SimpleInterval
    implements Comparable
{

    public SimpleInterval()
    {
        L = 0L;
        R = 1L;
    }

    public SimpleInterval(long l, long r)
    {
        L = l;
        R = r;
    }

    public SimpleInterval(SimpleInterval o)
    {
        L = o.L;
        R = o.R;
    }

    public String toString()
    {
        return (new StringBuilder()).append("[").append(L).append(", ").append(R).append(")").toString();
    }

    public boolean equals(Object o)
    {
        SimpleInterval other = (SimpleInterval)o;
        return other.L == L && other.R == R;
    }

    public int hashCode()
    {
        int ans = (int)((L + R) % 0x7fffffffL);
        if(ans < 0)
            ans = -ans;
        return ans;
    }

    public int compareTo(SimpleInterval o)
    {
        if(L == o.L)
            return R >= o.R ? 1 : -1;
        else
            return L >= o.L ? 1 : -1;
    }

    public boolean contains(SimpleInterval o)
    {
        SimpleInterval osi = o;
        return L <= osi.L && R >= osi.R;
    }

    public boolean merge(SimpleInterval o)
    {
        SimpleInterval osi = o;
        if(osi.L < L)
        {
            if(L <= osi.R)
            {
                L = osi.L;
                if(R < osi.R)
                    R = osi.R;
                return true;
            }
        } else
        if(osi.L <= R)
        {
            if(R < osi.R)
                R = osi.R;
            return true;
        }
        return false;
    }

    public boolean intersect(SimpleInterval o)
    {
        SimpleInterval osi = o;
        return L <= osi.L && osi.L < R || osi.L <= L && L < osi.R;
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((SimpleInterval)obj);
    }

    public long L;
    public long R;
}
