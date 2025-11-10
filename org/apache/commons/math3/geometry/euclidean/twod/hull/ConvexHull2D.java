// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConvexHull2D.java

package org.apache.commons.math3.geometry.euclidean.twod.hull;

import java.io.Serializable;
import org.apache.commons.math3.exception.InsufficientDataException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.geometry.Point;
import org.apache.commons.math3.geometry.euclidean.twod.*;
import org.apache.commons.math3.geometry.hull.ConvexHull;
import org.apache.commons.math3.geometry.partitioning.Region;
import org.apache.commons.math3.geometry.partitioning.RegionFactory;
import org.apache.commons.math3.util.MathArrays;
import org.apache.commons.math3.util.Precision;

public class ConvexHull2D
    implements ConvexHull, Serializable
{

    public ConvexHull2D(Vector2D vertices[], double tolerance)
        throws MathIllegalArgumentException
    {
        this.tolerance = tolerance;
        if(!isConvex(vertices))
        {
            throw new MathIllegalArgumentException(LocalizedFormats.NOT_CONVEX, new Object[0]);
        } else
        {
            this.vertices = (Vector2D[])vertices.clone();
            return;
        }
    }

    private boolean isConvex(Vector2D hullVertices[])
    {
        if(hullVertices.length < 3)
            return true;
        int sign = 0;
        for(int i = 0; i < hullVertices.length; i++)
        {
            Vector2D p1 = hullVertices[i != 0 ? i - 1 : hullVertices.length - 1];
            Vector2D p2 = hullVertices[i];
            Vector2D p3 = hullVertices[i != hullVertices.length - 1 ? i + 1 : 0];
            Vector2D d1 = p2.subtract(p1);
            Vector2D d2 = p3.subtract(p2);
            double crossProduct = MathArrays.linearCombination(d1.getX(), d2.getY(), -d1.getY(), d2.getX());
            int cmp = Precision.compareTo(crossProduct, 0.0D, tolerance);
            if((double)cmp == 0.0D)
                continue;
            if((double)sign != 0.0D && cmp != sign)
                return false;
            sign = cmp;
        }

        return true;
    }

    public Vector2D[] getVertices()
    {
        return (Vector2D[])vertices.clone();
    }

    public Segment[] getLineSegments()
    {
        return (Segment[])retrieveLineSegments().clone();
    }

    private Segment[] retrieveLineSegments()
    {
        if(lineSegments == null)
        {
            int size = vertices.length;
            if(size <= 1)
                lineSegments = new Segment[0];
            else
            if(size == 2)
            {
                lineSegments = new Segment[1];
                Vector2D p1 = vertices[0];
                Vector2D p2 = vertices[1];
                lineSegments[0] = new Segment(p1, p2, new Line(p1, p2, tolerance));
            } else
            {
                lineSegments = new Segment[size];
                Vector2D firstPoint = null;
                Vector2D lastPoint = null;
                int index = 0;
                Vector2D arr$[] = vertices;
                int len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    Vector2D point = arr$[i$];
                    if(lastPoint == null)
                    {
                        firstPoint = point;
                        lastPoint = point;
                    } else
                    {
                        lineSegments[index++] = new Segment(lastPoint, point, new Line(lastPoint, point, tolerance));
                        lastPoint = point;
                    }
                }

                lineSegments[index] = new Segment(lastPoint, firstPoint, new Line(lastPoint, firstPoint, tolerance));
            }
        }
        return lineSegments;
    }

    public Region createRegion()
        throws InsufficientDataException
    {
        if(vertices.length < 3)
            throw new InsufficientDataException();
        RegionFactory factory = new RegionFactory();
        Segment segments[] = retrieveLineSegments();
        Line lineArray[] = new Line[segments.length];
        for(int i = 0; i < segments.length; i++)
            lineArray[i] = segments[i].getLine();

        return factory.buildConvex(lineArray);
    }

    public volatile Point[] getVertices()
    {
        return getVertices();
    }

    private static final long serialVersionUID = 0x1335061L;
    private final Vector2D vertices[];
    private final double tolerance;
    private transient Segment lineSegments[];
}
