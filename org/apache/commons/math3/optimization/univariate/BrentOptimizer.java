// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BrentOptimizer.java

package org.apache.commons.math3.optimization.univariate;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.optimization.ConvergenceChecker;
import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.optimization.univariate:
//            BaseAbstractUnivariateOptimizer, UnivariatePointValuePair

/**
 * @deprecated Class BrentOptimizer is deprecated
 */

public class BrentOptimizer extends BaseAbstractUnivariateOptimizer
{

    public BrentOptimizer(double rel, double abs, ConvergenceChecker checker)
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
            return;
        }
    }

    public BrentOptimizer(double rel, double abs)
    {
        this(rel, abs, null);
    }

    protected UnivariatePointValuePair doOptimize()
    {
        boolean isMinim = getGoalType() == GoalType.MINIMIZE;
        double lo = getMin();
        double mid = getStartValue();
        double hi = getMax();
        ConvergenceChecker checker = getConvergenceChecker();
        double a;
        double b;
        if(lo < hi)
        {
            a = lo;
            b = hi;
        } else
        {
            a = hi;
            b = lo;
        }
        double x = mid;
        double v = x;
        double w = x;
        double d = 0.0D;
        double e = 0.0D;
        double fx = computeObjectiveValue(x);
        if(!isMinim)
            fx = -fx;
        double fv = fx;
        double fw = fx;
        UnivariatePointValuePair previous = null;
        UnivariatePointValuePair current = new UnivariatePointValuePair(x, isMinim ? fx : -fx);
        UnivariatePointValuePair best = current;
        int iter = 0;
        do
        {
            double m = 0.5D * (a + b);
            double tol1 = relativeThreshold * FastMath.abs(x) + absoluteThreshold;
            double tol2 = 2D * tol1;
            boolean stop = FastMath.abs(x - m) <= tol2 - 0.5D * (b - a);
            if(!stop)
            {
                double p = 0.0D;
                double q = 0.0D;
                double r = 0.0D;
                double u = 0.0D;
                if(FastMath.abs(e) > tol1)
                {
                    r = (x - w) * (fx - fv);
                    q = (x - v) * (fx - fw);
                    p = (x - v) * q - (x - w) * r;
                    q = 2D * (q - r);
                    if(q > 0.0D)
                        p = -p;
                    else
                        q = -q;
                    r = e;
                    e = d;
                    if(p > q * (a - x) && p < q * (b - x) && FastMath.abs(p) < FastMath.abs(0.5D * q * r))
                    {
                        d = p / q;
                        u = x + d;
                        if(u - a < tol2 || b - u < tol2)
                            if(x <= m)
                                d = tol1;
                            else
                                d = -tol1;
                    } else
                    {
                        if(x < m)
                            e = b - x;
                        else
                            e = a - x;
                        d = GOLDEN_SECTION * e;
                    }
                } else
                {
                    if(x < m)
                        e = b - x;
                    else
                        e = a - x;
                    d = GOLDEN_SECTION * e;
                }
                if(FastMath.abs(d) < tol1)
                {
                    if(d >= 0.0D)
                        u = x + tol1;
                    else
                        u = x - tol1;
                } else
                {
                    u = x + d;
                }
                double fu = computeObjectiveValue(u);
                if(!isMinim)
                    fu = -fu;
                previous = current;
                current = new UnivariatePointValuePair(u, isMinim ? fu : -fu);
                best = best(best, best(previous, current, isMinim), isMinim);
                if(checker != null && checker.converged(iter, previous, current))
                    return best;
                if(fu <= fx)
                {
                    if(u < x)
                        b = x;
                    else
                        a = x;
                    v = w;
                    fv = fw;
                    w = x;
                    fw = fx;
                    x = u;
                    fx = fu;
                } else
                {
                    if(u < x)
                        a = u;
                    else
                        b = u;
                    if(fu <= fw || Precision.equals(w, x))
                    {
                        v = w;
                        fv = fw;
                        w = u;
                        fw = fu;
                    } else
                    if(fu <= fv || Precision.equals(v, x) || Precision.equals(v, w))
                    {
                        v = u;
                        fv = fu;
                    }
                }
            } else
            {
                return best(best, best(previous, current, isMinim), isMinim);
            }
            iter++;
        } while(true);
    }

    private UnivariatePointValuePair best(UnivariatePointValuePair a, UnivariatePointValuePair b, boolean isMinim)
    {
        if(a == null)
            return b;
        if(b == null)
            return a;
        if(isMinim)
            return a.getValue() > b.getValue() ? b : a;
        else
            return a.getValue() < b.getValue() ? b : a;
    }

    private static final double GOLDEN_SECTION = 0.5D * (3D - FastMath.sqrt(5D));
    private static final double MIN_RELATIVE_TOLERANCE = 2D * FastMath.ulp(1.0D);
    private final double relativeThreshold;
    private final double absoluteThreshold;

}
