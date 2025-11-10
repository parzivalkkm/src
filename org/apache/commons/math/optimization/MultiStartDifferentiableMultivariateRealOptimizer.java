// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiStartDifferentiableMultivariateRealOptimizer.java

package org.apache.commons.math.optimization;

import java.util.Arrays;
import java.util.Comparator;
import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.analysis.DifferentiableMultivariateRealFunction;
import org.apache.commons.math.random.RandomVectorGenerator;

// Referenced classes of package org.apache.commons.math.optimization:
//            RealPointValuePair, OptimizationException, DifferentiableMultivariateRealOptimizer, RealConvergenceChecker, 
//            GoalType

public class MultiStartDifferentiableMultivariateRealOptimizer
    implements DifferentiableMultivariateRealOptimizer
{

    public MultiStartDifferentiableMultivariateRealOptimizer(DifferentiableMultivariateRealOptimizer optimizer, int starts, RandomVectorGenerator generator)
    {
        this.optimizer = optimizer;
        totalIterations = 0;
        totalEvaluations = 0;
        totalGradientEvaluations = 0;
        this.starts = starts;
        this.generator = generator;
        optima = null;
        setMaxIterations(0x7fffffff);
        setMaxEvaluations(0x7fffffff);
    }

    public RealPointValuePair[] getOptima()
        throws IllegalStateException
    {
        if(optima == null)
            throw MathRuntimeException.createIllegalStateException("no optimum computed yet", new Object[0]);
        else
            return (RealPointValuePair[])optima.clone();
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

    public int getGradientEvaluations()
    {
        return totalGradientEvaluations;
    }

    public void setConvergenceChecker(RealConvergenceChecker checker)
    {
        optimizer.setConvergenceChecker(checker);
    }

    public RealConvergenceChecker getConvergenceChecker()
    {
        return optimizer.getConvergenceChecker();
    }

    public RealPointValuePair optimize(DifferentiableMultivariateRealFunction f, final GoalType goalType, double startPoint[])
        throws FunctionEvaluationException, OptimizationException
    {
        optima = new RealPointValuePair[starts];
        totalIterations = 0;
        totalEvaluations = 0;
        totalGradientEvaluations = 0;
        for(int i = 0; i < starts; i++)
        {
            try
            {
                optimizer.setMaxIterations(maxIterations - totalIterations);
                optimizer.setMaxEvaluations(maxEvaluations - totalEvaluations);
                optima[i] = optimizer.optimize(f, goalType, i != 0 ? generator.nextVector() : startPoint);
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
            totalGradientEvaluations += optimizer.getGradientEvaluations();
        }

        Arrays.sort(optima, new Comparator() {

            public int compare(RealPointValuePair o1, RealPointValuePair o2)
            {
                if(o1 == null)
                    return o2 != null ? 1 : 0;
                if(o2 == null)
                {
                    return -1;
                } else
                {
                    double v1 = o1.getValue();
                    double v2 = o2.getValue();
                    return goalType != GoalType.MINIMIZE ? Double.compare(v2, v1) : Double.compare(v1, v2);
                }
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((RealPointValuePair)x0, (RealPointValuePair)x1);
            }

            final GoalType val$goalType;
            final MultiStartDifferentiableMultivariateRealOptimizer this$0;

            
            {
                this$0 = MultiStartDifferentiableMultivariateRealOptimizer.this;
                goalType = goaltype;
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

    private final DifferentiableMultivariateRealOptimizer optimizer;
    private int maxIterations;
    private int totalIterations;
    private int maxEvaluations;
    private int totalEvaluations;
    private int totalGradientEvaluations;
    private int starts;
    private RandomVectorGenerator generator;
    private RealPointValuePair optima[];
}
