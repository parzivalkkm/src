// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BiDiIFDSSolver.java

package heros.solver;

import heros.IFDSTabulationProblem;
import java.util.*;

// Referenced classes of package heros.solver:
//            BiDiIDESolver, IFDSSolver

public class BiDiIFDSSolver extends BiDiIDESolver
{

    public BiDiIFDSSolver(IFDSTabulationProblem forwardProblem, IFDSTabulationProblem backwardProblem)
    {
        super(IFDSSolver.createIDETabulationProblem(forwardProblem), IFDSSolver.createIDETabulationProblem(backwardProblem));
    }

    public Set fwIFDSResultAt(Object stmt)
    {
        return extractResults(fwSolver.resultsAt(stmt).keySet());
    }

    public Set bwIFDSResultAt(Object stmt)
    {
        return extractResults(bwSolver.resultsAt(stmt).keySet());
    }

    private Set extractResults(Set annotatedResults)
    {
        Set res = new HashSet();
        BiDiIDESolver.AbstractionWithSourceStmt abstractionWithSourceStmt;
        for(Iterator iterator = annotatedResults.iterator(); iterator.hasNext(); res.add(abstractionWithSourceStmt.getAbstraction()))
            abstractionWithSourceStmt = (BiDiIDESolver.AbstractionWithSourceStmt)iterator.next();

        return res;
    }
}
