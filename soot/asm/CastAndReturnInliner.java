// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CastAndReturnInliner.java

package soot.asm;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

public class CastAndReturnInliner extends BodyTransformer
{

    public CastAndReturnInliner()
    {
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        UnitPatchingChain units = body.getUnits();
        Iterator it = units.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            if(!(u instanceof GotoStmt))
                continue;
            GotoStmt gtStmt = (GotoStmt)u;
            if(!(gtStmt.getTarget() instanceof AssignStmt))
                continue;
            AssignStmt assign = (AssignStmt)gtStmt.getTarget();
            if(!(assign.getRightOp() instanceof CastExpr))
                continue;
            CastExpr ce = (CastExpr)assign.getRightOp();
            Unit nextStmt = units.getSuccOf(assign);
            if(!(nextStmt instanceof ReturnStmt))
                continue;
            ReturnStmt retStmt = (ReturnStmt)nextStmt;
            if(retStmt.getOp() != assign.getLeftOp())
                continue;
            ReturnStmt newStmt = (ReturnStmt)retStmt.clone();
            Local a = (Local)ce.getOp();
            for(Iterator iterator = body.getTraps().iterator(); iterator.hasNext();)
            {
                Trap t = (Trap)iterator.next();
                Iterator iterator1 = t.getUnitBoxes().iterator();
                while(iterator1.hasNext()) 
                {
                    UnitBox ubox = (UnitBox)iterator1.next();
                    if(ubox.getUnit() == gtStmt)
                        ubox.setUnit(newStmt);
                }
            }

            Jimple j = Jimple.v();
            Local n = j.newLocal((new StringBuilder()).append(a.getName()).append("_ret").toString(), ce.getCastType());
            body.getLocals().add(n);
            newStmt.setOp(n);
            for(List boxesRefGtStmt = gtStmt.getBoxesPointingToThis(); !boxesRefGtStmt.isEmpty(); ((UnitBox)boxesRefGtStmt.get(0)).setUnit(newStmt));
            units.swapWith(gtStmt, newStmt);
            ce = (CastExpr)ce.clone();
            units.insertBefore(j.newAssignStmt(n, ce), newStmt);
        } while(true);
    }
}
