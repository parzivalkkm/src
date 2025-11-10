// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiReason.java

package soot.jimple.infoflow.memory.reasons;

import java.util.*;
import soot.jimple.infoflow.memory.ISolverTerminationReason;

public class MultiReason
    implements ISolverTerminationReason, Cloneable
{

    public transient MultiReason(ISolverTerminationReason reasons[])
    {
        this.reasons = new ArrayList();
        if(reasons != null && reasons.length > 0)
        {
            ISolverTerminationReason aisolverterminationreason[] = reasons;
            int i = aisolverterminationreason.length;
            for(int j = 0; j < i; j++)
            {
                ISolverTerminationReason reason = aisolverterminationreason[j];
                this.reasons.add(reason);
            }

        }
    }

    public MultiReason(Collection reasons)
    {
        this.reasons = new ArrayList();
        this.reasons.addAll(reasons);
    }

    public MultiReason clone()
    {
        return new MultiReason(reasons);
    }

    public List getReasons()
    {
        return reasons;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (reasons != null ? reasons.hashCode() : 0);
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
        MultiReason other = (MultiReason)obj;
        if(reasons == null)
        {
            if(other.reasons != null)
                return false;
        } else
        if(!reasons.equals(other.reasons))
            return false;
        return true;
    }

    public ISolverTerminationReason combine(ISolverTerminationReason terminationReason)
    {
        MultiReason multiReason = clone();
        multiReason.reasons.add(terminationReason);
        return multiReason;
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private List reasons;
}
