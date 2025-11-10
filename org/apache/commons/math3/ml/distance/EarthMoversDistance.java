// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EarthMoversDistance.java

package org.apache.commons.math3.ml.distance;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ml.distance:
//            DistanceMeasure

public class EarthMoversDistance
    implements DistanceMeasure
{

    public EarthMoversDistance()
    {
    }

    public double compute(double a[], double b[])
    {
        double lastDistance = 0.0D;
        double totalDistance = 0.0D;
        for(int i = 0; i < a.length; i++)
        {
            double currentDistance = (a[i] + lastDistance) - b[i];
            totalDistance += FastMath.abs(currentDistance);
            lastDistance = currentDistance;
        }

        return totalDistance;
    }

    private static final long serialVersionUID = 0xb4f76d2ed3b1ec76L;
}
