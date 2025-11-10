// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineSearch.java

package org.apache.commons.math3.optim.nonlinear.scalar;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.optim.MaxEval;
import org.apache.commons.math3.optim.OptimizationData;
import org.apache.commons.math3.optim.univariate.*;

// Referenced classes of package org.apache.commons.math3.optim.nonlinear.scalar:
//            MultivariateOptimizer

public class LineSearch
{

    public LineSearch(MultivariateOptimizer optimizer, double relativeTolerance, double absoluteTolerance, double initialBracketingRange)
    {
        mainOptimizer = optimizer;
        lineOptimizer = new BrentOptimizer(1.0000000000000001E-015D, 4.9406564584124654E-324D, new SimpleUnivariateValueChecker(relativeTolerance, absoluteTolerance));
        this.initialBracketingRange = initialBracketingRange;
    }

    public UnivariatePointValuePair search(final double startPoint[], final double direction[])
    {
        final int n = startPoint.length;
        UnivariateFunction f = new UnivariateFunction() {

            public double value(double alpha)
            {
                double x[] = new double[n];
                for(int i = 0; i < n; i++)
                    x[i] = startPoint[i] + alpha * direction[i];

                double obj = mainOptimizer.computeObjectiveValue(x);
                return obj;
            }

            final int val$n;
            final double val$startPoint[];
            final double val$direction[];
            final LineSearch this$0;

            
            {
                this$0 = LineSearch.this;
                n = i;
                startPoint = ad;
                direction = ad1;
                super();
            }
        }
;
        GoalType goal = mainOptimizer.getGoalType();
        bracket.search(f, goal, 0.0D, initialBracketingRange);
        return lineOptimizer.optimize(new OptimizationData[] {
            new MaxEval(0x7fffffff), new UnivariateObjectiveFunction(f), goal, new SearchInterval(bracket.getLo(), bracket.getHi(), bracket.getMid())
        });
    }

    private static final double REL_TOL_UNUSED = 1.0000000000000001E-015D;
    private static final double ABS_TOL_UNUSED = 4.9406564584124654E-324D;
    private final UnivariateOptimizer lineOptimizer;
    private final BracketFinder bracket = new BracketFinder();
    private final double initialBracketingRange;
    private final MultivariateOptimizer mainOptimizer;

}
