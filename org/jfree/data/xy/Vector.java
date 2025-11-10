// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector.java

package org.jfree.data.xy;

import java.io.Serializable;

public class Vector
    implements Serializable
{

    public Vector(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public double getLength()
    {
        return Math.sqrt(x * x + y * y);
    }

    public double getAngle()
    {
        return Math.atan2(y, x);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Vector))
            return false;
        Vector that = (Vector)obj;
        if(x != that.x)
            return false;
        return y == that.y;
    }

    public int hashCode()
    {
        int result = 193;
        long temp = Double.doubleToLongBits(x);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(y);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        return result;
    }

    private double x;
    private double y;
}
