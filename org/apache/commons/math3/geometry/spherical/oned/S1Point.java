// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   S1Point.java

package org.apache.commons.math3.geometry.spherical.oned;

import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.Space;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.oned:
//            Sphere1D

public class S1Point
    implements Point
{

    public S1Point(double alpha)
    {
        this(MathUtils.normalizeAngle(alpha, 3.1415926535897931D), new Vector2D(FastMath.cos(alpha), FastMath.sin(alpha)));
    }

    private S1Point(double alpha, Vector2D vector)
    {
        this.alpha = alpha;
        this.vector = vector;
    }

    public double getAlpha()
    {
        return alpha;
    }

    public Vector2D getVector()
    {
        return vector;
    }

    public Space getSpace()
    {
        return Sphere1D.getInstance();
    }

    public boolean isNaN()
    {
        return Double.isNaN(alpha);
    }

    public double distance(Point point)
    {
        return distance(this, (S1Point)point);
    }

    public static double distance(S1Point p1, S1Point p2)
    {
        return Vector2D.angle(p1.vector, p2.vector);
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof S1Point)
        {
            S1Point rhs = (S1Point)other;
            if(rhs.isNaN())
                return isNaN();
            else
                return alpha == rhs.alpha;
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
            return 1759 * MathUtils.hash(alpha);
    }

    public static final S1Point NaN;
    private static final long serialVersionUID = 0x1332d92L;
    private final double alpha;
    private final Vector2D vector;

    static 
    {
        NaN = new S1Point((0.0D / 0.0D), Vector2D.NaN);
    }
}
