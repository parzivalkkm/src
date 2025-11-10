// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AklToussaintHeuristic.java

package org.apache.commons.math3.geometry.euclidean.twod.hull;

import java.util.*;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public final class AklToussaintHeuristic
{

    private AklToussaintHeuristic()
    {
    }

    public static Collection reducePoints(Collection points)
    {
        int size = 0;
        Vector2D minX = null;
        Vector2D maxX = null;
        Vector2D minY = null;
        Vector2D maxY = null;
        for(Iterator i$ = points.iterator(); i$.hasNext();)
        {
            Vector2D p = (Vector2D)i$.next();
            if(minX == null || p.getX() < minX.getX())
                minX = p;
            if(maxX == null || p.getX() > maxX.getX())
                maxX = p;
            if(minY == null || p.getY() < minY.getY())
                minY = p;
            if(maxY == null || p.getY() > maxY.getY())
                maxY = p;
            size++;
        }

        if(size < 4)
            return points;
        List quadrilateral = buildQuadrilateral(new Vector2D[] {
            minY, maxX, maxY, minX
        });
        if(quadrilateral.size() < 3)
            return points;
        List reducedPoints = new ArrayList(quadrilateral);
        Iterator i$ = points.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Vector2D p = (Vector2D)i$.next();
            if(!insideQuadrilateral(p, quadrilateral))
                reducedPoints.add(p);
        } while(true);
        return reducedPoints;
    }

    private static transient List buildQuadrilateral(Vector2D points[])
    {
        List quadrilateral = new ArrayList();
        Vector2D arr$[] = points;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Vector2D p = arr$[i$];
            if(!quadrilateral.contains(p))
                quadrilateral.add(p);
        }

        return quadrilateral;
    }

    private static boolean insideQuadrilateral(Vector2D point, List quadrilateralPoints)
    {
        Vector2D p1 = (Vector2D)quadrilateralPoints.get(0);
        Vector2D p2 = (Vector2D)quadrilateralPoints.get(1);
        if(point.equals(p1) || point.equals(p2))
            return true;
        double last = point.crossProduct(p1, p2);
        int size = quadrilateralPoints.size();
        for(int i = 1; i < size; i++)
        {
            p1 = p2;
            p2 = (Vector2D)quadrilateralPoints.get(i + 1 != size ? i + 1 : 0);
            if(point.equals(p1) || point.equals(p2))
                return true;
            if(last * point.crossProduct(p1, p2) < 0.0D)
                return false;
        }

        return true;
    }
}
