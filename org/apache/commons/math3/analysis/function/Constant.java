// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Constant.java

package org.apache.commons.math3.analysis.function;

import org.apache.commons.math3.analysis.DifferentiableUnivariateFunction;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;

public class Constant
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{

    public Constant(double c)
    {
        this.c = c;
    }

    public double value(double x)
    {
        return c;
    }

    /**
     * @deprecated Method derivative is deprecated
     */

    public DifferentiableUnivariateFunction derivative()
    {
        return new Constant(0.0D);
    }

    public DerivativeStructure value(DerivativeStructure t)
    {
        return new DerivativeStructure(t.getFreeParameters(), t.getOrder(), c);
    }

    public volatile UnivariateFunction derivative()
    {
        return derivative();
    }

    private final double c;
}
