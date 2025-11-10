// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultIDETabulationProblem.java

package heros.template;

import heros.*;

// Referenced classes of package heros.template:
//            DefaultIFDSTabulationProblem

public abstract class DefaultIDETabulationProblem extends DefaultIFDSTabulationProblem
    implements IDETabulationProblem
{

    public DefaultIDETabulationProblem(InterproceduralCFG icfg)
    {
        super(icfg);
    }

    protected abstract EdgeFunction createAllTopFunction();

    protected abstract MeetLattice createMeetLattice();

    protected abstract EdgeFunctions createEdgeFunctionsFactory();

    public final EdgeFunction allTopFunction()
    {
        return allTopFunction;
    }

    public final MeetLattice meetLattice()
    {
        return joinLattice;
    }

    public final EdgeFunctions edgeFunctions()
    {
        return edgeFunctions;
    }

    private final EdgeFunction allTopFunction = createAllTopFunction();
    private final MeetLattice joinLattice = createMeetLattice();
    private final EdgeFunctions edgeFunctions = createEdgeFunctionsFactory();
}
