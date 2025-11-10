// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VectorRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.Graphics2D;
import java.awt.geom.*;
import java.io.Serializable;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.data.Range;
import org.jfree.data.xy.VectorXYDataset;
import org.jfree.data.xy.XYDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            AbstractXYItemRenderer, XYItemRenderer, XYItemRendererState

public class VectorRenderer extends AbstractXYItemRenderer
    implements XYItemRenderer, Cloneable, PublicCloneable, Serializable
{

    public VectorRenderer()
    {
        baseLength = 0.10000000000000001D;
        headLength = 0.14000000000000001D;
    }

    public Range findDomainBounds(XYDataset dataset)
    {
        if(dataset == null)
            throw new IllegalArgumentException("Null 'dataset' argument.");
        double minimum = (1.0D / 0.0D);
        double maximum = (-1.0D / 0.0D);
        int seriesCount = dataset.getSeriesCount();
        if(dataset instanceof VectorXYDataset)
        {
            VectorXYDataset vdataset = (VectorXYDataset)dataset;
            for(int series = 0; series < seriesCount; series++)
            {
                int itemCount = dataset.getItemCount(series);
                for(int item = 0; item < itemCount; item++)
                {
                    double delta = vdataset.getVectorXValue(series, item);
                    double lvalue;
                    double uvalue;
                    if(delta < 0.0D)
                    {
                        uvalue = vdataset.getXValue(series, item);
                        lvalue = uvalue + delta;
                    } else
                    {
                        lvalue = vdataset.getXValue(series, item);
                        uvalue = lvalue + delta;
                    }
                    minimum = Math.min(minimum, lvalue);
                    maximum = Math.max(maximum, uvalue);
                }

            }

        } else
        {
            for(int series = 0; series < seriesCount; series++)
            {
                int itemCount = dataset.getItemCount(series);
                for(int item = 0; item < itemCount; item++)
                {
                    double lvalue = dataset.getXValue(series, item);
                    double uvalue = lvalue;
                    minimum = Math.min(minimum, lvalue);
                    maximum = Math.max(maximum, uvalue);
                }

            }

        }
        if(minimum > maximum)
            return null;
        else
            return new Range(minimum, maximum);
    }

    public Range findRangeBounds(XYDataset dataset)
    {
        if(dataset == null)
            throw new IllegalArgumentException("Null 'dataset' argument.");
        double minimum = (1.0D / 0.0D);
        double maximum = (-1.0D / 0.0D);
        int seriesCount = dataset.getSeriesCount();
        if(dataset instanceof VectorXYDataset)
        {
            VectorXYDataset vdataset = (VectorXYDataset)dataset;
            for(int series = 0; series < seriesCount; series++)
            {
                int itemCount = dataset.getItemCount(series);
                for(int item = 0; item < itemCount; item++)
                {
                    double delta = vdataset.getVectorYValue(series, item);
                    double lvalue;
                    double uvalue;
                    if(delta < 0.0D)
                    {
                        uvalue = vdataset.getYValue(series, item);
                        lvalue = uvalue + delta;
                    } else
                    {
                        lvalue = vdataset.getYValue(series, item);
                        uvalue = lvalue + delta;
                    }
                    minimum = Math.min(minimum, lvalue);
                    maximum = Math.max(maximum, uvalue);
                }

            }

        } else
        {
            for(int series = 0; series < seriesCount; series++)
            {
                int itemCount = dataset.getItemCount(series);
                for(int item = 0; item < itemCount; item++)
                {
                    double lvalue = dataset.getYValue(series, item);
                    double uvalue = lvalue;
                    minimum = Math.min(minimum, lvalue);
                    maximum = Math.max(maximum, uvalue);
                }

            }

        }
        if(minimum > maximum)
            return null;
        else
            return new Range(minimum, maximum);
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D dataArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        double x = dataset.getXValue(series, item);
        double y = dataset.getYValue(series, item);
        double dx = 0.0D;
        double dy = 0.0D;
        if(dataset instanceof VectorXYDataset)
        {
            dx = ((VectorXYDataset)dataset).getVectorXValue(series, item);
            dy = ((VectorXYDataset)dataset).getVectorYValue(series, item);
        }
        double xx0 = domainAxis.valueToJava2D(x, dataArea, plot.getDomainAxisEdge());
        double yy0 = rangeAxis.valueToJava2D(y, dataArea, plot.getRangeAxisEdge());
        double xx1 = domainAxis.valueToJava2D(x + dx, dataArea, plot.getDomainAxisEdge());
        double yy1 = rangeAxis.valueToJava2D(y + dy, dataArea, plot.getRangeAxisEdge());
        PlotOrientation orientation = plot.getOrientation();
        Line2D line;
        if(orientation.equals(PlotOrientation.HORIZONTAL))
            line = new java.awt.geom.Line2D.Double(yy0, xx0, yy1, xx1);
        else
            line = new java.awt.geom.Line2D.Double(xx0, yy0, xx1, yy1);
        g2.setPaint(getItemPaint(series, item));
        g2.setStroke(getItemStroke(series, item));
        g2.draw(line);
        double dxx = xx1 - xx0;
        double dyy = yy1 - yy0;
        double bx = xx0 + (1.0D - baseLength) * dxx;
        double by = yy0 + (1.0D - baseLength) * dyy;
        double cx = xx0 + (1.0D - headLength) * dxx;
        double cy = yy0 + (1.0D - headLength) * dyy;
        double angle = 0.0D;
        if(dxx != 0.0D)
            angle = 1.5707963267948966D - Math.atan(dyy / dxx);
        double deltaX = 2D * Math.cos(angle);
        double deltaY = 2D * Math.sin(angle);
        double leftx = cx + deltaX;
        double lefty = cy - deltaY;
        double rightx = cx - deltaX;
        double righty = cy + deltaY;
        GeneralPath p = new GeneralPath();
        if(orientation == PlotOrientation.VERTICAL)
        {
            p.moveTo((float)xx1, (float)yy1);
            p.lineTo((float)rightx, (float)righty);
            p.lineTo((float)bx, (float)by);
            p.lineTo((float)leftx, (float)lefty);
        } else
        {
            p.moveTo((float)yy1, (float)xx1);
            p.lineTo((float)righty, (float)rightx);
            p.lineTo((float)by, (float)bx);
            p.lineTo((float)lefty, (float)leftx);
        }
        p.closePath();
        g2.draw(p);
        org.jfree.chart.entity.EntityCollection entities = null;
        if(info != null)
        {
            entities = info.getOwner().getEntityCollection();
            if(entities != null)
                addEntity(entities, line.getBounds(), dataset, series, item, 0.0D, 0.0D);
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof VectorRenderer))
            return false;
        VectorRenderer that = (VectorRenderer)obj;
        if(baseLength != that.baseLength)
            return false;
        if(headLength != that.headLength)
            return false;
        else
            return super.equals(obj);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private double baseLength;
    private double headLength;
}
