// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Erf.java

package org.apache.commons.math.special;

import org.apache.commons.math.MathException;

// Referenced classes of package org.apache.commons.math.special:
//            Gamma

public class Erf
{

    private Erf()
    {
    }

    public static double erf(double x)
        throws MathException
    {
        double ret = Gamma.regularizedGammaP(0.5D, x * x, 1.0000000000000001E-015D, 10000);
        if(x < 0.0D)
            ret = -ret;
        return ret;
    }
}
