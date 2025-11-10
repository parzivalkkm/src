// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityOperationEliminator.java

package soot.jimple.toolkits.scalar;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

public class IdentityOperationEliminator extends BodyTransformer
{

    public IdentityOperationEliminator(soot.Singletons.Global g)
    {
    }

    public static IdentityOperationEliminator v()
    {
        return G.v().soot_jimple_toolkits_scalar_IdentityOperationEliminator();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Chain units = b.getUnits();
        Iterator unitIt = units.iterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Unit u = (Unit)unitIt.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt assignStmt = (AssignStmt)u;
                Value rightOp = assignStmt.getRightOp();
                if(rightOp instanceof AddExpr)
                {
                    BinopExpr aer = (BinopExpr)rightOp;
                    if(isConstZero(aer.getOp1()))
                        assignStmt.setRightOp(aer.getOp2());
                    else
                    if(isConstZero(aer.getOp2()))
                        assignStmt.setRightOp(aer.getOp1());
                } else
                if(rightOp instanceof SubExpr)
                {
                    BinopExpr aer = (BinopExpr)rightOp;
                    if(isConstZero(aer.getOp2()))
                        assignStmt.setRightOp(aer.getOp1());
                } else
                if(rightOp instanceof MulExpr)
                {
                    BinopExpr aer = (BinopExpr)rightOp;
                    if(isConstZero(aer.getOp1()))
                        assignStmt.setRightOp(getZeroConst(assignStmt.getLeftOp().getType()));
                    else
                    if(isConstZero(aer.getOp2()))
                        assignStmt.setRightOp(getZeroConst(assignStmt.getLeftOp().getType()));
                } else
                if(rightOp instanceof OrExpr)
                {
                    OrExpr orExpr = (OrExpr)rightOp;
                    if(isConstZero(orExpr.getOp1()))
                        assignStmt.setRightOp(orExpr.getOp2());
                    else
                    if(isConstZero(orExpr.getOp2()))
                        assignStmt.setRightOp(orExpr.getOp1());
                }
            }
        } while(true);
        unitIt = units.iterator();
        do
        {
            if(!unitIt.hasNext())
                break;
            Unit u = (Unit)unitIt.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt assignStmt = (AssignStmt)u;
                if(assignStmt.getLeftOp() == assignStmt.getRightOp())
                    unitIt.remove();
            }
        } while(true);
    }

    private static Value getZeroConst(Type type)
    {
        if(type instanceof IntType)
            return IntConstant.v(0);
        if(type instanceof LongType)
            return LongConstant.v(0L);
        if(type instanceof FloatType)
            return FloatConstant.v(0.0F);
        if(type instanceof DoubleType)
            return DoubleConstant.v(0.0D);
        else
            throw new RuntimeException("Unsupported numeric type");
    }

    private static boolean isConstZero(Value op)
    {
        return (op instanceof IntConstant) && ((IntConstant)op).value == 0;
    }
}
