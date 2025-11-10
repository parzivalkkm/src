// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Propagator.java

package soot.jimple.infoflow.solver;


public class Propagator
{

    public Propagator(Object abstraction)
    {
        this.abstraction = abstraction;
    }

    public Object getAbstraction()
    {
        return abstraction;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (abstraction != null ? abstraction.hashCode() : 0);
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
        Propagator other = (Propagator)obj;
        if(abstraction == null)
        {
            if(other.abstraction != null)
                return false;
        } else
        if(!abstraction.equals(other.abstraction))
            return false;
        return true;
    }

    private final Object abstraction;
}
