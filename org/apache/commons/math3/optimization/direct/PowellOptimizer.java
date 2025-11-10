// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PowellOptimizer.java

package org.apache.commons.math3.optimization.direct;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.optimization.*;
import org.apache.commons.math3.optimization.univariate.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.optimization.direct:
//            BaseAbstractMultivariateOptimizer

/**
 * @deprecated Class PowellOptimizer is deprecated
 */

public class PowellOptimizer extends BaseAbstractMultivariateOptimizer
    implements MultivariateOptimizer
{
    private class LineSearch extends BrentOptimizer
    {

        public UnivariatePointValuePair search(final double p[], final double d[])
        {
            final int n = p.length;
            UnivariateFunction f = new UnivariateFunction() {

                public double value(double alpha)
                {
                    double x[] = new double[n];
                    for(int i = 0; i < n; i++)
                        x[i] = p[i] + alpha * d[i];

                    double obj = computeObjectiveValue(x);
                    return obj;
                }

                final int val$n;
                final double val$p[];
                final double val$d[];
                final LineSearch this$1;

                
                {
                    this$1 = LineSearch.this;
                    n = i;
                    p = ad;
                    d = ad1;
                    super();
                }
            }
;
            GoalType goal = getGoalType();
            bracket.search(f, goal, 0.0D, 1.0D);
            return optimize(0x7fffffff, f, goal, bracket.getLo(), bracket.getHi(), bracket.getMid());
        }

        private static final double REL_TOL_UNUSED = 1.0000000000000001E-015D;
        private static final double ABS_TOL_UNUSED = 4.9406564584124654E-324D;
        private final BracketFinder bracket = new BracketFinder();
        final PowellOptimizer this$0;

        LineSearch(double rel, double abs)
        {
            this$0 = PowellOptimizer.this;
            super(1.0000000000000001E-015D, 4.9406564584124654E-324D, new SimpleUnivariateValueChecker(rel, abs));
        }
    }


    public PowellOptimizer(double rel, double abs, ConvergenceChecker checker)
    {
        this(rel, abs, FastMath.sqrt(rel), FastMath.sqrt(abs), checker);
    }

    public PowellOptimizer(double rel, double abs, double lineRel, double lineAbs, ConvergenceChecker checker)
    {
        super(checker);
        if(rel < MIN_RELATIVE_TOLERANCE)
            throw new NumberIsTooSmallException(Double.valueOf(rel), Double.valueOf(MIN_RELATIVE_TOLERANCE), true);
        if(abs <= 0.0D)
        {
            throw new NotStrictlyPositiveException(Double.valueOf(abs));
        } else
        {
            relativeThreshold = rel;
            absoluteThreshold = abs;
            line = new LineSearch(lineRel, lineAbs);
            return;
        }
    }

    public PowellOptimizer(double rel, double abs)
    {
        this(rel, abs, null);
    }

    public PowellOptimizer(double rel, double abs, double lineRel, double lineAbs)
    {
        this(rel, abs, lineRel, lineAbs, null);
    }

    protected PointValuePair doOptimize()
    {
        GoalType goal = getGoalType();
        double guess[] = getStartPoint();
        int n = guess.length;
        double direc[][] = new double[n][n];
        for(int i = 0; i < n; i++)
            direc[i][i] = 1.0D;

        ConvergenceChecker checker = getConvergenceChecker();
        double x[] = guess;
        double fVal = computeObjectiveValue(x);
        double x1[] = (double[])x.clone();
        int iter = 0;
        do
        {
            int bigInd;
            double alphaMin;
            double d[];
            double t;
            do
            {
                double fX;
                double fX2;
                double delta;
                do
                {
                    iter++;
                    fX = fVal;
                    fX2 = 0.0D;
                    delta = 0.0D;
                    bigInd = 0;
                    alphaMin = 0.0D;
                    for(int i = 0; i < n; i++)
                    {
                        double d[] = MathArrays.copyOf(direc[i]);
                        fX2 = fVal;
                        UnivariatePointValuePair optimum = line.search(x, d);
                        fVal = optimum.getValue();
                        alphaMin = optimum.getPoint();
                        double result[][] = newPointAndDirection(x, d, alphaMin);
                        x = result[0];
                        if(fX2 - fVal > delta)
                        {
                            delta = fX2 - fVal;
                            bigInd = i;
                        }
                    }

                    boolean stop = 2D * (fX - fVal) <= relativeThreshold * (FastMath.abs(fX) + FastMath.abs(fVal)) + absoluteThreshold;
                    PointValuePair previous = new PointValuePair(x1, fX);
                    PointValuePair current = new PointValuePair(x, fVal);
                    if(!stop && checker != null)
                        stop = checker.converged(iter, previous, current);
                    if(stop)
                        if(goal == GoalType.MINIMIZE)
                            return fVal >= fX ? previous : current;
                        else
                            return fVal <= fX ? previous : current;
                    d = new double[n];
                    double x2[] = new double[n];
                    for(int i = 0; i < n; i++)
                    {
                        d[i] = x[i] - x1[i];
                        x2[i] = 2D * x[i] - x1[i];
                    }

                    x1 = (double[])x.clone();
                    fX2 = computeObjectiveValue(x2);
                } while(fX <= fX2);
                t = 2D * ((fX + fX2) - 2D * fVal);
                double temp = fX - fVal - delta;
                t *= temp * temp;
                temp = fX - fX2;
                t -= delta * temp * temp;
            } while(t >= 0.0D);
            UnivariatePointValuePair optimum = line.search(x, d);
            fVal = optimum.getValue();
            alphaMin = optimum.getPoint();
            double result[][] = newPointAndDirection(x, d, alphaMin);
            x = result[0];
            int lastInd = n - 1;
            direc[bigInd] = direc[lastInd];
            direc[lastInd] = result[1];
        } while(true);
    }

    private double[][] newPointAndDirection(double p[], double d[], double optimum)
    {
        int n = p.length;
        double nP[] = new double[n];
        double nD[] = new double[n];
        for(int i = 0; i < n; i++)
        {
            nD[i] = d[i] * optimum;
            nP[i] = p[i] + nD[i];
        }

        double result[][] = new double[2][];
        result[0] = nP;
        result[1] = nD;
        return result;
    }

    private static final double MIN_RELATIVE_TOLERANCE = 2D * FastMath.ulp(1.0D);
    private final double relativeThreshold;
    private final double absoluteThreshold;
    private final LineSearch line;

}
