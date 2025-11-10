// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYDrawableAnnotation.java

package org.jfree.chart.annotations;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.ui.Drawable;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.annotations:
//            AbstractXYAnnotation

public class XYDrawableAnnotation extends AbstractXYAnnotation
    implements Cloneable, PublicCloneable, Serializable
{

    public XYDrawableAnnotation(double x, double y, double width, double height, Drawable drawable)
    {
        this(x, y, width, height, 1.0D, drawable);
    }

    public XYDrawableAnnotation(double x, double y, double displayWidth, double displayHeight, double drawScaleFactor, Drawable drawable)
    {
        if(drawable == null)
        {
            throw new IllegalArgumentException("Null 'drawable' argument.");
        } else
        {
            this.x = x;
            this.y = y;
            this.displayWidth = displayWidth;
            this.displayHeight = displayHeight;
            this.drawScaleFactor = drawScaleFactor;
            this.drawable = drawable;
            return;
        }
    }

    public void draw(Graphics2D g2, XYPlot plot, Rectangle2D dataArea, ValueAxis domainAxis, ValueAxis rangeAxis, int rendererIndex, PlotRenderingInfo info)
    {
        org.jfree.chart.plot.PlotOrientation orientation = plot.getOrientation();
        org.jfree.ui.RectangleEdge domainEdge = Plot.resolveDomainAxisLocation(plot.getDomainAxisLocation(), orientation);
        org.jfree.ui.RectangleEdge rangeEdge = Plot.resolveRangeAxisLocation(plot.getRangeAxisLocation(), orientation);
        float j2DX = (float)domainAxis.valueToJava2D(x, dataArea, domainEdge);
        float j2DY = (float)rangeAxis.valueToJava2D(y, dataArea, rangeEdge);
        Rectangle2D displayArea = new java.awt.geom.Rectangle2D.Double((double)j2DX - displayWidth / 2D, (double)j2DY - displayHeight / 2D, displayWidth, displayHeight);
        java.awt.geom.AffineTransform savedTransform = g2.getTransform();
        Rectangle2D drawArea = new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, displayWidth * drawScaleFactor, displayHeight * drawScaleFactor);
        g2.scale(1.0D / drawScaleFactor, 1.0D / drawScaleFactor);
        g2.translate(((double)j2DX - displayWidth / 2D) * drawScaleFactor, ((double)j2DY - displayHeight / 2D) * drawScaleFactor);
        drawable.draw(g2, drawArea);
        g2.setTransform(savedTransform);
        String toolTip = getToolTipText();
        String url = getURL();
        if(toolTip != null || url != null)
            addEntity(info, displayArea, rendererIndex, toolTip, url);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!super.equals(obj))
            return false;
        if(!(obj instanceof XYDrawableAnnotation))
            return false;
        XYDrawableAnnotation that = (XYDrawableAnnotation)obj;
        if(x != that.x)
            return false;
        if(y != that.y)
            return false;
        if(displayWidth != that.displayWidth)
            return false;
        if(displayHeight != that.displayHeight)
            return false;
        if(drawScaleFactor != that.drawScaleFactor)
            return false;
        return ObjectUtilities.equal(drawable, that.drawable);
    }

    public int hashCode()
    {
        long temp = java.lang.Double.doubleToLongBits(x);
        int result = (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(y);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(displayWidth);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        temp = java.lang.Double.doubleToLongBits(displayHeight);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0xa53a5d5bd9ec0e34L;
    private double drawScaleFactor;
    private double x;
    private double y;
    private double displayWidth;
    private double displayHeight;
    private Drawable drawable;
}
