// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JBreakpointStmt.java

package soot.jimple.internal;

import soot.UnitPrinter;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractStmt

public class JBreakpointStmt extends AbstractStmt
    implements BreakpointStmt
{

    public JBreakpointStmt()
    {
    }

    public String toString()
    {
        return "breakpoint";
    }

    public void toString(UnitPrinter up)
    {
        up.literal("breakpoint");
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseBreakpointStmt(this);
    }

    public Object clone()
    {
        return new JBreakpointStmt();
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
