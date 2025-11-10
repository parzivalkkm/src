// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateMultiStartOptimizer.java

package org.apache.commons.math3.optimization.univariate;

import java.util.Arrays;
import java.util.Comparator;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.optimization.ConvergenceChecker;
import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.optimization.univariate:
//            UnivariatePointValuePair, BaseUnivariateOptimizer

/**
 * @deprecated Class UnivariateMultiStartOptimizer is deprecated
 */

public class UnivariateMultiStartOptimizer
    implements BaseUnivariateOptimizer
{

    public UnivariateMultiStartOptimizer(BaseUnivariateOptimizer optimizer, int starts, RandomGenerator generator)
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

    public ConvergenceChecker getConvergenceChecker()
    {
        return optimizer.getConvergenceChecker();
    }

    public int getMaxEvaluations()
    {
        return maxEvaluations;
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

    public UnivariatePointValuePair optimize(int maxEval, UnivariateFunction f, GoalType goal, double min, double max)
    {
        return optimize(maxEval, f, goal, min, max, min + 0.5D * (max - min));
    }

    public UnivariatePointValuePair optimize(int maxEval, UnivariateFunction f, GoalType goal, double min, double max, 
            double startValue)
    {
        RuntimeException lastException = null;
        optima = new UnivariatePointValuePair[starts];
        totalEvaluations = 0;
        for(int i = 0; i < starts; i++)
        {
            try
            {
                double s = i != 0 ? min + generator.nextDouble() * (max - min) : startValue;
                optima[i] = optimizer.optimize(maxEval - totalEvaluations, f, goal, min, max, s);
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
            final UnivariateMultiStartOptimizer this$0;

            
            {
                this$0 = UnivariateMultiStartOptimizer.this;
                goal = goaltype;
                super();
            }
        }
);
    }

    private final BaseUnivariateOptimizer optimizer;
    private int maxEvaluations;
    private int totalEvaluations;
    private int starts;
    private RandomGenerator generator;
    private UnivariatePointValuePair optima[];
}
