// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodInliner.java

package soot.jimple.toolkits.thread.mhp;

import java.util.ArrayList;
import java.util.Iterator;
import soot.jimple.toolkits.thread.mhp.stmt.JPegStmt;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            PegGraph

public class MethodInliner
{

    MethodInliner()
    {
    }

    public static void inline(ArrayList sites)
    {
        JPegStmt stmt;
        Chain chain;
        PegGraph p1;
        PegGraph p2;
        for(Iterator it = sites.iterator(); it.hasNext(); inline(stmt, chain, p1, p2))
        {
            ArrayList element = (ArrayList)it.next();
            stmt = (JPegStmt)element.get(0);
            chain = (Chain)element.get(1);
            p1 = (PegGraph)element.get(2);
            p2 = (PegGraph)element.get(3);
        }

    }

    private static void inline(JPegStmt invokeStmt, Chain chain, PegGraph container, PegGraph inlinee)
    {
        if(!container.addPeg(inlinee, chain))
        {
            throw new RuntimeException((new StringBuilder()).append("heads >1 stm: ").append(invokeStmt).toString());
        } else
        {
            container.buildSuccsForInlining(invokeStmt, chain, inlinee);
            container.buildMaps(inlinee);
            container.buildPreds();
            return;
        }
    }
}
