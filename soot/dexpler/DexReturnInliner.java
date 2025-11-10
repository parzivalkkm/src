// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexReturnInliner.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

// Referenced classes of package soot.dexpler:
//            DexTransformer

public class DexReturnInliner extends DexTransformer
{

    public DexReturnInliner()
    {
    }

    public static DexReturnInliner v()
    {
        return new DexReturnInliner();
    }

    private boolean isInstanceofReturn(Unit u)
    {
        return (u instanceof ReturnStmt) || (u instanceof ReturnVoidStmt);
    }

    private boolean isInstanceofFlowChange(Unit u)
    {
        return (u instanceof GotoStmt) || isInstanceofReturn(u);
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        Set duplicateIfTargets = getFallThroughReturns(body);
        Iterator it = body.getUnits().snapshotIterator();
        boolean mayBeMore = false;
        Unit last = null;
        do
        {
            mayBeMore = false;
            Unit u;
            for(; it.hasNext(); last = u)
            {
                u = (Unit)it.next();
                if(u instanceof GotoStmt)
                {
                    GotoStmt gtStmt = (GotoStmt)u;
                    if(!isInstanceofReturn(gtStmt.getTarget()))
                        continue;
                    Stmt stmt = (Stmt)gtStmt.getTarget().clone();
                    for(Iterator iterator = body.getTraps().iterator(); iterator.hasNext();)
                    {
                        Trap t = (Trap)iterator.next();
                        Iterator iterator1 = t.getUnitBoxes().iterator();
                        while(iterator1.hasNext()) 
                        {
                            UnitBox ubox = (UnitBox)iterator1.next();
                            if(ubox.getUnit() == u)
                                ubox.setUnit(stmt);
                        }
                    }

                    for(; !u.getBoxesPointingToThis().isEmpty(); ((UnitBox)u.getBoxesPointingToThis().get(0)).setUnit(stmt));
                    stmt.addAllTagsOf(u);
                    body.getUnits().swapWith(u, stmt);
                    mayBeMore = true;
                    continue;
                }
                if(u instanceof IfStmt)
                {
                    IfStmt ifstmt = (IfStmt)u;
                    Unit t = ifstmt.getTarget();
                    if(!isInstanceofReturn(t))
                        continue;
                    if(duplicateIfTargets == null)
                        duplicateIfTargets = new HashSet();
                    if(!duplicateIfTargets.add(t))
                    {
                        Unit newTarget = (Unit)t.clone();
                        body.getUnits().addLast(newTarget);
                        ifstmt.setTarget(newTarget);
                    }
                    continue;
                }
                if(isInstanceofReturn(u) && last != null)
                {
                    u.removeAllTags();
                    u.addAllTagsOf(last);
                }
            }

        } while(mayBeMore);
    }

    private Set getFallThroughReturns(Body body)
    {
        Set fallThroughReturns = null;
        Unit lastUnit = null;
        Unit u;
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext(); lastUnit = u)
        {
            u = (Unit)iterator.next();
            if(lastUnit == null || !isInstanceofReturn(u) || isInstanceofFlowChange(lastUnit))
                continue;
            if(fallThroughReturns == null)
                fallThroughReturns = new HashSet();
            fallThroughReturns.add(u);
        }

        return fallThroughReturns;
    }
}
