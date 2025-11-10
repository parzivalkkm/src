// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiStartUnivariateOptimizer.java

package org.apache.commons.math3.optim.univariate;

import java.util.Arrays;
import java.util.Comparator;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.optim.MaxEval;
import org.apache.commons.math3.optim.OptimizationData;
import org.apache.commons.math3.optim.nonlinear.scalar.GoalType;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.optim.univariate:
//            UnivariateOptimizer, SearchInterval, UnivariatePointValuePair

public class MultiStartUnivariateOptimizer extends UnivariateOptimizer
{

    public MultiStartUnivariateOptimizer(UnivariateOptimizer optimizer, int starts, RandomGenerator generator)
    {
        super(optimizer.getConvergenceChecker());
        maxEvalIndex = -1;
        searchIntervalIndex = -1;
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

    public UnivariatePointValuePair[] getOptima()
    {
        if(optima == null)
            throw new MathIllegalStateException(LocalizedFormats.NO_OPTIMUM_COMPUTED_YET, new Object[0]);
        else
            return (UnivariatePointValuePair[])optima.clone();
    }

    public transient UnivariatePointValuePair optimize(OptimizationData optData[])
    {
        optimData = optData;
        return super.optimize(optData);
    }

    protected UnivariatePointValuePair doOptimize()
    {
        for(int i = 0; i < optimData.length; i++)
        {
            if(optimData[i] instanceof MaxEval)
            {
                optimData[i] = null;
                maxEvalIndex = i;
                continue;
            }
            if(optimData[i] instanceof SearchInterval)
            {
                optimData[i] = null;
                searchIntervalIndex = i;
            }
        }

        if(maxEvalIndex == -1)
            throw new MathIllegalStateException();
        if(searchIntervalIndex == -1)
            throw new MathIllegalStateException();
        RuntimeException lastException = null;
        optima = new UnivariatePointValuePair[starts];
        totalEvaluations = 0;
        int maxEval = getMaxEvaluations();
        double min = getMin();
        double max = getMax();
        double startValue = getStartValue();
        for(int i = 0; i < starts; i++)
        {
            try
            {
                optimData[maxEvalIndex] = new MaxEval(maxEval - totalEvaluations);
                double s = i != 0 ? min + generator.nextDouble() * (max - min) : startValue;
                optimData[searchIntervalIndex] = new SearchInterval(min, max, s);
                optima[i] = optimizer.optimize(optimData);
            }
            catch(RuntimeException mue)
            {
                lastException = mue;
                optima[i] = null;
            }
            totalEvaluations += optimizer.getEvaluations();
        }

        sortPairs(getGoalType());
        if(optima[0] == null)
            throw lastException;
        else
            return optima[0];
    }

    private void sortPairs(final GoalType goal)
    {
        Arrays.sort(optima, new Comparator() {

            public int compare(UnivariatePointValuePair o1, UnivariatePointValuePair o2)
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
                    return goal != GoalType.MINIMIZE ? Double.compare(v2, v1) : Double.compare(v1, v2);
                }
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((UnivariatePointValuePair)x0, (UnivariatePointValuePair)x1);
            }

            final GoalType val$goal;
            final MultiStartUnivariateOptimizer this$0;

            
            {
                this$0 = MultiStartUnivariateOptimizer.this;
                goal = goaltype;
                super();
            }
        }
);
    }

    protected volatile Object doOptimize()
    {
        return doOptimize();
    }

    public volatile Object optimize(OptimizationData x0[])
        throws TooManyEvaluationsException, TooManyIterationsException
    {
        return optimize(x0);
    }

    private final UnivariateOptimizer optimizer;
    private int totalEvaluations;
    private int starts;
    private RandomGenerator generator;
    private UnivariatePointValuePair optima[];
    private OptimizationData optimData[];
    private int maxEvalIndex;
    private int searchIntervalIndex;
}
