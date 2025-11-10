// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClinitElimTransformer.java

package soot.jimple.toolkits.callgraph;

import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.toolkits.graph.BriefUnitGraph;
import soot.toolkits.scalar.FlowSet;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            ClinitElimAnalysis, Edge, CallGraph

public class ClinitElimTransformer extends BodyTransformer
{

    public ClinitElimTransformer()
    {
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        ClinitElimAnalysis a = new ClinitElimAnalysis(new BriefUnitGraph(b));
        CallGraph cg = Scene.v().getCallGraph();
        Iterator edgeIt = cg.edgesOutOf(b.getMethod());
        do
        {
            if(!edgeIt.hasNext())
                break;
            Edge e = (Edge)edgeIt.next();
            if(e.isClinit())
            {
                soot.jimple.Stmt srcStmt = e.srcStmt();
                if(srcStmt != null && ((FlowSet)a.getFlowBefore(srcStmt)).contains(e.tgt()))
                    cg.removeEdge(e);
            }
        } while(true);
    }
}
