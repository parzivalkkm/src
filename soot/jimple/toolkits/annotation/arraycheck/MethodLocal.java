// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodLocal.java

package soot.jimple.toolkits.annotation.arraycheck;

import soot.Local;
import soot.SootMethod;

class MethodLocal
{

    public MethodLocal(SootMethod method, Local local)
    {
        m = method;
        l = local;
    }

    public SootMethod getMethod()
    {
        return m;
    }

    public Local getLocal()
    {
        return l;
    }

    public int hashCode()
    {
        return m.hashCode() + l.hashCode();
    }

    public boolean equals(Object other)
    {
        if(other instanceof MethodLocal)
        {
            MethodLocal another = (MethodLocal)other;
            return m.equals(another.getMethod()) && l.equals(another.getLocal());
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("[").append(m.getSignature()).append(" : ").append(l.toString()).append("]").toString();
    }

    private final SootMethod m;
    private final Local l;
}
