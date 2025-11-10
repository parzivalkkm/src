// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubLine.java

package org.apache.commons.math3.geometry.euclidean.twod;

import java.util.*;
import org.apache.commons.math3.geometry.euclidean.oned.*;
import org.apache.commons.math3.geometry.partitioning.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod:
//            Line, Segment, Vector2D

public class SubLine extends AbstractSubHyperplane
{

    public SubLine(Hyperplane hyperplane, Region remainingRegion)
    {
        super(hyperplane, remainingRegion);
    }

    public SubLine(Vector2D start, Vector2D end, double tolerance)
    {
        super(new Line(start, end, tolerance), buildIntervalSet(start, end, tolerance));
    }

    /**
     * @deprecated Method SubLine is deprecated
     */

    public SubLine(Vector2D start, Vector2D end)
    {
        this(start, end, 1E-010D);
    }

    public SubLine(Segment segment)
    {
        super(segment.getLine(), buildIntervalSet(segment.getStart(), segment.getEnd(), segment.getLine().getTolerance()));
    }

    public List getSegments()
    {
        Line line = (Line)getHyperplane();
        List list = ((IntervalsSet)getRemainingRegion()).asList();
        List segments = new ArrayList(list.size());
        Vector2D start;
        Vector2D end;
        for(Iterator i$ = list.iterator(); i$.hasNext(); segments.add(new Segment(start, end, line)))
        {
            Interval interval = (Interval)i$.next();
            start = line.toSpace(new Vector1D(interval.getInf()));
            end = line.toSpace(new Vector1D(interval.getSup()));
        }

        return segments;
    }

    public Vector2D intersection(SubLine subLine, boolean includeEndPoints)
    {
        Line line1 = (Line)getHyperplane();
        Line line2 = (Line)subLine.getHyperplane();
        Vector2D v2D = line1.intersection(line2);
        if(v2D == null)
            return null;
        org.apache.commons.math3.geometry.partitioning.Region.Location loc1 = getRemainingRegion().checkPoint(line1.toSubSpace(v2D));
        org.apache.commons.math3.geometry.partitioning.Region.Location loc2 = subLine.getRemainingRegion().checkPoint(line2.toSubSpace(v2D));
        if(includeEndPoints)
            return loc1 == org.apache.commons.math3.geometry.partitioning.Region.Location.OUTSIDE || loc2 == org.apache.commons.math3.geometry.partitioning.Region.Location.OUTSIDE ? null : v2D;
        else
            return loc1 != org.apache.commons.math3.geometry.partitioning.Region.Location.INSIDE || loc2 != org.apache.commons.math3.geometry.partitioning.Region.Location.INSIDE ? null : v2D;
    }

    private static IntervalsSet buildIntervalSet(Vector2D start, Vector2D end, double tolerance)
    {
        Line line = new Line(start, end, tolerance);
        return new IntervalsSet(line.toSubSpace(start).getX(), line.toSubSpace(end).getX(), tolerance);
    }

    protected AbstractSubHyperplane buildNew(Hyperplane hyperplane, Region remainingRegion)
    {
        return new SubLine(hyperplane, remainingRegion);
    }

    public Side side(Hyperplane hyperplane)
    {
        Line thisLine = (Line)getHyperplane();
        Line otherLine = (Line)hyperplane;
        Vector2D crossing = thisLine.intersection(otherLine);
        if(crossing == null)
        {
            double global = otherLine.getOffset(thisLine);
            return global >= -1E-010D ? global <= 1E-010D ? Side.HYPER : Side.PLUS : Side.MINUS;
        } else
        {
            boolean direct = FastMath.sin(thisLine.getAngle() - otherLine.getAngle()) < 0.0D;
            Vector1D x = thisLine.toSubSpace(crossing);
            return getRemainingRegion().side(new OrientedPoint(x, direct, thisLine.getTolerance()));
        }
    }

    public org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane split(Hyperplane hyperplane)
    {
        Line thisLine = (Line)getHyperplane();
        Line otherLine = (Line)hyperplane;
        Vector2D crossing = thisLine.intersection(otherLine);
        double tolerance = thisLine.getTolerance();
        if(crossing == null)
        {
            double global = otherLine.getOffset(thisLine);
            return global >= -1E-010D ? new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(this, null) : new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(null, this);
        } else
        {
            boolean direct = FastMath.sin(thisLine.getAngle() - otherLine.getAngle()) < 0.0D;
            Vector1D x = thisLine.toSubSpace(crossing);
            SubHyperplane subPlus = (new OrientedPoint(x, !direct, tolerance)).wholeHyperplane();
            SubHyperplane subMinus = (new OrientedPoint(x, direct, tolerance)).wholeHyperplane();
            BSPTree splitTree = getRemainingRegion().getTree(false).split(subMinus);
            BSPTree plusTree = getRemainingRegion().isEmpty(splitTree.getPlus()) ? new BSPTree(Boolean.FALSE) : new BSPTree(subPlus, new BSPTree(Boolean.FALSE), splitTree.getPlus(), null);
            BSPTree minusTree = getRemainingRegion().isEmpty(splitTree.getMinus()) ? new BSPTree(Boolean.FALSE) : new BSPTree(subMinus, new BSPTree(Boolean.FALSE), splitTree.getMinus(), null);
            return new org.apache.commons.math3.geometry.partitioning.SubHyperplane.SplitSubHyperplane(new SubLine(thisLine.copySelf(), new IntervalsSet(plusTree, tolerance)), new SubLine(thisLine.copySelf(), new IntervalsSet(minusTree, tolerance)));
        }
    }

    private static final double DEFAULT_TOLERANCE = 1E-010D;
}
