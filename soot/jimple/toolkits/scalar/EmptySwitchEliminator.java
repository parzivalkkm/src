// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptySwitchEliminator.java

package soot.jimple.toolkits.scalar;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.jimple.Jimple;
import soot.jimple.LookupSwitchStmt;
import soot.util.Chain;

public class EmptySwitchEliminator extends BodyTransformer
{

    public EmptySwitchEliminator(soot.Singletons.Global g)
    {
    }

    public static EmptySwitchEliminator v()
    {
        return G.v().soot_jimple_toolkits_scalar_EmptySwitchEliminator();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        Chain units = b.getUnits();
        Iterator it = units.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            if(u instanceof LookupSwitchStmt)
            {
                LookupSwitchStmt sw = (LookupSwitchStmt)u;
                if(sw.getTargetCount() == 0)
                {
                    Unit defaultTarget = sw.getDefaultTarget();
                    if(defaultTarget != null)
                        units.swapWith(sw, Jimple.v().newGotoStmt(defaultTarget));
                }
            }
        } while(true);
    }
}
