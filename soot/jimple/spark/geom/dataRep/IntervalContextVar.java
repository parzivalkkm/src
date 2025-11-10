// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntervalContextVar.java

package soot.jimple.spark.geom.dataRep;

import soot.jimple.spark.pag.Node;

// Referenced classes of package soot.jimple.spark.geom.dataRep:
//            ContextVar

public class IntervalContextVar extends ContextVar
    implements Comparable
{

    public IntervalContextVar()
    {
        L = 0L;
        R = 0L;
    }

    public IntervalContextVar(long l, long r, Node v)
    {
        L = 0L;
        R = 0L;
        if(!$assertionsDisabled && l >= r)
        {
            throw new AssertionError();
        } else
        {
            L = l;
            R = r;
            var = v;
            return;
        }
    }

    public IntervalContextVar(IntervalContextVar o)
    {
        L = 0L;
        R = 0L;
        L = o.L;
        R = o.R;
        var = o.var;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<").append(var.toString()).append(", ").append(L).append(", ").append(R).append(">").toString();
    }

    public boolean equals(Object o)
    {
        IntervalContextVar other = (IntervalContextVar)o;
        return other.L == L && other.R == R && other.var == var;
    }

    public int hashCode()
    {
        int ch = (int)((L + R) % 0x7fffffffL);
        int ans = var.hashCode() + ch;
        if(ans < 0)
            ans = var.hashCode();
        return ans;
    }

    public int compareTo(IntervalContextVar o)
    {
        if(L == o.L)
            return R >= o.R ? 1 : -1;
        else
            return L >= o.L ? 1 : -1;
    }

    public boolean contains(ContextVar cv)
    {
        IntervalContextVar icv = (IntervalContextVar)cv;
        return L <= icv.L && R >= icv.R;
    }

    public boolean merge(ContextVar cv)
    {
        IntervalContextVar icv = (IntervalContextVar)cv;
        if(icv.L < L)
        {
            if(L <= icv.R)
            {
                L = icv.L;
                if(R < icv.R)
                    R = icv.R;
                return true;
            }
        } else
        if(icv.L <= R)
        {
            if(R < icv.R)
                R = icv.R;
            return true;
        }
        return false;
    }

    public boolean intersect(ContextVar cv)
    {
        IntervalContextVar icv = (IntervalContextVar)cv;
        return L <= icv.L && icv.L < R || icv.L <= L && L < icv.R;
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((IntervalContextVar)obj);
    }

    public long L;
    public long R;
    static final boolean $assertionsDisabled = !soot/jimple/spark/geom/dataRep/IntervalContextVar.desiredAssertionStatus();

}
