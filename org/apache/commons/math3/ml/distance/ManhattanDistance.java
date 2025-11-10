// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ManhattanDistance.java

package org.apache.commons.math3.ml.distance;

import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.ml.distance:
//            DistanceMeasure

public class ManhattanDistance
    implements DistanceMeasure
{

    public ManhattanDistance()
    {
    }

    public double compute(double a[], double b[])
    {
        return MathArrays.distance1(a, b);
    }

    private static final long serialVersionUID = 0x819955a5db8688c2L;
}
