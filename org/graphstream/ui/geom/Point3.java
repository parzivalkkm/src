// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Point3.java

package org.graphstream.ui.geom;

import java.io.Serializable;

// Referenced classes of package org.graphstream.ui.geom:
//            Point2, Vector3

public class Point3 extends Point2
    implements Serializable
{

    public Point3()
    {
    }

    public Point3(double x, double y)
    {
        set(x, y, 0.0D);
    }

    public Point3(double x, double y, double z)
    {
        set(x, y, z);
    }

    public Point3(Point3 other)
    {
        copy(other);
    }

    public Point3(Vector3 vec)
    {
        copy(vec);
    }

    public Point3(float data[])
    {
        this(0, data);
    }

    public Point3(double data[])
    {
        this(0, data);
    }

    public Point3(int start, float data[])
    {
        if(data != null)
        {
            if(data.length > start + 0)
                x = data[start + 0];
            if(data.length > start + 1)
                y = data[start + 1];
            if(data.length > start + 2)
                z = data[start + 2];
        }
    }

    public Point3(int start, double data[])
    {
        if(data != null)
        {
            if(data.length > start + 0)
                x = data[start + 0];
            if(data.length > start + 1)
                y = data[start + 1];
            if(data.length > start + 2)
                z = data[start + 2];
        }
    }

    public boolean isZero()
    {
        return x == 0.0D && y == 0.0D && z == 0.0D;
    }

    public Point3 interpolate(Point3 other, double factor)
    {
        Point3 p = new Point3(x + (other.x - x) * factor, y + (other.y - y) * factor, z + (other.z - z) * factor);
        return p;
    }

    public double distance(Point3 other)
    {
        double xx = other.x - x;
        double yy = other.y - y;
        double zz = other.z - z;
        return Math.abs(Math.sqrt(xx * xx + yy * yy + zz * zz));
    }

    public double distance(double x, double y, double z)
    {
        double xx = x - this.x;
        double yy = y - this.y;
        double zz = z - this.z;
        return Math.abs(Math.sqrt(xx * xx + yy * yy + zz * zz));
    }

    public void copy(Point3 other)
    {
        x = other.x;
        y = other.y;
        z = other.z;
    }

    public void copy(Vector3 vec)
    {
        x = vec.data[0];
        y = vec.data[1];
        z = vec.data[2];
    }

    public void set(double x, double y, double z)
    {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void moveTo(double x, double y, double z)
    {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void move(double dx, double dy, double dz)
    {
        x += dx;
        y += dy;
        z += dz;
    }

    public void move(Point3 p)
    {
        x += p.x;
        y += p.y;
        z += p.z;
    }

    public void move(Vector3 d)
    {
        x += d.data[0];
        y += d.data[1];
        z += d.data[2];
    }

    public void moveZ(double dz)
    {
        z += dz;
    }

    public void scale(double sx, double sy, double sz)
    {
        x *= sx;
        y *= sy;
        z *= sz;
    }

    public void scale(Point3 s)
    {
        x *= s.x;
        y *= s.y;
        z *= s.z;
    }

    public void scale(Vector3 s)
    {
        x *= s.data[0];
        y *= s.data[1];
        z *= s.data[2];
    }

    public void scale(double scalar)
    {
        x *= scalar;
        y *= scalar;
        z *= scalar;
    }

    public void setZ(double z)
    {
        this.z = z;
    }

    public void swap(Point3 other)
    {
        if(other != this)
        {
            double t = x;
            x = other.x;
            other.x = t;
            t = y;
            y = other.y;
            other.y = t;
            t = z;
            z = other.z;
            other.z = t;
        }
    }

    public String toString()
    {
        StringBuffer buf = new StringBuffer("Point3[");
        buf.append(x);
        buf.append('|');
        buf.append(y);
        buf.append('|');
        buf.append(z);
        buf.append("]");
        return buf.toString();
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        if(!super.equals(o))
            return false;
        Point3 point3 = (Point3)o;
        return Double.compare(point3.z, z) == 0;
    }

    public int hashCode()
    {
        int result = super.hashCode();
        long temp = Double.doubleToLongBits(z);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        return result;
    }

    private static final long serialVersionUID = 0x52de72c48cb521f8L;
    public double z;
    public static final Point3 NULL_POINT3 = new Point3(0.0D, 0.0D, 0.0D);

}
