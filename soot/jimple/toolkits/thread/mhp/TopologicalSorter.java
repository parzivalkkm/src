// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TopologicalSorter.java

package soot.jimple.toolkits.thread.mhp;

import java.util.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.thread.mhp:
//            PegGraph

public class TopologicalSorter
{

    public TopologicalSorter(Chain chain, PegGraph pg)
    {
        sorter = new LinkedList();
        visited = new ArrayList();
        this.chain = chain;
        this.pg = pg;
        go();
    }

    private void go()
    {
        Object node;
        for(Iterator it = chain.iterator(); it.hasNext(); dfsVisit(node))
            node = it.next();

    }

    private void dfsVisit(Object m)
    {
        if(visited.contains(m))
            return;
        visited.add(m);
        Object target;
        for(Iterator targetsIt = pg.getSuccsOf(m).iterator(); targetsIt.hasNext(); dfsVisit(target))
            target = targetsIt.next();

        sorter.addFirst(m);
    }

    public List sorter()
    {
        return sorter;
    }

    Chain chain;
    PegGraph pg;
    LinkedList sorter;
    List visited;
}
