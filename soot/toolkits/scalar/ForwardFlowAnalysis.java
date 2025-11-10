// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardFlowAnalysis.java

package soot.toolkits.scalar;

import soot.Timers;
import soot.toolkits.graph.DirectedGraph;

// Referenced classes of package soot.toolkits.scalar:
//            FlowAnalysis

public abstract class ForwardFlowAnalysis extends FlowAnalysis
{

    public ForwardFlowAnalysis(DirectedGraph graph)
    {
        super(graph);
    }

    protected boolean isForward()
    {
        return true;
    }

    protected void doAnalysis()
    {
        int i = doAnalysis(FlowAnalysis.GraphView.FORWARD, FlowAnalysis.InteractionFlowHandler.FORWARD, unitToBeforeFlow, unitToAfterFlow);
        Timers.v().totalFlowNodes += graph.size();
        Timers.v().totalFlowComputations += i;
    }
}
