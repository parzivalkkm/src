// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeakPathEdge.java

package soot.jimple.infoflow.solver.fastSolver;

import java.lang.ref.WeakReference;

class WeakPathEdge
{

    public WeakPathEdge(Object dSource, Object target, Object dTarget)
    {
        this.target = target != null ? new WeakReference(target) : null;
        this.dSource = dSource != null ? new WeakReference(dSource) : null;
        this.dTarget = dTarget != null ? new WeakReference(dTarget) : null;
        int prime = 31;
        int result = 1;
        result = 31 * result + (dSource != null ? dSource.hashCode() : 0);
        result = 31 * result + (dTarget != null ? dTarget.hashCode() : 0);
        result = 31 * result + (target != null ? target.hashCode() : 0);
        hashCode = result;
    }

    public Object getTarget()
    {
        return target.get();
    }

    public Object factAtSource()
    {
        return dSource.get();
    }

    public Object factAtTarget()
    {
        return dTarget.get();
    }

    public boolean isDead()
    {
        return dSource == null || dTarget == null;
    }

    public int hashCode()
    {
        return hashCode;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        WeakPathEdge other = (WeakPathEdge)obj;
        if(dSource.get() == null)
        {
            if(other.dSource.get() != null)
                return false;
        } else
        if(!dSource.get().equals(other.dSource.get()))
            return false;
        if(dTarget.get() == null)
        {
            if(other.dTarget.get() != null)
                return false;
        } else
        if(!dTarget.get().equals(other.dTarget.get()))
            return false;
        if(target.get() == null)
        {
            if(other.target.get() != null)
                return false;
        } else
        if(!target.get().equals(other.target.get()))
            return false;
        return true;
    }

    public String toString()
    {
        StringBuffer result = new StringBuffer();
        result.append("<");
        result.append(dSource.get());
        result.append("> -> <");
        result.append(target.get().toString());
        result.append(",");
        result.append(dTarget.get());
        result.append(">");
        return result.toString();
    }

    protected final WeakReference target;
    protected final WeakReference dSource;
    protected final WeakReference dTarget;
    protected final int hashCode;
}
