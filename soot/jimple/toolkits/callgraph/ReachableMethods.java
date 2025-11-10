// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReachableMethods.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import soot.MethodOrMethodContext;
import soot.util.queue.ChunkedQueue;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            Edge, Targets, CallGraph, Filter

public class ReachableMethods
{

    public ReachableMethods(CallGraph graph, Iterator entryPoints, Filter filter)
    {
        reachables = new ChunkedQueue();
        set = new HashSet();
        allReachables = reachables.reader();
        this.filter = filter;
        cg = graph;
        addMethods(entryPoints);
        unprocessedMethods = reachables.reader();
        edgeSource = ((Iterator) (filter != null ? filter.wrap(graph.listener()) : ((Iterator) (graph.listener()))));
    }

    public ReachableMethods(CallGraph graph, Iterator entryPoints)
    {
        this(graph, entryPoints, null);
    }

    public ReachableMethods(CallGraph graph, Collection entryPoints)
    {
        this(graph, entryPoints.iterator());
    }

    protected void addMethods(Iterator methods)
    {
        for(; methods.hasNext(); addMethod((MethodOrMethodContext)methods.next()));
    }

    protected void addMethod(MethodOrMethodContext m)
    {
        if(set.add(m))
            reachables.add(m);
    }

    public void update()
    {
        do
        {
            if(!edgeSource.hasNext())
                break;
            Edge e = (Edge)edgeSource.next();
            if(e != null)
            {
                MethodOrMethodContext srcMethod = e.getSrc();
                if(srcMethod != null && !e.isInvalid() && set.contains(srcMethod))
                    addMethod(e.getTgt());
            }
        } while(true);
        Iterator targets;
        for(; unprocessedMethods.hasNext(); addMethods(new Targets(targets)))
        {
            MethodOrMethodContext m = (MethodOrMethodContext)unprocessedMethods.next();
            targets = cg.edgesOutOf(m);
            if(filter != null)
                targets = filter.wrap(targets);
        }

    }

    public QueueReader listener()
    {
        return allReachables.clone();
    }

    public QueueReader newListener()
    {
        return reachables.reader();
    }

    public boolean contains(MethodOrMethodContext m)
    {
        return set.contains(m);
    }

    public int size()
    {
        return set.size();
    }

    protected final ChunkedQueue reachables;
    protected final Set set;
    protected final QueueReader allReachables;
    protected QueueReader unprocessedMethods;
    protected Iterator edgeSource;
    protected CallGraph cg;
    protected Filter filter;
}
