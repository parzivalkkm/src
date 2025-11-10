// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GaussNewtonOptimizer.java

package org.apache.commons.math.optimization.general;

import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.linear.*;
import org.apache.commons.math.optimization.*;

// Referenced classes of package org.apache.commons.math.optimization.general:
//            AbstractLeastSquaresOptimizer

public class GaussNewtonOptimizer extends AbstractLeastSquaresOptimizer
{

    public GaussNewtonOptimizer(boolean useLU)
    {
        this.useLU = useLU;
    }

    public VectorialPointValuePair doOptimize()
        throws FunctionEvaluationException, OptimizationException, IllegalArgumentException
    {
        VectorialPointValuePair current = null;
        boolean converged = false;
        do
        {
            if(converged)
                break;
            incrementIterationsCounter();
            VectorialPointValuePair previous = current;
            updateResidualsAndCost();
            updateJacobian();
            current = new VectorialPointValuePair(point, objective);
            double b[] = new double[cols];
            double a[][] = new double[cols][cols];
            for(int i = 0; i < rows; i++)
            {
                double grad[] = jacobian[i];
                double weight = residualsWeights[i];
                double residual = objective[i] - targetValues[i];
                double wr = weight * residual;
                for(int j = 0; j < cols; j++)
                    b[j] += wr * grad[j];

                for(int k = 0; k < cols; k++)
                {
                    double ak[] = a[k];
                    double wgk = weight * grad[k];
                    for(int l = 0; l < cols; l++)
                        ak[l] += wgk * grad[l];

                }

            }

            try
            {
                org.apache.commons.math.linear.RealMatrix mA = new BlockRealMatrix(a);
                DecompositionSolver solver = useLU ? (new LUDecompositionImpl(mA)).getSolver() : (new QRDecompositionImpl(mA)).getSolver();
                double dX[] = solver.solve(b);
                for(int i = 0; i < cols; i++)
                    point[i] += dX[i];

            }
            catch(InvalidMatrixException e)
            {
                throw new OptimizationException("unable to solve: singular problem", new Object[0]);
            }
            if(previous != null)
                converged = checker.converged(getIterations(), previous, current);
        } while(true);
        return current;
    }

    private final boolean useLU;
}
