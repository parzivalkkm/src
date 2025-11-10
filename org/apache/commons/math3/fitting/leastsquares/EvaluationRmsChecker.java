// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EvaluationRmsChecker.java

package org.apache.commons.math3.fitting.leastsquares;

import org.apache.commons.math3.optim.ConvergenceChecker;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            LeastSquaresProblem

public class EvaluationRmsChecker
    implements ConvergenceChecker
{

    public EvaluationRmsChecker(double tol)
    {
        this(tol, tol);
    }

    public EvaluationRmsChecker(double relTol, double absTol)
    {
        this.relTol = relTol;
        this.absTol = absTol;
    }

    public boolean converged(int iteration, LeastSquaresProblem.Evaluation previous, LeastSquaresProblem.Evaluation current)
    {
        double prevRms = previous.getRMS();
        double currRms = current.getRMS();
        return Precision.equals(prevRms, currRms, absTol) || Precision.equalsWithRelativeTolerance(prevRms, currRms, relTol);
    }

    public volatile boolean converged(int x0, Object x1, Object x2)
    {
        return converged(x0, (LeastSquaresProblem.Evaluation)x1, (LeastSquaresProblem.Evaluation)x2);
    }

    private final double relTol;
    private final double absTol;
}
