// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector3D.java

package org.apache.commons.math.geometry;

import java.io.Serializable;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.util.MathUtils;

// Referenced classes of package org.apache.commons.math.geometry:
//            Vector3DFormat

public class Vector3D
    implements Serializable
{

    public Vector3D(double x, double y, double z)
    {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector3D(double alpha, double delta)
    {
        double cosDelta = Math.cos(delta);
        x = Math.cos(alpha) * cosDelta;
        y = Math.sin(alpha) * cosDelta;
        z = Math.sin(delta);
    }

    public Vector3D(double a, Vector3D u)
    {
        x = a * u.x;
        y = a * u.y;
        z = a * u.z;
    }

    public Vector3D(double a1, Vector3D u1, double a2, Vector3D u2)
    {
        x = a1 * u1.x + a2 * u2.x;
        y = a1 * u1.y + a2 * u2.y;
        z = a1 * u1.z + a2 * u2.z;
    }

    public Vector3D(double a1, Vector3D u1, double a2, Vector3D u2, double a3, Vector3D u3)
    {
        x = a1 * u1.x + a2 * u2.x + a3 * u3.x;
        y = a1 * u1.y + a2 * u2.y + a3 * u3.y;
        z = a1 * u1.z + a2 * u2.z + a3 * u3.z;
    }

    public Vector3D(double a1, Vector3D u1, double a2, Vector3D u2, double a3, Vector3D u3, double a4, Vector3D u4)
    {
        x = a1 * u1.x + a2 * u2.x + a3 * u3.x + a4 * u4.x;
        y = a1 * u1.y + a2 * u2.y + a3 * u3.y + a4 * u4.y;
        z = a1 * u1.z + a2 * u2.z + a3 * u3.z + a4 * u4.z;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public double getZ()
    {
        return z;
    }

    public double getNorm1()
    {
        return Math.abs(x) + Math.abs(y) + Math.abs(z);
    }

    public double getNorm()
    {
        return Math.sqrt(x * x + y * y + z * z);
    }

    public double getNormSq()
    {
        return x * x + y * y + z * z;
    }

    public double getNormInf()
    {
        return Math.max(Math.max(Math.abs(x), Math.abs(y)), Math.abs(z));
    }

    public double getAlpha()
    {
        return Math.atan2(y, x);
    }

    public double getDelta()
    {
        return Math.asin(z / getNorm());
    }

    public Vector3D add(Vector3D v)
    {
        return new Vector3D(x + v.x, y + v.y, z + v.z);
    }

    public Vector3D add(double factor, Vector3D v)
    {
        return new Vector3D(x + factor * v.x, y + factor * v.y, z + factor * v.z);
    }

    public Vector3D subtract(Vector3D v)
    {
        return new Vector3D(x - v.x, y - v.y, z - v.z);
    }

    public Vector3D subtract(double factor, Vector3D v)
    {
        return new Vector3D(x - factor * v.x, y - factor * v.y, z - factor * v.z);
    }

    public Vector3D normalize()
    {
        double s = getNorm();
        if(s == 0.0D)
            throw MathRuntimeException.createArithmeticException("cannot normalize a zero norm vector", new Object[0]);
        else
            return scalarMultiply(1.0D / s);
    }

    public Vector3D orthogonal()
    {
        double threshold = 0.59999999999999998D * getNorm();
        if(threshold == 0.0D)
            throw MathRuntimeException.createArithmeticException("zero norm", new Object[0]);
        if(x >= -threshold && x <= threshold)
        {
            double inverse = 1.0D / Math.sqrt(y * y + z * z);
            return new Vector3D(0.0D, inverse * z, -inverse * y);
        }
        if(y >= -threshold && y <= threshold)
        {
            double inverse = 1.0D / Math.sqrt(x * x + z * z);
            return new Vector3D(-inverse * z, 0.0D, inverse * x);
        } else
        {
            double inverse = 1.0D / Math.sqrt(x * x + y * y);
            return new Vector3D(inverse * y, -inverse * x, 0.0D);
        }
    }

    public static double angle(Vector3D v1, Vector3D v2)
    {
        double normProduct = v1.getNorm() * v2.getNorm();
        if(normProduct == 0.0D)
            throw MathRuntimeException.createArithmeticException("zero norm", new Object[0]);
        double dot = dotProduct(v1, v2);
        double threshold = normProduct * 0.99990000000000001D;
        if(dot < -threshold || dot > threshold)
        {
            Vector3D v3 = crossProduct(v1, v2);
            if(dot >= 0.0D)
                return Math.asin(v3.getNorm() / normProduct);
            else
                return 3.1415926535897931D - Math.asin(v3.getNorm() / normProduct);
        } else
        {
            return Math.acos(dot / normProduct);
        }
    }

    public Vector3D negate()
    {
        return new Vector3D(-x, -y, -z);
    }

    public Vector3D scalarMultiply(double a)
    {
        return new Vector3D(a * x, a * y, a * z);
    }

    public boolean isNaN()
    {
        return Double.isNaN(x) || Double.isNaN(y) || Double.isNaN(z);
    }

    public boolean isInfinite()
    {
        return !isNaN() && (Double.isInfinite(x) || Double.isInfinite(y) || Double.isInfinite(z));
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof Vector3D)
        {
            Vector3D rhs = (Vector3D)other;
            if(rhs.isNaN())
                return isNaN();
            else
                return x == rhs.x && y == rhs.y && z == rhs.z;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        if(isNaN())
            return 8;
        else
            return 31 * (23 * MathUtils.hash(x) + 19 * MathUtils.hash(y) + MathUtils.hash(z));
    }

    public static double dotProduct(Vector3D v1, Vector3D v2)
    {
        return v1.x * v2.x + v1.y * v2.y + v1.z * v2.z;
    }

    public static Vector3D crossProduct(Vector3D v1, Vector3D v2)
    {
        return new Vector3D(v1.y * v2.z - v1.z * v2.y, v1.z * v2.x - v1.x * v2.z, v1.x * v2.y - v1.y * v2.x);
    }

    public static double distance1(Vector3D v1, Vector3D v2)
    {
        double dx = Math.abs(v2.x - v1.x);
        double dy = Math.abs(v2.y - v1.y);
        double dz = Math.abs(v2.z - v1.z);
        return dx + dy + dz;
    }

    public static double distance(Vector3D v1, Vector3D v2)
    {
        double dx = v2.x - v1.x;
        double dy = v2.y - v1.y;
        double dz = v2.z - v1.z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public static double distanceInf(Vector3D v1, Vector3D v2)
    {
        double dx = Math.abs(v2.x - v1.x);
        double dy = Math.abs(v2.y - v1.y);
        double dz = Math.abs(v2.z - v1.z);
        return Math.max(Math.max(dx, dy), dz);
    }

    public static double distanceSq(Vector3D v1, Vector3D v2)
    {
        double dx = v2.x - v1.x;
        double dy = v2.y - v1.y;
        double dz = v2.z - v1.z;
        return dx * dx + dy * dy + dz * dz;
    }

    public String toString()
    {
        return DEFAULT_FORMAT.format(this);
    }

    public static final Vector3D ZERO = new Vector3D(0.0D, 0.0D, 0.0D);
    public static final Vector3D PLUS_I = new Vector3D(1.0D, 0.0D, 0.0D);
    public static final Vector3D MINUS_I = new Vector3D(-1D, 0.0D, 0.0D);
    public static final Vector3D PLUS_J = new Vector3D(0.0D, 1.0D, 0.0D);
    public static final Vector3D MINUS_J = new Vector3D(0.0D, -1D, 0.0D);
    public static final Vector3D PLUS_K = new Vector3D(0.0D, 0.0D, 1.0D);
    public static final Vector3D MINUS_K = new Vector3D(0.0D, 0.0D, -1D);
    public static final Vector3D NaN = new Vector3D((0.0D / 0.0D), (0.0D / 0.0D), (0.0D / 0.0D));
    public static final Vector3D POSITIVE_INFINITY = new Vector3D((1.0D / 0.0D), (1.0D / 0.0D), (1.0D / 0.0D));
    public static final Vector3D NEGATIVE_INFINITY = new Vector3D((-1.0D / 0.0D), (-1.0D / 0.0D), (-1.0D / 0.0D));
    private static final Vector3DFormat DEFAULT_FORMAT = Vector3DFormat.getInstance();
    private static final long serialVersionUID = 0x473d08be3ad47c9bL;
    private final double x;
    private final double y;
    private final double z;

}
