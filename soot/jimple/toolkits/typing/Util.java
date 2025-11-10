// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package soot.jimple.toolkits.typing;

import soot.Body;
import soot.Unit;
import soot.jimple.IdentityStmt;
import soot.jimple.Stmt;
import soot.util.Chain;

public class Util
{

    public static Unit findLastIdentityUnit(Body b, Stmt s)
    {
        Chain units = b.getUnits();
        Unit u2 = s;
        for(Unit u1 = u2; u1 instanceof IdentityStmt; u1 = (Unit)units.getSuccOf(u1))
            u2 = u1;

        return u2;
    }

    public static Unit findFirstNonIdentityUnit(Body b, Stmt s)
    {
        Chain units = b.getUnits();
        Unit u1;
        for(u1 = s; u1 instanceof IdentityStmt; u1 = (Unit)units.getSuccOf(u1));
        return u1;
    }

    private Util()
    {
    }
}
