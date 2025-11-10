// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoundaryProjection.java

package org.apache.commons.math3.geometry.partitioning;

import org.apache.commons.math3.geometry.Point;

public class BoundaryProjection
{

    public BoundaryProjection(Point original, Point projected, double offset)
    {
        this.original = original;
        this.projected = projected;
        this.offset = offset;
    }

    public Point getOriginal()
    {
        return original;
    }

    public Point getProjected()
    {
        return projected;
    }

    public double getOffset()
    {
        return offset;
    }

    private final Point original;
    private final Point projected;
    private final double offset;
}
