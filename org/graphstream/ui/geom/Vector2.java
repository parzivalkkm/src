// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector2.java

package org.graphstream.ui.geom;

import java.io.Serializable;
import java.util.Arrays;

// Referenced classes of package org.graphstream.ui.geom:
//            Point2

public class Vector2
    implements Serializable
{

    public Vector2()
    {
        data = new double[2];
        data[0] = 0.0D;
        data[1] = 0.0D;
    }

    public Vector2(double x, double y)
    {
        data = new double[2];
        data[0] = x;
        data[1] = y;
    }

    public Vector2(Vector2 other)
    {
        data = new double[2];
        copy(other);
    }

    public Vector2(Point2 point)
    {
        data = new double[2];
        copy(point);
    }

    public Vector2(Point2 from, Point2 to)
    {
        data = new double[2];
        data[0] = to.x - from.x;
        data[1] = to.y - from.y;
    }

    public boolean isZero()
    {
        return data[0] == 0.0D && data[1] == 0.0D;
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof Vector2))
        {
            return false;
        } else
        {
            Vector2 v = (Vector2)other;
            return data[0] == v.data[0] && data[1] == v.data[1];
        }
    }

    public boolean validComponent(int i)
    {
        return i >= 0 && i < 2;
    }

    public double at(int i)
    {
        return data[i];
    }

    public double x()
    {
        return data[0];
    }

    public double y()
    {
        return data[1];
    }

    public Object clone()
    {
        return new Vector2(this);
    }

    public double dotProduct(double ox, double oy)
    {
        return data[0] * ox + data[1] * oy;
    }

    public double dotProduct(Vector2 other)
    {
        return data[0] * other.data[0] + data[1] * other.data[1];
    }

    public double length()
    {
        return Math.sqrt(data[0] * data[0] + data[1] * data[1]);
    }

    public void fill(double value)
    {
        data[0] = data[1] = value;
    }

    public void set(int i, double value)
    {
        data[i] = value;
    }

    public void set(double x, double y)
    {
        data[0] = x;
        data[1] = y;
    }

    public void add(Vector2 other)
    {
        data[0] += other.data[0];
        data[1] += other.data[1];
    }

    public void sub(Vector2 other)
    {
        data[0] -= other.data[0];
        data[1] -= other.data[1];
    }

    public void mult(Vector2 other)
    {
        data[0] *= other.data[0];
        data[1] *= other.data[1];
    }

    public void scalarAdd(double value)
    {
        data[0] += value;
        data[1] += value;
    }

    public void scalarSub(double value)
    {
        data[0] -= value;
        data[1] -= value;
    }

    public void scalarMult(double value)
    {
        data[0] *= value;
        data[1] *= value;
    }

    public void scalarDiv(double value)
    {
        data[0] /= value;
        data[1] /= value;
    }

    public double normalize()
    {
        double len = length();
        if(len != 0.0D)
        {
            data[0] /= len;
            data[1] /= len;
        }
        return len;
    }

    public void copy(Vector2 other)
    {
        data[0] = other.data[0];
        data[1] = other.data[1];
    }

    public void copy(Point2 point)
    {
        data[0] = point.x;
        data[1] = point.y;
    }

    public String toString()
    {
        StringBuffer sb = new StringBuffer("[");
        sb.append(data[0]);
        sb.append('|');
        sb.append(data[1]);
        sb.append(']');
        return sb.toString();
    }

    public int hashCode()
    {
        return data == null ? 0 : Arrays.hashCode(data);
    }

    private static final long serialVersionUID = 0x7aab5a5a2567e03eL;
    public double data[];
}
