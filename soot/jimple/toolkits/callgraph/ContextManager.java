// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextManager.java

package soot.jimple.toolkits.callgraph;

import soot.*;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            CallGraph

public interface ContextManager
{

    public abstract void addStaticEdge(MethodOrMethodContext methodormethodcontext, Unit unit, SootMethod sootmethod, Kind kind);

    public abstract void addVirtualEdge(MethodOrMethodContext methodormethodcontext, Unit unit, SootMethod sootmethod, Kind kind, Context context);

    public abstract CallGraph callGraph();
}
