// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LockableReferenceAnalysis.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.HashMap;
import java.util.Map;

class LocksetFlowInfo
{

    public LocksetFlowInfo()
    {
        groups = new HashMap();
        refToBaseGroup = new HashMap();
        refToIndexGroup = new HashMap();
    }

    public Object clone()
    {
        LocksetFlowInfo ret = new LocksetFlowInfo();
        ret.groups.putAll(groups);
        ret.refToBaseGroup.putAll(refToBaseGroup);
        ret.refToIndexGroup.putAll(refToIndexGroup);
        return ret;
    }

    public int hashCode()
    {
        return groups.hashCode();
    }

    public boolean equals(Object o)
    {
        if(o instanceof LocksetFlowInfo)
        {
            LocksetFlowInfo other = (LocksetFlowInfo)o;
            return groups.equals(other.groups);
        } else
        {
            return false;
        }
    }

    public Map groups;
    public Map refToBaseGroup;
    public Map refToIndexGroup;
}
