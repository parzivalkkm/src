// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolynomialFitter.java

package org.apache.commons.math3.fitting;

import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;
import org.apache.commons.math3.optim.nonlinear.vector.MultivariateVectorOptimizer;

// Referenced classes of package org.apache.commons.math3.fitting:
//            CurveFitter

/**
 * @deprecated Class PolynomialFitter is deprecated
 */

public class PolynomialFitter extends CurveFitter
{

    public PolynomialFitter(MultivariateVectorOptimizer optimizer)
    {
        super(optimizer);
    }

    public double[] fit(int maxEval, double guess[])
    {
        return fit(maxEval, ((org.apache.commons.math3.analysis.ParametricUnivariateFunction) (new org.apache.commons.math3.analysis.polynomials.PolynomialFunction.Parametric())), guess);
    }

    public double[] fit(double guess[])
    {
        return fit(((org.apache.commons.math3.analysis.ParametricUnivariateFunction) (new org.apache.commons.math3.analysis.polynomials.PolynomialFunction.Parametric())), guess);
    }
}
