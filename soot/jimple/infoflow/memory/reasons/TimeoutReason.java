// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TimeoutReason.java

package soot.jimple.infoflow.memory.reasons;

import soot.jimple.infoflow.memory.ISolverTerminationReason;

// Referenced classes of package soot.jimple.infoflow.memory.reasons:
//            MultiReason

public class TimeoutReason
    implements ISolverTerminationReason
{

    public TimeoutReason(long timeElapsed, long timeout)
    {
        this.timeElapsed = timeElapsed;
        this.timeout = timeout;
    }

    public long getTimeElapsed()
    {
        return timeElapsed;
    }

    public long getTimeout()
    {
        return timeout;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (int)(timeElapsed ^ timeElapsed >>> 32);
        result = 31 * result + (int)(timeout ^ timeout >>> 32);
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
        TimeoutReason other = (TimeoutReason)obj;
        if(timeElapsed != other.timeElapsed)
            return false;
        return timeout == other.timeout;
    }

    public ISolverTerminationReason combine(ISolverTerminationReason terminationReason)
    {
        return new MultiReason(new ISolverTerminationReason[] {
            this, terminationReason
        });
    }

    private final long timeElapsed;
    private final long timeout;
}
