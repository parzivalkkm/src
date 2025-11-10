// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Line.java

package org.apache.commons.math3.geometry.euclidean.twod;

import java.awt.geom.AffineTransform;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.Vector;
import org.apache.commons.math3.geometry.euclidean.oned.*;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod:
//            Vector2D, SubLine, PolygonsSet

public class Line
    implements Hyperplane, Embedding
{
    private static class LineTransform
        implements Transform
    {

        public Vector2D apply(Point point)
        {
            Vector2D p2D = (Vector2D)point;
            double x = p2D.getX();
            double y = p2D.getY();
            return new Vector2D(MathArrays.linearCombination(cXX, x, cXY, y, cX1, 1.0D), MathArrays.linearCombination(cYX, x, cYY, y, cY1, 1.0D));
        }

        public Line apply(Hyperplane hyperplane)
        {
            Line line = (Line)hyperplane;
            double rOffset = MathArrays.linearCombination(c1X, line.cos, c1Y, line.sin, c11, line.originOffset);
            double rCos = MathArrays.linearCombination(cXX, line.cos, cXY, line.sin);
            double rSin = MathArrays.linearCombination(cYX, line.cos, cYY, line.sin);
            double inv = 1.0D / FastMath.sqrt(rSin * rSin + rCos * rCos);
            return new Line(3.1415926535897931D + FastMath.atan2(-rSin, -rCos), inv * rCos, inv * rSin, inv * rOffset, line.tolerance);
        }

        public SubHyperplane apply(SubHyperplane sub, Hyperplane original, Hyperplane transformed)
        {
            OrientedPoint op = (OrientedPoint)sub.getHyperplane();
            Line originalLine = (Line)original;
            Line transformedLine = (Line)transformed;
            Vector1D newLoc = transformedLine.toSubSpace(apply(((Point) (originalLine.toSpace(op.getLocation())))));
            return (new OrientedPoint(newLoc, op.isDirect(), originalLine.tolerance)).wholeHyperplane();
        }

        public volatile Hyperplane apply(Hyperplane x0)
        {
            return apply(x0);
        }

        public volatile Point apply(Point x0)
        {
            return apply(x0);
        }

        private double cXX;
        private double cXY;
        private double cX1;
        private double cYX;
        private double cYY;
        private double cY1;
        private double c1Y;
        private double c1X;
        private double c11;

        public LineTransform(AffineTransform transform)
            throws MathIllegalArgumentException
        {
            double m[] = new double[6];
            transform.getMatrix(m);
            cXX = m[0];
            cXY = m[2];
            cX1 = m[4];
            cYX = m[1];
            cYY = m[3];
            cY1 = m[5];
            c1Y = MathArrays.linearCombination(cXY, cY1, -cYY, cX1);
            c1X = MathArrays.linearCombination(cXX, cY1, -cYX, cX1);
            c11 = MathArrays.linearCombination(cXX, cYY, -cYX, cXY);
            if(FastMath.abs(c11) < 9.9999999999999995E-021D)
                throw new MathIllegalArgumentException(LocalizedFormats.NON_INVERTIBLE_TRANSFORM, new Object[0]);
            else
                return;
        }
    }


    public Line(Vector2D p1, Vector2D p2, double tolerance)
    {
        reset(p1, p2);
        this.tolerance = tolerance;
    }

    public Line(Vector2D p, double angle, double tolerance)
    {
        reset(p, angle);
        this.tolerance = tolerance;
    }

    private Line(double angle, double cos, double sin, double originOffset, double tolerance)
    {
        this.angle = angle;
        this.cos = cos;
        this.sin = sin;
        this.originOffset = originOffset;
        this.tolerance = tolerance;
        reverse = null;
    }

    /**
     * @deprecated Method Line is deprecated
     */

    public Line(Vector2D p1, Vector2D p2)
    {
        this(p1, p2, 1E-010D);
    }

    /**
     * @deprecated Method Line is deprecated
     */

    public Line(Vector2D p, double angle)
    {
        this(p, angle, 1E-010D);
    }

    public Line(Line line)
    {
        angle = MathUtils.normalizeAngle(line.angle, 3.1415926535897931D);
        cos = line.cos;
        sin = line.sin;
        originOffset = line.originOffset;
        tolerance = line.tolerance;
        reverse = null;
    }

    public Line copySelf()
    {
        return new Line(this);
    }

    public void reset(Vector2D p1, Vector2D p2)
    {
        unlinkReverse();
        double dx = p2.getX() - p1.getX();
        double dy = p2.getY() - p1.getY();
        double d = FastMath.hypot(dx, dy);
        if(d == 0.0D)
        {
            angle = 0.0D;
            cos = 1.0D;
            sin = 0.0D;
            originOffset = p1.getY();
        } else
        {
            angle = 3.1415926535897931D + FastMath.atan2(-dy, -dx);
            cos = dx / d;
            sin = dy / d;
            originOffset = MathArrays.linearCombination(p2.getX(), p1.getY(), -p1.getX(), p2.getY()) / d;
        }
    }

    public void reset(Vector2D p, double alpha)
    {
        unlinkReverse();
        angle = MathUtils.normalizeAngle(alpha, 3.1415926535897931D);
        cos = FastMath.cos(angle);
        sin = FastMath.sin(angle);
        originOffset = MathArrays.linearCombination(cos, p.getY(), -sin, p.getX());
    }

    public void revertSelf()
    {
        unlinkReverse();
        if(angle < 3.1415926535897931D)
            angle += 3.1415926535897931D;
        else
            angle -= 3.1415926535897931D;
        cos = -cos;
        sin = -sin;
        originOffset = -originOffset;
    }

    private void unlinkReverse()
    {
        if(reverse != null)
            reverse.reverse = null;
        reverse = null;
    }

    public Line getReverse()
    {
        if(reverse == null)
        {
            reverse = new Line(angle >= 3.1415926535897931D ? angle - 3.1415926535897931D : angle + 3.1415926535897931D, -cos, -sin, -originOffset, tolerance);
            reverse.reverse = this;
        }
        return reverse;
    }

    public Vector1D toSubSpace(Vector vector)
    {
        return toSubSpace(((Point) (vector)));
    }

    public Vector2D toSpace(Vector vector)
    {
        return toSpace(((Point) (vector)));
    }

    public Vector1D toSubSpace(Point point)
    {
        Vector2D p2 = (Vector2D)point;
        return new Vector1D(MathArrays.linearCombination(cos, p2.getX(), sin, p2.getY()));
    }

    public Vector2D toSpace(Point point)
    {
        double abscissa = ((Vector1D)point).getX();
        return new Vector2D(MathArrays.linearCombination(abscissa, cos, -originOffset, sin), MathArrays.linearCombination(abscissa, sin, originOffset, cos));
    }

    public Vector2D intersection(Line other)
    {
        double d = MathArrays.linearCombination(sin, other.cos, -other.sin, cos);
        if(FastMath.abs(d) < tolerance)
            return null;
        else
            return new Vector2D(MathArrays.linearCombination(cos, other.originOffset, -other.cos, originOffset) / d, MathArrays.linearCombination(sin, other.originOffset, -other.sin, originOffset) / d);
    }

    public Point project(Point point)
    {
        return toSpace(toSubSpace(point));
    }

    public double getTolerance()
    {
        return tolerance;
    }

    public SubLine wholeHyperplane()
    {
        return new SubLine(this, new IntervalsSet(tolerance));
    }

    public PolygonsSet wholeSpace()
    {
        return new PolygonsSet(tolerance);
    }

    public double getOffset(Line line)
    {
        return originOffset + (MathArrays.linearCombination(cos, line.cos, sin, line.sin) <= 0.0D ? line.originOffset : -line.originOffset);
    }

    public double getOffset(Vector vector)
    {
        return getOffset(((Point) (vector)));
    }

    public double getOffset(Point point)
    {
        Vector2D p2 = (Vector2D)point;
        return MathArrays.linearCombination(sin, p2.getX(), -cos, p2.getY(), 1.0D, originOffset);
    }

    public boolean sameOrientationAs(Hyperplane other)
    {
        Line otherL = (Line)other;
        return MathArrays.linearCombination(sin, otherL.sin, cos, otherL.cos) >= 0.0D;
    }

    public Vector2D getPointAt(Vector1D abscissa, double offset)
    {
        double x = abscissa.getX();
        double dOffset = offset - originOffset;
        return new Vector2D(MathArrays.linearCombination(x, cos, dOffset, sin), MathArrays.linearCombination(x, sin, -dOffset, cos));
    }

    public boolean contains(Vector2D p)
    {
        return FastMath.abs(getOffset(p)) < tolerance;
    }

    public double distance(Vector2D p)
    {
        return FastMath.abs(getOffset(p));
    }

    public boolean isParallelTo(Line line)
    {
        return FastMath.abs(MathArrays.linearCombination(sin, line.cos, -cos, line.sin)) < tolerance;
    }

    public void translateToPoint(Vector2D p)
    {
        originOffset = MathArrays.linearCombination(cos, p.getY(), -sin, p.getX());
    }

    public double getAngle()
    {
        return MathUtils.normalizeAngle(angle, 3.1415926535897931D);
    }

    public void setAngle(double angle)
    {
        unlinkReverse();
        this.angle = MathUtils.normalizeAngle(angle, 3.1415926535897931D);
        cos = FastMath.cos(this.angle);
        sin = FastMath.sin(this.angle);
    }

    public double getOriginOffset()
    {
        return originOffset;
    }

    public void setOriginOffset(double offset)
    {
        unlinkReverse();
        originOffset = offset;
    }

    public static Transform getTransform(AffineTransform transform)
        throws MathIllegalArgumentException
    {
        return new LineTransform(transform);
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

    Line(double x0, double x1, double x2, double x3, double x4, _cls1 x5)
    {
        this(x0, x1, x2, x3, x4);
    }

    private static final double DEFAULT_TOLERANCE = 1E-010D;
    private double angle;
    private double cos;
    private double sin;
    private double originOffset;
    private final double tolerance;
    private Line reverse;




}
