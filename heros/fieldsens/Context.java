// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Context.java

package heros.fieldsens;

import heros.InterproceduralCFG;

// Referenced classes of package heros.fieldsens:
//            IFDSTabulationProblem, Scheduler, FactMergeHandler, ZeroHandler, 
//            FlowFunctions, MethodAnalyzer

public abstract class Context
{

    Context(IFDSTabulationProblem tabulationProblem, Scheduler scheduler, FactMergeHandler factHandler)
    {
        icfg = tabulationProblem.interproceduralCFG();
        flowFunctions = tabulationProblem.flowFunctions();
        this.scheduler = scheduler;
        zeroValue = tabulationProblem.zeroValue();
        followReturnsPastSeeds = tabulationProblem.followReturnsPastSeeds();
        this.factHandler = factHandler;
        zeroHandler = tabulationProblem.zeroHandler();
    }

    public abstract MethodAnalyzer getAnalyzer(Object obj);

    public final InterproceduralCFG icfg;
    public final Scheduler scheduler;
    public final Object zeroValue;
    public final boolean followReturnsPastSeeds;
    public final FactMergeHandler factHandler;
    public final ZeroHandler zeroHandler;
    public final FlowFunctions flowFunctions;
}
