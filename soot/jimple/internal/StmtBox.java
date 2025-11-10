// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StmtBox.java

package soot.jimple.internal;

import soot.AbstractUnitBox;
import soot.Unit;
import soot.jimple.Stmt;

public class StmtBox extends AbstractUnitBox
{

    public StmtBox(Stmt s)
    {
        setUnit(s);
    }

    public boolean canContainUnit(Unit u)
    {
        return u == null || (u instanceof Stmt);
    }
}
