// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GaussNewtonOptimizer.java

package org.apache.commons.math3.optim.nonlinear.vector.jacobian;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optim.ConvergenceChecker;
import org.apache.commons.math3.optim.PointVectorValuePair;

// Referenced classes of package org.apache.commons.math3.optim.nonlinear.vector.jacobian:
//            AbstractLeastSquaresOptimizer

/**
 * @deprecated Class GaussNewtonOptimizer is deprecated
 */

public class GaussNewtonOptimizer extends AbstractLeastSquaresOptimizer
{

    public GaussNewtonOptimizer(ConvergenceChecker checker)
    {
        this(true, checker);
    }

    public GaussNewtonOptimizer(boolean useLU, ConvergenceChecker checker)
    {
        super(checker);
        this.useLU = useLU;
    }

    public PointVectorValuePair doOptimize()
    {
        checkParameters();
        ConvergenceChecker checker = getConvergenceChecker();
        if(checker == null)
            throw new NullArgumentException();
        double targetValues[] = getTarget();
        int nR = targetValues.length;
        RealMatrix weightMatrix = getWeight();
        double residualsWeights[] = new double[nR];
        for(int i = 0; i < nR; i++)
            residualsWeights[i] = weightMatrix.getEntry(i, i);

        double currentPoint[] = getStartPoint();
        int nC = currentPoint.length;
        PointVectorValuePair current = null;
        boolean converged = false;
        while(!converged) 
        {
            incrementIterationCount();
            PointVectorValuePair previous = current;
            double currentObjective[] = computeObjectiveValue(currentPoint);
            double currentResiduals[] = computeResiduals(currentObjective);
            RealMatrix weightedJacobian = computeWeightedJacobian(currentPoint);
            current = new PointVectorValuePair(currentPoint, currentObjective);
            double b[] = new double[nC];
            double a[][] = new double[nC][nC];
            for(int i = 0; i < nR; i++)
            {
                double grad[] = weightedJacobian.getRow(i);
                double weight = residualsWeights[i];
                double residual = currentResiduals[i];
                double wr = weight * residual;
                for(int j = 0; j < nC; j++)
                    b[j] += wr * grad[j];

                for(int k = 0; k < nC; k++)
                {
                    double ak[] = a[k];
                    double wgk = weight * grad[k];
                    for(int l = 0; l < nC; l++)
                        ak[l] += wgk * grad[l];

                }

            }

            if(previous != null)
            {
                converged = checker.converged(getIterations(), previous, current);
                if(converged)
                {
                    setCost(computeCost(currentResiduals));
                    return current;
                }
            }
            try
            {
                RealMatrix mA = new BlockRealMatrix(a);
                DecompositionSolver solver = useLU ? (new LUDecomposition(mA)).getSolver() : (new QRDecomposition(mA)).getSolver();
                double dX[] = solver.solve(new ArrayRealVector(b, false)).toArray();
                int i = 0;
                while(i < nC) 
                {
                    currentPoint[i] += dX[i];
                    i++;
                }
            }
            catch(SingularMatrixException e)
            {
                throw new ConvergenceException(LocalizedFormats.UNABLE_TO_SOLVE_SINGULAR_PROBLEM, new Object[0]);
            }
        }
        throw new MathInternalError();
    }

    private void checkParameters()
    {
        if(getLowerBound() != null || getUpperBound() != null)
            throw new MathUnsupportedOperationException(LocalizedFormats.CONSTRAINT, new Object[0]);
        else
            return;
    }

    public volatile Object doOptimize()
    {
        return doOptimize();
    }

    private final boolean useLU;
}
