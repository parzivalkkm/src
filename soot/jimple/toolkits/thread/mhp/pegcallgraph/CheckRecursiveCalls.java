// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckRecursiveCalls.java

package soot.jimple.toolkits.thread.mhp.pegcallgraph;

import java.io.PrintStream;
import java.util.*;
import soot.jimple.toolkits.thread.mhp.SCC;

// Referenced classes of package soot.jimple.toolkits.thread.mhp.pegcallgraph:
//            PegCallGraph

public class CheckRecursiveCalls
{

    public CheckRecursiveCalls(PegCallGraph pcg, Set methodNeedExtent)
    {
        newSccList = null;
        Iterator it = pcg.iterator();
        SCC scc = new SCC(it, pcg);
        List sccList = scc.getSccList();
        newSccList = updateScc(sccList, pcg);
        check(newSccList, methodNeedExtent);
    }

    private List updateScc(List sccList, PegCallGraph pcg)
    {
        List newList = new ArrayList();
        Iterator listIt = sccList.iterator();
        do
        {
            if(!listIt.hasNext())
                break;
            List s = (List)listIt.next();
            if(s.size() == 1)
            {
                Object o = s.get(0);
                if(pcg.getSuccsOf(o).contains(o) || pcg.getPredsOf(o).contains(o))
                    newList.add(s);
            } else
            {
                newList.add(s);
            }
        } while(true);
        return newList;
    }

    private void check(List sccList, Set methodNeedExtent)
    {
        Iterator listIt = sccList.iterator();
        Object o;
label0:
        do
            if(listIt.hasNext())
            {
                List s = (List)listIt.next();
                if(s.size() <= 0)
                    continue;
                Iterator it = s.iterator();
                do
                {
                    if(!it.hasNext())
                        continue label0;
                    o = it.next();
                } while(!methodNeedExtent.contains(o));
                break;
            } else
            {
                return;
            }
        while(true);
        System.err.println("Fail to compute MHP because interested method call relate to recursive calls!");
        System.err.println((new StringBuilder()).append("interested method: ").append(o).toString());
        throw new RuntimeException("Fail to compute MHP because interested method call relate to recursive calls!");
    }

    List newSccList;
}
