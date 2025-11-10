// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractJimpleIntLongBinopExpr.java

package soot.jimple.internal;

import java.util.List;
import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.jimple.internal:
//            AbstractIntLongBinopExpr

public abstract class AbstractJimpleIntLongBinopExpr extends AbstractIntLongBinopExpr
    implements ConvertToBaf
{

    protected AbstractJimpleIntLongBinopExpr(Value op1, Value op2)
    {
        super(Jimple.v().newArgBox(op1), Jimple.v().newArgBox(op2));
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)getOp1()).convertToBaf(context, out);
        ((ConvertToBaf)getOp2()).convertToBaf(context, out);
        Unit u = makeBafInst(getOp1().getType());
        out.add(u);
        u.addAllTagsOf(context.getCurrentUnit());
    }

    protected abstract Unit makeBafInst(Type type);
}
