// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CanberraDistance.java

package org.apache.commons.math3.ml.distance;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ml.distance:
//            DistanceMeasure

public class CanberraDistance
    implements DistanceMeasure
{

    public CanberraDistance()
    {
    }

    public double compute(double a[], double b[])
    {
        double sum = 0.0D;
        for(int i = 0; i < a.length; i++)
        {
            double num = FastMath.abs(a[i] - b[i]);
            double denom = FastMath.abs(a[i]) + FastMath.abs(b[i]);
            sum += num != 0.0D || denom != 0.0D ? num / denom : 0.0D;
        }

        return sum;
    }

    private static final long serialVersionUID = 0x9f3d7ea98303a75cL;
}
