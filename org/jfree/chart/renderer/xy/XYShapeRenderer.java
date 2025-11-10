// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYShapeRenderer.java

package org.jfree.chart.renderer.xy;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.event.RendererChangeEvent;
import org.jfree.chart.plot.*;
import org.jfree.chart.renderer.LookupPaintScale;
import org.jfree.chart.renderer.PaintScale;
import org.jfree.data.Range;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.data.xy.XYDataset;
import org.jfree.data.xy.XYZDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.util.PublicCloneable;
import org.jfree.util.ShapeUtilities;

// Referenced classes of package org.jfree.chart.renderer.xy:
//            AbstractXYItemRenderer, XYItemRenderer, XYItemRendererState

public class XYShapeRenderer extends AbstractXYItemRenderer
    implements XYItemRenderer, Cloneable, Serializable
{

    public XYShapeRenderer()
    {
        paintScale = new LookupPaintScale();
        useFillPaint = false;
        drawOutlines = false;
        useOutlinePaint = true;
        guideLinesVisible = false;
        guideLinePaint = Color.darkGray;
        guideLineStroke = new BasicStroke();
        setBaseShape(new java.awt.geom.Ellipse2D.Double(-5D, -5D, 10D, 10D));
        setAutoPopulateSeriesShape(false);
    }

    public PaintScale getPaintScale()
    {
        return paintScale;
    }

    public void setPaintScale(PaintScale scale)
    {
        if(scale == null)
        {
            throw new IllegalArgumentException("Null 'scale' argument.");
        } else
        {
            paintScale = scale;
            notifyListeners(new RendererChangeEvent(this));
            return;
        }
    }

    public boolean getDrawOutlines()
    {
        return drawOutlines;
    }

    public void setDrawOutlines(boolean flag)
    {
        drawOutlines = flag;
        fireChangeEvent();
    }

    public boolean getUseFillPaint()
    {
        return useFillPaint;
    }

    public void setUseFillPaint(boolean flag)
    {
        useFillPaint = flag;
        fireChangeEvent();
    }

    public boolean getUseOutlinePaint()
    {
        return useOutlinePaint;
    }

    public void setUseOutlinePaint(boolean use)
    {
        useOutlinePaint = use;
        fireChangeEvent();
    }

    public boolean isGuideLinesVisible()
    {
        return guideLinesVisible;
    }

    public void setGuideLinesVisible(boolean visible)
    {
        guideLinesVisible = visible;
        fireChangeEvent();
    }

    public Paint getGuideLinePaint()
    {
        return guideLinePaint;
    }

    public void setGuideLinePaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            guideLinePaint = paint;
            fireChangeEvent();
            return;
        }
    }

    public Stroke getGuideLineStroke()
    {
        return guideLineStroke;
    }

    public void setGuideLineStroke(Stroke stroke)
    {
        if(stroke == null)
        {
            throw new IllegalArgumentException("Null 'stroke' argument.");
        } else
        {
            guideLineStroke = stroke;
            fireChangeEvent();
            return;
        }
    }

    public Range findDomainBounds(XYDataset dataset)
    {
        if(dataset == null)
            return null;
        Range r = DatasetUtilities.findDomainBounds(dataset, false);
        if(r == null)
        {
            return null;
        } else
        {
            double offset = 0.0D;
            return new Range(r.getLowerBound() + offset, r.getUpperBound() + offset);
        }
    }

    public Range findRangeBounds(XYDataset dataset)
    {
        if(dataset == null)
            return null;
        Range r = DatasetUtilities.findRangeBounds(dataset, false);
        if(r == null)
        {
            return null;
        } else
        {
            double offset = 0.0D;
            return new Range(r.getLowerBound() + offset, r.getUpperBound() + offset);
        }
    }

    public Range findZBounds(XYZDataset dataset)
    {
        if(dataset != null)
            return DatasetUtilities.findZBounds(dataset);
        else
            return null;
    }

    public int getPassCount()
    {
        return 2;
    }

    public void drawItem(Graphics2D g2, XYItemRendererState state, Rectangle2D dataArea, PlotRenderingInfo info, XYPlot plot, ValueAxis domainAxis, ValueAxis rangeAxis, 
            XYDataset dataset, int series, int item, CrosshairState crosshairState, int pass)
    {
        Shape hotspot = null;
        org.jfree.chart.entity.EntityCollection entities = null;
        if(info != null)
            entities = info.getOwner().getEntityCollection();
        double x = dataset.getXValue(series, item);
        double y = dataset.getYValue(series, item);
        if(java.lang.Double.isNaN(x) || java.lang.Double.isNaN(y))
            return;
        double transX = domainAxis.valueToJava2D(x, dataArea, plot.getDomainAxisEdge());
        double transY = rangeAxis.valueToJava2D(y, dataArea, plot.getRangeAxisEdge());
        PlotOrientation orientation = plot.getOrientation();
        if(pass == 0 && guideLinesVisible)
        {
            g2.setStroke(guideLineStroke);
            g2.setPaint(guideLinePaint);
            if(orientation == PlotOrientation.HORIZONTAL)
            {
                g2.draw(new java.awt.geom.Line2D.Double(transY, dataArea.getMinY(), transY, dataArea.getMaxY()));
                g2.draw(new java.awt.geom.Line2D.Double(dataArea.getMinX(), transX, dataArea.getMaxX(), transX));
            } else
            {
                g2.draw(new java.awt.geom.Line2D.Double(transX, dataArea.getMinY(), transX, dataArea.getMaxY()));
                g2.draw(new java.awt.geom.Line2D.Double(dataArea.getMinX(), transY, dataArea.getMaxX(), transY));
            }
        } else
        if(pass == 1)
        {
            Shape shape = getItemShape(series, item);
            if(orientation == PlotOrientation.HORIZONTAL)
                shape = ShapeUtilities.createTranslatedShape(shape, transY, transX);
            else
            if(orientation == PlotOrientation.VERTICAL)
                shape = ShapeUtilities.createTranslatedShape(shape, transX, transY);
            hotspot = shape;
            if(shape.intersects(dataArea))
            {
                g2.setPaint(getPaint(dataset, series, item));
                g2.fill(shape);
                if(drawOutlines)
                {
                    if(getUseOutlinePaint())
                        g2.setPaint(getItemOutlinePaint(series, item));
                    else
                        g2.setPaint(getItemPaint(series, item));
                    g2.setStroke(getItemOutlineStroke(series, item));
                    g2.draw(shape);
                }
            }
            if(entities != null)
                addEntity(entities, hotspot, dataset, series, item, transX, transY);
        }
    }

    protected Paint getPaint(XYDataset dataset, int series, int item)
    {
        Paint p = null;
        if(dataset instanceof XYZDataset)
        {
            double z = ((XYZDataset)dataset).getZValue(series, item);
            p = paintScale.getPaint(z);
        } else
        if(useFillPaint)
            p = getItemFillPaint(series, item);
        else
            p = getItemPaint(series, item);
        return p;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYShapeRenderer))
            return false;
        XYShapeRenderer that = (XYShapeRenderer)obj;
        if(!paintScale.equals(that.paintScale))
            return false;
        if(drawOutlines != that.drawOutlines)
            return false;
        if(useOutlinePaint != that.useOutlinePaint)
            return false;
        if(useFillPaint != that.useFillPaint)
            return false;
        if(guideLinesVisible != that.guideLinesVisible)
            return false;
        if(!guideLinePaint.equals(that.guideLinePaint))
            return false;
        if(!guideLineStroke.equals(that.guideLineStroke))
            return false;
        else
            return super.equals(obj);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        XYShapeRenderer clone = (XYShapeRenderer)super.clone();
        if(paintScale instanceof PublicCloneable)
        {
            PublicCloneable pc = (PublicCloneable)paintScale;
            clone.paintScale = (PaintScale)pc.clone();
        }
        return clone;
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        guideLinePaint = SerialUtilities.readPaint(stream);
        guideLineStroke = SerialUtilities.readStroke(stream);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(guideLinePaint, stream);
        SerialUtilities.writeStroke(guideLineStroke, stream);
    }

    private static final long serialVersionUID = 0x73788a0dfaa2cf65L;
    private PaintScale paintScale;
    private boolean drawOutlines;
    private boolean useOutlinePaint;
    private boolean useFillPaint;
    private boolean guideLinesVisible;
    private transient Paint guideLinePaint;
    private transient Stroke guideLineStroke;
}
