// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllocAndContext.java

package soot.jimple.spark.ondemand;

import soot.jimple.spark.ondemand.genericutil.ImmutableStack;
import soot.jimple.spark.pag.AllocNode;

public class AllocAndContext
{

    public AllocAndContext(AllocNode alloc, ImmutableStack context)
    {
        this.alloc = alloc;
        this.context = context;
    }

    public String toString()
    {
        return (new StringBuilder()).append(alloc).append(", context ").append(context).toString();
    }

    public int hashCode()
    {
        int PRIME = 31;
        int result = 1;
        result = 31 * result + alloc.hashCode();
        result = 31 * result + context.hashCode();
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        AllocAndContext other = (AllocAndContext)obj;
        return alloc.equals(other.alloc) && context.equals(other.context);
    }

    public final AllocNode alloc;
    public final ImmutableStack context;
}
