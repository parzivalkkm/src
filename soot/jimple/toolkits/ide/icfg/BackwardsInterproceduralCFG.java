// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BackwardsInterproceduralCFG.java

package soot.jimple.toolkits.ide.icfg;

import java.util.*;
import soot.SootMethod;
import soot.Unit;
import soot.toolkits.graph.DirectedGraph;

// Referenced classes of package soot.jimple.toolkits.ide.icfg:
//            BiDiInterproceduralCFG

public class BackwardsInterproceduralCFG
    implements BiDiInterproceduralCFG
{

    public BackwardsInterproceduralCFG(BiDiInterproceduralCFG fwICFG)
    {
        _flddelegate = fwICFG;
    }

    public List getSuccsOf(Unit n)
    {
        return _flddelegate.getPredsOf(n);
    }

    public Collection getStartPointsOf(SootMethod m)
    {
        return _flddelegate.getEndPointsOf(m);
    }

    public List getReturnSitesOfCallAt(Unit n)
    {
        return _flddelegate.getPredsOfCallAt(n);
    }

    public boolean isExitStmt(Unit stmt)
    {
        return _flddelegate.isStartPoint(stmt);
    }

    public boolean isStartPoint(Unit stmt)
    {
        return _flddelegate.isExitStmt(stmt);
    }

    public Set allNonCallStartNodes()
    {
        return _flddelegate.allNonCallEndNodes();
    }

    public List getPredsOf(Unit u)
    {
        return _flddelegate.getSuccsOf(u);
    }

    public Collection getEndPointsOf(SootMethod m)
    {
        return _flddelegate.getStartPointsOf(m);
    }

    public List getPredsOfCallAt(Unit u)
    {
        return _flddelegate.getSuccsOf(u);
    }

    public Set allNonCallEndNodes()
    {
        return _flddelegate.allNonCallStartNodes();
    }

    public SootMethod getMethodOf(Unit n)
    {
        return (SootMethod)_flddelegate.getMethodOf(n);
    }

    public Collection getCalleesOfCallAt(Unit n)
    {
        return _flddelegate.getCalleesOfCallAt(n);
    }

    public Collection getCallersOf(SootMethod m)
    {
        return _flddelegate.getCallersOf(m);
    }

    public Set getCallsFromWithin(SootMethod m)
    {
        return _flddelegate.getCallsFromWithin(m);
    }

    public boolean isCallStmt(Unit stmt)
    {
        return _flddelegate.isCallStmt(stmt);
    }

    public DirectedGraph getOrCreateUnitGraph(SootMethod m)
    {
        return _flddelegate.getOrCreateUnitGraph(m);
    }

    public List getParameterRefs(SootMethod m)
    {
        return _flddelegate.getParameterRefs(m);
    }

    public boolean isFallThroughSuccessor(Unit stmt, Unit succ)
    {
        throw new UnsupportedOperationException("not implemented because semantics unclear");
    }

    public boolean isBranchTarget(Unit stmt, Unit succ)
    {
        throw new UnsupportedOperationException("not implemented because semantics unclear");
    }

    public boolean isReturnSite(Unit n)
    {
        for(Iterator iterator = getSuccsOf(n).iterator(); iterator.hasNext();)
        {
            Unit pred = (Unit)iterator.next();
            if(isCallStmt(pred))
                return true;
        }

        return false;
    }

    public boolean isReachable(Unit u)
    {
        return _flddelegate.isReachable(u);
    }

    public volatile boolean isReachable(Object obj)
    {
        return isReachable((Unit)obj);
    }

    public volatile boolean isReturnSite(Object obj)
    {
        return isReturnSite((Unit)obj);
    }

    public volatile List getParameterRefs(Object obj)
    {
        return getParameterRefs((SootMethod)obj);
    }

    public volatile DirectedGraph getOrCreateUnitGraph(Object obj)
    {
        return getOrCreateUnitGraph((SootMethod)obj);
    }

    public volatile List getPredsOfCallAt(Object obj)
    {
        return getPredsOfCallAt((Unit)obj);
    }

    public volatile Collection getEndPointsOf(Object obj)
    {
        return getEndPointsOf((SootMethod)obj);
    }

    public volatile List getPredsOf(Object obj)
    {
        return getPredsOf((Unit)obj);
    }

    public volatile boolean isBranchTarget(Object obj, Object obj1)
    {
        return isBranchTarget((Unit)obj, (Unit)obj1);
    }

    public volatile boolean isFallThroughSuccessor(Object obj, Object obj1)
    {
        return isFallThroughSuccessor((Unit)obj, (Unit)obj1);
    }

    public volatile boolean isStartPoint(Object obj)
    {
        return isStartPoint((Unit)obj);
    }

    public volatile boolean isExitStmt(Object obj)
    {
        return isExitStmt((Unit)obj);
    }

    public volatile boolean isCallStmt(Object obj)
    {
        return isCallStmt((Unit)obj);
    }

    public volatile Collection getReturnSitesOfCallAt(Object obj)
    {
        return getReturnSitesOfCallAt((Unit)obj);
    }

    public volatile Collection getStartPointsOf(Object obj)
    {
        return getStartPointsOf((SootMethod)obj);
    }

    public volatile Set getCallsFromWithin(Object obj)
    {
        return getCallsFromWithin((SootMethod)obj);
    }

    public volatile Collection getCallersOf(Object obj)
    {
        return getCallersOf((SootMethod)obj);
    }

    public volatile Collection getCalleesOfCallAt(Object obj)
    {
        return getCalleesOfCallAt((Unit)obj);
    }

    public volatile List getSuccsOf(Object obj)
    {
        return getSuccsOf((Unit)obj);
    }

    public volatile Object getMethodOf(Object obj)
    {
        return getMethodOf((Unit)obj);
    }

    protected final BiDiInterproceduralCFG _flddelegate;
}
