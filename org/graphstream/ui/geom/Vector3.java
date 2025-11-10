// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector3.java

package org.graphstream.ui.geom;


// Referenced classes of package org.graphstream.ui.geom:
//            Vector2, Point3

public class Vector3 extends Vector2
{

    public Vector3()
    {
        data = new double[3];
        data[0] = 0.0D;
        data[1] = 0.0D;
        data[2] = 0.0D;
    }

    public Vector3(double x, double y, double z)
    {
        data = new double[3];
        data[0] = x;
        data[1] = y;
        data[2] = z;
    }

    public Vector3(Vector3 other)
    {
        data = new double[3];
        copy(other);
    }

    public Vector3(Point3 point)
    {
        data = new double[3];
        copy(point);
    }

    public boolean isZero()
    {
        return data[0] == 0.0D && data[1] == 0.0D && data[2] == 0.0D;
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof Vector3))
        {
            return false;
        } else
        {
            Vector3 v = (Vector3)other;
            return data[0] == v.data[0] && data[1] == v.data[1] && data[2] == v.data[2];
        }
    }

    public boolean validComponent(int i)
    {
        return i >= 0 && i < 3;
    }

    public Object clone()
    {
        return new Vector3(this);
    }

    public double dotProduct(double ox, double oy, double oz)
    {
        return data[0] * ox + data[1] * oy + data[2] * oz;
    }

    public double dotProduct(Vector3 other)
    {
        return data[0] * other.data[0] + data[1] * other.data[1] + data[2] * other.data[2];
    }

    public double length()
    {
        return Math.sqrt(data[0] * data[0] + data[1] * data[1] + data[2] * data[2]);
    }

    public double z()
    {
        return data[2];
    }

    public void fill(double value)
    {
        data[0] = data[1] = data[2] = value;
    }

    public void set(int i, double value)
    {
        data[i] = value;
    }

    public void set(double x, double y, double z)
    {
        data[0] = x;
        data[1] = y;
        data[2] = z;
    }

    public void add(Vector3 other)
    {
        data[0] += other.data[0];
        data[1] += other.data[1];
        data[2] += other.data[2];
    }

    public void sub(Vector3 other)
    {
        data[0] -= other.data[0];
        data[1] -= other.data[1];
        data[2] -= other.data[2];
    }

    public void mult(Vector3 other)
    {
        data[0] *= other.data[0];
        data[1] *= other.data[1];
        data[2] *= other.data[2];
    }

    public void scalarAdd(double value)
    {
        data[0] += value;
        data[1] += value;
        data[2] += value;
    }

    public void scalarSub(double value)
    {
        data[0] -= value;
        data[1] -= value;
        data[2] -= value;
    }

    public void scalarMult(double value)
    {
        data[0] *= value;
        data[1] *= value;
        data[2] *= value;
    }

    public void scalarDiv(double value)
    {
        data[0] /= value;
        data[1] /= value;
        data[2] /= value;
    }

    public void crossProduct(Vector3 other)
    {
        double x = data[1] * other.data[2] - data[2] * other.data[1];
        double y = data[2] * other.data[0] - data[0] * other.data[2];
        data[2] = data[0] * other.data[1] - data[1] * other.data[0];
        data[0] = x;
        data[1] = y;
    }

    public void crossProduct(Vector3 A, Vector3 B)
    {
        data[0] = A.data[1] * B.data[2] - A.data[2] * B.data[1];
        data[1] = A.data[2] * B.data[0] - A.data[0] * B.data[2];
        data[2] = A.data[0] * B.data[1] - A.data[1] * B.data[0];
    }

    public double normalize()
    {
        double len = length();
        if(len != 0.0D)
        {
            data[0] /= len;
            data[1] /= len;
            data[2] /= len;
        }
        return len;
    }

    public void copy(Vector3 other)
    {
        data[0] = other.data[0];
        data[1] = other.data[1];
        data[2] = other.data[2];
    }

    public void copy(Point3 point)
    {
        data[0] = point.x;
        data[1] = point.y;
        data[2] = point.z;
    }

    public String toString()
    {
        StringBuffer sb = new StringBuffer("[");
        sb.append(data[0]);
        sb.append('|');
        sb.append(data[1]);
        sb.append('|');
        sb.append(data[2]);
        sb.append(']');
        return sb.toString();
    }

    private static final long serialVersionUID = 0x7aab5a5a2567e03eL;
}
