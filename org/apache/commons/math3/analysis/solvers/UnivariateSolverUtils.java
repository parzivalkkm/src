// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateSolverUtils.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            BrentSolver, UnivariateSolver, AllowedSolution, BracketedUnivariateSolver

public class UnivariateSolverUtils
{

    private UnivariateSolverUtils()
    {
    }

    public static double solve(UnivariateFunction function, double x0, double x1)
        throws NullArgumentException, NoBracketingException
    {
        if(function == null)
        {
            throw new NullArgumentException(LocalizedFormats.FUNCTION, new Object[0]);
        } else
        {
            UnivariateSolver solver = new BrentSolver();
            return solver.solve(0x7fffffff, function, x0, x1);
        }
    }

    public static double solve(UnivariateFunction function, double x0, double x1, double absoluteAccuracy)
        throws NullArgumentException, NoBracketingException
    {
        if(function == null)
        {
            throw new NullArgumentException(LocalizedFormats.FUNCTION, new Object[0]);
        } else
        {
            UnivariateSolver solver = new BrentSolver(absoluteAccuracy);
            return solver.solve(0x7fffffff, function, x0, x1);
        }
    }

    public static double forceSide(int maxEval, UnivariateFunction f, BracketedUnivariateSolver bracketing, double baseRoot, double min, double max, AllowedSolution allowedSolution)
        throws NoBracketingException
    {
        if(allowedSolution == AllowedSolution.ANY_SIDE)
            return baseRoot;
        double step = FastMath.max(bracketing.getAbsoluteAccuracy(), FastMath.abs(baseRoot * bracketing.getRelativeAccuracy()));
        double xLo = FastMath.max(min, baseRoot - step);
        double fLo = f.value(xLo);
        double xHi = FastMath.min(max, baseRoot + step);
        double fHi = f.value(xHi);
        int remainingEval = maxEval - 2;
        do
        {
            if(remainingEval <= 0)
                break;
            if(fLo >= 0.0D && fHi <= 0.0D || fLo <= 0.0D && fHi >= 0.0D)
                return bracketing.solve(remainingEval, f, xLo, xHi, baseRoot, allowedSolution);
            boolean changeLo = false;
            boolean changeHi = false;
            if(fLo < fHi)
            {
                if(fLo >= 0.0D)
                    changeLo = true;
                else
                    changeHi = true;
            } else
            if(fLo > fHi)
            {
                if(fLo <= 0.0D)
                    changeLo = true;
                else
                    changeHi = true;
            } else
            {
                changeLo = true;
                changeHi = true;
            }
            if(changeLo)
            {
                xLo = FastMath.max(min, xLo - step);
                fLo = f.value(xLo);
                remainingEval--;
            }
            if(changeHi)
            {
                xHi = FastMath.min(max, xHi + step);
                fHi = f.value(xHi);
                remainingEval--;
            }
        } while(true);
        throw new NoBracketingException(LocalizedFormats.FAILED_BRACKETING, xLo, xHi, fLo, fHi, new Object[] {
            Integer.valueOf(maxEval - remainingEval), Integer.valueOf(maxEval), Double.valueOf(baseRoot), Double.valueOf(min), Double.valueOf(max)
        });
    }

    public static double[] bracket(UnivariateFunction function, double initial, double lowerBound, double upperBound)
        throws NullArgumentException, NotStrictlyPositiveException, NoBracketingException
    {
        return bracket(function, initial, lowerBound, upperBound, 1.0D, 1.0D, 0x7fffffff);
    }

    public static double[] bracket(UnivariateFunction function, double initial, double lowerBound, double upperBound, int maximumIterations)
        throws NullArgumentException, NotStrictlyPositiveException, NoBracketingException
    {
        return bracket(function, initial, lowerBound, upperBound, 1.0D, 1.0D, maximumIterations);
    }

    public static double[] bracket(UnivariateFunction function, double initial, double lowerBound, double upperBound, double q, double r, int maximumIterations)
        throws NoBracketingException
    {
        if(function == null)
            throw new NullArgumentException(LocalizedFormats.FUNCTION, new Object[0]);
        if(q <= 0.0D)
            throw new NotStrictlyPositiveException(Double.valueOf(q));
        if(maximumIterations <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.INVALID_MAX_ITERATIONS, Integer.valueOf(maximumIterations));
        verifySequence(lowerBound, initial, upperBound);
        double a = initial;
        double b = initial;
        double fa = (0.0D / 0.0D);
        double fb = (0.0D / 0.0D);
        double delta = 0.0D;
        for(int numIterations = 0; numIterations < maximumIterations && (a > lowerBound || b > upperBound); numIterations++)
        {
            double previousA = a;
            double previousFa = fa;
            double previousB = b;
            double previousFb = fb;
            delta = r * delta + q;
            a = FastMath.max(initial - delta, lowerBound);
            b = FastMath.min(initial + delta, upperBound);
            fa = function.value(a);
            fb = function.value(b);
            if(numIterations == 0)
            {
                if(fa * fb <= 0.0D)
                    return (new double[] {
                        a, b
                    });
                continue;
            }
            if(fa * previousFa <= 0.0D)
                return (new double[] {
                    a, previousA
                });
            if(fb * previousFb <= 0.0D)
                return (new double[] {
                    previousB, b
                });
        }

        throw new NoBracketingException(a, b, fa, fb);
    }

    public static double midpoint(double a, double b)
    {
        return (a + b) * 0.5D;
    }

    public static boolean isBracketing(UnivariateFunction function, double lower, double upper)
        throws NullArgumentException
    {
        if(function == null)
        {
            throw new NullArgumentException(LocalizedFormats.FUNCTION, new Object[0]);
        } else
        {
            double fLo = function.value(lower);
            double fHi = function.value(upper);
            return fLo >= 0.0D && fHi <= 0.0D || fLo <= 0.0D && fHi >= 0.0D;
        }
    }

    public static boolean isSequence(double start, double mid, double end)
    {
        return start < mid && mid < end;
    }

    public static void verifyInterval(double lower, double upper)
        throws NumberIsTooLargeException
    {
        if(lower >= upper)
            throw new NumberIsTooLargeException(LocalizedFormats.ENDPOINTS_NOT_AN_INTERVAL, Double.valueOf(lower), Double.valueOf(upper), false);
        else
            return;
    }

    public static void verifySequence(double lower, double initial, double upper)
        throws NumberIsTooLargeException
    {
        verifyInterval(lower, initial);
        verifyInterval(initial, upper);
    }

    public static void verifyBracketing(UnivariateFunction function, double lower, double upper)
        throws NullArgumentException, NoBracketingException
    {
        if(function == null)
            throw new NullArgumentException(LocalizedFormats.FUNCTION, new Object[0]);
        verifyInterval(lower, upper);
        if(!isBracketing(function, lower, upper))
            throw new NoBracketingException(lower, upper, function.value(lower), function.value(upper));
        else
            return;
    }
}
