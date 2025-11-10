// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WindItemRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.data.xy.WindDataset;
import org.jfree.data.xy.XYDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            AbstractXYItemRenderer, XYItemRenderer, XYItemRendererState

public class WindItemRenderer extends AbstractXYItemRenderer
    implements XYItemRenderer, Cloneable, PublicCloneable, Serializable
{

    public WindItemRenderer()
    {
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D plotArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        WindDataset windData = (WindDataset)dataset;
        java.awt.Paint seriesPaint = getItemPaint(series, item);
        java.awt.Stroke seriesStroke = getItemStroke(series, item);
        g2.setPaint(seriesPaint);
        g2.setStroke(seriesStroke);
        Number x = windData.getX(series, item);
        Number windDir = windData.getWindDirection(series, item);
        Number wforce = windData.getWindForce(series, item);
        double windForce = wforce.doubleValue();
        double wdirt = Math.toRadians(windDir.doubleValue() * -30D - 90D);
        org.jfree.ui.RectangleEdge domainAxisLocation = plot.getDomainAxisEdge();
        org.jfree.ui.RectangleEdge rangeAxisLocation = plot.getRangeAxisEdge();
        double ax1 = domainAxis.valueToJava2D(x.doubleValue(), plotArea, domainAxisLocation);
        double ay1 = rangeAxis.valueToJava2D(0.0D, plotArea, rangeAxisLocation);
        double rax2 = x.doubleValue() + windForce * Math.cos(wdirt) * 8000000D;
        double ray2 = windForce * Math.sin(wdirt);
        double ax2 = domainAxis.valueToJava2D(rax2, plotArea, domainAxisLocation);
        double ay2 = rangeAxis.valueToJava2D(ray2, plotArea, rangeAxisLocation);
        int diri = windDir.intValue();
        int forcei = wforce.intValue();
        String dirforce = diri + "-" + forcei;
        Line2D line = new java.awt.geom.Line2D.Double(ax1, ay1, ax2, ay2);
        g2.draw(line);
        g2.setPaint(Color.blue);
        g2.setFont(new Font("Dialog", 1, 9));
        g2.drawString(dirforce, (float)ax1, (float)ay1);
        g2.setPaint(seriesPaint);
        g2.setStroke(seriesStroke);
        double aldir = Math.toRadians(windDir.doubleValue() * -30D - 90D - 5D);
        double ralx2 = wforce.doubleValue() * Math.cos(aldir) * 8000000D * 0.80000000000000004D + x.doubleValue();
        double raly2 = wforce.doubleValue() * Math.sin(aldir) * 0.80000000000000004D;
        double alx2 = domainAxis.valueToJava2D(ralx2, plotArea, domainAxisLocation);
        double aly2 = rangeAxis.valueToJava2D(raly2, plotArea, rangeAxisLocation);
        line = new java.awt.geom.Line2D.Double(alx2, aly2, ax2, ay2);
        g2.draw(line);
        double ardir = Math.toRadians((windDir.doubleValue() * -30D - 90D) + 5D);
        double rarx2 = wforce.doubleValue() * Math.cos(ardir) * 8000000D * 0.80000000000000004D + x.doubleValue();
        double rary2 = wforce.doubleValue() * Math.sin(ardir) * 0.80000000000000004D;
        double arx2 = domainAxis.valueToJava2D(rarx2, plotArea, domainAxisLocation);
        double ary2 = rangeAxis.valueToJava2D(rary2, plotArea, rangeAxisLocation);
        line = new java.awt.geom.Line2D.Double(arx2, ary2, ax2, ay2);
        g2.draw(line);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0x701e11925fa7c6ccL;
}
