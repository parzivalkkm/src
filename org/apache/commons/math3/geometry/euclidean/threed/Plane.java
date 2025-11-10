// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Plane.java

package org.apache.commons.math3.geometry.euclidean.threed;

import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.Vector;
import org.apache.commons.math3.geometry.euclidean.oned.Vector1D;
import org.apache.commons.math3.geometry.euclidean.twod.PolygonsSet;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Vector3D, Line, SubPlane, PolyhedronsSet, 
//            Rotation

public class Plane
    implements Hyperplane, Embedding
{

    public Plane(Vector3D normal, double tolerance)
        throws MathArithmeticException
    {
        setNormal(normal);
        this.tolerance = tolerance;
        originOffset = 0.0D;
        setFrame();
    }

    public Plane(Vector3D p, Vector3D normal, double tolerance)
        throws MathArithmeticException
    {
        setNormal(normal);
        this.tolerance = tolerance;
        originOffset = -p.dotProduct(w);
        setFrame();
    }

    public Plane(Vector3D p1, Vector3D p2, Vector3D p3, double tolerance)
        throws MathArithmeticException
    {
        this(p1, p2.subtract(p1).crossProduct(p3.subtract(p1)), tolerance);
    }

    /**
     * @deprecated Method Plane is deprecated
     */

    public Plane(Vector3D normal)
        throws MathArithmeticException
    {
        this(normal, 1E-010D);
    }

    /**
     * @deprecated Method Plane is deprecated
     */

    public Plane(Vector3D p, Vector3D normal)
        throws MathArithmeticException
    {
        this(p, normal, 1E-010D);
    }

    /**
     * @deprecated Method Plane is deprecated
     */

    public Plane(Vector3D p1, Vector3D p2, Vector3D p3)
        throws MathArithmeticException
    {
        this(p1, p2, p3, 1E-010D);
    }

    public Plane(Plane plane)
    {
        originOffset = plane.originOffset;
        origin = plane.origin;
        u = plane.u;
        v = plane.v;
        w = plane.w;
        tolerance = plane.tolerance;
    }

    public Plane copySelf()
    {
        return new Plane(this);
    }

    public void reset(Vector3D p, Vector3D normal)
        throws MathArithmeticException
    {
        setNormal(normal);
        originOffset = -p.dotProduct(w);
        setFrame();
    }

    public void reset(Plane original)
    {
        originOffset = original.originOffset;
        origin = original.origin;
        u = original.u;
        v = original.v;
        w = original.w;
    }

    private void setNormal(Vector3D normal)
        throws MathArithmeticException
    {
        double norm = normal.getNorm();
        if(norm < 1E-010D)
        {
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        } else
        {
            w = new Vector3D(1.0D / norm, normal);
            return;
        }
    }

    private void setFrame()
    {
        origin = new Vector3D(-originOffset, w);
        u = w.orthogonal();
        v = Vector3D.crossProduct(w, u);
    }

    public Vector3D getOrigin()
    {
        return origin;
    }

    public Vector3D getNormal()
    {
        return w;
    }

    public Vector3D getU()
    {
        return u;
    }

    public Vector3D getV()
    {
        return v;
    }

    public Point project(Point point)
    {
        return toSpace(toSubSpace(point));
    }

    public double getTolerance()
    {
        return tolerance;
    }

    public void revertSelf()
    {
        Vector3D tmp = u;
        u = v;
        v = tmp;
        w = w.negate();
        originOffset = -originOffset;
    }

    public Vector2D toSubSpace(Vector vector)
    {
        return toSubSpace(((Point) (vector)));
    }

    public Vector3D toSpace(Vector vector)
    {
        return toSpace(((Point) (vector)));
    }

    public Vector2D toSubSpace(Point point)
    {
        Vector3D p3D = (Vector3D)point;
        return new Vector2D(p3D.dotProduct(u), p3D.dotProduct(v));
    }

    public Vector3D toSpace(Point point)
    {
        Vector2D p2D = (Vector2D)point;
        return new Vector3D(p2D.getX(), u, p2D.getY(), v, -originOffset, w);
    }

    public Vector3D getPointAt(Vector2D inPlane, double offset)
    {
        return new Vector3D(inPlane.getX(), u, inPlane.getY(), v, offset - originOffset, w);
    }

    public boolean isSimilarTo(Plane plane)
    {
        double angle = Vector3D.angle(w, plane.w);
        return angle < 1E-010D && FastMath.abs(originOffset - plane.originOffset) < 1E-010D || angle > 3.1415926534897931D && FastMath.abs(originOffset + plane.originOffset) < 1E-010D;
    }

    public Plane rotate(Vector3D center, Rotation rotation)
    {
        Vector3D delta = origin.subtract(center);
        Plane plane = new Plane(center.add(rotation.applyTo(delta)), rotation.applyTo(w), tolerance);
        plane.u = rotation.applyTo(u);
        plane.v = rotation.applyTo(v);
        return plane;
    }

    public Plane translate(Vector3D translation)
    {
        Plane plane = new Plane(origin.add(translation), w, tolerance);
        plane.u = u;
        plane.v = v;
        return plane;
    }

    public Vector3D intersection(Line line)
    {
        Vector3D direction = line.getDirection();
        double dot = w.dotProduct(direction);
        if(FastMath.abs(dot) < 1E-010D)
        {
            return null;
        } else
        {
            Vector3D point = line.toSpace(Vector1D.ZERO);
            double k = -(originOffset + w.dotProduct(point)) / dot;
            return new Vector3D(1.0D, point, k, direction);
        }
    }

    public Line intersection(Plane other)
    {
        Vector3D direction = Vector3D.crossProduct(w, other.w);
        if(direction.getNorm() < 1E-010D)
        {
            return null;
        } else
        {
            Vector3D point = intersection(this, other, new Plane(direction, tolerance));
            return new Line(point, point.add(direction), tolerance);
        }
    }

    public static Vector3D intersection(Plane plane1, Plane plane2, Plane plane3)
    {
        double a1 = plane1.w.getX();
        double b1 = plane1.w.getY();
        double c1 = plane1.w.getZ();
        double d1 = plane1.originOffset;
        double a2 = plane2.w.getX();
        double b2 = plane2.w.getY();
        double c2 = plane2.w.getZ();
        double d2 = plane2.originOffset;
        double a3 = plane3.w.getX();
        double b3 = plane3.w.getY();
        double c3 = plane3.w.getZ();
        double d3 = plane3.originOffset;
        double a23 = b2 * c3 - b3 * c2;
        double b23 = c2 * a3 - c3 * a2;
        double c23 = a2 * b3 - a3 * b2;
        double determinant = a1 * a23 + b1 * b23 + c1 * c23;
        if(FastMath.abs(determinant) < 1E-010D)
        {
            return null;
        } else
        {
            double r = 1.0D / determinant;
            return new Vector3D((-a23 * d1 - (c1 * b3 - c3 * b1) * d2 - (c2 * b1 - c1 * b2) * d3) * r, (-b23 * d1 - (c3 * a1 - c1 * a3) * d2 - (c1 * a2 - c2 * a1) * d3) * r, (-c23 * d1 - (b1 * a3 - b3 * a1) * d2 - (b2 * a1 - b1 * a2) * d3) * r);
        }
    }

    public SubPlane wholeHyperplane()
    {
        return new SubPlane(this, new PolygonsSet(tolerance));
    }

    public PolyhedronsSet wholeSpace()
    {
        return new PolyhedronsSet(tolerance);
    }

    public boolean contains(Vector3D p)
    {
        return FastMath.abs(getOffset(p)) < 1E-010D;
    }

    public double getOffset(Plane plane)
    {
        return originOffset + (sameOrientationAs(plane) ? -plane.originOffset : plane.originOffset);
    }

    public double getOffset(Vector vector)
    {
        return getOffset(((Point) (vector)));
    }

    public double getOffset(Point point)
    {
        return ((Vector3D)point).dotProduct(w) + originOffset;
    }

    public boolean sameOrientationAs(Hyperplane other)
    {
        return ((Plane)other).w.dotProduct(w) > 0.0D;
    }

    public volatile Region wholeSpace()
    {
        return wholeSpace();
    }

    public volatile SubHyperplane wholeHyperplane()
    {
        return wholeHyperplane();
    }

    public volatile Hyperplane copySelf()
    {
        return copySelf();
    }

    public volatile Point toSpace(Point x0)
    {
        return toSpace(x0);
    }

    public volatile Point toSubSpace(Point x0)
    {
        return toSubSpace(x0);
    }

    private static final double DEFAULT_TOLERANCE = 1E-010D;
    private double originOffset;
    private Vector3D origin;
    private Vector3D u;
    private Vector3D v;
    private Vector3D w;
    private final double tolerance;
}
