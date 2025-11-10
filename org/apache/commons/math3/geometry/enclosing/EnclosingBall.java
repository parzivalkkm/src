// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnclosingBall.java

package org.apache.commons.math3.geometry.enclosing;

import java.io.Serializable;
import org.apache.commons.math3.geometry.Point;

public class EnclosingBall
    implements Serializable
{

    public transient EnclosingBall(Point center, double radius, Point support[])
    {
        this.center = center;
        this.radius = radius;
        this.support = (Point[])support.clone();
    }

    public Point getCenter()
    {
        return center;
    }

    public double getRadius()
    {
        return radius;
    }

    public Point[] getSupport()
    {
        return (Point[])support.clone();
    }

    public int getSupportSize()
    {
        return support.length;
    }

    public boolean contains(Point point)
    {
        return point.distance(center) <= radius;
    }

    public boolean contains(Point point, double margin)
    {
        return point.distance(center) <= radius + margin;
    }

    private static final long serialVersionUID = 0x133505eL;
    private final Point center;
    private final double radius;
    private final Point support[];
}
