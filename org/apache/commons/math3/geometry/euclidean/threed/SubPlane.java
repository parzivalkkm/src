// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubPlane.java

package org.apache.commons.math3.geometry.euclidean.threed;

import org.apache.commons.math3.geometry.euclidean.oned.Vector1D;
import org.apache.commons.math3.geometry.euclidean.twod.Line;
import org.apache.commons.math3.geometry.euclidean.twod.PolygonsSet;
import org.apache.commons.math3.geometry.partitioning.*;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Plane, Line, Vector3D

public class SubPlane extends AbstractSubHyperplane
{

    public SubPlane(Hyperplane hyperplane, Region remainingRegion)
    {
        super(hyperplane, remainingRegion);
    }

    protected AbstractSubHyperplane buildNew(Hyperplane hyperplane, Region remainingRegion)
    {
        return new SubPlane(hyperplane, remainingRegion);
    }

    public Side side(Hyperplane hyperplane)
    {
        Plane otherPlane = (Plane)hyperplane;
        Plane thisPlane = (Plane)getHyperplane();
        org.apache.commons.math3.geometry.euclidean.threed.Line inter = otherPlane.intersection(thisPlane);
        double tolerance = thisPlane.getTolerance();
        if(inter == null)
        {
            double global = otherPlane.getOffset(thisPlane);
            return global >= -1E-010D ? global <= 1E-010D ? Side.HYPER : Side.PLUS : Side.MINUS;
        }
        org.apache.commons.math3.geometry.euclidean.twod.Vector2D p = thisPlane.toSubSpace(inter.toSpace(Vector1D.ZERO));
        org.apache.commons.math3.geometry.euclidean.twod.Vector2D q = thisPlane.toSubSpace(inter.toSpace(Vector1D.ONE));
        Vector3D crossP = Vector3D.crossProduct(inter.getDirection(), thisPlane.getNormal());
        if(crossP.dotProduct(otherPlane.getNormal()) < 0.0D)
        {
            org.apache.commons.math3.geometry.euclidean.twod.Vector2D tmp = p;
            p = q;
            q = tmp;
        }
        Line line2D = new Line(p, q, tolerance);
        return getRemainingRegion().side(line2D);
    }

    public org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane split(Hyperplane hyperplane)
    {
        Plane otherPlane = (Plane)hyperplane;
        Plane thisPlane = (Plane)getHyperplane();
        org.apache.commons.math3.geometry.euclidean.threed.Line inter = otherPlane.intersection(thisPlane);
        double tolerance = thisPlane.getTolerance();
        if(inter == null)
        {
            double global = otherPlane.getOffset(thisPlane);
            return global >= -1E-010D ? new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(this, null) : new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(null, this);
        }
        org.apache.commons.math3.geometry.euclidean.twod.Vector2D p = thisPlane.toSubSpace(inter.toSpace(Vector1D.ZERO));
        org.apache.commons.math3.geometry.euclidean.twod.Vector2D q = thisPlane.toSubSpace(inter.toSpace(Vector1D.ONE));
        Vector3D crossP = Vector3D.crossProduct(inter.getDirection(), thisPlane.getNormal());
        if(crossP.dotProduct(otherPlane.getNormal()) < 0.0D)
        {
            org.apache.commons.math3.geometry.euclidean.twod.Vector2D tmp = p;
            p = q;
            q = tmp;
        }
        SubHyperplane l2DMinus = (new Line(p, q, tolerance)).wholeHyperplane();
        SubHyperplane l2DPlus = (new Line(q, p, tolerance)).wholeHyperplane();
        BSPTree splitTree = getRemainingRegion().getTree(false).split(l2DMinus);
        BSPTree plusTree = getRemainingRegion().isEmpty(splitTree.getPlus()) ? new BSPTree(Boolean.FALSE) : new BSPTree(l2DPlus, new BSPTree(Boolean.FALSE), splitTree.getPlus(), null);
        BSPTree minusTree = getRemainingRegion().isEmpty(splitTree.getMinus()) ? new BSPTree(Boolean.FALSE) : new BSPTree(l2DMinus, new BSPTree(Boolean.FALSE), splitTree.getMinus(), null);
        return new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(new SubPlane(thisPlane.copySelf(), new PolygonsSet(plusTree, tolerance)), new SubPlane(thisPlane.copySelf(), new PolygonsSet(minusTree, tolerance)));
    }
}
