// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubLine.java

package org.apache.commons.math3.geometry.euclidean.threed;

import java.util.*;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.geometry.euclidean.oned.*;
import org.apache.commons.math3.geometry.partitioning.Region;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Line, Segment, Vector3D

public class SubLine
{

    public SubLine(Line line, IntervalsSet remainingRegion)
    {
        this.line = line;
        this.remainingRegion = remainingRegion;
    }

    public SubLine(Vector3D start, Vector3D end, double tolerance)
        throws MathIllegalArgumentException
    {
        this(new Line(start, end, tolerance), buildIntervalSet(start, end, tolerance));
    }

    /**
     * @deprecated Method SubLine is deprecated
     */

    public SubLine(Vector3D start, Vector3D end)
        throws MathIllegalArgumentException
    {
        this(start, end, 1E-010D);
    }

    public SubLine(Segment segment)
        throws MathIllegalArgumentException
    {
        this(segment.getLine(), buildIntervalSet(segment.getStart(), segment.getEnd(), segment.getLine().getTolerance()));
    }

    public List getSegments()
    {
        List list = remainingRegion.asList();
        List segments = new ArrayList(list.size());
        Vector3D start;
        Vector3D end;
        for(Iterator i$ = list.iterator(); i$.hasNext(); segments.add(new Segment(start, end, line)))
        {
            Interval interval = (Interval)i$.next();
            start = line.toSpace(new Vector1D(interval.getInf()));
            end = line.toSpace(new Vector1D(interval.getSup()));
        }

        return segments;
    }

    public Vector3D intersection(SubLine subLine, boolean includeEndPoints)
    {
        Vector3D v1D = line.intersection(subLine.line);
        if(v1D == null)
            return null;
        org.apache.commons.math3.geometry.partitioning.Region.Location loc1 = remainingRegion.checkPoint(line.toSubSpace(v1D));
        org.apache.commons.math3.geometry.partitioning.Region.Location loc2 = subLine.remainingRegion.checkPoint(subLine.line.toSubSpace(v1D));
        if(includeEndPoints)
            return loc1 == org.apache.commons.math3.geometry.partitioning.Region.Location.OUTSIDE || loc2 == org.apache.commons.math3.geometry.partitioning.Region.Location.OUTSIDE ? null : v1D;
        else
            return loc1 != org.apache.commons.math3.geometry.partitioning.Region.Location.INSIDE || loc2 != org.apache.commons.math3.geometry.partitioning.Region.Location.INSIDE ? null : v1D;
    }

    private static IntervalsSet buildIntervalSet(Vector3D start, Vector3D end, double tolerance)
        throws MathIllegalArgumentException
    {
        Line line = new Line(start, end, tolerance);
        return new IntervalsSet(line.toSubSpace(start).getX(), line.toSubSpace(end).getX(), tolerance);
    }

    private static final double DEFAULT_TOLERANCE = 1E-010D;
    private final Line line;
    private final IntervalsSet remainingRegion;
}
