// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransitiveTargets.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import soot.MethodOrMethodContext;
import soot.Unit;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            Edge, CallGraph, Filter

public class TransitiveTargets
{

    public TransitiveTargets(CallGraph cg)
    {
        this(cg, null);
    }

    public TransitiveTargets(CallGraph cg, Filter filter)
    {
        this.cg = cg;
        this.filter = filter;
    }

    public Iterator iterator(Unit u)
    {
        ArrayList methods = new ArrayList();
        Iterator it = cg.edgesOutOf(u);
        if(filter != null)
            it = filter.wrap(it);
        Edge e;
        for(; it.hasNext(); methods.add(e.getTgt()))
            e = (Edge)it.next();

        return iterator(methods.iterator());
    }

    public Iterator iterator(MethodOrMethodContext momc)
    {
        ArrayList methods = new ArrayList();
        Iterator it = cg.edgesOutOf(momc);
        if(filter != null)
            it = filter.wrap(it);
        Edge e;
        for(; it.hasNext(); methods.add(e.getTgt()))
            e = (Edge)it.next();

        return iterator(methods.iterator());
    }

    public Iterator iterator(Iterator methods)
    {
        Set s = new HashSet();
        ArrayList worklist = new ArrayList();
        do
        {
            if(!methods.hasNext())
                break;
            MethodOrMethodContext method = (MethodOrMethodContext)methods.next();
            if(s.add(method))
                worklist.add(method);
        } while(true);
        return iterator(s, worklist);
    }

    private Iterator iterator(Set s, ArrayList worklist)
    {
        int i = 0;
label0:
        for(int end = worklist.size(); i < end; i++)
        {
            MethodOrMethodContext method = (MethodOrMethodContext)worklist.get(i);
            Iterator it = cg.edgesOutOf(method);
            if(filter != null)
                it = filter.wrap(it);
            do
            {
                if(!it.hasNext())
                    continue label0;
                Edge e = (Edge)it.next();
                if(s.add(e.getTgt()))
                    worklist.add(e.getTgt());
            } while(true);
        }

        return worklist.iterator();
    }

    private final CallGraph cg;
    private final Filter filter;
}
