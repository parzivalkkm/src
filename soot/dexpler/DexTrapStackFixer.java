// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexTrapStackFixer.java

package soot.dexpler;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

public class DexTrapStackFixer extends BodyTransformer
{

    public DexTrapStackFixer()
    {
    }

    public static DexTrapStackFixer v()
    {
        return new DexTrapStackFixer();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Iterator iterator = b.getTraps().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap t = (Trap)iterator.next();
            if(!isCaughtExceptionRef(t.getHandlerUnit()))
            {
                soot.Local l = Scene.v().createLocalGenerator(b).generateLocal(t.getException().getType());
                soot.jimple.Stmt caughtStmt = Jimple.v().newIdentityStmt(l, Jimple.v().newCaughtExceptionRef());
                b.getUnits().add(caughtStmt);
                b.getUnits().add(Jimple.v().newGotoStmt(t.getHandlerUnit()));
                t.setHandlerUnit(caughtStmt);
            }
        } while(true);
    }

    private boolean isCaughtExceptionRef(Unit handlerUnit)
    {
        if(!(handlerUnit instanceof IdentityStmt))
        {
            return false;
        } else
        {
            IdentityStmt stmt = (IdentityStmt)handlerUnit;
            return stmt.getRightOp() instanceof CaughtExceptionRef;
        }
    }
}
