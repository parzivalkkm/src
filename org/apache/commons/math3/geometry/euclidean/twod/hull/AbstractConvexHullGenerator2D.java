// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractConvexHullGenerator2D.java

package org.apache.commons.math3.geometry.euclidean.twod.hull;

import java.util.Collection;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import org.apache.commons.math3.geometry.hull.ConvexHull;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod.hull:
//            ConvexHull2D, ConvexHullGenerator2D

abstract class AbstractConvexHullGenerator2D
    implements ConvexHullGenerator2D
{

    protected AbstractConvexHullGenerator2D(boolean includeCollinearPoints)
    {
        this(includeCollinearPoints, 1E-010D);
    }

    protected AbstractConvexHullGenerator2D(boolean includeCollinearPoints, double tolerance)
    {
        this.includeCollinearPoints = includeCollinearPoints;
        this.tolerance = tolerance;
    }

    public double getTolerance()
    {
        return tolerance;
    }

    public boolean isIncludeCollinearPoints()
    {
        return includeCollinearPoints;
    }

    public ConvexHull2D generate(Collection points)
        throws NullArgumentException, ConvergenceException
    {
        MathUtils.checkNotNull(points);
        Collection hullVertices = null;
        if(points.size() < 2)
            hullVertices = points;
        else
            hullVertices = findHullVertices(points);
        try
        {
            return new ConvexHull2D((Vector2D[])hullVertices.toArray(new Vector2D[hullVertices.size()]), tolerance);
        }
        catch(MathIllegalArgumentException e)
        {
            throw new ConvergenceException();
        }
    }

    protected abstract Collection findHullVertices(Collection collection);

    public volatile ConvexHull generate(Collection x0)
        throws NullArgumentException, ConvergenceException
    {
        return generate(x0);
    }

    private static final double DEFAULT_TOLERANCE = 1E-010D;
    private final double tolerance;
    private final boolean includeCollinearPoints;
}
