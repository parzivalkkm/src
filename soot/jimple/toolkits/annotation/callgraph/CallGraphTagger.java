// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallGraphTagger.java

package soot.jimple.toolkits.annotation.callgraph;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.toolkits.callgraph.*;
import soot.tagkit.Host;
import soot.tagkit.LinkTag;

public class CallGraphTagger extends BodyTransformer
{

    public CallGraphTagger(soot.Singletons.Global g)
    {
    }

    public static CallGraphTagger v()
    {
        return G.v().soot_jimple_toolkits_annotation_callgraph_CallGraphTagger();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        CallGraph cg = Scene.v().getCallGraph();
        if(methodToContexts == null)
            methodToContexts = new MethodToContexts(Scene.v().getReachableMethods().listener());
        for(Iterator stmtIt = b.getUnits().iterator(); stmtIt.hasNext();)
        {
            Stmt s = (Stmt)stmtIt.next();
            Iterator edges = cg.edgesOutOf(s);
            while(edges.hasNext()) 
            {
                Edge e = (Edge)edges.next();
                SootMethod m = e.tgt();
                s.addTag(new LinkTag((new StringBuilder()).append("CallGraph: Type: ").append(e.kind()).append(" Target Method/Context: ").append(e.getTgt().toString()).toString(), m, m.getDeclaringClass().getName(), "Call Graph"));
            }
        }

        SootMethod m = b.getMethod();
        for(Iterator momcIt = methodToContexts.get(m).iterator(); momcIt.hasNext();)
        {
            MethodOrMethodContext momc = (MethodOrMethodContext)momcIt.next();
            Iterator callerEdges = cg.edgesInto(momc);
            while(callerEdges.hasNext()) 
            {
                Edge callEdge = (Edge)callerEdges.next();
                SootMethod methodCaller = callEdge.src();
                Host src = methodCaller;
                if(callEdge.srcUnit() != null)
                    src = callEdge.srcUnit();
                m.addTag(new LinkTag((new StringBuilder()).append("CallGraph: Source Type: ").append(callEdge.kind()).append(" Source Method/Context: ").append(callEdge.getSrc().toString()).toString(), src, methodCaller.getDeclaringClass().getName(), "Call Graph"));
            }
        }

    }

    private MethodToContexts methodToContexts;
}
