// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullGapManager.java

package soot.jimple.infoflow.methodSummary.generator.gaps;

import java.util.Collection;
import java.util.Set;
import soot.Local;
import soot.jimple.Stmt;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.methodSummary.data.summary.GapDefinition;
import soot.jimple.infoflow.methodSummary.data.summary.MethodSummaries;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;

// Referenced classes of package soot.jimple.infoflow.methodSummary.generator.gaps:
//            IGapManager

public class NullGapManager
    implements IGapManager
{

    public NullGapManager()
    {
    }

    public GapDefinition getOrCreateGapForCall(MethodSummaries flows, Stmt gapCall)
    {
        return null;
    }

    public GapDefinition getGapForCall(Stmt gapCall)
    {
        return null;
    }

    public boolean isLocalReferencedInGap(Local local)
    {
        return false;
    }

    public Set getGapDefinitionsForLocalUse(Local local)
    {
        return null;
    }

    public Set getGapDefinitionsForLocalDef(Local local)
    {
        return null;
    }

    public boolean needsGapConstruction(Stmt stmt, Abstraction abs, IInfoflowCFG icfg)
    {
        return false;
    }

    public Collection getAllGapStmts()
    {
        return null;
    }
}
