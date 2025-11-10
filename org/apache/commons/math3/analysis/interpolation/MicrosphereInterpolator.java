// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MicrosphereInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.random.UnitSphereRandomVectorGenerator;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            MicrosphereInterpolatingFunction, MultivariateInterpolator

public class MicrosphereInterpolator
    implements MultivariateInterpolator
{

    public MicrosphereInterpolator()
    {
        this(2000, 2);
    }

    public MicrosphereInterpolator(int elements, int exponent)
        throws NotPositiveException, NotStrictlyPositiveException
    {
        if(exponent < 0)
            throw new NotPositiveException(Integer.valueOf(exponent));
        if(elements <= 0)
        {
            throw new NotStrictlyPositiveException(Integer.valueOf(elements));
        } else
        {
            microsphereElements = elements;
            brightnessExponent = exponent;
            return;
        }
    }

    public MultivariateFunction interpolate(double xval[][], double yval[])
        throws DimensionMismatchException, NoDataException, NullArgumentException
    {
        UnitSphereRandomVectorGenerator rand = new UnitSphereRandomVectorGenerator(xval[0].length);
        return new MicrosphereInterpolatingFunction(xval, yval, brightnessExponent, microsphereElements, rand);
    }

    public static final int DEFAULT_MICROSPHERE_ELEMENTS = 2000;
    public static final int DEFAULT_BRIGHTNESS_EXPONENT = 2;
    private final int microsphereElements;
    private final int brightnessExponent;
}
