// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedMethodTransformer.java

package soot.toDex;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.graph.UnitGraph;

public class SynchronizedMethodTransformer extends BodyTransformer
{

    public SynchronizedMethodTransformer(soot.Singletons.Global g)
    {
    }

    public static SynchronizedMethodTransformer v()
    {
        return G.v().soot_toDex_SynchronizedMethodTransformer();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(!b.getMethod().isSynchronized() || b.getMethod().isStatic())
            return;
        Iterator it = b.getUnits().snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit u = (Unit)it.next();
            if(u instanceof IdentityStmt)
                continue;
            if(!(u instanceof EnterMonitorStmt))
            {
                b.getUnits().insertBeforeNoRedirect(Jimple.v().newEnterMonitorStmt(b.getThisLocal()), u);
                UnitGraph graph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
                Unit tail;
                for(Iterator iterator = graph.getTails().iterator(); iterator.hasNext(); b.getUnits().insertBefore(Jimple.v().newExitMonitorStmt(b.getThisLocal()), tail))
                    tail = (Unit)iterator.next();

            }
            break;
        } while(true);
    }
}
