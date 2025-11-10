// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConditionFlipper.java

package soot.dava.toolkits.base.misc;

import soot.grimp.internal.*;
import soot.jimple.*;

public class ConditionFlipper
{

    public ConditionFlipper()
    {
    }

    public static ConditionExpr flip(ConditionExpr ce)
    {
        if(ce instanceof EqExpr)
            return new GNeExpr(ce.getOp1(), ce.getOp2());
        if(ce instanceof NeExpr)
            return new GEqExpr(ce.getOp1(), ce.getOp2());
        if(ce instanceof GtExpr)
            return new GLeExpr(ce.getOp1(), ce.getOp2());
        if(ce instanceof LtExpr)
            return new GGeExpr(ce.getOp1(), ce.getOp2());
        if(ce instanceof GeExpr)
            return new GLtExpr(ce.getOp1(), ce.getOp2());
        if(ce instanceof LeExpr)
            return new GGtExpr(ce.getOp1(), ce.getOp2());
        else
            return null;
    }
}
