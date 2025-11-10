// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pannable.java

package org.jfree.chart.plot;

import java.awt.geom.Point2D;

// Referenced classes of package org.jfree.chart.plot:
//            PlotOrientation, PlotRenderingInfo

public interface Pannable
{

    public abstract PlotOrientation getOrientation();

    public abstract boolean isDomainPannable();

    public abstract boolean isRangePannable();

    public abstract void panDomainAxes(double d, PlotRenderingInfo plotrenderinginfo, Point2D point2d);

    public abstract void panRangeAxes(double d, PlotRenderingInfo plotrenderinginfo, Point2D point2d);
}
