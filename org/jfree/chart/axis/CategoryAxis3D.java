// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryAxis3D.java

package org.jfree.chart.axis;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.chart.Effect3D;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.ui.RectangleEdge;

// Referenced classes of package org.jfree.chart.axis:
//            CategoryAxis, AxisState, CategoryAnchor

public class CategoryAxis3D extends CategoryAxis
    implements Cloneable, Serializable
{

    public CategoryAxis3D()
    {
        this(null);
    }

    public CategoryAxis3D(String label)
    {
        super(label);
    }

    public AxisState draw(Graphics2D g2, double cursor, Rectangle2D plotArea, Rectangle2D dataArea, RectangleEdge edge, PlotRenderingInfo plotState)
    {
        if(!isVisible())
            return new AxisState(cursor);
        CategoryPlot plot = (CategoryPlot)getPlot();
        Rectangle2D adjustedDataArea = new java.awt.geom.Rectangle2D.Double();
        if(plot.getRenderer() instanceof Effect3D)
        {
            Effect3D e3D = (Effect3D)plot.getRenderer();
            double adjustedX = dataArea.getMinX();
            double adjustedY = dataArea.getMinY();
            double adjustedW = dataArea.getWidth() - e3D.getXOffset();
            double adjustedH = dataArea.getHeight() - e3D.getYOffset();
            if(edge == RectangleEdge.LEFT || edge == RectangleEdge.BOTTOM)
                adjustedY += e3D.getYOffset();
            else
            if(edge == RectangleEdge.RIGHT || edge == RectangleEdge.TOP)
                adjustedX += e3D.getXOffset();
            adjustedDataArea.setRect(adjustedX, adjustedY, adjustedW, adjustedH);
        } else
        {
            adjustedDataArea.setRect(dataArea);
        }
        if(isAxisLineVisible())
            drawAxisLine(g2, cursor, adjustedDataArea, edge);
        AxisState state = new AxisState(cursor);
        if(isTickMarksVisible())
            drawTickMarks(g2, cursor, adjustedDataArea, edge, state);
        state = drawCategoryLabels(g2, plotArea, adjustedDataArea, edge, state, plotState);
        state = drawLabel(getLabel(), g2, plotArea, dataArea, edge, state);
        return state;
    }

    public double getCategoryJava2DCoordinate(CategoryAnchor anchor, int category, int categoryCount, Rectangle2D area, RectangleEdge edge)
    {
        double result = 0.0D;
        Rectangle2D adjustedArea = area;
        CategoryPlot plot = (CategoryPlot)getPlot();
        org.jfree.chart.renderer.category.CategoryItemRenderer renderer = plot.getRenderer();
        if(renderer instanceof Effect3D)
        {
            Effect3D e3D = (Effect3D)renderer;
            double adjustedX = area.getMinX();
            double adjustedY = area.getMinY();
            double adjustedW = area.getWidth() - e3D.getXOffset();
            double adjustedH = area.getHeight() - e3D.getYOffset();
            if(edge == RectangleEdge.LEFT || edge == RectangleEdge.BOTTOM)
                adjustedY += e3D.getYOffset();
            else
            if(edge == RectangleEdge.RIGHT || edge == RectangleEdge.TOP)
                adjustedX += e3D.getXOffset();
            adjustedArea = new java.awt.geom.Rectangle2D.Double(adjustedX, adjustedY, adjustedW, adjustedH);
        }
        if(anchor == CategoryAnchor.START)
            result = getCategoryStart(category, categoryCount, adjustedArea, edge);
        else
        if(anchor == CategoryAnchor.MIDDLE)
            result = getCategoryMiddle(category, categoryCount, adjustedArea, edge);
        else
        if(anchor == CategoryAnchor.END)
            result = getCategoryEnd(category, categoryCount, adjustedArea, edge);
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0x391a772e8bc7da6cL;
}
