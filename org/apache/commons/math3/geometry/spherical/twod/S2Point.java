// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   S2Point.java

package org.apache.commons.math3.geometry.spherical.twod;

import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.Space;
import org.apache.commons.math3.geometry.euclidean.threed.Vector3D;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.twod:
//            Sphere2D

public class S2Point
    implements Point
{

    public S2Point(double theta, double phi)
        throws OutOfRangeException
    {
        this(theta, phi, vector(theta, phi));
    }

    public S2Point(Vector3D vector)
        throws MathArithmeticException
    {
        this(FastMath.atan2(vector.getY(), vector.getX()), Vector3D.angle(Vector3D.PLUS_K, vector), vector.normalize());
    }

    private S2Point(double theta, double phi, Vector3D vector)
    {
        this.theta = theta;
        this.phi = phi;
        this.vector = vector;
    }

    private static Vector3D vector(double theta, double phi)
        throws OutOfRangeException
    {
        if(phi < 0.0D || phi > 3.1415926535897931D)
        {
            throw new OutOfRangeException(Double.valueOf(phi), Integer.valueOf(0), Double.valueOf(3.1415926535897931D));
        } else
        {
            double cosTheta = FastMath.cos(theta);
            double sinTheta = FastMath.sin(theta);
            double cosPhi = FastMath.cos(phi);
            double sinPhi = FastMath.sin(phi);
            return new Vector3D(cosTheta * sinPhi, sinTheta * sinPhi, cosPhi);
        }
    }

    public double getTheta()
    {
        return theta;
    }

    public double getPhi()
    {
        return phi;
    }

    public Vector3D getVector()
    {
        return vector;
    }

    public Space getSpace()
    {
        return Sphere2D.getInstance();
    }

    public boolean isNaN()
    {
        return Double.isNaN(theta) || Double.isNaN(phi);
    }

    public S2Point negate()
    {
        return new S2Point(-theta, 3.1415926535897931D - phi, vector.negate());
    }

    public double distance(Point point)
    {
        return distance(this, (S2Point)point);
    }

    public static double distance(S2Point p1, S2Point p2)
    {
        return Vector3D.angle(p1.vector, p2.vector);
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof S2Point)
        {
            S2Point rhs = (S2Point)other;
            if(rhs.isNaN())
                return isNaN();
            else
                return theta == rhs.theta && phi == rhs.phi;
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
            return 134 * (37 * MathUtils.hash(theta) + MathUtils.hash(phi));
    }

    public static final S2Point PLUS_I;
    public static final S2Point PLUS_J;
    public static final S2Point PLUS_K;
    public static final S2Point MINUS_I;
    public static final S2Point MINUS_J;
    public static final S2Point MINUS_K;
    public static final S2Point NaN;
    private static final long serialVersionUID = 0x1332d92L;
    private final double theta;
    private final double phi;
    private final Vector3D vector;

    static 
    {
        PLUS_I = new S2Point(0.0D, 1.5707963267948966D, Vector3D.PLUS_I);
        PLUS_J = new S2Point(1.5707963267948966D, 1.5707963267948966D, Vector3D.PLUS_J);
        PLUS_K = new S2Point(0.0D, 0.0D, Vector3D.PLUS_K);
        MINUS_I = new S2Point(3.1415926535897931D, 1.5707963267948966D, Vector3D.MINUS_I);
        MINUS_J = new S2Point(4.7123889803846897D, 1.5707963267948966D, Vector3D.MINUS_J);
        MINUS_K = new S2Point(0.0D, 3.1415926535897931D, Vector3D.MINUS_K);
        NaN = new S2Point((0.0D / 0.0D), (0.0D / 0.0D), Vector3D.NaN);
    }
}
