// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PowerFunction2D.java

package org.jfree.data.function;

import java.io.Serializable;
import org.jfree.chart.HashUtilities;

// Referenced classes of package org.jfree.data.function:
//            Function2D

public class PowerFunction2D
    implements Function2D, Serializable
{

    public PowerFunction2D(double a, double b)
    {
        this.a = a;
        this.b = b;
    }

    public double getA()
    {
        return a;
    }

    public double getB()
    {
        return b;
    }

    public double getValue(double x)
    {
        return a * Math.pow(x, b);
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof PowerFunction2D))
            return false;
        PowerFunction2D that = (PowerFunction2D)obj;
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
