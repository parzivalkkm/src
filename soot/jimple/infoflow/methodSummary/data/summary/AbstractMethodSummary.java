// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractMethodSummary.java

package soot.jimple.infoflow.methodSummary.data.summary;

import java.util.Map;

abstract class AbstractMethodSummary
{

    AbstractMethodSummary(String methodSig)
    {
        this.methodSig = methodSig;
    }

    public String methodSig()
    {
        return methodSig;
    }

    public abstract AbstractMethodSummary replaceGaps(Map map);

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (methodSig != null ? methodSig.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AbstractMethodSummary other = (AbstractMethodSummary)obj;
        if(methodSig == null)
        {
            if(other.methodSig != null)
                return false;
        } else
        if(!methodSig.equals(other.methodSig))
            return false;
        return true;
    }

    protected final String methodSig;
}
