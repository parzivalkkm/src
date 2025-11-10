// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OptimumImpl.java

package org.apache.commons.math3.fitting.leastsquares;

import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.RealVector;

// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            LeastSquaresOptimizer, LeastSquaresProblem

class OptimumImpl
    implements LeastSquaresOptimizer.Optimum
{

    OptimumImpl(LeastSquaresProblem.Evaluation value, int evaluations, int iterations)
    {
        this.value = value;
        this.evaluations = evaluations;
        this.iterations = iterations;
    }

    public int getEvaluations()
    {
        return evaluations;
    }

    public int getIterations()
    {
        return iterations;
    }

    public RealMatrix getCovariances(double threshold)
    {
        return value.getCovariances(threshold);
    }

    public RealVector getSigma(double covarianceSingularityThreshold)
    {
        return value.getSigma(covarianceSingularityThreshold);
    }

    public double getRMS()
    {
        return value.getRMS();
    }

    public RealMatrix getJacobian()
    {
        return value.getJacobian();
    }

    public double getCost()
    {
        return value.getCost();
    }

    public RealVector getResiduals()
    {
        return value.getResiduals();
    }

    public RealVector getPoint()
    {
        return value.getPoint();
    }

    private final LeastSquaresProblem.Evaluation value;
    private final int evaluations;
    private final int iterations;
}
