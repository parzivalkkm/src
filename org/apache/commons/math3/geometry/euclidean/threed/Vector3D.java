// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector3D.java

package org.apache.commons.math3.geometry.euclidean.threed;

import java.io.Serializable;
import java.text.NumberFormat;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.*;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Vector3DFormat, Euclidean3D

public class Vector3D
    implements Serializable, Vector
{

    public Vector3D(double x, double y, double z)
    {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector3D(double v[])
        throws DimensionMismatchException
    {
        if(v.length != 3)
        {
            throw new DimensionMismatchException(v.length, 3);
        } else
        {
            x = v[0];
            y = v[1];
            z = v[2];
            return;
        }
    }

    public Vector3D(double alpha, double delta)
    {
        double cosDelta = FastMath.cos(delta);
        x = FastMath.cos(alpha) * cosDelta;
        y = FastMath.sin(alpha) * cosDelta;
        z = FastMath.sin(delta);
    }

    public Vector3D(double a, Vector3D u)
    {
        x = a * u.x;
        y = a * u.y;
        z = a * u.z;
    }

    public Vector3D(double a1, Vector3D u1, double a2, Vector3D u2)
    {
        x = MathArrays.linearCombination(a1, u1.x, a2, u2.x);
        y = MathArrays.linearCombination(a1, u1.y, a2, u2.y);
        z = MathArrays.linearCombination(a1, u1.z, a2, u2.z);
    }

    public Vector3D(double a1, Vector3D u1, double a2, Vector3D u2, double a3, Vector3D u3)
    {
        x = MathArrays.linearCombination(a1, u1.x, a2, u2.x, a3, u3.x);
        y = MathArrays.linearCombination(a1, u1.y, a2, u2.y, a3, u3.y);
        z = MathArrays.linearCombination(a1, u1.z, a2, u2.z, a3, u3.z);
    }

    public Vector3D(double a1, Vector3D u1, double a2, Vector3D u2, double a3, Vector3D u3, double a4, Vector3D u4)
    {
        x = MathArrays.linearCombination(a1, u1.x, a2, u2.x, a3, u3.x, a4, u4.x);
        y = MathArrays.linearCombination(a1, u1.y, a2, u2.y, a3, u3.y, a4, u4.y);
        z = MathArrays.linearCombination(a1, u1.z, a2, u2.z, a3, u3.z, a4, u4.z);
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

    public double[] toArray()
    {
        return (new double[] {
            x, y, z
        });
    }

    public Space getSpace()
    {
        return Euclidean3D.getInstance();
    }

    public Vector3D getZero()
    {
        return ZERO;
    }

    public double getNorm1()
    {
        return FastMath.abs(x) + FastMath.abs(y) + FastMath.abs(z);
    }

    public double getNorm()
    {
        return FastMath.sqrt(x * x + y * y + z * z);
    }

    public double getNormSq()
    {
        return x * x + y * y + z * z;
    }

    public double getNormInf()
    {
        return FastMath.max(FastMath.max(FastMath.abs(x), FastMath.abs(y)), FastMath.abs(z));
    }

    public double getAlpha()
    {
        return FastMath.atan2(y, x);
    }

    public double getDelta()
    {
        return FastMath.asin(z / getNorm());
    }

    public Vector3D add(Vector v)
    {
        Vector3D v3 = (Vector3D)v;
        return new Vector3D(x + v3.x, y + v3.y, z + v3.z);
    }

    public Vector3D add(double factor, Vector v)
    {
        return new Vector3D(1.0D, this, factor, (Vector3D)v);
    }

    public Vector3D subtract(Vector v)
    {
        Vector3D v3 = (Vector3D)v;
        return new Vector3D(x - v3.x, y - v3.y, z - v3.z);
    }

    public Vector3D subtract(double factor, Vector v)
    {
        return new Vector3D(1.0D, this, -factor, (Vector3D)v);
    }

    public Vector3D normalize()
        throws MathArithmeticException
    {
        double s = getNorm();
        if(s == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR, new Object[0]);
        else
            return scalarMultiply(1.0D / s);
    }

    public Vector3D orthogonal()
        throws MathArithmeticException
    {
        double threshold = 0.59999999999999998D * getNorm();
        if(threshold == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        if(FastMath.abs(x) <= threshold)
        {
            double inverse = 1.0D / FastMath.sqrt(y * y + z * z);
            return new Vector3D(0.0D, inverse * z, -inverse * y);
        }
        if(FastMath.abs(y) <= threshold)
        {
            double inverse = 1.0D / FastMath.sqrt(x * x + z * z);
            return new Vector3D(-inverse * z, 0.0D, inverse * x);
        } else
        {
            double inverse = 1.0D / FastMath.sqrt(x * x + y * y);
            return new Vector3D(inverse * y, -inverse * x, 0.0D);
        }
    }

    public static double angle(Vector3D v1, Vector3D v2)
        throws MathArithmeticException
    {
        double normProduct = v1.getNorm() * v2.getNorm();
        if(normProduct == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        double dot = v1.dotProduct(v2);
        double threshold = normProduct * 0.99990000000000001D;
        if(dot < -threshold || dot > threshold)
        {
            Vector3D v3 = crossProduct(v1, v2);
            if(dot >= 0.0D)
                return FastMath.asin(v3.getNorm() / normProduct);
            else
                return 3.1415926535897931D - FastMath.asin(v3.getNorm() / normProduct);
        } else
        {
            return FastMath.acos(dot / normProduct);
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
            return 642;
        else
            return 643 * (164 * MathUtils.hash(x) + 3 * MathUtils.hash(y) + MathUtils.hash(z));
    }

    public double dotProduct(Vector v)
    {
        Vector3D v3 = (Vector3D)v;
        return MathArrays.linearCombination(x, v3.x, y, v3.y, z, v3.z);
    }

    public Vector3D crossProduct(Vector v)
    {
        Vector3D v3 = (Vector3D)v;
        return new Vector3D(MathArrays.linearCombination(y, v3.z, -z, v3.y), MathArrays.linearCombination(z, v3.x, -x, v3.z), MathArrays.linearCombination(x, v3.y, -y, v3.x));
    }

    public double distance1(Vector v)
    {
        Vector3D v3 = (Vector3D)v;
        double dx = FastMath.abs(v3.x - x);
        double dy = FastMath.abs(v3.y - y);
        double dz = FastMath.abs(v3.z - z);
        return dx + dy + dz;
    }

    public double distance(Vector v)
    {
        return distance(((Point) (v)));
    }

    public double distance(Point v)
    {
        Vector3D v3 = (Vector3D)v;
        double dx = v3.x - x;
        double dy = v3.y - y;
        double dz = v3.z - z;
        return FastMath.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public double distanceInf(Vector v)
    {
        Vector3D v3 = (Vector3D)v;
        double dx = FastMath.abs(v3.x - x);
        double dy = FastMath.abs(v3.y - y);
        double dz = FastMath.abs(v3.z - z);
        return FastMath.max(FastMath.max(dx, dy), dz);
    }

    public double distanceSq(Vector v)
    {
        Vector3D v3 = (Vector3D)v;
        double dx = v3.x - x;
        double dy = v3.y - y;
        double dz = v3.z - z;
        return dx * dx + dy * dy + dz * dz;
    }

    public static double dotProduct(Vector3D v1, Vector3D v2)
    {
        return v1.dotProduct(((Vector) (v2)));
    }

    public static Vector3D crossProduct(Vector3D v1, Vector3D v2)
    {
        return v1.crossProduct(((Vector) (v2)));
    }

    public static double distance1(Vector3D v1, Vector3D v2)
    {
        return v1.distance1(((Vector) (v2)));
    }

    public static double distance(Vector3D v1, Vector3D v2)
    {
        return v1.distance(((Vector) (v2)));
    }

    public static double distanceInf(Vector3D v1, Vector3D v2)
    {
        return v1.distanceInf(((Vector) (v2)));
    }

    public static double distanceSq(Vector3D v1, Vector3D v2)
    {
        return v1.distanceSq(((Vector) (v2)));
    }

    public String toString()
    {
        return Vector3DFormat.getInstance().format(this);
    }

    public String toString(NumberFormat format)
    {
        return (new Vector3DFormat(format)).format(this);
    }

    public volatile Vector scalarMultiply(double x0)
    {
        return scalarMultiply(x0);
    }

    public volatile Vector normalize()
        throws MathArithmeticException
    {
        return normalize();
    }

    public volatile Vector negate()
    {
        return negate();
    }

    public volatile Vector subtract(double x0, Vector x1)
    {
        return subtract(x0, x1);
    }

    public volatile Vector subtract(Vector x0)
    {
        return subtract(x0);
    }

    public volatile Vector add(double x0, Vector x1)
    {
        return add(x0, x1);
    }

    public volatile Vector add(Vector x0)
    {
        return add(x0);
    }

    public volatile Vector getZero()
    {
        return getZero();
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
    private static final long serialVersionUID = 0x123a77380306b8a3L;
    private final double x;
    private final double y;
    private final double z;

}
