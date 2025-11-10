// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Power.java

package org.apache.commons.math3.analysis.function;

import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.util.FastMath;

public class Power
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{

    public Power(double p)
    {
        this.p = p;
    }

    public double value(double x)
    {
        return FastMath.pow(x, p);
    }

    /**
     * @deprecated Method derivative is deprecated
     */

    public UnivariateFunction derivative()
    {
        return FunctionUtils.toDifferentiableUnivariateFunction(this).derivative();
    }

    public DerivativeStructure value(DerivativeStructure t)
    {
        return t.pow(p);
    }

    private final double p;
}
