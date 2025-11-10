// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BackwardFlowAnalysis.java

package soot.toolkits.scalar;

import soot.toolkits.graph.DirectedGraph;

// Referenced classes of package soot.toolkits.scalar:
//            FlowAnalysis

public abstract class BackwardFlowAnalysis extends FlowAnalysis
{

    public BackwardFlowAnalysis(DirectedGraph graph)
    {
        super(graph);
    }

    protected boolean isForward()
    {
        return false;
    }

    protected void doAnalysis()
    {
        doAnalysis(FlowAnalysis.GraphView.BACKWARD, FlowAnalysis.InteractionFlowHandler.BACKWARD, unitToAfterFlow, unitToBeforeFlow);
    }
}
