// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NevilleInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import java.io.Serializable;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.polynomials.PolynomialFunctionLagrangeForm;
import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            UnivariateInterpolator

public class NevilleInterpolator
    implements UnivariateInterpolator, Serializable
{

    public NevilleInterpolator()
    {
    }

    public PolynomialFunctionLagrangeForm interpolate(double x[], double y[])
        throws DimensionMismatchException, NumberIsTooSmallException, NonMonotonicSequenceException
    {
        return new PolynomialFunctionLagrangeForm(x, y);
    }

    public volatile UnivariateFunction interpolate(double x0[], double x1[])
        throws MathIllegalArgumentException, DimensionMismatchException
    {
        return interpolate(x0, x1);
    }

    static final long serialVersionUID = 0x29af5033dc3bd7c5L;
}
