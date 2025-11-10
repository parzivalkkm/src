// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InterproceduralCFG.java

package heros;

import java.util.*;

public interface InterproceduralCFG
{

    public abstract Object getMethodOf(Object obj);

    public abstract List getPredsOf(Object obj);

    public abstract List getSuccsOf(Object obj);

    public abstract Collection getCalleesOfCallAt(Object obj);

    public abstract Collection getCallersOf(Object obj);

    public abstract Set getCallsFromWithin(Object obj);

    public abstract Collection getStartPointsOf(Object obj);

    public abstract Collection getReturnSitesOfCallAt(Object obj);

    public abstract boolean isCallStmt(Object obj);

    public abstract boolean isExitStmt(Object obj);

    public abstract boolean isStartPoint(Object obj);

    public abstract Set allNonCallStartNodes();

    public abstract boolean isFallThroughSuccessor(Object obj, Object obj1);

    public abstract boolean isBranchTarget(Object obj, Object obj1);
}
