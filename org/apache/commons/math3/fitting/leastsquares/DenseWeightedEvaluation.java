// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DenseWeightedEvaluation.java

package org.apache.commons.math3.fitting.leastsquares;

import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.RealVector;

// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            AbstractEvaluation, LeastSquaresProblem

class DenseWeightedEvaluation extends AbstractEvaluation
{

    DenseWeightedEvaluation(LeastSquaresProblem.Evaluation unweighted, RealMatrix weightSqrt)
    {
        super(weightSqrt.getColumnDimension());
        this.unweighted = unweighted;
        this.weightSqrt = weightSqrt;
    }

    public RealMatrix getJacobian()
    {
        return weightSqrt.multiply(unweighted.getJacobian());
    }

    public RealVector getResiduals()
    {
        return weightSqrt.operate(unweighted.getResiduals());
    }

    public RealVector getPoint()
    {
        return unweighted.getPoint();
    }

    private final LeastSquaresProblem.Evaluation unweighted;
    private final RealMatrix weightSqrt;
}
