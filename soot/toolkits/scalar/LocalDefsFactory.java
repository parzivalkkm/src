// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalDefsFactory.java

package soot.toolkits.scalar;

import soot.Body;
import soot.Singletons;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.toolkits.scalar:
//            SimpleLocalDefs, LocalDefs

public class LocalDefsFactory
{

    public LocalDefsFactory(soot.Singletons.Global global)
    {
        if(global == null)
            throw new NullPointerException("Cannot instantiate LocalDefsFactory with null Singletons.Global");
        else
            return;
    }

    public LocalDefs newLocalDefs(Body body)
    {
        return newLocalDefs(body, false);
    }

    public LocalDefs newLocalDefs(Body body, boolean expectUndefined)
    {
        return newLocalDefs(((UnitGraph) (ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body))), expectUndefined);
    }

    public LocalDefs newLocalDefs(UnitGraph graph)
    {
        return newLocalDefs(graph, false);
    }

    public LocalDefs newLocalDefs(UnitGraph graph, boolean expectUndefined)
    {
        return new SimpleLocalDefs(graph, expectUndefined ? SimpleLocalDefs.FlowAnalysisMode.OmitSSA : SimpleLocalDefs.FlowAnalysisMode.Automatic);
    }

    public LocalDefs newLocalDefsFlowInsensitive(UnitGraph graph)
    {
        return new SimpleLocalDefs(graph, SimpleLocalDefs.FlowAnalysisMode.FlowInsensitive);
    }
}
