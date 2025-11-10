// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CombinedDomainXYPlot.java

package org.jfree.chart.plot;

import java.awt.Graphics2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.jfree.chart.LegendItemCollection;
import org.jfree.chart.axis.AxisSpace;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.event.PlotChangeEvent;
import org.jfree.chart.event.PlotChangeListener;
import org.jfree.chart.renderer.xy.XYItemRenderer;
import org.jfree.data.Range;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.RectangleInsets;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.plot:
//            XYPlot, PlotState, PlotRenderingInfo, Plot, 
//            PlotOrientation

public class CombinedDomainXYPlot extends XYPlot
    implements PlotChangeListener
{

    public CombinedDomainXYPlot()
    {
        this(((ValueAxis) (new NumberAxis())));
    }

    public CombinedDomainXYPlot(ValueAxis domainAxis)
    {
        super(null, domainAxis, null, null);
        gap = 5D;
        subplots = new ArrayList();
    }

    public String getPlotType()
    {
        return "Combined_Domain_XYPlot";
    }

    public void setOrientation(PlotOrientation orientation)
    {
        super.setOrientation(orientation);
        XYPlot plot;
        for(Iterator iterator = subplots.iterator(); iterator.hasNext(); plot.setOrientation(orientation))
            plot = (XYPlot)iterator.next();

    }

    public Range getDataRange(ValueAxis axis)
    {
        Range result = null;
        if(subplots != null)
        {
            for(Iterator iterator = subplots.iterator(); iterator.hasNext();)
            {
                XYPlot subplot = (XYPlot)iterator.next();
                result = Range.combine(result, subplot.getDataRange(axis));
            }

        }
        return result;
    }

    public double getGap()
    {
        return gap;
    }

    public void setGap(double gap)
    {
        this.gap = gap;
        fireChangeEvent();
    }

    public void add(XYPlot subplot)
    {
        add(subplot, 1);
    }

    public void add(XYPlot subplot, int weight)
    {
        if(subplot == null)
            throw new IllegalArgumentException("Null 'subplot' argument.");
        if(weight <= 0)
            throw new IllegalArgumentException("Require weight >= 1.");
        subplot.setParent(this);
        subplot.setWeight(weight);
        subplot.setInsets(new RectangleInsets(0.0D, 0.0D, 0.0D, 0.0D), false);
        subplot.setDomainAxis(null);
        subplot.addChangeListener(this);
        subplots.add(subplot);
        ValueAxis axis = getDomainAxis();
        if(axis != null)
            axis.configure();
        fireChangeEvent();
    }

    public void remove(XYPlot subplot)
    {
        if(subplot == null)
            throw new IllegalArgumentException(" Null 'subplot' argument.");
        int position = -1;
        int size = subplots.size();
        for(int i = 0; position == -1 && i < size; i++)
            if(subplots.get(i) == subplot)
                position = i;

        if(position != -1)
        {
            subplots.remove(position);
            subplot.setParent(null);
            subplot.removeChangeListener(this);
            ValueAxis domain = getDomainAxis();
            if(domain != null)
                domain.configure();
            fireChangeEvent();
        }
    }

    public java.util.List getSubplots()
    {
        if(subplots != null)
            return Collections.unmodifiableList(subplots);
        else
            return Collections.EMPTY_LIST;
    }

    protected AxisSpace calculateAxisSpace(Graphics2D g2, Rectangle2D plotArea)
    {
        AxisSpace space = new AxisSpace();
        PlotOrientation orientation = getOrientation();
        AxisSpace fixed = getFixedDomainAxisSpace();
        if(fixed != null)
        {
            if(orientation == PlotOrientation.HORIZONTAL)
            {
                space.setLeft(fixed.getLeft());
                space.setRight(fixed.getRight());
            } else
            if(orientation == PlotOrientation.VERTICAL)
            {
                space.setTop(fixed.getTop());
                space.setBottom(fixed.getBottom());
            }
        } else
        {
            ValueAxis xAxis = getDomainAxis();
            RectangleEdge xEdge = Plot.resolveDomainAxisLocation(getDomainAxisLocation(), orientation);
            if(xAxis != null)
                space = xAxis.reserveSpace(g2, this, plotArea, xEdge, space);
        }
        Rectangle2D adjustedPlotArea = space.shrink(plotArea, null);
        int n = subplots.size();
        int totalWeight = 0;
        for(int i = 0; i < n; i++)
        {
            XYPlot sub = (XYPlot)subplots.get(i);
            totalWeight += sub.getWeight();
        }

        subplotAreas = new Rectangle2D[n];
        double x = adjustedPlotArea.getX();
        double y = adjustedPlotArea.getY();
        double usableSize = 0.0D;
        if(orientation == PlotOrientation.HORIZONTAL)
            usableSize = adjustedPlotArea.getWidth() - gap * (double)(n - 1);
        else
        if(orientation == PlotOrientation.VERTICAL)
            usableSize = adjustedPlotArea.getHeight() - gap * (double)(n - 1);
        for(int i = 0; i < n; i++)
        {
            XYPlot plot = (XYPlot)subplots.get(i);
            if(orientation == PlotOrientation.HORIZONTAL)
            {
                double w = (usableSize * (double)plot.getWeight()) / (double)totalWeight;
                subplotAreas[i] = new java.awt.geom.Rectangle2D.Double(x, y, w, adjustedPlotArea.getHeight());
                x = x + w + gap;
            } else
            if(orientation == PlotOrientation.VERTICAL)
            {
                double h = (usableSize * (double)plot.getWeight()) / (double)totalWeight;
                subplotAreas[i] = new java.awt.geom.Rectangle2D.Double(x, y, adjustedPlotArea.getWidth(), h);
                y = y + h + gap;
            }
            AxisSpace subSpace = plot.calculateRangeAxisSpace(g2, subplotAreas[i], null);
            space.ensureAtLeast(subSpace);
        }

        return space;
    }

    public void draw(Graphics2D g2, Rectangle2D area, Point2D anchor, PlotState parentState, PlotRenderingInfo info)
    {
        if(info != null)
            info.setPlotArea(area);
        RectangleInsets insets = getInsets();
        insets.trim(area);
        setFixedRangeAxisSpaceForSubplots(null);
        AxisSpace space = calculateAxisSpace(g2, area);
        Rectangle2D dataArea = space.shrink(area, null);
        setFixedRangeAxisSpaceForSubplots(space);
        ValueAxis axis = getDomainAxis();
        RectangleEdge edge = getDomainAxisEdge();
        double cursor = RectangleEdge.coordinate(dataArea, edge);
        org.jfree.chart.axis.AxisState axisState = axis.draw(g2, cursor, area, dataArea, edge, info);
        if(parentState == null)
            parentState = new PlotState();
        parentState.getSharedAxisStates().put(axis, axisState);
        for(int i = 0; i < subplots.size(); i++)
        {
            XYPlot plot = (XYPlot)subplots.get(i);
            PlotRenderingInfo subplotInfo = null;
            if(info != null)
            {
                subplotInfo = new PlotRenderingInfo(info.getOwner());
                info.addSubplotInfo(subplotInfo);
            }
            plot.draw(g2, subplotAreas[i], anchor, parentState, subplotInfo);
        }

        if(info != null)
            info.setDataArea(dataArea);
    }

    public LegendItemCollection getLegendItems()
    {
        LegendItemCollection result = getFixedLegendItems();
        if(result == null)
        {
            result = new LegendItemCollection();
            if(subplots != null)
            {
                LegendItemCollection more;
                for(Iterator iterator = subplots.iterator(); iterator.hasNext(); result.addAll(more))
                {
                    XYPlot plot = (XYPlot)iterator.next();
                    more = plot.getLegendItems();
                }

            }
        }
        return result;
    }

    public void zoomRangeAxes(double factor, PlotRenderingInfo info, Point2D source)
    {
        zoomRangeAxes(factor, info, source, false);
    }

    public void zoomRangeAxes(double factor, PlotRenderingInfo state, Point2D source, boolean useAnchor)
    {
        XYPlot subplot = findSubplot(state, source);
        if(subplot != null)
        {
            subplot.zoomRangeAxes(factor, state, source, useAnchor);
        } else
        {
            for(Iterator iterator = getSubplots().iterator(); iterator.hasNext(); subplot.zoomRangeAxes(factor, state, source, useAnchor))
                subplot = (XYPlot)iterator.next();

        }
    }

    public void zoomRangeAxes(double lowerPercent, double upperPercent, PlotRenderingInfo info, Point2D source)
    {
        XYPlot subplot = findSubplot(info, source);
        if(subplot != null)
        {
            subplot.zoomRangeAxes(lowerPercent, upperPercent, info, source);
        } else
        {
            for(Iterator iterator = getSubplots().iterator(); iterator.hasNext(); subplot.zoomRangeAxes(lowerPercent, upperPercent, info, source))
                subplot = (XYPlot)iterator.next();

        }
    }

    public XYPlot findSubplot(PlotRenderingInfo info, Point2D source)
    {
        if(info == null)
            throw new IllegalArgumentException("Null 'info' argument.");
        if(source == null)
            throw new IllegalArgumentException("Null 'source' argument.");
        XYPlot result = null;
        int subplotIndex = info.getSubplotIndex(source);
        if(subplotIndex >= 0)
            result = (XYPlot)subplots.get(subplotIndex);
        return result;
    }

    public void setRenderer(XYItemRenderer renderer)
    {
        super.setRenderer(renderer);
        XYPlot plot;
        for(Iterator iterator = subplots.iterator(); iterator.hasNext(); plot.setRenderer(renderer))
            plot = (XYPlot)iterator.next();

    }

    public void setFixedRangeAxisSpace(AxisSpace space)
    {
        super.setFixedRangeAxisSpace(space);
        setFixedRangeAxisSpaceForSubplots(space);
        fireChangeEvent();
    }

    protected void setFixedRangeAxisSpaceForSubplots(AxisSpace space)
    {
        XYPlot plot;
        for(Iterator iterator = subplots.iterator(); iterator.hasNext(); plot.setFixedRangeAxisSpace(space, false))
            plot = (XYPlot)iterator.next();

    }

    public void handleClick(int x, int y, PlotRenderingInfo info)
    {
        Rectangle2D dataArea = info.getDataArea();
        if(dataArea.contains(x, y))
        {
            for(int i = 0; i < subplots.size(); i++)
            {
                XYPlot subplot = (XYPlot)subplots.get(i);
                PlotRenderingInfo subplotInfo = info.getSubplotInfo(i);
                subplot.handleClick(x, y, subplotInfo);
            }

        }
    }

    public void plotChanged(PlotChangeEvent event)
    {
        notifyListeners(event);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof CombinedDomainXYPlot))
            return false;
        CombinedDomainXYPlot that = (CombinedDomainXYPlot)obj;
        if(gap != that.gap)
            return false;
        if(!ObjectUtilities.equal(subplots, that.subplots))
            return false;
        else
            return super.equals(obj);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        CombinedDomainXYPlot result = (CombinedDomainXYPlot)super.clone();
        result.subplots = (java.util.List)ObjectUtilities.deepClone(subplots);
        Plot child;
        for(Iterator it = result.subplots.iterator(); it.hasNext(); child.setParent(result))
            child = (Plot)it.next();

        ValueAxis domainAxis = result.getDomainAxis();
        if(domainAxis != null)
            domainAxis.configure();
        return result;
    }

    private static final long serialVersionUID = 0x943b3d794df72a49L;
    private java.util.List subplots;
    private double gap;
    private transient Rectangle2D subplotAreas[];
}
