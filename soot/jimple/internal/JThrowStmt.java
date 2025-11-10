// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JThrowStmt.java

package soot.jimple.internal;

import java.util.List;
import soot.*;
import soot.baf.Baf;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractOpStmt

public class JThrowStmt extends AbstractOpStmt
    implements ThrowStmt
{

    public JThrowStmt(Value op)
    {
        this(Jimple.v().newImmediateBox(op));
    }

    protected JThrowStmt(ValueBox opBox)
    {
        super(opBox);
    }

    public Object clone()
    {
        return new JThrowStmt(Jimple.cloneIfNecessary(getOp()));
    }

    public String toString()
    {
        return (new StringBuilder()).append("throw ").append(opBox.getValue().toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("throw ");
        opBox.toString(up);
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseThrowStmt(this);
    }

    public void convertToBaf(JimpleToBafContext context, List out)
    {
        ((ConvertToBaf)getOp()).convertToBaf(context, out);
        Unit u = Baf.v().newThrowInst();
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
