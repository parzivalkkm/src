// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JLengthExpr.java

package soot.jimple.internal;

import java.util.List;
import soot.Unit;
import soot.Value;
import soot.baf.Baf;
import soot.jimple.*;

// Referenced classes of package soot.jimple.internal:
//            AbstractLengthExpr

public class JLengthExpr extends AbstractLengthExpr
    implements ConvertToBaf
{

    public JLengthExpr(Value op)
    {
        super(Jimple.v().newImmediateBox(op));
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)(ConvertToBaf)getOp()).convertToBaf(context, out);
        Unit u = Baf.v().newArrayLengthInst();
        u.addAllTagsOf(context.getCurrentUnit());
        out.add(u);
    }

    public Object clone()
    {
        return new JLengthExpr(Jimple.cloneIfNecessary(getOp()));
    }
}
