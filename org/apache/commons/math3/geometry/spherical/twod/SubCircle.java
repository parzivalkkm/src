// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubCircle.java

package org.apache.commons.math3.geometry.spherical.twod;

import org.apache.commons.math3.geometry.euclidean.threed.Vector3D;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.geometry.spherical.oned.ArcsSet;

// Referenced classes of package org.apache.commons.math3.geometry.spherical.twod:
//            Circle

public class SubCircle extends AbstractSubHyperplane
{

    public SubCircle(Hyperplane hyperplane, Region remainingRegion)
    {
        super(hyperplane, remainingRegion);
    }

    protected AbstractSubHyperplane buildNew(Hyperplane hyperplane, Region remainingRegion)
    {
        return new SubCircle(hyperplane, remainingRegion);
    }

    public Side side(Hyperplane hyperplane)
    {
        Circle thisCircle = (Circle)getHyperplane();
        Circle otherCircle = (Circle)hyperplane;
        double angle = Vector3D.angle(thisCircle.getPole(), otherCircle.getPole());
        if(angle < thisCircle.getTolerance() || angle > 3.1415926535897931D - thisCircle.getTolerance())
            return Side.HYPER;
        else
            return ((ArcsSet)getRemainingRegion()).side(thisCircle.getInsideArc(otherCircle));
    }

    public org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane split(Hyperplane hyperplane)
    {
        Circle thisCircle = (Circle)getHyperplane();
        Circle otherCircle = (Circle)hyperplane;
        double angle = Vector3D.angle(thisCircle.getPole(), otherCircle.getPole());
        if(angle < thisCircle.getTolerance())
            return new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(null, this);
        if(angle > 3.1415926535897931D - thisCircle.getTolerance())
        {
            return new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(this, null);
        } else
        {
            org.apache.commons.math3.geometry.spherical.oned.Arc arc = thisCircle.getInsideArc(otherCircle);
            org.apache.commons.math3.geometry.spherical.oned.ArcsSet.Split split = ((ArcsSet)getRemainingRegion()).split(arc);
            ArcsSet plus = split.getPlus();
            ArcsSet minus = split.getMinus();
            return new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(plus != null ? ((SubHyperplane) (new SubCircle(thisCircle.copySelf(), plus))) : null, minus != null ? ((SubHyperplane) (new SubCircle(thisCircle.copySelf(), minus))) : null);
        }
    }
}
