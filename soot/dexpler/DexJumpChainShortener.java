// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexJumpChainShortener.java

package soot.dexpler;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.GotoStmt;
import soot.jimple.IfStmt;

public class DexJumpChainShortener extends BodyTransformer
{

    public DexJumpChainShortener()
    {
    }

    public static DexJumpChainShortener v()
    {
        return new DexJumpChainShortener();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
label0:
        do
        {
            Unit u;
            IfStmt stmt;
label1:
            do
            {
                for(Iterator unitIt = b.getUnits().snapshotIterator(); unitIt.hasNext();)
                {
                    u = (Unit)unitIt.next();
                    if(!(u instanceof GotoStmt))
                        continue label1;
                    stmt = (GotoStmt)u;
                    while(stmt.getTarget() instanceof GotoStmt) 
                    {
                        GotoStmt nextTarget = (GotoStmt)stmt.getTarget();
                        stmt.setTarget(nextTarget.getTarget());
                    }
                }

                break label0;
            } while(!(u instanceof IfStmt));
            stmt = (IfStmt)u;
            while(stmt.getTarget() instanceof GotoStmt) 
            {
                GotoStmt nextTarget = (GotoStmt)stmt.getTarget();
                stmt.setTarget(nextTarget.getTarget());
            }
        } while(true);
    }
}
