// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DAssignStmt.java

package soot.dava.internal.javaRep;

import soot.*;
import soot.jimple.AssignStmt;
import soot.jimple.internal.AbstractDefinitionStmt;

public class DAssignStmt extends AbstractDefinitionStmt
    implements AssignStmt
{

    public DAssignStmt(ValueBox left, ValueBox right)
    {
        super(left, right);
    }

    public Object clone()
    {
        return new DAssignStmt(leftBox, rightBox);
    }

    public void setLeftOp(Value variable)
    {
        leftBox.setValue(variable);
    }

    public void setRightOp(Value rvalue)
    {
        rightBox.setValue(rvalue);
    }

    public void toString(UnitPrinter up)
    {
        leftBox.toString(up);
        up.literal(" = ");
        rightBox.toString(up);
    }

    public String toString()
    {
        return (new StringBuilder()).append(leftBox.getValue().toString()).append(" = ").append(rightBox.getValue().toString()).toString();
    }
}
