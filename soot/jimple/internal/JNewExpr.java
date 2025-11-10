// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JNewExpr.java

package soot.jimple.internal;

import java.util.List;
import soot.RefType;
import soot.Unit;
import soot.baf.Baf;
import soot.jimple.ConvertToBaf;
import soot.jimple.JimpleToBafContext;

// Referenced classes of package soot.jimple.internal:
//            AbstractNewExpr

public class JNewExpr extends AbstractNewExpr
    implements ConvertToBaf
{

    public JNewExpr(RefType type)
    {
        this.type = type;
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        Unit u = Baf.v().newNewInst(getBaseType());
        u.addAllTagsOf(context.getCurrentUnit());
        out.add(u);
    }

    public Object clone()
    {
        return new JNewExpr(type);
    }
}
