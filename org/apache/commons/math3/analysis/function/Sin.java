// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sin.java

package org.apache.commons.math3.analysis.function;

import org.apache.commons.math3.analysis.DifferentiableUnivariateFunction;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.function:
//            Cos

public class Sin
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{

    public Sin()
    {
    }

    public double value(double x)
    {
        return FastMath.sin(x);
    }

    /**
     * @deprecated Method derivative is deprecated
     */

    public DifferentiableUnivariateFunction derivative()
    {
        return new Cos();
    }

    public DerivativeStructure value(DerivativeStructure t)
    {
        return t.sin();
    }

    public volatile UnivariateFunction derivative()
    {
        return derivative();
    }
}
