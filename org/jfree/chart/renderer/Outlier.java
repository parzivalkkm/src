// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Outlier.java

package org.jfree.chart.renderer;

import java.awt.geom.Point2D;

public class Outlier
    implements Comparable
{

    public Outlier(double xCoord, double yCoord, double radius)
    {
        point = new java.awt.geom.Point2D.Double(xCoord - radius, yCoord - radius);
        this.radius = radius;
    }

    public Point2D getPoint()
    {
        return point;
    }

    public void setPoint(Point2D point)
    {
        this.point = point;
    }

    public double getX()
    {
        return getPoint().getX();
    }

    public double getY()
    {
        return getPoint().getY();
    }

    public double getRadius()
    {
        return radius;
    }

    public void setRadius(double radius)
    {
        this.radius = radius;
    }

    public int compareTo(Object o)
    {
        Outlier outlier = (Outlier)o;
        Point2D p1 = getPoint();
        Point2D p2 = outlier.getPoint();
        if(p1.equals(p2))
            return 0;
        return p1.getX() >= p2.getX() && p1.getY() >= p2.getY() ? 1 : -1;
    }

    public boolean overlaps(Outlier other)
    {
        return other.getX() >= getX() - radius * 1.1000000000000001D && other.getX() <= getX() + radius * 1.1000000000000001D && other.getY() >= getY() - radius * 1.1000000000000001D && other.getY() <= getY() + radius * 1.1000000000000001D;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Outlier))
            return false;
        Outlier that = (Outlier)obj;
        if(!point.equals(that.point))
            return false;
        return radius == that.radius;
    }

    public String toString()
    {
        return "{" + getX() + "," + getY() + "}";
    }

    private Point2D point;
    private double radius;
}
