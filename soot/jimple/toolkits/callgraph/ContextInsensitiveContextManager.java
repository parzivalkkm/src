// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextInsensitiveContextManager.java

package soot.jimple.toolkits.callgraph;

import soot.*;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            Edge, ContextManager, CallGraph

public class ContextInsensitiveContextManager
    implements ContextManager
{

    public ContextInsensitiveContextManager(CallGraph cg)
    {
        this.cg = cg;
    }

    public void addStaticEdge(MethodOrMethodContext src, Unit srcUnit, SootMethod target, Kind kind)
    {
        cg.addEdge(new Edge(src, srcUnit, target, kind));
    }

    public void addVirtualEdge(MethodOrMethodContext src, Unit srcUnit, SootMethod target, Kind kind, Context typeContext)
    {
        cg.addEdge(new Edge(src.method(), srcUnit, target, kind));
    }

    public CallGraph callGraph()
    {
        return cg;
    }

    private final CallGraph cg;
}
