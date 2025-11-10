// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PathEdge.java

package heros.solver;


public class PathEdge
{

    public PathEdge(Object dSource, Object target, Object dTarget)
    {
        this.target = target;
        this.dSource = dSource;
        this.dTarget = dTarget;
        int prime = 31;
        int result = 1;
        result = 31 * result + (dSource != null ? dSource.hashCode() : 0);
        result = 31 * result + (dTarget != null ? dTarget.hashCode() : 0);
        result = 31 * result + (target != null ? target.hashCode() : 0);
        hashCode = result;
    }

    public Object getTarget()
    {
        return target;
    }

    public Object factAtSource()
    {
        return dSource;
    }

    public Object factAtTarget()
    {
        return dTarget;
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
        PathEdge other = (PathEdge)obj;
        if(dSource == null)
        {
            if(other.dSource != null)
                return false;
        } else
        if(!dSource.equals(other.dSource))
            return false;
        if(dTarget == null)
        {
            if(other.dTarget != null)
                return false;
        } else
        if(!dTarget.equals(other.dTarget))
            return false;
        if(target == null)
        {
            if(other.target != null)
                return false;
        } else
        if(!target.equals(other.target))
            return false;
        return true;
    }

    public String toString()
    {
        StringBuffer result = new StringBuffer();
        result.append("<");
        result.append(dSource);
        result.append("> -> <");
        result.append(target.toString());
        result.append(",");
        result.append(dTarget);
        result.append(">");
        return result.toString();
    }

    protected final Object target;
    protected final Object dSource;
    protected final Object dTarget;
    protected final int hashCode;
}
