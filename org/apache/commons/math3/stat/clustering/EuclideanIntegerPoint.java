// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EuclideanIntegerPoint.java

package org.apache.commons.math3.stat.clustering;

import java.io.Serializable;
import java.util.*;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.stat.clustering:
//            Clusterable

/**
 * @deprecated Class EuclideanIntegerPoint is deprecated
 */

public class EuclideanIntegerPoint
    implements Clusterable, Serializable
{

    public EuclideanIntegerPoint(int point[])
    {
        this.point = point;
    }

    public int[] getPoint()
    {
        return point;
    }

    public double distanceFrom(EuclideanIntegerPoint p)
    {
        return MathArrays.distance(point, p.getPoint());
    }

    public EuclideanIntegerPoint centroidOf(Collection points)
    {
        int centroid[] = new int[getPoint().length];
        for(Iterator i$ = points.iterator(); i$.hasNext();)
        {
            EuclideanIntegerPoint p = (EuclideanIntegerPoint)i$.next();
            int i = 0;
            while(i < centroid.length) 
            {
                centroid[i] += p.getPoint()[i];
                i++;
            }
        }

        for(int i = 0; i < centroid.length; i++)
            centroid[i] /= points.size();

        return new EuclideanIntegerPoint(centroid);
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof EuclideanIntegerPoint))
            return false;
        else
            return Arrays.equals(point, ((EuclideanIntegerPoint)other).point);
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
        return distanceFrom((EuclideanIntegerPoint)x0);
    }

    private static final long serialVersionUID = 0x36c318a06b8caaf9L;
    private final int point[];
}
