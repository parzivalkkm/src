// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Cosh.java

package org.apache.commons.math3.analysis.function;

import org.apache.commons.math3.analysis.DifferentiableUnivariateFunction;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.function:
//            Sinh

public class Cosh
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{

    public Cosh()
    {
    }

    public double value(double x)
    {
        return FastMath.cosh(x);
    }

    /**
     * @deprecated Method derivative is deprecated
     */

    public DifferentiableUnivariateFunction derivative()
    {
        return new Sinh();
    }

    public DerivativeStructure value(DerivativeStructure t)
    {
        return t.cosh();
    }

    public volatile UnivariateFunction derivative()
    {
        return derivative();
    }
}
