// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NevilleInterpolator.java

package org.apache.commons.math.analysis.interpolation;

import java.io.Serializable;
import org.apache.commons.math.MathException;
import org.apache.commons.math.analysis.UnivariateRealFunction;
import org.apache.commons.math.analysis.polynomials.PolynomialFunctionLagrangeForm;

// Referenced classes of package org.apache.commons.math.analysis.interpolation:
//            UnivariateRealInterpolator

public class NevilleInterpolator
    implements UnivariateRealInterpolator, Serializable
{

    public NevilleInterpolator()
    {
    }

    public PolynomialFunctionLagrangeForm interpolate(double x[], double y[])
        throws MathException
    {
        return new PolynomialFunctionLagrangeForm(x, y);
    }

    public volatile UnivariateRealFunction interpolate(double x0[], double x1[])
        throws MathException
    {
        return interpolate(x0, x1);
    }

    static final long serialVersionUID = 0x29af5033dc3bd7c5L;
}
