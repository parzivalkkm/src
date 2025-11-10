// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DShortcutAssignStmt.java

package soot.dava.internal.javaRep;

import soot.*;

// Referenced classes of package soot.dava.internal.javaRep:
//            DAssignStmt

public class DShortcutAssignStmt extends DAssignStmt
{

    public DShortcutAssignStmt(DAssignStmt assignStmt, Type type)
    {
        super(assignStmt.getLeftOpBox(), assignStmt.getRightOpBox());
        this.type = type;
    }

    public void toString(UnitPrinter up)
    {
        up.type(type);
        up.literal(" ");
        super.toString(up);
    }

    public String toString()
    {
        return (new StringBuilder()).append(type.toString()).append(" ").append(leftBox.getValue().toString()).append(" = ").append(rightBox.getValue().toString()).toString();
    }

    Type type;
}
