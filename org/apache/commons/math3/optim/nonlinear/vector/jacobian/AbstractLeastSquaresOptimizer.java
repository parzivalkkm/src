// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractLeastSquaresOptimizer.java

package org.apache.commons.math3.optim.nonlinear.vector.jacobian;

import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optim.*;
import org.apache.commons.math3.optim.nonlinear.vector.JacobianMultivariateVectorOptimizer;
import org.apache.commons.math3.optim.nonlinear.vector.Weight;
import org.apache.commons.math3.util.FastMath;

/**
 * @deprecated Class AbstractLeastSquaresOptimizer is deprecated
 */

public abstract class AbstractLeastSquaresOptimizer extends JacobianMultivariateVectorOptimizer
{

    protected AbstractLeastSquaresOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    protected RealMatrix computeWeightedJacobian(double params[])
    {
        return weightMatrixSqrt.multiply(MatrixUtils.createRealMatrix(computeJacobian(params)));
    }

    protected double computeCost(double residuals[])
    {
        ArrayRealVector r = new ArrayRealVector(residuals);
        return FastMath.sqrt(r.dotProduct(getWeight().operate(r)));
    }

    public double getRMS()
    {
        return FastMath.sqrt(getChiSquare() / (double)getTargetSize());
    }

    public double getChiSquare()
    {
        return cost * cost;
    }

    public RealMatrix getWeightSquareRoot()
    {
        return weightMatrixSqrt.copy();
    }

    protected void setCost(double cost)
    {
        this.cost = cost;
    }

    public double[][] computeCovariances(double params[], double threshold)
    {
        RealMatrix j = computeWeightedJacobian(params);
        RealMatrix jTj = j.transpose().multiply(j);
        DecompositionSolver solver = (new QRDecomposition(jTj, threshold)).getSolver();
        return solver.getInverse().getData();
    }

    public double[] computeSigma(double params[], double covarianceSingularityThreshold)
    {
        int nC = params.length;
        double sig[] = new double[nC];
        double cov[][] = computeCovariances(params, covarianceSingularityThreshold);
        for(int i = 0; i < nC; i++)
            sig[i] = FastMath.sqrt(cov[i][i]);

        return sig;
    }

    public transient PointVectorValuePair optimize(OptimizationData optData[])
        throws TooManyEvaluationsException
    {
        return super.optimize(optData);
    }

    protected double[] computeResiduals(double objectiveValue[])
    {
        double target[] = getTarget();
        if(objectiveValue.length != target.length)
            throw new DimensionMismatchException(target.length, objectiveValue.length);
        double residuals[] = new double[target.length];
        for(int i = 0; i < target.length; i++)
            residuals[i] = target[i] - objectiveValue[i];

        return residuals;
    }

    protected transient void parseOptimizationData(OptimizationData optData[])
    {
        super.parseOptimizationData(optData);
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        int i$ = 0;
        do
        {
            if(i$ >= len$)
                break;
            OptimizationData data = arr$[i$];
            if(data instanceof Weight)
            {
                weightMatrixSqrt = squareRoot(((Weight)data).getWeight());
                break;
            }
            i$++;
        } while(true);
    }

    private RealMatrix squareRoot(RealMatrix m)
    {
        if(m instanceof DiagonalMatrix)
        {
            int dim = m.getRowDimension();
            RealMatrix sqrtM = new DiagonalMatrix(dim);
            for(int i = 0; i < dim; i++)
                sqrtM.setEntry(i, i, FastMath.sqrt(m.getEntry(i, i)));

            return sqrtM;
        } else
        {
            EigenDecomposition dec = new EigenDecomposition(m);
            return dec.getSquareRoot();
        }
    }

    public volatile Object optimize(OptimizationData x0[])
    {
        return optimize(x0);
    }

    private RealMatrix weightMatrixSqrt;
    private double cost;
}
