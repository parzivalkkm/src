// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CubicCurve.java

package org.graphstream.ui.view.util;

import java.awt.geom.Point2D;
import org.graphstream.ui.geom.*;

public class CubicCurve
{

    public CubicCurve()
    {
    }

    public static double eval(double x0, double x1, double x2, double x3, 
            double t)
    {
        double tt = 1.0D - t;
        return x0 * (tt * tt * tt) + 3D * x1 * t * (tt * tt) + 3D * x2 * (t * t) * tt + x3 * (t * t * t);
    }

    public static Point2 eval(Point2 p0, Point2 p1, Point2 p2, Point2 p3, double t)
    {
        return new Point2(eval(p0.x, p1.x, p2.x, p3.x, t), eval(p0.y, p1.y, p2.y, p3.y, t));
    }

    public static java.awt.geom.Point2D.Double eval(java.awt.geom.Point2D.Double p0, java.awt.geom.Point2D.Double p1, java.awt.geom.Point2D.Double p2, java.awt.geom.Point2D.Double p3, double t)
    {
        return new java.awt.geom.Point2D.Double(eval(p0.x, p1.x, p2.x, p3.x, t), eval(p0.y, p1.y, p2.y, p3.y, t));
    }

    public static Point2 eval(Point2 p0, Point2 p1, Point2 p2, Point2 p3, double t, Point2 result)
    {
        result.set(eval(p0.x, p1.x, p2.x, p3.x, t), eval(p0.y, p1.y, p2.y, p3.y, t));
        return result;
    }

    public static double derivative(double x0, double x1, double x2, double x3, 
            double t)
    {
        return 3D * (((x3 - 3D * x2) + 3D * x1) - x0) * t * t + 2D * ((3D * x2 - 6D * x1) + 3D * x0) * t + (3D * x1 - 3D * x0);
    }

    public static Point2 derivative(Point2 p0, Point2 p1, Point2 p2, Point3 p3, double t)
    {
        return new Point2(derivative(p0.x, p1.x, p2.x, p3.x, t), derivative(p0.y, p1.y, p2.y, p3.y, t));
    }

    public static Point2 derivative(Point2 p0, Point2 p1, Point2 p2, Point3 p3, double t, Point2 result)
    {
        result.set(derivative(p0.x, p1.x, p2.x, p3.x, t), derivative(p0.y, p1.y, p2.y, p3.y, t));
        return result;
    }

    public static Vector2 perpendicular(Point2 p0, Point2 p1, Point2 p2, Point2 p3, double t)
    {
        return new Vector2(derivative(p0.y, p1.y, p2.y, p3.y, t), -derivative(p0.x, p1.x, p2.x, p3.x, t));
    }

    public static Vector2 perpendicular(Point2 p0, Point2 p1, Point2 p2, Point2 p3, double t, Vector2 result)
    {
        result.set(derivative(p0.y, p1.y, p2.y, p3.y, t), -derivative(p0.x, p1.x, p2.x, p3.x, t));
        return result;
    }

    public static java.awt.geom.Point2D.Double perpendicular(java.awt.geom.Point2D.Double p0, java.awt.geom.Point2D.Double p1, java.awt.geom.Point2D.Double p2, java.awt.geom.Point2D.Double p3, double t)
    {
        return new java.awt.geom.Point2D.Double(derivative(p0.y, p1.y, p2.y, p3.y, t), -derivative(p0.x, p1.x, p2.x, p3.x, t));
    }
}
