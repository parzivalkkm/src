// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LaguerreSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;
import org.apache.commons.math3.complex.Complex;
import org.apache.commons.math3.complex.ComplexUtils;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            AbstractPolynomialSolver

public class LaguerreSolver extends AbstractPolynomialSolver
{
    private class ComplexSolver
    {

        public boolean isRoot(double min, double max, Complex z)
        {
            if(isSequence(min, z.getReal(), max))
            {
                double tolerance = FastMath.max(getRelativeAccuracy() * z.abs(), getAbsoluteAccuracy());
                return FastMath.abs(z.getImaginary()) <= tolerance || z.abs() <= getFunctionValueAccuracy();
            } else
            {
                return false;
            }
        }

        public Complex[] solveAll(Complex coefficients[], Complex initial)
            throws NullArgumentException, NoDataException, TooManyEvaluationsException
        {
            if(coefficients == null)
                throw new NullArgumentException();
            int n = coefficients.length - 1;
            if(n == 0)
                throw new NoDataException(LocalizedFormats.POLYNOMIAL);
            Complex c[] = new Complex[n + 1];
            for(int i = 0; i <= n; i++)
                c[i] = coefficients[i];

            Complex root[] = new Complex[n];
            for(int i = 0; i < n; i++)
            {
                Complex subarray[] = new Complex[(n - i) + 1];
                System.arraycopy(c, 0, subarray, 0, subarray.length);
                root[i] = solve(subarray, initial);
                Complex newc = c[n - i];
                Complex oldc = null;
                for(int j = n - i - 1; j >= 0; j--)
                {
                    oldc = c[j];
                    c[j] = newc;
                    newc = oldc.add(newc.multiply(root[i]));
                }

            }

            return root;
        }

        public Complex solve(Complex coefficients[], Complex initial)
            throws NullArgumentException, NoDataException, TooManyEvaluationsException
        {
            if(coefficients == null)
                throw new NullArgumentException();
            int n = coefficients.length - 1;
            if(n == 0)
                throw new NoDataException(LocalizedFormats.POLYNOMIAL);
            double absoluteAccuracy = getAbsoluteAccuracy();
            double relativeAccuracy = getRelativeAccuracy();
            double functionValueAccuracy = getFunctionValueAccuracy();
            Complex nC = new Complex(n, 0.0D);
            Complex n1C = new Complex(n - 1, 0.0D);
            Complex z = initial;
            Complex oldz = new Complex((1.0D / 0.0D), (1.0D / 0.0D));
            do
            {
                Complex pv = coefficients[n];
                Complex dv = Complex.ZERO;
                Complex d2v = Complex.ZERO;
                for(int j = n - 1; j >= 0; j--)
                {
                    d2v = dv.add(z.multiply(d2v));
                    dv = pv.add(z.multiply(dv));
                    pv = coefficients[j].add(z.multiply(pv));
                }

                d2v = d2v.multiply(new Complex(2D, 0.0D));
                double tolerance = FastMath.max(relativeAccuracy * z.abs(), absoluteAccuracy);
                if(z.subtract(oldz).abs() <= tolerance)
                    return z;
                if(pv.abs() <= functionValueAccuracy)
                    return z;
                Complex G = dv.divide(pv);
                Complex G2 = G.multiply(G);
                Complex H = G2.subtract(d2v.divide(pv));
                Complex delta = n1C.multiply(nC.multiply(H).subtract(G2));
                Complex deltaSqrt = delta.sqrt();
                Complex dplus = G.add(deltaSqrt);
                Complex dminus = G.subtract(deltaSqrt);
                Complex denominator = dplus.abs() <= dminus.abs() ? dminus : dplus;
                if(denominator.equals(new Complex(0.0D, 0.0D)))
                {
                    z = z.add(new Complex(absoluteAccuracy, absoluteAccuracy));
                    oldz = new Complex((1.0D / 0.0D), (1.0D / 0.0D));
                } else
                {
                    oldz = z;
                    z = z.subtract(nC.divide(denominator));
                }
                incrementEvaluationCount();
            } while(true);
        }

        final LaguerreSolver this$0;

        private ComplexSolver()
        {
            this$0 = LaguerreSolver.this;
            super();
        }

    }


    public LaguerreSolver()
    {
        this(9.9999999999999995E-007D);
    }

    public LaguerreSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
        complexSolver = new ComplexSolver();
    }

    public LaguerreSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy);
        complexSolver = new ComplexSolver();
    }

    public LaguerreSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy, functionValueAccuracy);
        complexSolver = new ComplexSolver();
    }

    public double doSolve()
        throws TooManyEvaluationsException, NumberIsTooLargeException, NoBracketingException
    {
        double min = getMin();
        double max = getMax();
        double initial = getStartValue();
        double functionValueAccuracy = getFunctionValueAccuracy();
        verifySequence(min, initial, max);
        double yInitial = computeObjectiveValue(initial);
        if(FastMath.abs(yInitial) <= functionValueAccuracy)
            return initial;
        double yMin = computeObjectiveValue(min);
        if(FastMath.abs(yMin) <= functionValueAccuracy)
            return min;
        if(yInitial * yMin < 0.0D)
            return laguerre(min, initial, yMin, yInitial);
        double yMax = computeObjectiveValue(max);
        if(FastMath.abs(yMax) <= functionValueAccuracy)
            return max;
        if(yInitial * yMax < 0.0D)
            return laguerre(initial, max, yInitial, yMax);
        else
            throw new NoBracketingException(min, max, yMin, yMax);
    }

    /**
     * @deprecated Method laguerre is deprecated
     */

    public double laguerre(double lo, double hi, double fLo, double fHi)
    {
        Complex c[] = ComplexUtils.convertToComplex(getCoefficients());
        Complex initial = new Complex(0.5D * (lo + hi), 0.0D);
        Complex z = complexSolver.solve(c, initial);
        if(complexSolver.isRoot(lo, hi, z))
            return z.getReal();
        double r = (0.0D / 0.0D);
        Complex root[] = complexSolver.solveAll(c, initial);
        int i = 0;
        do
        {
            if(i >= root.length)
                break;
            if(complexSolver.isRoot(lo, hi, root[i]))
            {
                r = root[i].getReal();
                break;
            }
            i++;
        } while(true);
        return r;
    }

    public Complex[] solveAllComplex(double coefficients[], double initial)
        throws NullArgumentException, NoDataException, TooManyEvaluationsException
    {
        setup(0x7fffffff, new PolynomialFunction(coefficients), (-1.0D / 0.0D), (1.0D / 0.0D), initial);
        return complexSolver.solveAll(ComplexUtils.convertToComplex(coefficients), new Complex(initial, 0.0D));
    }

    public Complex solveComplex(double coefficients[], double initial)
        throws NullArgumentException, NoDataException, TooManyEvaluationsException
    {
        setup(0x7fffffff, new PolynomialFunction(coefficients), (-1.0D / 0.0D), (1.0D / 0.0D), initial);
        return complexSolver.solve(ComplexUtils.convertToComplex(coefficients), new Complex(initial, 0.0D));
    }

    private static final double DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
    private final ComplexSolver complexSolver;
}
