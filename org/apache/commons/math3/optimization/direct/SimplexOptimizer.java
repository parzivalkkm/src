// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimplexOptimizer.java

package org.apache.commons.math3.optimization.direct;

import java.util.Comparator;
import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.optimization.*;

// Referenced classes of package org.apache.commons.math3.optimization.direct:
//            BaseAbstractMultivariateOptimizer, AbstractSimplex

/**
 * @deprecated Class SimplexOptimizer is deprecated
 */

public class SimplexOptimizer extends BaseAbstractMultivariateOptimizer
    implements MultivariateOptimizer
{

    /**
     * @deprecated Method SimplexOptimizer is deprecated
     */

    public SimplexOptimizer()
    {
        this(((ConvergenceChecker) (new SimpleValueChecker())));
    }

    public SimplexOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    public SimplexOptimizer(double rel, double abs)
    {
        this(((ConvergenceChecker) (new SimpleValueChecker(rel, abs))));
    }

    /**
     * @deprecated Method setSimplex is deprecated
     */

    public void setSimplex(AbstractSimplex simplex)
    {
        parseOptimizationData(new OptimizationData[] {
            simplex
        });
    }

    protected transient PointValuePair optimizeInternal(int maxEval, MultivariateFunction f, GoalType goalType, OptimizationData optData[])
    {
        parseOptimizationData(optData);
        return super.optimizeInternal(maxEval, f, goalType, optData);
    }

    private transient void parseOptimizationData(OptimizationData optData[])
    {
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof AbstractSimplex)
                simplex = (AbstractSimplex)data;
        }

    }

    protected PointValuePair doOptimize()
    {
        if(simplex == null)
            throw new NullArgumentException();
        MultivariateFunction evalFunc = new MultivariateFunction() {

            public double value(double point[])
            {
                return computeObjectiveValue(point);
            }

            final SimplexOptimizer this$0;

            
            {
                this$0 = SimplexOptimizer.this;
                super();
            }
        }
;
        final boolean isMinim = getGoalType() == GoalType.MINIMIZE;
        Comparator comparator = new Comparator() {

            public int compare(PointValuePair o1, PointValuePair o2)
            {
                double v1 = ((Double)o1.getValue()).doubleValue();
                double v2 = ((Double)o2.getValue()).doubleValue();
                return isMinim ? Double.compare(v1, v2) : Double.compare(v2, v1);
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((PointValuePair)x0, (PointValuePair)x1);
            }

            final boolean val$isMinim;
            final SimplexOptimizer this$0;

            
            {
                this$0 = SimplexOptimizer.this;
                isMinim = flag;
                super();
            }
        }
;
        simplex.build(getStartPoint());
        simplex.evaluate(evalFunc, comparator);
        PointValuePair previous[] = null;
        int iteration = 0;
        ConvergenceChecker checker = getConvergenceChecker();
        do
        {
            if(iteration > 0)
            {
                boolean converged = true;
                for(int i = 0; i < simplex.getSize(); i++)
                {
                    PointValuePair prev = previous[i];
                    converged = converged && checker.converged(iteration, prev, simplex.getPoint(i));
                }

                if(converged)
                    return simplex.getPoint(0);
            }
            previous = simplex.getPoints();
            simplex.iterate(evalFunc, comparator);
            iteration++;
        } while(true);
    }

    private AbstractSimplex simplex;
}
