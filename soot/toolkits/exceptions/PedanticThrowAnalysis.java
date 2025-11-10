// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PedanticThrowAnalysis.java

package soot.toolkits.exceptions;

import soot.*;
import soot.baf.ThrowInst;
import soot.jimple.ThrowStmt;

// Referenced classes of package soot.toolkits.exceptions:
//            AbstractThrowAnalysis, ThrowableSet

public class PedanticThrowAnalysis extends AbstractThrowAnalysis
{

    public PedanticThrowAnalysis(soot.Singletons.Global g)
    {
    }

    public static PedanticThrowAnalysis v()
    {
        return G.v().soot_toolkits_exceptions_PedanticThrowAnalysis();
    }

    public ThrowableSet mightThrow(Unit u)
    {
        return ThrowableSet.Manager.v().ALL_THROWABLES;
    }

    public ThrowableSet mightThrowImplicitly(ThrowInst t)
    {
        return ThrowableSet.Manager.v().ALL_THROWABLES;
    }

    public ThrowableSet mightThrowImplicitly(ThrowStmt t)
    {
        return ThrowableSet.Manager.v().ALL_THROWABLES;
    }
}
