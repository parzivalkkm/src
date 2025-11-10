// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LimitAngle.java

package org.apache.commons.math3.geometry.spherical.oned;

import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.partitioning.*;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.oned:
//            S1Point, SubLimitAngle, ArcsSet

public class LimitAngle
    implements Hyperplane
{

    public LimitAngle(S1Point location, boolean direct, double tolerance)
    {
        this.location = location;
        this.direct = direct;
        this.tolerance = tolerance;
    }

    public LimitAngle copySelf()
    {
        return this;
    }

    public double getOffset(Point point)
    {
        double delta = ((S1Point)point).getAlpha() - location.getAlpha();
        return direct ? delta : -delta;
    }

    public boolean isDirect()
    {
        return direct;
    }

    public LimitAngle getReverse()
    {
        return new LimitAngle(location, !direct, tolerance);
    }

    public SubLimitAngle wholeHyperplane()
    {
        return new SubLimitAngle(this, null);
    }

    public ArcsSet wholeSpace()
    {
        return new ArcsSet(tolerance);
    }

    public boolean sameOrientationAs(Hyperplane other)
    {
        return !(direct ^ ((LimitAngle)other).direct);
    }

    public S1Point getLocation()
    {
        return location;
    }

    public Point project(Point point)
    {
        return location;
    }

    public double getTolerance()
    {
        return tolerance;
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

    private S1Point location;
    private boolean direct;
    private final double tolerance;
}
