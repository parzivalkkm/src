// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DIdentityStmt.java

package soot.dava.internal.javaRep;

import soot.*;
import soot.grimp.internal.GIdentityStmt;

public class DIdentityStmt extends GIdentityStmt
{

    public DIdentityStmt(Value local, Value identityValue)
    {
        super(local, identityValue);
    }

    public void toString(UnitPrinter up)
    {
        getLeftOpBox().toString(up);
        up.literal(" := ");
        getRightOpBox().toString(up);
    }

    public String toString()
    {
        return (new StringBuilder()).append(getLeftOpBox().getValue().toString()).append(" = ").append(getRightOpBox().getValue().toString()).toString();
    }
}
