// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityCastEliminator.java

package soot.jimple.toolkits.scalar;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.AssignStmt;
import soot.jimple.CastExpr;

public class IdentityCastEliminator extends BodyTransformer
{

    public IdentityCastEliminator(soot.Singletons.Global g)
    {
    }

    public static IdentityCastEliminator v()
    {
        return G.v().soot_jimple_toolkits_scalar_IdentityCastEliminator();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Iterator unitIt = b.getUnits().iterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Unit curUnit = (Unit)unitIt.next();
            if(curUnit instanceof AssignStmt)
            {
                AssignStmt assignStmt = (AssignStmt)curUnit;
                Value leftOp = assignStmt.getLeftOp();
                Value rightOp = assignStmt.getRightOp();
                if((leftOp instanceof Local) && (rightOp instanceof CastExpr))
                {
                    CastExpr ce = (CastExpr)rightOp;
                    Value castOp = ce.getOp();
                    if(castOp.getType() == ce.getCastType())
                        if(leftOp == castOp)
                            unitIt.remove();
                        else
                            assignStmt.setRightOp(castOp);
                }
            }
        } while(true);
    }
}
