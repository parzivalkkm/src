// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComplexUtils.java

package org.apache.commons.math.complex;

import org.apache.commons.math.MathRuntimeException;

// Referenced classes of package org.apache.commons.math.complex:
//            Complex

public class ComplexUtils
{

    private ComplexUtils()
    {
    }

    public static Complex polar2Complex(double r, double theta)
    {
        if(r < 0.0D)
            throw MathRuntimeException.createIllegalArgumentException("negative complex module {0}", new Object[] {
                Double.valueOf(r)
            });
        else
            return new Complex(r * Math.cos(theta), r * Math.sin(theta));
    }
}
