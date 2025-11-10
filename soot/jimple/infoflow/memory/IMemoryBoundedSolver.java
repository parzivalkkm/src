// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IMemoryBoundedSolver.java

package soot.jimple.infoflow.memory;


// Referenced classes of package soot.jimple.infoflow.memory:
//            ISolverTerminationReason

public interface IMemoryBoundedSolver
{
    public static interface IMemoryBoundedSolverStatusNotification
    {

        public abstract void notifySolverStarted(IMemoryBoundedSolver imemoryboundedsolver);

        public abstract void notifySolverTerminated(IMemoryBoundedSolver imemoryboundedsolver);
    }


    public abstract void forceTerminate(ISolverTerminationReason isolverterminationreason);

    public abstract boolean isTerminated();

    public abstract boolean isKilled();

    public abstract ISolverTerminationReason getTerminationReason();

    public abstract void reset();

    public abstract void addStatusListener(IMemoryBoundedSolverStatusNotification imemoryboundedsolverstatusnotification);
}
