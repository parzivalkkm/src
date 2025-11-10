// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IFDSTabulationProblem.java

package heros.fieldsens;

import heros.InterproceduralCFG;
import heros.SolverConfiguration;
import java.util.Map;

// Referenced classes of package heros.fieldsens:
//            FlowFunctions, ZeroHandler

public interface IFDSTabulationProblem
    extends SolverConfiguration
{

    public abstract FlowFunctions flowFunctions();

    public abstract InterproceduralCFG interproceduralCFG();

    public abstract Map initialSeeds();

    public abstract Object zeroValue();

    public abstract ZeroHandler zeroHandler();
}
