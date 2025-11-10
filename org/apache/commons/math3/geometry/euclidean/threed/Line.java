// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Line.java

package org.apache.commons.math3.geometry.euclidean.threed;

import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.Vector;
import org.apache.commons.math3.geometry.euclidean.oned.IntervalsSet;
import org.apache.commons.math3.geometry.euclidean.oned.Vector1D;
import org.apache.commons.math3.geometry.partitioning.Embedding;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Vector3D, SubLine

public class Line
    implements Embedding
{

    public Line(Vector3D p1, Vector3D p2, double tolerance)
        throws MathIllegalArgumentException
    {
        reset(p1, p2);
        this.tolerance = tolerance;
    }

    public Line(Line line)
    {
        direction = line.direction;
        zero = line.zero;
        tolerance = line.tolerance;
    }

    /**
     * @deprecated Method Line is deprecated
     */

    public Line(Vector3D p1, Vector3D p2)
        throws MathIllegalArgumentException
    {
        this(p1, p2, 1E-010D);
    }

    public void reset(Vector3D p1, Vector3D p2)
        throws MathIllegalArgumentException
    {
        Vector3D delta = p2.subtract(p1);
        double norm2 = delta.getNormSq();
        if(norm2 == 0.0D)
        {
            throw new MathIllegalArgumentException(LocalizedFormats.ZERO_NORM, new Object[0]);
        } else
        {
            direction = new Vector3D(1.0D / FastMath.sqrt(norm2), delta);
            zero = new Vector3D(1.0D, p1, -p1.dotProduct(delta) / norm2, delta);
            return;
        }
    }

    public double getTolerance()
    {
        return tolerance;
    }

    public Line revert()
    {
        Line reverted = new Line(this);
        reverted.direction = reverted.direction.negate();
        return reverted;
    }

    public Vector3D getDirection()
    {
        return direction;
    }

    public Vector3D getOrigin()
    {
        return zero;
    }

    public double getAbscissa(Vector3D point)
    {
        return point.subtract(zero).dotProduct(direction);
    }

    public Vector3D pointAt(double abscissa)
    {
        return new Vector3D(1.0D, zero, abscissa, direction);
    }

    public Vector1D toSubSpace(Vector vector)
    {
        return toSubSpace(((Point) (vector)));
    }

    public Vector3D toSpace(Vector vector)
    {
        return toSpace(((Point) (vector)));
    }

    public Vector1D toSubSpace(Point point)
    {
        return new Vector1D(getAbscissa((Vector3D)point));
    }

    public Vector3D toSpace(Point point)
    {
        return pointAt(((Vector1D)point).getX());
    }

    public boolean isSimilarTo(Line line)
    {
        double angle = Vector3D.angle(direction, line.direction);
        return (angle < tolerance || angle > 3.1415926535897931D - tolerance) && contains(line.zero);
    }

    public boolean contains(Vector3D p)
    {
        return distance(p) < tolerance;
    }

    public double distance(Vector3D p)
    {
        Vector3D d = p.subtract(zero);
        Vector3D n = new Vector3D(1.0D, d, -d.dotProduct(direction), direction);
        return n.getNorm();
    }

    public double distance(Line line)
    {
        Vector3D normal = Vector3D.crossProduct(direction, line.direction);
        double n = normal.getNorm();
        if(n < Precision.SAFE_MIN)
        {
            return distance(line.zero);
        } else
        {
            double offset = line.zero.subtract(zero).dotProduct(normal) / n;
            return FastMath.abs(offset);
        }
    }

    public Vector3D closestPoint(Line line)
    {
        double cos = direction.dotProduct(line.direction);
        double n = 1.0D - cos * cos;
        if(n < Precision.EPSILON)
        {
            return zero;
        } else
        {
            Vector3D delta0 = line.zero.subtract(zero);
            double a = delta0.dotProduct(direction);
            double b = delta0.dotProduct(line.direction);
            return new Vector3D(1.0D, zero, (a - b * cos) / n, direction);
        }
    }

    public Vector3D intersection(Line line)
    {
        Vector3D closest = closestPoint(line);
        return line.contains(closest) ? closest : null;
    }

    public SubLine wholeLine()
    {
        return new SubLine(this, new IntervalsSet(tolerance));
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
    private Vector3D direction;
    private Vector3D zero;
    private final double tolerance;
}
