// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Circle.java

package org.apache.commons.math3.geometry.spherical.twod;

import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
import org.apache.commons.math3.geometry.euclidean.threed.Vector3D;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.geometry.spherical.oned.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.twod:
//            S2Point, SubCircle, SphericalPolygonsSet

public class Circle
    implements Hyperplane, Embedding
{
    private static class CircleTransform
        implements Transform
    {

        public S2Point apply(Point point)
        {
            return new S2Point(rotation.applyTo(((S2Point)point).getVector()));
        }

        public Circle apply(Hyperplane hyperplane)
        {
            Circle circle = (Circle)hyperplane;
            return new Circle(rotation.applyTo(circle.pole), rotation.applyTo(circle.x), rotation.applyTo(circle.y), circle.tolerance);
        }

        public SubHyperplane apply(SubHyperplane sub, Hyperplane original, Hyperplane transformed)
        {
            return sub;
        }

        public volatile Hyperplane apply(Hyperplane x0)
        {
            return apply(x0);
        }

        public volatile Point apply(Point x0)
        {
            return apply(x0);
        }

        private final Rotation rotation;

        public CircleTransform(Rotation rotation)
        {
            this.rotation = rotation;
        }
    }


    public Circle(Vector3D pole, double tolerance)
    {
        reset(pole);
        this.tolerance = tolerance;
    }

    public Circle(S2Point first, S2Point second, double tolerance)
    {
        reset(first.getVector().crossProduct(second.getVector()));
        this.tolerance = tolerance;
    }

    private Circle(Vector3D pole, Vector3D x, Vector3D y, double tolerance)
    {
        this.pole = pole;
        this.x = x;
        this.y = y;
        this.tolerance = tolerance;
    }

    public Circle(Circle circle)
    {
        this(circle.pole, circle.x, circle.y, circle.tolerance);
    }

    public Circle copySelf()
    {
        return new Circle(this);
    }

    public void reset(Vector3D newPole)
    {
        pole = newPole.normalize();
        x = newPole.orthogonal();
        y = Vector3D.crossProduct(newPole, x).normalize();
    }

    public void revertSelf()
    {
        y = y.negate();
        pole = pole.negate();
    }

    public Circle getReverse()
    {
        return new Circle(pole.negate(), x, y.negate(), tolerance);
    }

    public Point project(Point point)
    {
        return toSpace(toSubSpace(point));
    }

    public double getTolerance()
    {
        return tolerance;
    }

    public S1Point toSubSpace(Point point)
    {
        return new S1Point(getPhase(((S2Point)point).getVector()));
    }

    public double getPhase(Vector3D direction)
    {
        return 3.1415926535897931D + FastMath.atan2(-direction.dotProduct(y), -direction.dotProduct(x));
    }

    public S2Point toSpace(Point point)
    {
        return new S2Point(getPointAt(((S1Point)point).getAlpha()));
    }

    public Vector3D getPointAt(double alpha)
    {
        return new Vector3D(FastMath.cos(alpha), x, FastMath.sin(alpha), y);
    }

    public Vector3D getXAxis()
    {
        return x;
    }

    public Vector3D getYAxis()
    {
        return y;
    }

    public Vector3D getPole()
    {
        return pole;
    }

    public Arc getInsideArc(Circle other)
    {
        double alpha = getPhase(other.pole);
        double halfPi = 1.5707963267948966D;
        return new Arc(alpha - 1.5707963267948966D, alpha + 1.5707963267948966D, tolerance);
    }

    public SubCircle wholeHyperplane()
    {
        return new SubCircle(this, new ArcsSet(tolerance));
    }

    public SphericalPolygonsSet wholeSpace()
    {
        return new SphericalPolygonsSet(tolerance);
    }

    public double getOffset(Point point)
    {
        return getOffset(((S2Point)point).getVector());
    }

    public double getOffset(Vector3D direction)
    {
        return Vector3D.angle(pole, direction) - 1.5707963267948966D;
    }

    public boolean sameOrientationAs(Hyperplane other)
    {
        Circle otherC = (Circle)other;
        return Vector3D.dotProduct(pole, otherC.pole) >= 0.0D;
    }

    public static Transform getTransform(Rotation rotation)
    {
        return new CircleTransform(rotation);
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

    Circle(Vector3D x0, Vector3D x1, Vector3D x2, double x3, _cls1 x4)
    {
        this(x0, x1, x2, x3);
    }

    private Vector3D pole;
    private Vector3D x;
    private Vector3D y;
    private final double tolerance;




}
