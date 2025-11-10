// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChebyshevDistance.java

package org.apache.commons.math3.ml.distance;

import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.ml.distance:
//            DistanceMeasure

public class ChebyshevDistance
    implements DistanceMeasure
{

    public ChebyshevDistance()
    {
    }

    public double compute(double a[], double b[])
    {
        return MathArrays.distanceInf(a, b);
    }

    private static final long serialVersionUID = 0xbed87a45d9636c68L;
}
