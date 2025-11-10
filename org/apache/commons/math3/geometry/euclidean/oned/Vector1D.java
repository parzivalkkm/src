// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector1D.java

package org.apache.commons.math3.geometry.euclidean.oned;

import java.text.NumberFormat;
import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.oned:
//            Vector1DFormat, Euclidean1D

public class Vector1D
    implements Vector
{

    public Vector1D(double x)
    {
        this.x = x;
    }

    public Vector1D(double a, Vector1D u)
    {
        x = a * u.x;
    }

    public Vector1D(double a1, Vector1D u1, double a2, Vector1D u2)
    {
        x = a1 * u1.x + a2 * u2.x;
    }

    public Vector1D(double a1, Vector1D u1, double a2, Vector1D u2, double a3, Vector1D u3)
    {
        x = a1 * u1.x + a2 * u2.x + a3 * u3.x;
    }

    public Vector1D(double a1, Vector1D u1, double a2, Vector1D u2, double a3, Vector1D u3, double a4, Vector1D u4)
    {
        x = a1 * u1.x + a2 * u2.x + a3 * u3.x + a4 * u4.x;
    }

    public double getX()
    {
        return x;
    }

    public Space getSpace()
    {
        return Euclidean1D.getInstance();
    }

    public Vector1D getZero()
    {
        return ZERO;
    }

    public double getNorm1()
    {
        return FastMath.abs(x);
    }

    public double getNorm()
    {
        return FastMath.abs(x);
    }

    public double getNormSq()
    {
        return x * x;
    }

    public double getNormInf()
    {
        return FastMath.abs(x);
    }

    public Vector1D add(Vector v)
    {
        Vector1D v1 = (Vector1D)v;
        return new Vector1D(x + v1.getX());
    }

    public Vector1D add(double factor, Vector v)
    {
        Vector1D v1 = (Vector1D)v;
        return new Vector1D(x + factor * v1.getX());
    }

    public Vector1D subtract(Vector p)
    {
        Vector1D p3 = (Vector1D)p;
        return new Vector1D(x - p3.x);
    }

    public Vector1D subtract(double factor, Vector v)
    {
        Vector1D v1 = (Vector1D)v;
        return new Vector1D(x - factor * v1.getX());
    }

    public Vector1D normalize()
        throws MathArithmeticException
    {
        double s = getNorm();
        if(s == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR, new Object[0]);
        else
            return scalarMultiply(1.0D / s);
    }

    public Vector1D negate()
    {
        return new Vector1D(-x);
    }

    public Vector1D scalarMultiply(double a)
    {
        return new Vector1D(a * x);
    }

    public boolean isNaN()
    {
        return Double.isNaN(x);
    }

    public boolean isInfinite()
    {
        return !isNaN() && Double.isInfinite(x);
    }

    public double distance1(Vector p)
    {
        Vector1D p3 = (Vector1D)p;
        double dx = FastMath.abs(p3.x - x);
        return dx;
    }

    /**
     * @deprecated Method distance is deprecated
     */

    public double distance(Vector p)
    {
        return distance(((Point) (p)));
    }

    public double distance(Point p)
    {
        Vector1D p3 = (Vector1D)p;
        double dx = p3.x - x;
        return FastMath.abs(dx);
    }

    public double distanceInf(Vector p)
    {
        Vector1D p3 = (Vector1D)p;
        double dx = FastMath.abs(p3.x - x);
        return dx;
    }

    public double distanceSq(Vector p)
    {
        Vector1D p3 = (Vector1D)p;
        double dx = p3.x - x;
        return dx * dx;
    }

    public double dotProduct(Vector v)
    {
        Vector1D v1 = (Vector1D)v;
        return x * v1.x;
    }

    public static double distance(Vector1D p1, Vector1D p2)
    {
        return p1.distance(((Vector) (p2)));
    }

    public static double distanceInf(Vector1D p1, Vector1D p2)
    {
        return p1.distanceInf(((Vector) (p2)));
    }

    public static double distanceSq(Vector1D p1, Vector1D p2)
    {
        return p1.distanceSq(((Vector) (p2)));
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof Vector1D)
        {
            Vector1D rhs = (Vector1D)other;
            if(rhs.isNaN())
                return isNaN();
            else
                return x == rhs.x;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        if(isNaN())
            return 7785;
        else
            return 997 * MathUtils.hash(x);
    }

    public String toString()
    {
        return Vector1DFormat.getInstance().format(this);
    }

    public String toString(NumberFormat format)
    {
        return (new Vector1DFormat(format)).format(this);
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

    public static final Vector1D ZERO = new Vector1D(0.0D);
    public static final Vector1D ONE = new Vector1D(1.0D);
    public static final Vector1D NaN = new Vector1D((0.0D / 0.0D));
    public static final Vector1D POSITIVE_INFINITY = new Vector1D((1.0D / 0.0D));
    public static final Vector1D NEGATIVE_INFINITY = new Vector1D((-1.0D / 0.0D));
    private static final long serialVersionUID = 0x68deb3d42eaab0b5L;
    private final double x;

}
