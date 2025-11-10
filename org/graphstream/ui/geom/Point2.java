// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Point2.java

package org.graphstream.ui.geom;

import java.io.Serializable;

public class Point2
    implements Serializable
{

    public Point2()
    {
    }

    public Point2(double x, double y)
    {
        set(x, y);
    }

    public Point2(Point2 other)
    {
        copy(other);
    }

    public void make(double x, double y)
    {
        set(x, y);
    }

    public boolean isZero()
    {
        return x == 0.0D && y == 0.0D;
    }

    public Point2 interpolate(Point2 other, double factor)
    {
        Point2 p = new Point2(x + (other.x - x) * factor, y + (other.y - y) * factor);
        return p;
    }

    public double distance(Point2 other)
    {
        double xx = other.x - x;
        double yy = other.y - y;
        return Math.abs(Math.sqrt(xx * xx + yy * yy));
    }

    public void copy(Point2 other)
    {
        x = other.x;
        y = other.y;
    }

    public void set(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public void moveTo(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public void move(double dx, double dy)
    {
        x += dx;
        y += dy;
    }

    public void move(Point2 p)
    {
        x += p.x;
        y += p.y;
    }

    public void moveX(double dx)
    {
        x += dx;
    }

    public void moveY(double dy)
    {
        y += dy;
    }

    public void scale(double sx, double sy)
    {
        x *= sx;
        y *= sy;
    }

    public void scale(Point2 s)
    {
        x *= s.x;
        y *= s.y;
    }

    public void setX(double x)
    {
        this.x = x;
    }

    public void setY(double y)
    {
        this.y = y;
    }

    public void swap(Point2 other)
    {
        if(other != this)
        {
            double t = x;
            x = other.x;
            other.x = t;
            t = y;
            y = other.y;
            other.y = t;
        }
    }

    public String toString()
    {
        StringBuffer buf = new StringBuffer("Point2[");
        buf.append(x);
        buf.append('|');
        buf.append(y);
        buf.append("]");
        return buf.toString();
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        Point2 point2 = (Point2)o;
        if(Double.compare(point2.x, x) != 0)
            return false;
        return Double.compare(point2.y, y) == 0;
    }

    public int hashCode()
    {
        long temp = Double.doubleToLongBits(x);
        int result = (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(y);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        return result;
    }

    private static final long serialVersionUID = 0xd67dedb872002efL;
    public double x;
    public double y;
    public static final Point2 NULL_POINT2 = new Point2(0.0D, 0.0D);

}
