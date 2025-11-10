// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiStartDifferentiableMultivariateVectorialOptimizer.java

package org.apache.commons.math.optimization;

import java.util.Arrays;
import java.util.Comparator;
import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.analysis.DifferentiableMultivariateVectorialFunction;
import org.apache.commons.math.random.RandomVectorGenerator;

// Referenced classes of package org.apache.commons.math.optimization:
//            VectorialPointValuePair, OptimizationException, DifferentiableMultivariateVectorialOptimizer, VectorialConvergenceChecker

public class MultiStartDifferentiableMultivariateVectorialOptimizer
    implements DifferentiableMultivariateVectorialOptimizer
{

    public MultiStartDifferentiableMultivariateVectorialOptimizer(DifferentiableMultivariateVectorialOptimizer optimizer, int starts, RandomVectorGenerator generator)
    {
        this.optimizer = optimizer;
        totalIterations = 0;
        totalEvaluations = 0;
        totalJacobianEvaluations = 0;
        this.starts = starts;
        this.generator = generator;
        optima = null;
        setMaxIterations(0x7fffffff);
        setMaxEvaluations(0x7fffffff);
    }

    public VectorialPointValuePair[] getOptima()
        throws IllegalStateException
    {
        if(optima == null)
            throw MathRuntimeException.createIllegalStateException("no optimum computed yet", new Object[0]);
        else
            return (VectorialPointValuePair[])optima.clone();
    }

    public void setMaxIterations(int maxIterations)
    {
        this.maxIterations = maxIterations;
    }

    public int getMaxIterations()
    {
        return maxIterations;
    }

    public int getIterations()
    {
        return totalIterations;
    }

    public void setMaxEvaluations(int maxEvaluations)
    {
        this.maxEvaluations = maxEvaluations;
    }

    public int getMaxEvaluations()
    {
        return maxEvaluations;
    }

    public int getEvaluations()
    {
        return totalEvaluations;
    }

    public int getJacobianEvaluations()
    {
        return totalJacobianEvaluations;
    }

    public void setConvergenceChecker(VectorialConvergenceChecker checker)
    {
        optimizer.setConvergenceChecker(checker);
    }

    public VectorialConvergenceChecker getConvergenceChecker()
    {
        return optimizer.getConvergenceChecker();
    }

    public VectorialPointValuePair optimize(DifferentiableMultivariateVectorialFunction f, final double target[], final double weights[], double startPoint[])
        throws FunctionEvaluationException, OptimizationException, IllegalArgumentException
    {
        optima = new VectorialPointValuePair[starts];
        totalIterations = 0;
        totalEvaluations = 0;
        totalJacobianEvaluations = 0;
        for(int i = 0; i < starts; i++)
        {
            try
            {
                optimizer.setMaxIterations(maxIterations - totalIterations);
                optimizer.setMaxEvaluations(maxEvaluations - totalEvaluations);
                optima[i] = optimizer.optimize(f, target, weights, i != 0 ? generator.nextVector() : startPoint);
            }
            catch(FunctionEvaluationException fee)
            {
                optima[i] = null;
            }
            catch(OptimizationException oe)
            {
                optima[i] = null;
            }
            totalIterations += optimizer.getIterations();
            totalEvaluations += optimizer.getEvaluations();
            totalJacobianEvaluations += optimizer.getJacobianEvaluations();
        }

        Arrays.sort(optima, new Comparator() {

            public int compare(VectorialPointValuePair o1, VectorialPointValuePair o2)
            {
                if(o1 == null)
                    return o2 != null ? 1 : 0;
                if(o2 == null)
                    return -1;
                else
                    return Double.compare(weightedResidual(o1), weightedResidual(o2));
            }

            private double weightedResidual(VectorialPointValuePair pv)
            {
                double value[] = pv.getValueRef();
                double sum = 0.0D;
                for(int i = 0; i < value.length; i++)
                {
                    double ri = value[i] - target[i];
                    sum += weights[i] * ri * ri;
                }

                return sum;
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((VectorialPointValuePair)x0, (VectorialPointValuePair)x1);
            }

            final double val$target[];
            final double val$weights[];
            final MultiStartDifferentiableMultivariateVectorialOptimizer this$0;

            
            {
                this$0 = MultiStartDifferentiableMultivariateVectorialOptimizer.this;
                target = ad;
                weights = ad1;
                super();
            }
        }
);
        if(optima[0] == null)
            throw new OptimizationException("none of the {0} start points lead to convergence", new Object[] {
                Integer.valueOf(starts)
            });
        else
            return optima[0];
    }

    private static final long serialVersionUID = 0x7fc3a3e314fea27aL;
    private final DifferentiableMultivariateVectorialOptimizer optimizer;
    private int maxIterations;
    private int totalIterations;
    private int maxEvaluations;
    private int totalEvaluations;
    private int totalJacobianEvaluations;
    private int starts;
    private RandomVectorGenerator generator;
    private VectorialPointValuePair optima[];
}
