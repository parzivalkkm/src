// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYAnnotation.java

package org.jfree.chart.annotations;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.chart.plot.XYPlot;

// Referenced classes of package org.jfree.chart.annotations:
//            Annotation

public interface XYAnnotation
    extends Annotation
{

    public abstract void draw(Graphics2D graphics2d, XYPlot xyplot, Rectangle2D rectangle2d, ValueAxis valueaxis, ValueAxis valueaxis1, int i, PlotRenderingInfo plotrenderinginfo);
}
