// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMultivariateVectorMultiStartOptimizer.java

package org.apache.commons.math3.optimization;

import java.util.Arrays;
import java.util.Comparator;
import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomVectorGenerator;

// Referenced classes of package org.apache.commons.math3.optimization:
//            PointVectorValuePair, BaseMultivariateVectorOptimizer, ConvergenceChecker

/**
 * @deprecated Class BaseMultivariateVectorMultiStartOptimizer is deprecated
 */

public class BaseMultivariateVectorMultiStartOptimizer
    implements BaseMultivariateVectorOptimizer
{

    protected BaseMultivariateVectorMultiStartOptimizer(BaseMultivariateVectorOptimizer optimizer, int starts, RandomVectorGenerator generator)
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

    public PointVectorValuePair[] getOptima()
    {
        if(optima == null)
            throw new MathIllegalStateException(LocalizedFormats.NO_OPTIMUM_COMPUTED_YET, new Object[0]);
        else
            return (PointVectorValuePair[])optima.clone();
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

    public PointVectorValuePair optimize(int maxEval, MultivariateVectorFunction f, double target[], double weights[], double startPoint[])
    {
        maxEvaluations = maxEval;
        RuntimeException lastException = null;
        optima = new PointVectorValuePair[starts];
        totalEvaluations = 0;
        for(int i = 0; i < starts; i++)
        {
            try
            {
                optima[i] = optimizer.optimize(maxEval - totalEvaluations, f, target, weights, i != 0 ? generator.nextVector() : startPoint);
            }
            catch(ConvergenceException oe)
            {
                optima[i] = null;
            }
            catch(RuntimeException mue)
            {
                lastException = mue;
                optima[i] = null;
            }
            totalEvaluations += optimizer.getEvaluations();
        }

        sortPairs(target, weights);
        if(optima[0] == null)
            throw lastException;
        else
            return optima[0];
    }

    private void sortPairs(final double target[], final double weights[])
    {
        Arrays.sort(optima, new Comparator() {

            public int compare(PointVectorValuePair o1, PointVectorValuePair o2)
            {
                if(o1 == null)
                    return o2 != null ? 1 : 0;
                if(o2 == null)
                    return -1;
                else
                    return Double.compare(weightedResidual(o1), weightedResidual(o2));
            }

            private double weightedResidual(PointVectorValuePair pv)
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
                return compare((PointVectorValuePair)x0, (PointVectorValuePair)x1);
            }

            final double val$target[];
            final double val$weights[];
            final BaseMultivariateVectorMultiStartOptimizer this$0;

            
            {
                this$0 = BaseMultivariateVectorMultiStartOptimizer.this;
                target = ad;
                weights = ad1;
                super();
            }
        }
);
    }

    private final BaseMultivariateVectorOptimizer optimizer;
    private int maxEvaluations;
    private int totalEvaluations;
    private int starts;
    private RandomVectorGenerator generator;
    private PointVectorValuePair optima[];
}
