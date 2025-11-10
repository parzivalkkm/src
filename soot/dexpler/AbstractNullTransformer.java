// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNullTransformer.java

package soot.dexpler;

import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.dexpler:
//            DexTransformer

public abstract class AbstractNullTransformer extends DexTransformer
{

    public AbstractNullTransformer()
    {
    }

    protected boolean isZeroComparison(ConditionExpr expr)
    {
        return ((expr instanceof EqExpr) || (expr instanceof NeExpr)) && ((expr.getOp2() instanceof IntConstant) && ((IntConstant)expr.getOp2()).value == 0 || (expr.getOp2() instanceof LongConstant) && ((LongConstant)expr.getOp2()).value == 0L);
    }

    protected void replaceWithNull(Unit u)
    {
        if(u instanceof IfStmt)
        {
            ConditionExpr expr = (ConditionExpr)((IfStmt)u).getCondition();
            if(isZeroComparison(expr))
                expr.setOp2(NullConstant.v());
        } else
        if(u instanceof AssignStmt)
        {
            AssignStmt s = (AssignStmt)u;
            Value v = s.getRightOp();
            if(((v instanceof IntConstant) && ((IntConstant)v).value == 0 || (v instanceof LongConstant) && ((LongConstant)v).value == 0L) && (!(s.getLeftOp() instanceof InstanceFieldRef) || (((InstanceFieldRef)s.getLeftOp()).getFieldRef().type() instanceof RefLikeType)))
                s.setRightOp(NullConstant.v());
        }
    }

    protected static boolean isObject(Type t)
    {
        return t instanceof RefLikeType;
    }
}
