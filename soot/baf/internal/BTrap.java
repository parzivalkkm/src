// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BTrap.java

package soot.baf.internal;

import soot.*;
import soot.baf.Baf;

public class BTrap extends AbstractTrap
{

    public BTrap(SootClass exception, Unit beginStmt, Unit endStmt, Unit handlerStmt)
    {
        super(exception, Baf.v().newInstBox(beginStmt), Baf.v().newInstBox(endStmt), Baf.v().newInstBox(handlerStmt));
    }

    public Object clone()
    {
        return new BTrap(exception, getBeginUnit(), getEndUnit(), getHandlerUnit());
    }
}
