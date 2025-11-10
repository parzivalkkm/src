// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MonotoneChain.java

package org.apache.commons.math3.geometry.euclidean.twod.hull;

import java.util.*;
import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.geometry.euclidean.twod.Line;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod.hull:
//            AbstractConvexHullGenerator2D, ConvexHull2D

public class MonotoneChain extends AbstractConvexHullGenerator2D
{

    public MonotoneChain()
    {
        this(false);
    }

    public MonotoneChain(boolean includeCollinearPoints)
    {
        super(includeCollinearPoints);
    }

    public MonotoneChain(boolean includeCollinearPoints, double tolerance)
    {
        super(includeCollinearPoints, tolerance);
    }

    public Collection findHullVertices(Collection points)
    {
        List pointsSortedByXAxis = new ArrayList(points);
        Collections.sort(pointsSortedByXAxis, new Comparator() {

            public int compare(Vector2D o1, Vector2D o2)
            {
                double tolerance = getTolerance();
                int diff = Precision.compareTo(o1.getX(), o2.getX(), tolerance);
                if(diff == 0)
                    return Precision.compareTo(o1.getY(), o2.getY(), tolerance);
                else
                    return diff;
            }

            public volatile int compare(Object x0, Object x1)
            {
                return compare((Vector2D)x0, (Vector2D)x1);
            }

            final MonotoneChain this$0;

            
            {
                this$0 = MonotoneChain.this;
                super();
            }
        }
);
        List lowerHull = new ArrayList();
        Vector2D p;
        for(Iterator i$ = pointsSortedByXAxis.iterator(); i$.hasNext(); updateHull(p, lowerHull))
            p = (Vector2D)i$.next();

        List upperHull = new ArrayList();
        for(int idx = pointsSortedByXAxis.size() - 1; idx >= 0; idx--)
        {
            Vector2D p = (Vector2D)pointsSortedByXAxis.get(idx);
            updateHull(p, upperHull);
        }

        List hullVertices = new ArrayList((lowerHull.size() + upperHull.size()) - 2);
        for(int idx = 0; idx < lowerHull.size() - 1; idx++)
            hullVertices.add(lowerHull.get(idx));

        for(int idx = 0; idx < upperHull.size() - 1; idx++)
            hullVertices.add(upperHull.get(idx));

        if(hullVertices.isEmpty() && !lowerHull.isEmpty())
            hullVertices.add(lowerHull.get(0));
        return hullVertices;
    }

    private void updateHull(Vector2D point, List hull)
    {
        double tolerance = getTolerance();
        if(hull.size() == 1)
        {
            Vector2D p1 = (Vector2D)hull.get(0);
            if(p1.distance(point) < tolerance)
                return;
        }
        do
        {
            if(hull.size() < 2)
                break;
            int size = hull.size();
            Vector2D p1 = (Vector2D)hull.get(size - 2);
            Vector2D p2 = (Vector2D)hull.get(size - 1);
            double offset = (new Line(p1, p2, tolerance)).getOffset(point);
            if(FastMath.abs(offset) < tolerance)
            {
                double distanceToCurrent = p1.distance(point);
                if(distanceToCurrent < tolerance || p2.distance(point) < tolerance)
                    return;
                double distanceToLast = p1.distance(p2);
                if(isIncludeCollinearPoints())
                {
                    int index = distanceToCurrent >= distanceToLast ? size : size - 1;
                    hull.add(index, point);
                } else
                if(distanceToCurrent > distanceToLast)
                {
                    hull.remove(size - 1);
                    hull.add(point);
                }
                return;
            }
            if(offset <= 0.0D)
                break;
            hull.remove(size - 1);
        } while(true);
        hull.add(point);
    }

    public volatile ConvexHull2D generate(Collection x0)
        throws NullArgumentException, ConvergenceException
    {
        return super.generate(x0);
    }

    public volatile boolean isIncludeCollinearPoints()
    {
        return super.isIncludeCollinearPoints();
    }

    public volatile double getTolerance()
    {
        return super.getTolerance();
    }
}
