// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OrientedPoint.java

package org.apache.commons.math3.geometry.euclidean.oned;

import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.Vector;
import org.apache.commons.math3.geometry.partitioning.*;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.oned:
//            Vector1D, SubOrientedPoint, IntervalsSet

public class OrientedPoint
    implements Hyperplane
{

    public OrientedPoint(Vector1D location, boolean direct, double tolerance)
    {
        this.location = location;
        this.direct = direct;
        this.tolerance = tolerance;
    }

    /**
     * @deprecated Method OrientedPoint is deprecated
     */

    public OrientedPoint(Vector1D location, boolean direct)
    {
        this(location, direct, 1E-010D);
    }

    public OrientedPoint copySelf()
    {
        return this;
    }

    public double getOffset(Vector vector)
    {
        return getOffset(((Point) (vector)));
    }

    public double getOffset(Point point)
    {
        double delta = ((Vector1D)point).getX() - location.getX();
        return direct ? delta : -delta;
    }

    public SubOrientedPoint wholeHyperplane()
    {
        return new SubOrientedPoint(this, null);
    }

    public IntervalsSet wholeSpace()
    {
        return new IntervalsSet(tolerance);
    }

    public boolean sameOrientationAs(Hyperplane other)
    {
        return !(direct ^ ((OrientedPoint)other).direct);
    }

    public Point project(Point point)
    {
        return location;
    }

    public double getTolerance()
    {
        return tolerance;
    }

    public Vector1D getLocation()
    {
        return location;
    }

    public boolean isDirect()
    {
        return direct;
    }

    public void revertSelf()
    {
        direct = !direct;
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

    private static final double DEFAULT_TOLERANCE = 1E-010D;
    private Vector1D location;
    private boolean direct;
    private final double tolerance;
}
