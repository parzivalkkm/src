// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComplexUtils.java

package org.apache.commons.math3.complex;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.complex:
//            Complex

public class ComplexUtils
{

    private ComplexUtils()
    {
    }

    public static Complex polar2Complex(double r, double theta)
        throws MathIllegalArgumentException
    {
        if(r < 0.0D)
            throw new MathIllegalArgumentException(LocalizedFormats.NEGATIVE_COMPLEX_MODULE, new Object[] {
                Double.valueOf(r)
            });
        else
            return new Complex(r * FastMath.cos(theta), r * FastMath.sin(theta));
    }

    public static Complex[] convertToComplex(double real[])
    {
        Complex c[] = new Complex[real.length];
        for(int i = 0; i < real.length; i++)
            c[i] = new Complex(real[i], 0.0D);

        return c;
    }
}
