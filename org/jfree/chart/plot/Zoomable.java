// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Zoomable.java

package org.jfree.chart.plot;

import java.awt.geom.Point2D;

// Referenced classes of package org.jfree.chart.plot:
//            PlotOrientation, PlotRenderingInfo

public interface Zoomable
{

    public abstract boolean isDomainZoomable();

    public abstract boolean isRangeZoomable();

    public abstract PlotOrientation getOrientation();

    public abstract void zoomDomainAxes(double d, PlotRenderingInfo plotrenderinginfo, Point2D point2d);

    public abstract void zoomDomainAxes(double d, PlotRenderingInfo plotrenderinginfo, Point2D point2d, boolean flag);

    public abstract void zoomDomainAxes(double d, double d1, PlotRenderingInfo plotrenderinginfo, Point2D point2d);

    public abstract void zoomRangeAxes(double d, PlotRenderingInfo plotrenderinginfo, Point2D point2d);

    public abstract void zoomRangeAxes(double d, PlotRenderingInfo plotrenderinginfo, Point2D point2d, boolean flag);

    public abstract void zoomRangeAxes(double d, double d1, PlotRenderingInfo plotrenderinginfo, Point2D point2d);
}
