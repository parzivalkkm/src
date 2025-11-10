// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractLeastSquaresOptimizer.java

package org.apache.commons.math3.optimization.general;

import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.MultivariateDifferentiableVectorFunction;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optimization.*;
import org.apache.commons.math3.optimization.direct.BaseAbstractMultivariateVectorOptimizer;
import org.apache.commons.math3.util.FastMath;

/**
 * @deprecated Class AbstractLeastSquaresOptimizer is deprecated
 */

public abstract class AbstractLeastSquaresOptimizer extends BaseAbstractMultivariateVectorOptimizer
    implements DifferentiableMultivariateVectorOptimizer
{

    /**
     * @deprecated Method AbstractLeastSquaresOptimizer is deprecated
     */

    protected AbstractLeastSquaresOptimizer()
    {
    }

    protected AbstractLeastSquaresOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    public int getJacobianEvaluations()
    {
        return jacobianEvaluations;
    }

    /**
     * @deprecated Method updateJacobian is deprecated
     */

    protected void updateJacobian()
    {
        RealMatrix weightedJacobian = computeWeightedJacobian(point);
        weightedResidualJacobian = weightedJacobian.scalarMultiply(-1D).getData();
    }

    protected RealMatrix computeWeightedJacobian(double params[])
    {
        jacobianEvaluations++;
        DerivativeStructure dsPoint[] = new DerivativeStructure[params.length];
        int nC = params.length;
        for(int i = 0; i < nC; i++)
            dsPoint[i] = new DerivativeStructure(nC, 1, i, params[i]);

        DerivativeStructure dsValue[] = jF.value(dsPoint);
        int nR = getTarget().length;
        if(dsValue.length != nR)
            throw new DimensionMismatchException(dsValue.length, nR);
        double jacobianData[][] = new double[nR][nC];
        for(int i = 0; i < nR; i++)
        {
            int orders[] = new int[nC];
            for(int j = 0; j < nC; j++)
            {
                orders[j] = 1;
                jacobianData[i][j] = dsValue[i].getPartialDerivative(orders);
                orders[j] = 0;
            }

        }

        return weightMatrixSqrt.multiply(MatrixUtils.createRealMatrix(jacobianData));
    }

    /**
     * @deprecated Method updateResidualsAndCost is deprecated
     */

    protected void updateResidualsAndCost()
    {
        objective = computeObjectiveValue(point);
        double res[] = computeResiduals(objective);
        cost = computeCost(res);
        ArrayRealVector residuals = new ArrayRealVector(res);
        weightedResiduals = weightMatrixSqrt.operate(residuals).toArray();
    }

    protected double computeCost(double residuals[])
    {
        ArrayRealVector r = new ArrayRealVector(residuals);
        return FastMath.sqrt(r.dotProduct(getWeight().operate(r)));
    }

    public double getRMS()
    {
        return FastMath.sqrt(getChiSquare() / (double)rows);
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

    /**
     * @deprecated Method getCovariances is deprecated
     */

    public double[][] getCovariances()
    {
        return getCovariances(1E-014D);
    }

    /**
     * @deprecated Method getCovariances is deprecated
     */

    public double[][] getCovariances(double threshold)
    {
        return computeCovariances(point, threshold);
    }

    public double[][] computeCovariances(double params[], double threshold)
    {
        RealMatrix j = computeWeightedJacobian(params);
        RealMatrix jTj = j.transpose().multiply(j);
        DecompositionSolver solver = (new QRDecomposition(jTj, threshold)).getSolver();
        return solver.getInverse().getData();
    }

    /**
     * @deprecated Method guessParametersErrors is deprecated
     */

    public double[] guessParametersErrors()
    {
        if(rows <= cols)
            throw new NumberIsTooSmallException(LocalizedFormats.NO_DEGREES_OF_FREEDOM, Integer.valueOf(rows), Integer.valueOf(cols), false);
        double errors[] = new double[cols];
        double c = FastMath.sqrt(getChiSquare() / (double)(rows - cols));
        double covar[][] = computeCovariances(point, 1E-014D);
        for(int i = 0; i < errors.length; i++)
            errors[i] = FastMath.sqrt(covar[i][i]) * c;

        return errors;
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

    /**
     * @deprecated Method optimize is deprecated
     */

    public PointVectorValuePair optimize(int maxEval, DifferentiableMultivariateVectorFunction f, double target[], double weights[], double startPoint[])
    {
        return optimizeInternal(maxEval, FunctionUtils.toMultivariateDifferentiableVectorFunction(f), new OptimizationData[] {
            new Target(target), new Weight(weights), new InitialGuess(startPoint)
        });
    }

    /**
     * @deprecated Method optimize is deprecated
     */

    public PointVectorValuePair optimize(int maxEval, MultivariateDifferentiableVectorFunction f, double target[], double weights[], double startPoint[])
    {
        return optimizeInternal(maxEval, f, new OptimizationData[] {
            new Target(target), new Weight(weights), new InitialGuess(startPoint)
        });
    }

    /**
     * @deprecated Method optimizeInternal is deprecated
     */

    protected transient PointVectorValuePair optimizeInternal(int maxEval, MultivariateDifferentiableVectorFunction f, OptimizationData optData[])
    {
        return super.optimizeInternal(maxEval, FunctionUtils.toDifferentiableMultivariateVectorFunction(f), optData);
    }

    protected void setUp()
    {
        super.setUp();
        jacobianEvaluations = 0;
        weightMatrixSqrt = squareRoot(getWeight());
        jF = FunctionUtils.toMultivariateDifferentiableVectorFunction((DifferentiableMultivariateVectorFunction)getObjectiveFunction());
        point = getStartPoint();
        rows = getTarget().length;
        cols = point.length;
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

    public volatile PointVectorValuePair optimize(int x0, MultivariateVectorFunction x1, double x2[], double x3[], double x4[])
    {
        return optimize(x0, (DifferentiableMultivariateVectorFunction)x1, x2, x3, x4);
    }

    /**
     * @deprecated Field DEFAULT_SINGULARITY_THRESHOLD is deprecated
     */
    private static final double DEFAULT_SINGULARITY_THRESHOLD = 1E-014D;
    /**
     * @deprecated Field weightedResidualJacobian is deprecated
     */
    protected double weightedResidualJacobian[][];
    /**
     * @deprecated Field cols is deprecated
     */
    protected int cols;
    /**
     * @deprecated Field rows is deprecated
     */
    protected int rows;
    /**
     * @deprecated Field point is deprecated
     */
    protected double point[];
    /**
     * @deprecated Field objective is deprecated
     */
    protected double objective[];
    /**
     * @deprecated Field weightedResiduals is deprecated
     */
    protected double weightedResiduals[];
    /**
     * @deprecated Field cost is deprecated
     */
    protected double cost;
    private MultivariateDifferentiableVectorFunction jF;
    private int jacobianEvaluations;
    private RealMatrix weightMatrixSqrt;
}
