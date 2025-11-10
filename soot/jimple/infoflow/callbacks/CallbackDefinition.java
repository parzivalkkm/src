// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallbackDefinition.java

package soot.jimple.infoflow.callbacks;

import soot.SootMethod;

public class CallbackDefinition
{

    public CallbackDefinition(SootMethod targetMethod, SootMethod parentMethod)
    {
        this.targetMethod = targetMethod;
        this.parentMethod = parentMethod;
    }

    public SootMethod getTargetMethod()
    {
        return targetMethod;
    }

    public SootMethod getParentMethod()
    {
        return parentMethod;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (targetMethod != null ? targetMethod.hashCode() : 0);
        result = 31 * result + (parentMethod != null ? parentMethod.hashCode() : 0);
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
        CallbackDefinition other = (CallbackDefinition)obj;
        if(targetMethod == null)
        {
            if(other.targetMethod != null)
                return false;
        } else
        if(!targetMethod.equals(other.targetMethod))
            return false;
        if(parentMethod == null)
        {
            if(other.parentMethod != null)
                return false;
        } else
        if(!parentMethod.equals(other.parentMethod))
            return false;
        return true;
    }

    public String toString()
    {
        return targetMethod.toString();
    }

    protected final SootMethod targetMethod;
    protected final SootMethod parentMethod;
}
