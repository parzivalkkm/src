// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Selection.scala

package org.graphstream.ui.util;

import org.graphstream.ui.geom.Point2;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.j2dviewer.renderer.SelectionRenderer;

public class Selection
{

    public boolean active()
    {
        return active;
    }

    public void active_$eq(boolean x$1)
    {
        active = x$1;
    }

    public SelectionRenderer renderer()
    {
        return renderer;
    }

    public void renderer_$eq(SelectionRenderer x$1)
    {
        renderer = x$1;
    }

    public void begins(double x, double y)
    {
        lo.x = x;
        lo.y = y;
        hi.x = x;
        hi.y = y;
    }

    public void grows(double x, double y)
    {
        hi.x = x;
        hi.y = y;
    }

    public double x1()
    {
        return lo.x;
    }

    public double y1()
    {
        return lo.y;
    }

    public double z1()
    {
        return lo.z;
    }

    public double x2()
    {
        return hi.x;
    }

    public double y2()
    {
        return hi.y;
    }

    public double z2()
    {
        return hi.z;
    }

    public Selection()
    {
        active = false;
        Object _tmp = null;
        renderer = null;
    }

    private boolean active;
    private SelectionRenderer renderer;
    private final Point3 lo = new Point3();
    private final Point3 hi = new Point3();
}
