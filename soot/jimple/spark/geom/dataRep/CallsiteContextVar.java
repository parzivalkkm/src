// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallsiteContextVar.java

package soot.jimple.spark.geom.dataRep;

import soot.jimple.spark.pag.Node;

// Referenced classes of package soot.jimple.spark.geom.dataRep:
//            ContextVar, CgEdge

public class CallsiteContextVar extends ContextVar
{

    public CallsiteContextVar()
    {
        context = null;
    }

    public CallsiteContextVar(CgEdge c, Node v)
    {
        context = null;
        context = c;
        var = v;
    }

    public CallsiteContextVar(CallsiteContextVar o)
    {
        context = null;
        context = o.context;
        var = o.var;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<").append(context.toString()).append(", ").append(var.toString()).append(">").toString();
    }

    public boolean equals(Object o)
    {
        CallsiteContextVar other = (CallsiteContextVar)o;
        return other.context == context && other.var == var;
    }

    public int hashCode()
    {
        int ch = 0;
        if(context != null)
            ch = context.hashCode();
        int ans = var.hashCode() + ch;
        if(ans < 0)
            ans = -ans;
        return ans;
    }

    public boolean contains(ContextVar cv)
    {
        CallsiteContextVar ccv = (CallsiteContextVar)cv;
        return context == ccv.context;
    }

    public boolean merge(ContextVar cv)
    {
        return false;
    }

    public boolean intersect(ContextVar cv)
    {
        return contains(cv);
    }

    public CgEdge context;
}
