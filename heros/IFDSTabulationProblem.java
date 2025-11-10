// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IFDSTabulationProblem.java

package heros;

import java.util.Map;

// Referenced classes of package heros:
//            SolverConfiguration, FlowFunctions, InterproceduralCFG

public interface IFDSTabulationProblem
    extends SolverConfiguration
{

    public abstract FlowFunctions flowFunctions();

    public abstract InterproceduralCFG interproceduralCFG();

    public abstract Map initialSeeds();

    public abstract Object zeroValue();
}
