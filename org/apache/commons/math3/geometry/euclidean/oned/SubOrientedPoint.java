// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubOrientedPoint.java

package org.apache.commons.math3.geometry.euclidean.oned;

import org.apache.commons.math3.geometry.partitioning.*;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.oned:
//            OrientedPoint

public class SubOrientedPoint extends AbstractSubHyperplane
{

    public SubOrientedPoint(Hyperplane hyperplane, Region remainingRegion)
    {
        super(hyperplane, remainingRegion);
    }

    public double getSize()
    {
        return 0.0D;
    }

    public boolean isEmpty()
    {
        return false;
    }

    protected AbstractSubHyperplane buildNew(Hyperplane hyperplane, Region remainingRegion)
    {
        return new SubOrientedPoint(hyperplane, remainingRegion);
    }

    public Side side(Hyperplane hyperplane)
    {
        double global = hyperplane.getOffset(((OrientedPoint)getHyperplane()).getLocation());
        return global >= -1E-010D ? global <= 1E-010D ? Side.HYPER : Side.PLUS : Side.MINUS;
    }

    public org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane split(Hyperplane hyperplane)
    {
        double global = hyperplane.getOffset(((OrientedPoint)getHyperplane()).getLocation());
        return global >= -1E-010D ? new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(this, null) : new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(null, this);
    }
}
