// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexNullInstanceofTransformer.java

package soot.dexpler;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.*;

public class DexNullInstanceofTransformer extends BodyTransformer
{

    public DexNullInstanceofTransformer()
    {
    }

    public static DexNullInstanceofTransformer v()
    {
        return new DexNullInstanceofTransformer();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Iterator unitIt = b.getUnits().snapshotIterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Unit u = (Unit)unitIt.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt assignStmt = (AssignStmt)u;
                if(assignStmt.getRightOp() instanceof InstanceOfExpr)
                {
                    InstanceOfExpr iof = (InstanceOfExpr)assignStmt.getRightOp();
                    if(iof.getOp() == NullConstant.v())
                        assignStmt.setRightOp(IntConstant.v(0));
                    if((iof.getOp() instanceof IntConstant) && ((IntConstant)iof.getOp()).value == 0)
                        assignStmt.setRightOp(IntConstant.v(0));
                }
            }
        } while(true);
    }
}
