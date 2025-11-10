// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiStartUnivariateRealOptimizer.java

package org.apache.commons.math.optimization;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.UnivariateRealFunction;
import org.apache.commons.math.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math.optimization:
//            OptimizationException, UnivariateRealOptimizer, GoalType

public class MultiStartUnivariateRealOptimizer
    implements UnivariateRealOptimizer
{

    public MultiStartUnivariateRealOptimizer(UnivariateRealOptimizer optimizer, int starts, RandomGenerator generator)
    {
        this.optimizer = optimizer;
        totalIterations = 0;
        this.starts = starts;
        this.generator = generator;
        optima = null;
        setMaximalIterationCount(0x7fffffff);
        setMaxEvaluations(0x7fffffff);
    }

    public double getFunctionValue()
    {
        return optimizer.getFunctionValue();
    }

    public double getResult()
    {
        return optimizer.getResult();
    }

    public double getAbsoluteAccuracy()
    {
        return optimizer.getAbsoluteAccuracy();
    }

    public int getIterationCount()
    {
        return totalIterations;
    }

    public int getMaximalIterationCount()
    {
        return maxIterations;
    }

    public int getMaxEvaluations()
    {
        return maxEvaluations;
    }

    public int getEvaluations()
    {
        return totalEvaluations;
    }

    public double getRelativeAccuracy()
    {
        return optimizer.getRelativeAccuracy();
    }

    public void resetAbsoluteAccuracy()
    {
        optimizer.resetAbsoluteAccuracy();
    }

    public void resetMaximalIterationCount()
    {
        optimizer.resetMaximalIterationCount();
    }

    public void resetRelativeAccuracy()
    {
        optimizer.resetRelativeAccuracy();
    }

    public void setAbsoluteAccuracy(double accuracy)
    {
        optimizer.setAbsoluteAccuracy(accuracy);
    }

    public void setMaximalIterationCount(int count)
    {
        maxIterations = count;
    }

    public void setMaxEvaluations(int maxEvaluations)
    {
        this.maxEvaluations = maxEvaluations;
    }

    public void setRelativeAccuracy(double accuracy)
    {
        optimizer.setRelativeAccuracy(accuracy);
    }

    public double[] getOptima()
        throws IllegalStateException
    {
        if(optima == null)
            throw MathRuntimeException.createIllegalStateException("no optimum computed yet", new Object[0]);
        else
            return (double[])optima.clone();
    }

    public double[] getOptimaValues()
        throws IllegalStateException
    {
        if(optimaValues == null)
            throw MathRuntimeException.createIllegalStateException("no optimum computed yet", new Object[0]);
        else
            return (double[])optimaValues.clone();
    }

    public double optimize(UnivariateRealFunction f, GoalType goalType, double min, double max)
        throws ConvergenceException, FunctionEvaluationException
    {
        optima = new double[starts];
        optimaValues = new double[starts];
        totalIterations = 0;
        totalEvaluations = 0;
        for(int i = 0; i < starts; i++)
        {
            try
            {
                optimizer.setMaximalIterationCount(maxIterations - totalIterations);
                optimizer.setMaxEvaluations(maxEvaluations - totalEvaluations);
                double bound1 = i != 0 ? min + generator.nextDouble() * (max - min) : min;
                double bound2 = i != 0 ? min + generator.nextDouble() * (max - min) : max;
                optima[i] = optimizer.optimize(f, goalType, Math.min(bound1, bound2), Math.max(bound1, bound2));
                optimaValues[i] = optimizer.getFunctionValue();
            }
            catch(FunctionEvaluationException fee)
            {
                optima[i] = (0.0D / 0.0D);
                optimaValues[i] = (0.0D / 0.0D);
            }
            catch(ConvergenceException ce)
            {
                optima[i] = (0.0D / 0.0D);
                optimaValues[i] = (0.0D / 0.0D);
            }
            totalIterations += optimizer.getIterationCount();
            totalEvaluations += optimizer.getEvaluations();
        }

        int lastNaN = optima.length;
        for(int i = 0; i < lastNaN; i++)
            if(Double.isNaN(optima[i]))
            {
                optima[i] = optima[--lastNaN];
                optima[lastNaN + 1] = (0.0D / 0.0D);
                optimaValues[i] = optimaValues[--lastNaN];
                optimaValues[lastNaN + 1] = (0.0D / 0.0D);
            }

        double currX = optima[0];
        double currY = optimaValues[0];
        for(int j = 1; j < lastNaN; j++)
        {
            double prevY = currY;
            currX = optima[j];
            currY = optimaValues[j];
            if(!((goalType == GoalType.MAXIMIZE) ^ (currY < prevY)))
                continue;
            int i = j - 1;
            double mIX = optima[i];
            for(double mIY = optimaValues[i]; i >= 0 && (goalType == GoalType.MAXIMIZE) ^ (currY < mIY);)
            {
                optima[i + 1] = mIX;
                optimaValues[i + 1] = mIY;
                if(i-- != 0)
                {
                    mIX = optima[i];
                    mIY = optimaValues[i];
                } else
                {
                    mIX = (0.0D / 0.0D);
                    mIY = (0.0D / 0.0D);
                }
            }

            optima[i + 1] = currX;
            optimaValues[i + 1] = currY;
            currX = optima[j];
            currY = optimaValues[j];
        }

        if(Double.isNaN(optima[0]))
            throw new OptimizationException("none of the {0} start points lead to convergence", new Object[] {
                Integer.valueOf(starts)
            });
        else
            return optima[0];
    }

    public double optimize(UnivariateRealFunction f, GoalType goalType, double min, double max, double startValue)
        throws ConvergenceException, FunctionEvaluationException
    {
        return optimize(f, goalType, min, max);
    }

    private static final long serialVersionUID = 0x530938bcb6d6ef7bL;
    private final UnivariateRealOptimizer optimizer;
    private int maxIterations;
    private int maxEvaluations;
    private int totalIterations;
    private int totalEvaluations;
    private int starts;
    private RandomGenerator generator;
    private double optima[];
    private double optimaValues[];
}
