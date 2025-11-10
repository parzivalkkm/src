// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoublePoint.java

package org.apache.commons.math3.ml.clustering;

import java.io.Serializable;
import java.util.Arrays;

// Referenced classes of package org.apache.commons.math3.ml.clustering:
//            Clusterable

public class DoublePoint
    implements Clusterable, Serializable
{

    public DoublePoint(double point[])
    {
        this.point = point;
    }

    public DoublePoint(int point[])
    {
        this.point = new double[point.length];
        for(int i = 0; i < point.length; i++)
            this.point[i] = point[i];

    }

    public double[] getPoint()
    {
        return point;
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof DoublePoint))
            return false;
        else
            return Arrays.equals(point, ((DoublePoint)other).point);
    }

    public int hashCode()
    {
        return Arrays.hashCode(point);
    }

    public String toString()
    {
        return Arrays.toString(point);
    }

    private static final long serialVersionUID = 0x36c318a06b8caaf9L;
    private final double point[];
}
