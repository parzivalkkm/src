// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMultivariateMultiStartOptimizer.java

package org.apache.commons.math3.optimization;

import java.util.Arrays;
import java.util.Comparator;
import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomVectorGenerator;

// Referenced classes of package org.apache.commons.math3.optimization:
//            PointValuePair, BaseMultivariateOptimizer, ConvergenceChecker, GoalType

/**
 * @deprecated Class BaseMultivariateMultiStartOptimizer is deprecated
 */

public class BaseMultivariateMultiStartOptimizer
    implements BaseMultivariateOptimizer
{

    protected BaseMultivariateMultiStartOptimizer(BaseMultivariateOptimizer optimizer, int starts, RandomVectorGenerator generator)
    {
        if(optimizer == null || generator == null)
            throw new NullArgumentException();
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

    public PointValuePair[] getOptima()
    {
        if(optima == null)
            throw new MathIllegalStateException(LocalizedFormats.NO_OPTIMUM_COMPUTED_YET, new Object[0]);
        else
            return (PointValuePair[])optima.clone();
    }

    public int getMaxEvaluations()
    {
        return maxEvaluations;
    }

    public int getEvaluations()
    {
        return totalEvaluations;
    }

    public ConvergenceChecker getConvergenceChecker()
    {
        return optimizer.getConvergenceChecker();
    }

    public PointValuePair optimize(int maxEval, MultivariateFunction f, GoalType goal, double startPoint[])
    {
        maxEvaluations = maxEval;
        RuntimeException lastException = null;
        optima = new PointValuePair[starts];
        totalEvaluations = 0;
        for(int i = 0; i < starts; i++)
        {
            try
            {
                optima[i] = optimizer.optimize(maxEval - totalEvaluations, f, goal, i != 0 ? generator.nextVector() : startPoint);
            }
            catch(RuntimeException mue)
            {
                lastException = mue;
                optima[i] = null;
            }
            totalEvaluations += optimizer.getEvaluations();
        }

        sortPairs(goal);
        if(optima[0] == null)
            throw lastException;
        else
            return optima[0];
    }

    private void sortPairs(final GoalType goal)
    {
        Arrays.sort(optima, new Comparator() {

            public int compare(PointValuePair o1, PointValuePair o2)
            {
                if(o1 == null)
                    return o2 != null ? 1 : 0;
                if(o2 == null)
                {
                    return -1;
                } else
                {
                    double v1 = ((Double)o1.getValue()).doubleValue();
                    double v2 = ((Double)o2.getValue()).doubleValue();
                    return goal != GoalType.MINIMIZE ? Double.compare(v2, v1) : Double.compare(v1, v2);
                }
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((PointValuePair)x0, (PointValuePair)x1);
            }

            final GoalType val$goal;
            final BaseMultivariateMultiStartOptimizer this$0;

            
            {
                this$0 = BaseMultivariateMultiStartOptimizer.this;
                goal = goaltype;
                super();
            }
        }
);
    }

    private final BaseMultivariateOptimizer optimizer;
    private int maxEvaluations;
    private int totalEvaluations;
    private int starts;
    private RandomVectorGenerator generator;
    private PointValuePair optima[];
}
