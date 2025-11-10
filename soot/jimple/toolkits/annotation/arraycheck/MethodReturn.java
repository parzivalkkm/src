// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodReturn.java

package soot.jimple.toolkits.annotation.arraycheck;

import soot.SootMethod;
import soot.Type;

class MethodReturn
{

    public MethodReturn(SootMethod m)
    {
        this.m = m;
    }

    public SootMethod getMethod()
    {
        return m;
    }

    public Type getType()
    {
        return m.getReturnType();
    }

    public int hashCode()
    {
        return m.hashCode() + m.getParameterCount();
    }

    public boolean equals(Object other)
    {
        if(other instanceof MethodReturn)
            return m.equals(((MethodReturn)other).getMethod());
        else
            return false;
    }

    public String toString()
    {
        return (new StringBuilder()).append("[").append(m.getSignature()).append(" : R]").toString();
    }

    private SootMethod m;
}
