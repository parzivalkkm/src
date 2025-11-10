// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMultiStartMultivariateOptimizer.java

package org.apache.commons.math3.optim;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.random.RandomVectorGenerator;

// Referenced classes of package org.apache.commons.math3.optim:
//            BaseMultivariateOptimizer, MaxEval, InitialGuess, OptimizationData

public abstract class BaseMultiStartMultivariateOptimizer extends BaseMultivariateOptimizer
{

    public BaseMultiStartMultivariateOptimizer(BaseMultivariateOptimizer optimizer, int starts, RandomVectorGenerator generator)
    {
        super(optimizer.getConvergenceChecker());
        maxEvalIndex = -1;
        initialGuessIndex = -1;
        if(starts < 1)
        {
            throw new NotStrictlyPositiveException(Integer.valueOf(starts));
        } else
        {
            this.optimizer = optimizer;
            this.starts = starts;
            this.generator = generator;
            return;
        }
    }

    public int getEvaluations()
    {
        return totalEvaluations;
    }

    public abstract Object[] getOptima();

    public transient Object optimize(OptimizationData optData[])
    {
        optimData = optData;
        return super.optimize(optData);
    }

    protected Object doOptimize()
    {
        for(int i = 0; i < optimData.length; i++)
        {
            if(optimData[i] instanceof MaxEval)
            {
                optimData[i] = null;
                maxEvalIndex = i;
            }
            if(optimData[i] instanceof InitialGuess)
            {
                optimData[i] = null;
                initialGuessIndex = i;
            }
        }

        if(maxEvalIndex == -1)
            throw new MathIllegalStateException();
        if(initialGuessIndex == -1)
            throw new MathIllegalStateException();
        RuntimeException lastException = null;
        totalEvaluations = 0;
        clear();
        int maxEval = getMaxEvaluations();
        double min[] = getLowerBound();
        double max[] = getUpperBound();
        double startPoint[] = getStartPoint();
        for(int i = 0; i < starts; i++)
        {
            try
            {
                optimData[maxEvalIndex] = new MaxEval(maxEval - totalEvaluations);
                double s[] = null;
                if(i == 0)
                {
                    s = startPoint;
                } else
                {
                    int attempts = 0;
                    while(s == null) 
                    {
                        if(attempts++ >= getMaxEvaluations())
                            throw new TooManyEvaluationsException(Integer.valueOf(getMaxEvaluations()));
                        s = generator.nextVector();
                        int k = 0;
                        while(s != null && k < s.length) 
                        {
                            if(min != null && s[k] < min[k] || max != null && s[k] > max[k])
                                s = null;
                            k++;
                        }
                    }
                }
                optimData[initialGuessIndex] = new InitialGuess(s);
                Object result = optimizer.optimize(optimData);
                store(result);
            }
            catch(RuntimeException mue)
            {
                lastException = mue;
            }
            totalEvaluations += optimizer.getEvaluations();
        }

        Object optima[] = getOptima();
        if(optima.length == 0)
            throw lastException;
        else
            return optima[0];
    }

    protected abstract void store(Object obj);

    protected abstract void clear();

    private final BaseMultivariateOptimizer optimizer;
    private int totalEvaluations;
    private int starts;
    private RandomVectorGenerator generator;
    private OptimizationData optimData[];
    private int maxEvalIndex;
    private int initialGuessIndex;
}
