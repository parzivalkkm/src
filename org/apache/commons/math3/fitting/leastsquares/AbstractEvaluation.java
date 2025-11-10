// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractEvaluation.java

package org.apache.commons.math3.fitting.leastsquares;

import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            LeastSquaresProblem

public abstract class AbstractEvaluation
    implements LeastSquaresProblem.Evaluation
{

    AbstractEvaluation(int observationSize)
    {
        this.observationSize = observationSize;
    }

    public RealMatrix getCovariances(double threshold)
    {
        RealMatrix j = getJacobian();
        RealMatrix jTj = j.transpose().multiply(j);
        DecompositionSolver solver = (new QRDecomposition(jTj, threshold)).getSolver();
        return solver.getInverse();
    }

    public RealVector getSigma(double covarianceSingularityThreshold)
    {
        RealMatrix cov = getCovariances(covarianceSingularityThreshold);
        int nC = cov.getColumnDimension();
        RealVector sig = new ArrayRealVector(nC);
        for(int i = 0; i < nC; i++)
            sig.setEntry(i, FastMath.sqrt(cov.getEntry(i, i)));

        return sig;
    }

    public double getRMS()
    {
        double cost = getCost();
        return FastMath.sqrt((cost * cost) / (double)observationSize);
    }

    public double getCost()
    {
        ArrayRealVector r = new ArrayRealVector(getResiduals());
        return FastMath.sqrt(r.dotProduct(r));
    }

    private final int observationSize;
}
