// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EuclideanDoublePoint.java

package org.apache.commons.math3.stat.clustering;

import java.io.Serializable;
import java.util.*;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.stat.clustering:
//            Clusterable

/**
 * @deprecated Class EuclideanDoublePoint is deprecated
 */

public class EuclideanDoublePoint
    implements Clusterable, Serializable
{

    public EuclideanDoublePoint(double point[])
    {
        this.point = point;
    }

    public EuclideanDoublePoint centroidOf(Collection points)
    {
        double centroid[] = new double[getPoint().length];
        for(Iterator i$ = points.iterator(); i$.hasNext();)
        {
            EuclideanDoublePoint p = (EuclideanDoublePoint)i$.next();
            int i = 0;
            while(i < centroid.length) 
            {
                centroid[i] += p.getPoint()[i];
                i++;
            }
        }

        for(int i = 0; i < centroid.length; i++)
            centroid[i] /= points.size();

        return new EuclideanDoublePoint(centroid);
    }

    public double distanceFrom(EuclideanDoublePoint p)
    {
        return MathArrays.distance(point, p.getPoint());
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof EuclideanDoublePoint))
            return false;
        else
            return Arrays.equals(point, ((EuclideanDoublePoint)other).point);
    }

    public double[] getPoint()
    {
        return point;
    }

    public int hashCode()
    {
        return Arrays.hashCode(point);
    }

    public String toString()
    {
        return Arrays.toString(point);
    }

    public volatile Object centroidOf(Collection x0)
    {
        return centroidOf(x0);
    }

    public volatile double distanceFrom(Object x0)
    {
        return distanceFrom((EuclideanDoublePoint)x0);
    }

    private static final long serialVersionUID = 0x6f63c2790e4eb9f0L;
    private final double point[];
}
