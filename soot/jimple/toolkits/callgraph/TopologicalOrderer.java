// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TopologicalOrderer.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import soot.Scene;
import soot.SootMethod;
import soot.util.NumberedSet;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            Targets, CallGraph

public class TopologicalOrderer
{

    public TopologicalOrderer(CallGraph cg)
    {
        this.cg = cg;
    }

    public void go()
    {
        SootMethod m;
        for(Iterator methods = cg.sourceMethods(); methods.hasNext(); dfsVisit(m))
            m = (SootMethod)methods.next();

    }

    private void dfsVisit(SootMethod m)
    {
        if(visited.contains(m))
            return;
        visited.add(m);
        SootMethod target;
        for(Iterator targets = new Targets(cg.edgesOutOf(m)); targets.hasNext(); dfsVisit(target))
            target = (SootMethod)targets.next();

        order.add(m);
    }

    public List order()
    {
        return order;
    }

    private final CallGraph cg;
    private final List order = new ArrayList();
    private final NumberedSet visited = new NumberedSet(Scene.v().getMethodNumberer());
}
