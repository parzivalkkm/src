// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GaussNewtonEstimator.java

package org.apache.commons.math.estimation;

import java.io.Serializable;
import org.apache.commons.math.linear.*;

// Referenced classes of package org.apache.commons.math.estimation:
//            AbstractEstimator, EstimationException, WeightedMeasurement, EstimatedParameter, 
//            EstimationProblem

/**
 * @deprecated Class GaussNewtonEstimator is deprecated
 */

public class GaussNewtonEstimator extends AbstractEstimator
    implements Serializable
{

    public GaussNewtonEstimator()
    {
        steadyStateThreshold = 9.9999999999999995E-007D;
        convergence = 9.9999999999999995E-007D;
    }

    public GaussNewtonEstimator(int maxCostEval, double convergence, double steadyStateThreshold)
    {
        setMaxCostEval(maxCostEval);
        this.steadyStateThreshold = steadyStateThreshold;
        this.convergence = convergence;
    }

    public void setConvergence(double convergence)
    {
        this.convergence = convergence;
    }

    public void setSteadyStateThreshold(double steadyStateThreshold)
    {
        this.steadyStateThreshold = steadyStateThreshold;
    }

    public void estimate(EstimationProblem problem)
        throws EstimationException
    {
        initializeEstimate(problem);
        double grad[] = new double[parameters.length];
        ArrayRealVector bDecrement = new ArrayRealVector(parameters.length);
        double bDecrementData[] = bDecrement.getDataRef();
        RealMatrix wGradGradT = MatrixUtils.createRealMatrix(parameters.length, parameters.length);
        double previous = (1.0D / 0.0D);
        do
        {
            incrementJacobianEvaluationsCounter();
            RealVector b = new ArrayRealVector(parameters.length);
            RealMatrix a = MatrixUtils.createRealMatrix(parameters.length, parameters.length);
            for(int i = 0; i < measurements.length; i++)
            {
                if(measurements[i].isIgnored())
                    continue;
                double weight = measurements[i].getWeight();
                double residual = measurements[i].getResidual();
                for(int j = 0; j < parameters.length; j++)
                {
                    grad[j] = measurements[i].getPartial(parameters[j]);
                    bDecrementData[j] = weight * residual * grad[j];
                }

                for(int k = 0; k < parameters.length; k++)
                {
                    double gk = grad[k];
                    for(int l = 0; l < parameters.length; l++)
                        wGradGradT.setEntry(k, l, weight * gk * grad[l]);

                }

                a = a.add(wGradGradT);
                b = b.add(bDecrement);
            }

            try
            {
                RealVector dX = (new LUDecompositionImpl(a)).getSolver().solve(b);
                for(int i = 0; i < parameters.length; i++)
                    parameters[i].setEstimate(parameters[i].getEstimate() + dX.getEntry(i));

            }
            catch(InvalidMatrixException e)
            {
                throw new EstimationException("unable to solve: singular problem", new Object[0]);
            }
            previous = cost;
            updateResidualsAndCost();
        } while(getCostEvaluations() < 2 || Math.abs(previous - cost) > cost * steadyStateThreshold && Math.abs(cost) > convergence);
    }

    private static final long serialVersionUID = 0x4c1ea4199ba56855L;
    private static final double DEFAULT_STEADY_STATE_THRESHOLD = 9.9999999999999995E-007D;
    private static final double DEFAULT_CONVERGENCE = 9.9999999999999995E-007D;
    private double steadyStateThreshold;
    private double convergence;
}
