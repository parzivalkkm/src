// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFlowAnalysis.java

package soot.toolkits.scalar;

import java.util.*;
import soot.options.Options;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.graph.interaction.InteractionHandler;

public abstract class AbstractFlowAnalysis
{

    public AbstractFlowAnalysis(DirectedGraph graph)
    {
        this.graph = graph;
        unitToBeforeFlow = new IdentityHashMap(graph.size() * 2 + 1);
        filterUnitToBeforeFlow = Collections.emptyMap();
        if(Options.v().interactive_mode())
            InteractionHandler.v().handleCfgEvent(graph);
    }

    protected abstract Object newInitialFlow();

    protected Object entryInitialFlow()
    {
        return newInitialFlow();
    }

    protected boolean treatTrapHandlersAsEntries()
    {
        return false;
    }

    protected abstract boolean isForward();

    protected abstract void merge(Object obj, Object obj1, Object obj2);

    protected void merge(Object succNode, Object in1, Object in2, Object out)
    {
        merge(in1, in2, out);
    }

    protected abstract void copy(Object obj, Object obj1);

    protected abstract void doAnalysis();

    public Object getFlowBefore(Object s)
    {
        return unitToBeforeFlow.get(s);
    }

    protected void mergeInto(Object succNode, Object inout, Object in)
    {
        Object tmp = newInitialFlow();
        merge(succNode, inout, in, tmp);
        copy(tmp, inout);
    }

    protected final DirectedGraph graph;
    protected final Map unitToBeforeFlow;
    protected Map filterUnitToBeforeFlow;
}
