// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Skeletons.scala

package org.graphstream.ui.j2dviewer.renderer;

import org.graphstream.ui.geom.Point2;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer:
//            Skeleton

public class AreaSkeleton extends Skeleton
{

    public Point2 theCenter()
    {
        return theCenter;
    }

    public void theCenter_$eq(Point2 x$1)
    {
        theCenter = x$1;
    }

    public Point2 theSize()
    {
        return theSize;
    }

    public void theSize_$eq(Point2 x$1)
    {
        theSize = x$1;
    }

    public AreaSkeleton()
    {
        theCenter = new Point2(0.0D, 0.0D);
        theSize = new Point2(0.0D, 0.0D);
    }

    private Point2 theCenter;
    private Point2 theSize;
}
