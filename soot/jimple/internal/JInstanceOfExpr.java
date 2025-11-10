// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JInstanceOfExpr.java

package soot.jimple.internal;

import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;

// Referenced classes of package soot.jimple.internal:
//            AbstractInstanceOfExpr

public class JInstanceOfExpr extends AbstractInstanceOfExpr
    implements ConvertToBaf
{

    public JInstanceOfExpr(Value op, Type checkType)
    {
        super(Jimple.v().newImmediateBox(op), checkType);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)(ConvertToBaf)getOp()).convertToBaf(context, out);
        Unit u = Baf.v().newInstanceOfInst(getCheckType());
        u.addAllTagsOf(context.getCurrentUnit());
        out.add(u);
    }

    public Object clone()
    {
        return new JInstanceOfExpr(Jimple.cloneIfNecessary(getOp()), checkType);
    }
}
