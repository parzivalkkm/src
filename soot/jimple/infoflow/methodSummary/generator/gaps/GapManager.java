// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GapManager.java

package soot.jimple.infoflow.methodSummary.generator.gaps;

import java.util.*;
import soot.SootMethod;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.infoflow.methodSummary.data.summary.GapDefinition;
import soot.jimple.infoflow.methodSummary.data.summary.MethodSummaries;

// Referenced classes of package soot.jimple.infoflow.methodSummary.generator.gaps:
//            AbstractGapManager

public class GapManager extends AbstractGapManager
{

    public GapManager()
    {
        lastGapID = 0;
    }

    public synchronized GapDefinition getOrCreateGapForCall(MethodSummaries flows, Stmt gapCall)
    {
        GapDefinition gd = (GapDefinition)gaps.get(gapCall);
        if(gd == null)
        {
            gd = flows.getOrCreateGap(lastGapID++, gapCall.getInvokeExpr().getMethod().getSignature());
            gaps.put(gapCall, gd);
        }
        return gd;
    }

    public GapDefinition getGapForCall(Stmt gapCall)
    {
        return (GapDefinition)gaps.get(gapCall);
    }

    public Collection getAllGapStmts()
    {
        return gaps.keySet();
    }

    private final Map gaps = new HashMap();
    private int lastGapID;
}
