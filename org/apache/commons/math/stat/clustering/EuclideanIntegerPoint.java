// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EuclideanIntegerPoint.java

package org.apache.commons.math.stat.clustering;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.math.util.MathUtils;

// Referenced classes of package org.apache.commons.math.stat.clustering:
//            Clusterable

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
        return MathUtils.distance(point, p.getPoint());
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
        int otherPoint[] = ((EuclideanIntegerPoint)other).getPoint();
        if(point.length != otherPoint.length)
            return false;
        for(int i = 0; i < point.length; i++)
            if(point[i] != otherPoint[i])
                return false;

        return true;
    }

    public int hashCode()
    {
        int hashCode = 0;
        int arr$[] = point;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Integer i = Integer.valueOf(arr$[i$]);
            hashCode += i.hashCode() * 13 + 7;
        }

        return hashCode;
    }

    public String toString()
    {
        StringBuffer buff = new StringBuffer("(");
        int coordinates[] = getPoint();
        for(int i = 0; i < coordinates.length; i++)
        {
            buff.append(coordinates[i]);
            if(i < coordinates.length - 1)
                buff.append(",");
        }

        buff.append(")");
        return buff.toString();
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
