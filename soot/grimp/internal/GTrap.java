// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GTrap.java

package soot.grimp.internal;

import soot.*;
import soot.grimp.Grimp;

public class GTrap extends AbstractTrap
{

    public GTrap(SootClass exception, Unit beginStmt, Unit endStmt, Unit handlerStmt)
    {
        super(exception, Grimp.v().newStmtBox(beginStmt), Grimp.v().newStmtBox(endStmt), Grimp.v().newStmtBox(handlerStmt));
    }

    public Object clone()
    {
        return new GTrap(exception, getBeginUnit(), getEndUnit(), getHandlerUnit());
    }
}
