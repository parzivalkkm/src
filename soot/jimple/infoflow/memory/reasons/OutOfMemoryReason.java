// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OutOfMemoryReason.java

package soot.jimple.infoflow.memory.reasons;

import soot.jimple.infoflow.memory.ISolverTerminationReason;

// Referenced classes of package soot.jimple.infoflow.memory.reasons:
//            MultiReason

public class OutOfMemoryReason
    implements ISolverTerminationReason
{

    public OutOfMemoryReason(long currentMemory)
    {
        this.currentMemory = currentMemory;
    }

    public long getCurrentMemory()
    {
        return currentMemory;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (int)(currentMemory ^ currentMemory >>> 32);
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
        OutOfMemoryReason other = (OutOfMemoryReason)obj;
        return currentMemory == other.currentMemory;
    }

    public ISolverTerminationReason combine(ISolverTerminationReason terminationReason)
    {
        return new MultiReason(new ISolverTerminationReason[] {
            this, terminationReason
        });
    }

    private final long currentMemory;
}
