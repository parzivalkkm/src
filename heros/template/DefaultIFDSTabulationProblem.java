// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultIFDSTabulationProblem.java

package heros.template;

import heros.*;

public abstract class DefaultIFDSTabulationProblem
    implements IFDSTabulationProblem
{

    public DefaultIFDSTabulationProblem(InterproceduralCFG icfg)
    {
        this.icfg = icfg;
    }

    protected abstract FlowFunctions createFlowFunctionsFactory();

    protected abstract Object createZeroValue();

    public final FlowFunctions flowFunctions()
    {
        if(flowFunctions == null)
            flowFunctions = createFlowFunctionsFactory();
        return flowFunctions;
    }

    public InterproceduralCFG interproceduralCFG()
    {
        return icfg;
    }

    public final Object zeroValue()
    {
        if(zeroValue == null)
            zeroValue = createZeroValue();
        return zeroValue;
    }

    public boolean followReturnsPastSeeds()
    {
        return false;
    }

    public boolean autoAddZero()
    {
        return true;
    }

    public int numThreads()
    {
        return Runtime.getRuntime().availableProcessors();
    }

    public boolean computeValues()
    {
        return true;
    }

    public boolean recordEdges()
    {
        return false;
    }

    private final InterproceduralCFG icfg;
    private FlowFunctions flowFunctions;
    private Object zeroValue;
}
