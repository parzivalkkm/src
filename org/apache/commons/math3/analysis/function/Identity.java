// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Identity.java

package org.apache.commons.math3.analysis.function;

import org.apache.commons.math3.analysis.DifferentiableUnivariateFunction;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;

// Referenced classes of package org.apache.commons.math3.analysis.function:
//            Constant

public class Identity
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{

    public Identity()
    {
    }

    public double value(double x)
    {
        return x;
    }

    /**
     * @deprecated Method derivative is deprecated
     */

    public DifferentiableUnivariateFunction derivative()
    {
        return new Constant(1.0D);
    }

    public DerivativeStructure value(DerivativeStructure t)
    {
        return t;
    }

    public volatile UnivariateFunction derivative()
    {
        return derivative();
    }
}
