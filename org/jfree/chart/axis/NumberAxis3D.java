// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberAxis3D.java

package org.jfree.chart.axis;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;
import org.jfree.chart.Effect3D;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.ui.RectangleEdge;

// Referenced classes of package org.jfree.chart.axis:
//            NumberAxis, AxisState

public class NumberAxis3D extends NumberAxis
    implements Serializable
{

    public NumberAxis3D()
    {
        this(null);
    }

    public NumberAxis3D(String label)
    {
        super(label);
    }

    public AxisState draw(Graphics2D g2, double cursor, Rectangle2D plotArea, Rectangle2D dataArea, RectangleEdge edge, PlotRenderingInfo plotState)
    {
        if(!isVisible())
        {
            AxisState state = new AxisState(cursor);
            java.util.List ticks = refreshTicks(g2, state, dataArea, edge);
            state.setTicks(ticks);
            return state;
        }
        double xOffset = 0.0D;
        double yOffset = 0.0D;
        org.jfree.chart.plot.Plot plot = getPlot();
        if(plot instanceof CategoryPlot)
        {
            CategoryPlot cp = (CategoryPlot)plot;
            org.jfree.chart.renderer.category.CategoryItemRenderer r = cp.getRenderer();
            if(r instanceof Effect3D)
            {
                Effect3D e3D = (Effect3D)r;
                xOffset = e3D.getXOffset();
                yOffset = e3D.getYOffset();
            }
        }
        double adjustedX = dataArea.getMinX();
        double adjustedY = dataArea.getMinY();
        double adjustedW = dataArea.getWidth() - xOffset;
        double adjustedH = dataArea.getHeight() - yOffset;
        if(edge == RectangleEdge.LEFT || edge == RectangleEdge.BOTTOM)
            adjustedY += yOffset;
        else
        if(edge == RectangleEdge.RIGHT || edge == RectangleEdge.TOP)
            adjustedX += xOffset;
        Rectangle2D adjustedDataArea = new java.awt.geom.Rectangle2D.Double(adjustedX, adjustedY, adjustedW, adjustedH);
        AxisState info = drawTickMarksAndLabels(g2, cursor, plotArea, adjustedDataArea, edge);
        info = drawLabel(getLabel(), g2, plotArea, dataArea, edge, info);
        return info;
    }

    private static final long serialVersionUID = 0xe727e94312cac548L;
}
