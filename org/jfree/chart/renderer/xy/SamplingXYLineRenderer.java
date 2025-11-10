// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SamplingXYLineRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.*;
import java.io.*;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.data.xy.XYDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.util.PublicCloneable;
import org.jfree.util.ShapeUtilities;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            AbstractXYItemRenderer, XYItemRenderer, XYItemRendererState

public class SamplingXYLineRenderer extends AbstractXYItemRenderer
    implements XYItemRenderer, Cloneable, PublicCloneable, Serializable
{
    public static class State extends XYItemRendererState
    {

        public void startSeriesPass(XYDataset dataset, int series, int firstItem, int lastItem, int pass, int passCount)
        {
            seriesPath.reset();
            intervalPath.reset();
            lastPointGood = false;
            super.startSeriesPass(dataset, series, firstItem, lastItem, pass, passCount);
        }

        GeneralPath seriesPath;
        GeneralPath intervalPath;
        double dX;
        double lastX;
        double openY;
        double highY;
        double lowY;
        double closeY;
        boolean lastPointGood;

        public State(PlotRenderingInfo info)
        {
            super(info);
            dX = 1.0D;
            openY = 0.0D;
            highY = 0.0D;
            lowY = 0.0D;
            closeY = 0.0D;
        }
    }


    public SamplingXYLineRenderer()
    {
        legendLine = new java.awt.geom.Line2D.Double(-7D, 0.0D, 7D, 0.0D);
        setBaseLegendShape(legendLine);
        setTreatLegendShapeAsLine(true);
    }

    /**
     * @deprecated Method getLegendLine is deprecated
     */

    public Shape getLegendLine()
    {
        return legendLine;
    }

    /**
     * @deprecated Method setLegendLine is deprecated
     */

    public void setLegendLine(Shape line)
    {
        if(line == null)
        {
            throw new IllegalArgumentException("Null 'line' argument.");
        } else
        {
            legendLine = line;
            fireChangeEvent();
            return;
        }
    }

    public int getPassCount()
    {
        return 1;
    }

    public XYItemRendererState initialise(Graphics2D g2, Rectangle2D dataArea, XYPlot plot, XYDataset data, PlotRenderingInfo info)
    {
        double dpi = 72D;
        State state = new State(info);
        state.seriesPath = new GeneralPath();
        state.intervalPath = new GeneralPath();
        state.dX = 72D / dpi;
        return state;
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D dataArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        if(!getItemVisible(series, item))
            return;
        org.jfree.ui.RectangleEdge xAxisLocation = plot.getDomainAxisEdge();
        org.jfree.ui.RectangleEdge yAxisLocation = plot.getRangeAxisEdge();
        double x1 = dataset.getXValue(series, item);
        double y1 = dataset.getYValue(series, item);
        double transX1 = domainAxis.valueToJava2D(x1, dataArea, xAxisLocation);
        double transY1 = rangeAxis.valueToJava2D(y1, dataArea, yAxisLocation);
        State s = (State)state;
        if(!java.lang.Double.isNaN(transX1) && !java.lang.Double.isNaN(transY1))
        {
            float x = (float)transX1;
            float y = (float)transY1;
            PlotOrientation orientation = plot.getOrientation();
            if(orientation == PlotOrientation.HORIZONTAL)
            {
                x = (float)transY1;
                y = (float)transX1;
            }
            if(s.lastPointGood)
            {
                if(Math.abs((double)x - s.lastX) > s.dX)
                {
                    s.seriesPath.lineTo(x, y);
                    if(s.lowY < s.highY)
                    {
                        s.intervalPath.moveTo((float)s.lastX, (float)s.lowY);
                        s.intervalPath.lineTo((float)s.lastX, (float)s.highY);
                    }
                    s.lastX = x;
                    s.openY = y;
                    s.highY = y;
                    s.lowY = y;
                    s.closeY = y;
                } else
                {
                    s.highY = Math.max(s.highY, y);
                    s.lowY = Math.min(s.lowY, y);
                    s.closeY = y;
                }
            } else
            {
                s.seriesPath.moveTo(x, y);
                s.lastX = x;
                s.openY = y;
                s.highY = y;
                s.lowY = y;
                s.closeY = y;
            }
            s.lastPointGood = true;
        } else
        {
            s.lastPointGood = false;
        }
        if(item == s.getLastItemIndex())
        {
            PathIterator pi = s.seriesPath.getPathIterator(null);
            int count = 0;
            for(; !pi.isDone(); pi.next())
                count++;

            g2.setStroke(getItemStroke(series, item));
            g2.setPaint(getItemPaint(series, item));
            g2.draw(s.seriesPath);
            g2.draw(s.intervalPath);
        }
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        SamplingXYLineRenderer clone = (SamplingXYLineRenderer)super.clone();
        if(legendLine != null)
            clone.legendLine = ShapeUtilities.clone(legendLine);
        return clone;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof SamplingXYLineRenderer))
            return false;
        if(!super.equals(obj))
            return false;
        SamplingXYLineRenderer that = (SamplingXYLineRenderer)obj;
        return ShapeUtilities.equal(legendLine, that.legendLine);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        legendLine = SerialUtilities.readShape(stream);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writeShape(legendLine, stream);
    }

    private transient Shape legendLine;
}
