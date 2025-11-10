// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolynomialFitter.java

package org.apache.commons.math3.optimization.fitting;

import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;
import org.apache.commons.math3.optimization.DifferentiableMultivariateVectorOptimizer;

// Referenced classes of package org.apache.commons.math3.optimization.fitting:
//            CurveFitter

/**
 * @deprecated Class PolynomialFitter is deprecated
 */

public class PolynomialFitter extends CurveFitter
{

    /**
     * @deprecated Method PolynomialFitter is deprecated
     */

    public PolynomialFitter(int degree, DifferentiableMultivariateVectorOptimizer optimizer)
    {
        super(optimizer);
        this.degree = degree;
    }

    public PolynomialFitter(DifferentiableMultivariateVectorOptimizer optimizer)
    {
        super(optimizer);
        degree = -1;
    }

    /**
     * @deprecated Method fit is deprecated
     */

    public double[] fit()
    {
        return fit(((org.apache.commons.math3.analysis.ParametricUnivariateFunction) (new org.apache.commons.math3.analysis.polynomials.PolynomialFunction.Parametric())), new double[degree + 1]);
    }

    public double[] fit(int maxEval, double guess[])
    {
        return fit(maxEval, ((org.apache.commons.math3.analysis.ParametricUnivariateFunction) (new org.apache.commons.math3.analysis.polynomials.PolynomialFunction.Parametric())), guess);
    }

    public double[] fit(double guess[])
    {
        return fit(((org.apache.commons.math3.analysis.ParametricUnivariateFunction) (new org.apache.commons.math3.analysis.polynomials.PolynomialFunction.Parametric())), guess);
    }

    /**
     * @deprecated Field degree is deprecated
     */
    private final int degree;
}
