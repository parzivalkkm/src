// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JEnterMonitorStmt.java

package soot.jimple.internal;

import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractOpStmt

public class JEnterMonitorStmt extends AbstractOpStmt
    implements EnterMonitorStmt
{

    public JEnterMonitorStmt(Value op)
    {
        this(Jimple.v().newImmediateBox(op));
    }

    protected JEnterMonitorStmt(ValueBox opBox)
    {
        super(opBox);
    }

    public Object clone()
    {
        return new JEnterMonitorStmt(Jimple.cloneIfNecessary(getOp()));
    }

    public String toString()
    {
        return (new StringBuilder()).append("entermonitor ").append(opBox.getValue().toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("entermonitor ");
        opBox.toString(up);
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseEnterMonitorStmt(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)(ConvertToBaf)getOp()).convertToBaf(context, out);
        Unit u = Baf.v().newEnterMonitorInst();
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
