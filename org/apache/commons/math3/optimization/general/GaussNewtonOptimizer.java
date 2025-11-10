// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GaussNewtonOptimizer.java

package org.apache.commons.math3.optimization.general;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optimization.*;

// Referenced classes of package org.apache.commons.math3.optimization.general:
//            AbstractLeastSquaresOptimizer

/**
 * @deprecated Class GaussNewtonOptimizer is deprecated
 */

public class GaussNewtonOptimizer extends AbstractLeastSquaresOptimizer
{

    /**
     * @deprecated Method GaussNewtonOptimizer is deprecated
     */

    public GaussNewtonOptimizer()
    {
        this(true);
    }

    public GaussNewtonOptimizer(ConvergenceChecker checker)
    {
        this(true, checker);
    }

    /**
     * @deprecated Method GaussNewtonOptimizer is deprecated
     */

    public GaussNewtonOptimizer(boolean useLU)
    {
        this(useLU, ((ConvergenceChecker) (new SimpleVectorValueChecker())));
    }

    public GaussNewtonOptimizer(boolean useLU, ConvergenceChecker checker)
    {
        super(checker);
        this.useLU = useLU;
    }

    public PointVectorValuePair doOptimize()
    {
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
        int iter = 0;
        boolean converged = false;
        while(!converged) 
        {
            iter++;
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

            try
            {
                RealMatrix mA = new BlockRealMatrix(a);
                DecompositionSolver solver = useLU ? (new LUDecomposition(mA)).getSolver() : (new QRDecomposition(mA)).getSolver();
                double dX[] = solver.solve(new ArrayRealVector(b, false)).toArray();
                for(int i = 0; i < nC; i++)
                    currentPoint[i] += dX[i];

            }
            catch(SingularMatrixException e)
            {
                throw new ConvergenceException(LocalizedFormats.UNABLE_TO_SOLVE_SINGULAR_PROBLEM, new Object[0]);
            }
            if(previous != null)
            {
                converged = checker.converged(iter, previous, current);
                if(converged)
                {
                    cost = computeCost(currentResiduals);
                    point = current.getPoint();
                    return current;
                }
            }
        }
        throw new MathInternalError();
    }

    private final boolean useLU;
}
