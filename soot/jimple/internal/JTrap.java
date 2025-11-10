// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JTrap.java

package soot.jimple.internal;

import soot.*;
import soot.jimple.Jimple;

public class JTrap extends AbstractTrap
{

    public JTrap(SootClass exception, Unit beginStmt, Unit endStmt, Unit handlerStmt)
    {
        super(exception, Jimple.v().newStmtBox(beginStmt), Jimple.v().newStmtBox(endStmt), Jimple.v().newStmtBox(handlerStmt));
    }

    public JTrap(SootClass exception, UnitBox beginStmt, UnitBox endStmt, UnitBox handlerStmt)
    {
        super(exception, beginStmt, endStmt, handlerStmt);
    }

    public Object clone()
    {
        return new JTrap(exception, getBeginUnit(), getEndUnit(), getHandlerUnit());
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("Trap :");
        buf.append("\nbegin  : ").append(getBeginUnit());
        buf.append("\nend    : ").append(getEndUnit());
        buf.append("\nhandler: ").append(getHandlerUnit());
        return buf.toString();
    }
}
