// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JRetStmt.java

package soot.jimple.internal;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple.internal:
//            AbstractStmt

public class JRetStmt extends AbstractStmt
    implements RetStmt
{

    public JRetStmt(Value stmtAddress)
    {
        this(Jimple.v().newLocalBox(stmtAddress));
    }

    protected JRetStmt(ValueBox stmtAddressBox)
    {
        this.stmtAddressBox = stmtAddressBox;
    }

    public Object clone()
    {
        return new JRetStmt(Jimple.cloneIfNecessary(getStmtAddress()));
    }

    public String toString()
    {
        return (new StringBuilder()).append("ret ").append(stmtAddressBox.getValue().toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("ret ");
        stmtAddressBox.toString(up);
    }

    public Value getStmtAddress()
    {
        return stmtAddressBox.getValue();
    }

    public ValueBox getStmtAddressBox()
    {
        return stmtAddressBox;
    }

    public void setStmtAddress(Value stmtAddress)
    {
        stmtAddressBox.setValue(stmtAddress);
    }

    public List getUseBoxes()
    {
        List useBoxes = new ArrayList(stmtAddressBox.getValue().getUseBoxes());
        useBoxes.add(stmtAddressBox);
        return useBoxes;
    }

    public void apply(Switch sw)
    {
        ((StmtSwitch)sw).caseRetStmt(this);
    }

    public boolean fallsThrough()
    {
        return true;
    }

    public boolean branches()
    {
        return false;
    }

    protected final ValueBox stmtAddressBox;
}
