// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector2D.java

package org.apache.commons.math3.geometry.euclidean.twod;

import java.text.NumberFormat;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.*;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod:
//            Vector2DFormat, Euclidean2D

public class Vector2D
    implements Vector
{

    public Vector2D(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public Vector2D(double v[])
        throws DimensionMismatchException
    {
        if(v.length != 2)
        {
            throw new DimensionMismatchException(v.length, 2);
        } else
        {
            x = v[0];
            y = v[1];
            return;
        }
    }

    public Vector2D(double a, Vector2D u)
    {
        x = a * u.x;
        y = a * u.y;
    }

    public Vector2D(double a1, Vector2D u1, double a2, Vector2D u2)
    {
        x = a1 * u1.x + a2 * u2.x;
        y = a1 * u1.y + a2 * u2.y;
    }

    public Vector2D(double a1, Vector2D u1, double a2, Vector2D u2, double a3, Vector2D u3)
    {
        x = a1 * u1.x + a2 * u2.x + a3 * u3.x;
        y = a1 * u1.y + a2 * u2.y + a3 * u3.y;
    }

    public Vector2D(double a1, Vector2D u1, double a2, Vector2D u2, double a3, Vector2D u3, double a4, Vector2D u4)
    {
        x = a1 * u1.x + a2 * u2.x + a3 * u3.x + a4 * u4.x;
        y = a1 * u1.y + a2 * u2.y + a3 * u3.y + a4 * u4.y;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public double[] toArray()
    {
        return (new double[] {
            x, y
        });
    }

    public Space getSpace()
    {
        return Euclidean2D.getInstance();
    }

    public Vector2D getZero()
    {
        return ZERO;
    }

    public double getNorm1()
    {
        return FastMath.abs(x) + FastMath.abs(y);
    }

    public double getNorm()
    {
        return FastMath.sqrt(x * x + y * y);
    }

    public double getNormSq()
    {
        return x * x + y * y;
    }

    public double getNormInf()
    {
        return FastMath.max(FastMath.abs(x), FastMath.abs(y));
    }

    public Vector2D add(Vector v)
    {
        Vector2D v2 = (Vector2D)v;
        return new Vector2D(x + v2.getX(), y + v2.getY());
    }

    public Vector2D add(double factor, Vector v)
    {
        Vector2D v2 = (Vector2D)v;
        return new Vector2D(x + factor * v2.getX(), y + factor * v2.getY());
    }

    public Vector2D subtract(Vector p)
    {
        Vector2D p3 = (Vector2D)p;
        return new Vector2D(x - p3.x, y - p3.y);
    }

    public Vector2D subtract(double factor, Vector v)
    {
        Vector2D v2 = (Vector2D)v;
        return new Vector2D(x - factor * v2.getX(), y - factor * v2.getY());
    }

    public Vector2D normalize()
        throws MathArithmeticException
    {
        double s = getNorm();
        if(s == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR, new Object[0]);
        else
            return scalarMultiply(1.0D / s);
    }

    public static double angle(Vector2D v1, Vector2D v2)
        throws MathArithmeticException
    {
        double normProduct = v1.getNorm() * v2.getNorm();
        if(normProduct == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        double dot = v1.dotProduct(v2);
        double threshold = normProduct * 0.99990000000000001D;
        if(dot < -threshold || dot > threshold)
        {
            double n = FastMath.abs(MathArrays.linearCombination(v1.x, v2.y, -v1.y, v2.x));
            if(dot >= 0.0D)
                return FastMath.asin(n / normProduct);
            else
                return 3.1415926535897931D - FastMath.asin(n / normProduct);
        } else
        {
            return FastMath.acos(dot / normProduct);
        }
    }

    public Vector2D negate()
    {
        return new Vector2D(-x, -y);
    }

    public Vector2D scalarMultiply(double a)
    {
        return new Vector2D(a * x, a * y);
    }

    public boolean isNaN()
    {
        return Double.isNaN(x) || Double.isNaN(y);
    }

    public boolean isInfinite()
    {
        return !isNaN() && (Double.isInfinite(x) || Double.isInfinite(y));
    }

    public double distance1(Vector p)
    {
        Vector2D p3 = (Vector2D)p;
        double dx = FastMath.abs(p3.x - x);
        double dy = FastMath.abs(p3.y - y);
        return dx + dy;
    }

    public double distance(Vector p)
    {
        return distance(((Point) (p)));
    }

    public double distance(Point p)
    {
        Vector2D p3 = (Vector2D)p;
        double dx = p3.x - x;
        double dy = p3.y - y;
        return FastMath.sqrt(dx * dx + dy * dy);
    }

    public double distanceInf(Vector p)
    {
        Vector2D p3 = (Vector2D)p;
        double dx = FastMath.abs(p3.x - x);
        double dy = FastMath.abs(p3.y - y);
        return FastMath.max(dx, dy);
    }

    public double distanceSq(Vector p)
    {
        Vector2D p3 = (Vector2D)p;
        double dx = p3.x - x;
        double dy = p3.y - y;
        return dx * dx + dy * dy;
    }

    public double dotProduct(Vector v)
    {
        Vector2D v2 = (Vector2D)v;
        return MathArrays.linearCombination(x, v2.x, y, v2.y);
    }

    public double crossProduct(Vector2D p1, Vector2D p2)
    {
        double x1 = p2.getX() - p1.getX();
        double y1 = getY() - p1.getY();
        double x2 = getX() - p1.getX();
        double y2 = p2.getY() - p1.getY();
        return MathArrays.linearCombination(x1, y1, -x2, y2);
    }

    public static double distance(Vector2D p1, Vector2D p2)
    {
        return p1.distance(((Vector) (p2)));
    }

    public static double distanceInf(Vector2D p1, Vector2D p2)
    {
        return p1.distanceInf(((Vector) (p2)));
    }

    public static double distanceSq(Vector2D p1, Vector2D p2)
    {
        return p1.distanceSq(((Vector) (p2)));
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof Vector2D)
        {
            Vector2D rhs = (Vector2D)other;
            if(rhs.isNaN())
                return isNaN();
            else
                return x == rhs.x && y == rhs.y;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        if(isNaN())
            return 542;
        else
            return 122 * (76 * MathUtils.hash(x) + MathUtils.hash(y));
    }

    public String toString()
    {
        return Vector2DFormat.getInstance().format(this);
    }

    public String toString(NumberFormat format)
    {
        return (new Vector2DFormat(format)).format(this);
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

    public static final Vector2D ZERO = new Vector2D(0.0D, 0.0D);
    public static final Vector2D NaN = new Vector2D((0.0D / 0.0D), (0.0D / 0.0D));
    public static final Vector2D POSITIVE_INFINITY = new Vector2D((1.0D / 0.0D), (1.0D / 0.0D));
    public static final Vector2D NEGATIVE_INFINITY = new Vector2D((-1.0D / 0.0D), (-1.0D / 0.0D));
    private static final long serialVersionUID = 0x3b45b4a2933f2caL;
    private final double x;
    private final double y;

}
