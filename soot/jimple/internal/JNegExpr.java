// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JNegExpr.java

package soot.jimple.internal;

import java.util.List;
import soot.Unit;
import soot.Value;
import soot.baf.Baf;
import soot.jimple.*;

// Referenced classes of package soot.jimple.internal:
//            AbstractNegExpr

public class JNegExpr extends AbstractNegExpr
    implements ConvertToBaf
{

    public JNegExpr(Value op)
    {
        super(Jimple.v().newImmediateBox(op));
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)(ConvertToBaf)getOp()).convertToBaf(context, out);
        Unit u = Baf.v().newNegInst(getType());
        u.addAllTagsOf(context.getCurrentUnit());
        out.add(u);
    }

    public Object clone()
    {
        return new JNegExpr(Jimple.cloneIfNecessary(getOp()));
    }
}
