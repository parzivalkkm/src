// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NestedLoops.java

package org.apache.commons.math3.geometry.euclidean.twod;

import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.euclidean.oned.IntervalsSet;
import org.apache.commons.math3.geometry.euclidean.oned.Vector1D;
import org.apache.commons.math3.geometry.partitioning.Region;
import org.apache.commons.math3.geometry.partitioning.RegionFactory;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod:
//            Line, SubLine, PolygonsSet, Vector2D

class NestedLoops
{

    public NestedLoops(double tolerance)
    {
        surrounded = new ArrayList();
        this.tolerance = tolerance;
    }

    private NestedLoops(Vector2D loop[], double tolerance)
        throws MathIllegalArgumentException
    {
        if(loop[0] == null)
            throw new MathIllegalArgumentException(LocalizedFormats.OUTLINE_BOUNDARY_LOOP_OPEN, new Object[0]);
        this.loop = loop;
        surrounded = new ArrayList();
        this.tolerance = tolerance;
        ArrayList edges = new ArrayList();
        Vector2D current = loop[loop.length - 1];
        for(int i = 0; i < loop.length; i++)
        {
            Vector2D previous = current;
            current = loop[i];
            Line line = new Line(previous, current, tolerance);
            IntervalsSet region = new IntervalsSet(line.toSubSpace(previous).getX(), line.toSubSpace(current).getX(), tolerance);
            edges.add(new SubLine(line, region));
        }

        polygon = new PolygonsSet(edges, tolerance);
        if(Double.isInfinite(polygon.getSize()))
        {
            polygon = (new RegionFactory()).getComplement(polygon);
            originalIsClockwise = false;
        } else
        {
            originalIsClockwise = true;
        }
    }

    public void add(Vector2D bLoop[])
        throws MathIllegalArgumentException
    {
        add(new NestedLoops(bLoop, tolerance));
    }

    private void add(NestedLoops node)
        throws MathIllegalArgumentException
    {
        for(Iterator i$ = surrounded.iterator(); i$.hasNext();)
        {
            NestedLoops child = (NestedLoops)i$.next();
            if(child.polygon.contains(node.polygon))
            {
                child.add(node);
                return;
            }
        }

        Iterator iterator = surrounded.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            NestedLoops child = (NestedLoops)iterator.next();
            if(node.polygon.contains(child.polygon))
            {
                node.surrounded.add(child);
                iterator.remove();
            }
        } while(true);
        RegionFactory factory = new RegionFactory();
        for(Iterator i$ = surrounded.iterator(); i$.hasNext();)
        {
            NestedLoops child = (NestedLoops)i$.next();
            if(!factory.intersection(node.polygon, child.polygon).isEmpty())
                throw new MathIllegalArgumentException(LocalizedFormats.CROSSING_BOUNDARY_LOOPS, new Object[0]);
        }

        surrounded.add(node);
    }

    public void correctOrientation()
    {
        NestedLoops child;
        for(Iterator i$ = surrounded.iterator(); i$.hasNext(); child.setClockWise(true))
            child = (NestedLoops)i$.next();

    }

    private void setClockWise(boolean clockwise)
    {
        if(originalIsClockwise ^ clockwise)
        {
            int min = -1;
            for(int max = loop.length; ++min < --max;)
            {
                Vector2D tmp = loop[min];
                loop[min] = loop[max];
                loop[max] = tmp;
            }

        }
        NestedLoops child;
        for(Iterator i$ = surrounded.iterator(); i$.hasNext(); child.setClockWise(!clockwise))
            child = (NestedLoops)i$.next();

    }

    private Vector2D loop[];
    private ArrayList surrounded;
    private Region polygon;
    private boolean originalIsClockwise;
    private final double tolerance;
}
