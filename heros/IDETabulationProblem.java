// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IDETabulationProblem.java

package heros;


// Referenced classes of package heros:
//            IFDSTabulationProblem, EdgeFunctions, MeetLattice, EdgeFunction

public interface IDETabulationProblem
    extends IFDSTabulationProblem
{

    public abstract EdgeFunctions edgeFunctions();

    public abstract MeetLattice meetLattice();

    public abstract EdgeFunction allTopFunction();
}
