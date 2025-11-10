// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JReturnVoidStmt.java

package soot.jimple.internal;

import java.util.List;
import soot.Unit;
import soot.UnitPrinter;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractStmt

public class JReturnVoidStmt extends AbstractStmt
    implements ReturnVoidStmt
{

    public JReturnVoidStmt()
    {
    }

    public Object clone()
    {
        return new JReturnVoidStmt();
    }

    public String toString()
    {
        return "return";
    }

    public void toString(UnitPrinter up)
    {
        up.literal("return");
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseReturnVoidStmt(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        Unit u = Baf.v().newReturnVoidInst();
        u.addAllTagsOf(this);
        out.add(u);
    }

    public boolean fallsThrough()
    {
        return false;
    }

    public boolean branches()
    {
        return false;
    }
}
