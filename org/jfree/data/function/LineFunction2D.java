// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineFunction2D.java

package org.jfree.data.function;

import java.io.Serializable;
import org.jfree.chart.HashUtilities;

// Referenced classes of package org.jfree.data.function:
//            Function2D

public class LineFunction2D
    implements Function2D, Serializable
{

    public LineFunction2D(double a, double b)
    {
        this.a = a;
        this.b = b;
    }

    public double getIntercept()
    {
        return a;
    }

    public double getSlope()
    {
        return b;
    }

    public double getValue(double x)
    {
        return a + b * x;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof LineFunction2D))
            return false;
        LineFunction2D that = (LineFunction2D)obj;
        if(a != that.a)
            return false;
        return b == that.b;
    }

    public int hashCode()
    {
        int result = 29;
        result = HashUtilities.hashCode(result, a);
        result = HashUtilities.hashCode(result, b);
        return result;
    }

    private double a;
    private double b;
}
