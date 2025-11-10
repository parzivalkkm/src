// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EuclideanDistance.java

package org.apache.commons.math3.ml.distance;

import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.ml.distance:
//            DistanceMeasure

public class EuclideanDistance
    implements DistanceMeasure
{

    public EuclideanDistance()
    {
    }

    public double compute(double a[], double b[])
    {
        return MathArrays.distance(a, b);
    }

    private static final long serialVersionUID = 0x17d5fc5f72747668L;
}
