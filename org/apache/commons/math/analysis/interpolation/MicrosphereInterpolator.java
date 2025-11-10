// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MicrosphereInterpolator.java

package org.apache.commons.math.analysis.interpolation;

import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.analysis.MultivariateRealFunction;
import org.apache.commons.math.random.UnitSphereRandomVectorGenerator;

// Referenced classes of package org.apache.commons.math.analysis.interpolation:
//            MicrosphereInterpolatingFunction, MultivariateRealInterpolator

public class MicrosphereInterpolator
    implements MultivariateRealInterpolator
{

    public MicrosphereInterpolator()
    {
        this(2000, 2);
    }

    public MicrosphereInterpolator(int microsphereElements, int brightnessExponent)
    {
        setMicropshereElements(microsphereElements);
        setBrightnessExponent(brightnessExponent);
    }

    public MultivariateRealFunction interpolate(double xval[][], double yval[])
        throws MathException, IllegalArgumentException
    {
        UnitSphereRandomVectorGenerator rand = new UnitSphereRandomVectorGenerator(xval[0].length);
        return new MicrosphereInterpolatingFunction(xval, yval, brightnessExponent, microsphereElements, rand);
    }

    public void setBrightnessExponent(int brightnessExponent)
    {
        if(brightnessExponent < 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("brightness exponent should be positive or null, but got {0}", new Object[] {
                Integer.valueOf(brightnessExponent)
            });
        } else
        {
            this.brightnessExponent = brightnessExponent;
            return;
        }
    }

    public void setMicropshereElements(int elements)
    {
        if(microsphereElements < 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("number of microsphere elements must be positive, but got {0}", new Object[] {
                Integer.valueOf(microsphereElements)
            });
        } else
        {
            microsphereElements = elements;
            return;
        }
    }

    public static final int DEFAULT_MICROSPHERE_ELEMENTS = 2000;
    public static final int DEFAULT_BRIGHTNESS_EXPONENT = 2;
    private int microsphereElements;
    private int brightnessExponent;
}
