// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbortRequestedReason.java

package soot.jimple.infoflow.memory.reasons;

import soot.jimple.infoflow.memory.ISolverTerminationReason;

// Referenced classes of package soot.jimple.infoflow.memory.reasons:
//            MultiReason

public class AbortRequestedReason
    implements ISolverTerminationReason
{

    public AbortRequestedReason()
    {
    }

    public ISolverTerminationReason combine(ISolverTerminationReason terminationReason)
    {
        return new MultiReason(new ISolverTerminationReason[] {
            this, terminationReason
        });
    }
}
