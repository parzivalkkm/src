// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodParameter.java

package soot.jimple.toolkits.annotation.arraycheck;

import soot.SootMethod;
import soot.Type;

class MethodParameter
{

    public MethodParameter(SootMethod m, int i)
    {
        this.m = m;
        param = i;
    }

    public Type getType()
    {
        return m.getParameterType(param);
    }

    public int hashCode()
    {
        return m.hashCode() + param;
    }

    public SootMethod getMethod()
    {
        return m;
    }

    public int getIndex()
    {
        return param;
    }

    public boolean equals(Object other)
    {
        if(other instanceof MethodParameter)
        {
            MethodParameter another = (MethodParameter)other;
            return m.equals(another.getMethod()) && param == another.getIndex();
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("[").append(m.getSignature()).append(" : P").append(param).append("]").toString();
    }

    private SootMethod m;
    private int param;
}
