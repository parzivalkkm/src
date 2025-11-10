// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sinh.java

package org.apache.commons.math3.analysis.function;

import org.apache.commons.math3.analysis.DifferentiableUnivariateFunction;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.function:
//            Cosh

public class Sinh
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{

    public Sinh()
    {
    }

    public double value(double x)
    {
        return FastMath.sinh(x);
    }

    /**
     * @deprecated Method derivative is deprecated
     */

    public DifferentiableUnivariateFunction derivative()
    {
        return new Cosh();
    }

    public DerivativeStructure value(DerivativeStructure t)
    {
        return t.sinh();
    }

    public volatile UnivariateFunction derivative()
    {
        return derivative();
    }
}
