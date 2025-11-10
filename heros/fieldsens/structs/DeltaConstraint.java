// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeltaConstraint.java

package heros.fieldsens.structs;

import heros.fieldsens.AccessPath;
import heros.fieldsens.FlowFunction;

public class DeltaConstraint
    implements heros.fieldsens.FlowFunction.Constraint
{

    public DeltaConstraint(AccessPath accPathAtCaller, AccessPath accPathAtCallee)
    {
        delta = accPathAtCaller.getDeltaTo(accPathAtCallee);
    }

    public DeltaConstraint(heros.fieldsens.AccessPath.Delta delta)
    {
        this.delta = delta;
    }

    public AccessPath applyToAccessPath(AccessPath accPath)
    {
        return delta.applyTo(accPath);
    }

    public boolean canBeAppliedTo(AccessPath accPath)
    {
        return delta.canBeAppliedTo(accPath);
    }

    public String toString()
    {
        return delta.toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (delta != null ? delta.hashCode() : 0);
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
        DeltaConstraint other = (DeltaConstraint)obj;
        if(delta == null)
        {
            if(other.delta != null)
                return false;
        } else
        if(!delta.equals(other.delta))
            return false;
        return true;
    }

    private heros.fieldsens.AccessPath.Delta delta;
}
