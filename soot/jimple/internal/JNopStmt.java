// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JNopStmt.java

package soot.jimple.internal;

import java.util.List;
import soot.Unit;
import soot.UnitPrinter;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractStmt

public class JNopStmt extends AbstractStmt
    implements NopStmt
{

    public JNopStmt()
    {
    }

    public Object clone()
    {
        return new JNopStmt();
    }

    public String toString()
    {
        return "nop";
    }

    public void toString(UnitPrinter up)
    {
        up.literal("nop");
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseNopStmt(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        Unit u = Baf.v().newNopInst();
        u.addAllTagsOf(this);
        out.add(u);
    }

    public boolean fallsThrough()
    {
        return true;
    }

    public boolean branches()
    {
        return false;
    }
}
