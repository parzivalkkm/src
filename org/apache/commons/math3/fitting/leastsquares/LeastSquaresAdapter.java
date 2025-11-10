// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeastSquaresAdapter.java

package org.apache.commons.math3.fitting.leastsquares;

import org.apache.commons.math3.linear.RealVector;
import org.apache.commons.math3.optim.ConvergenceChecker;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            LeastSquaresProblem

public class LeastSquaresAdapter
    implements LeastSquaresProblem
{

    public LeastSquaresAdapter(LeastSquaresProblem problem)
    {
        this.problem = problem;
    }

    public RealVector getStart()
    {
        return problem.getStart();
    }

    public int getObservationSize()
    {
        return problem.getObservationSize();
    }

    public int getParameterSize()
    {
        return problem.getParameterSize();
    }

    public LeastSquaresProblem.Evaluation evaluate(RealVector point)
    {
        return problem.evaluate(point);
    }

    public Incrementor getEvaluationCounter()
    {
        return problem.getEvaluationCounter();
    }

    public Incrementor getIterationCounter()
    {
        return problem.getIterationCounter();
    }

    public ConvergenceChecker getConvergenceChecker()
    {
        return problem.getConvergenceChecker();
    }

    private final LeastSquaresProblem problem;
}
