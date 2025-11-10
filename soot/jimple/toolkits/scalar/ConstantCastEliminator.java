// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantCastEliminator.java

package soot.jimple.toolkits.scalar;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.*;

public class ConstantCastEliminator extends BodyTransformer
{

    public ConstantCastEliminator(soot.Singletons.Global g)
    {
    }

    public static ConstantCastEliminator v()
    {
        return G.v().soot_jimple_toolkits_scalar_ConstantCastEliminator();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Iterator iterator = b.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt assign = (AssignStmt)u;
                Value rightOp = assign.getRightOp();
                if(rightOp instanceof CastExpr)
                {
                    CastExpr ce = (CastExpr)rightOp;
                    Value castOp = ce.getOp();
                    if(castOp instanceof IntConstant)
                    {
                        Type castType = ce.getType();
                        if(castType instanceof FloatType)
                            assign.setRightOp(FloatConstant.v(((IntConstant)castOp).value));
                        else
                        if(castType instanceof DoubleType)
                            assign.setRightOp(DoubleConstant.v(((IntConstant)castOp).value));
                    }
                }
            }
        } while(true);
    }
}
