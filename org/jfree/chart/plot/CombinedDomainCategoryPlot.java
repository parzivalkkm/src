// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CombinedDomainCategoryPlot.java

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
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.event.PlotChangeEvent;
import org.jfree.chart.event.PlotChangeListener;
import org.jfree.data.Range;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.RectangleInsets;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.plot:
//            CategoryPlot, PlotState, PlotRenderingInfo, Plot, 
//            PlotOrientation

public class CombinedDomainCategoryPlot extends CategoryPlot
    implements PlotChangeListener
{

    public CombinedDomainCategoryPlot()
    {
        this(new CategoryAxis());
    }

    public CombinedDomainCategoryPlot(CategoryAxis domainAxis)
    {
        super(null, domainAxis, null, null);
        subplots = new ArrayList();
        gap = 5D;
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

    public void add(CategoryPlot subplot)
    {
        add(subplot, 1);
    }

    public void add(CategoryPlot subplot, int weight)
    {
        if(subplot == null)
            throw new IllegalArgumentException("Null 'subplot' argument.");
        if(weight < 1)
            throw new IllegalArgumentException("Require weight >= 1.");
        subplot.setParent(this);
        subplot.setWeight(weight);
        subplot.setInsets(new RectangleInsets(0.0D, 0.0D, 0.0D, 0.0D));
        subplot.setDomainAxis(null);
        subplot.setOrientation(getOrientation());
        subplot.addChangeListener(this);
        subplots.add(subplot);
        CategoryAxis axis = getDomainAxis();
        if(axis != null)
            axis.configure();
        fireChangeEvent();
    }

    public void remove(CategoryPlot subplot)
    {
        if(subplot == null)
            throw new IllegalArgumentException("Null 'subplot' argument.");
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
            CategoryAxis domain = getDomainAxis();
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

    public CategoryPlot findSubplot(PlotRenderingInfo info, Point2D source)
    {
        if(info == null)
            throw new IllegalArgumentException("Null 'info' argument.");
        if(source == null)
            throw new IllegalArgumentException("Null 'source' argument.");
        CategoryPlot result = null;
        int subplotIndex = info.getSubplotIndex(source);
        if(subplotIndex >= 0)
            result = (CategoryPlot)subplots.get(subplotIndex);
        return result;
    }

    public void zoomRangeAxes(double factor, PlotRenderingInfo info, Point2D source)
    {
        zoomRangeAxes(factor, info, source, false);
    }

    public void zoomRangeAxes(double factor, PlotRenderingInfo info, Point2D source, boolean useAnchor)
    {
        CategoryPlot subplot = findSubplot(info, source);
        if(subplot != null)
        {
            subplot.zoomRangeAxes(factor, info, source, useAnchor);
        } else
        {
            for(Iterator iterator = getSubplots().iterator(); iterator.hasNext(); subplot.zoomRangeAxes(factor, info, source, useAnchor))
                subplot = (CategoryPlot)iterator.next();

        }
    }

    public void zoomRangeAxes(double lowerPercent, double upperPercent, PlotRenderingInfo info, Point2D source)
    {
        CategoryPlot subplot = findSubplot(info, source);
        if(subplot != null)
        {
            subplot.zoomRangeAxes(lowerPercent, upperPercent, info, source);
        } else
        {
            for(Iterator iterator = getSubplots().iterator(); iterator.hasNext(); subplot.zoomRangeAxes(lowerPercent, upperPercent, info, source))
                subplot = (CategoryPlot)iterator.next();

        }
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
            CategoryAxis categoryAxis = getDomainAxis();
            RectangleEdge categoryEdge = Plot.resolveDomainAxisLocation(getDomainAxisLocation(), orientation);
            if(categoryAxis != null)
                space = categoryAxis.reserveSpace(g2, this, plotArea, categoryEdge, space);
            else
            if(getDrawSharedDomainAxis())
                space = getDomainAxis().reserveSpace(g2, this, plotArea, categoryEdge, space);
        }
        Rectangle2D adjustedPlotArea = space.shrink(plotArea, null);
        int n = subplots.size();
        int totalWeight = 0;
        for(int i = 0; i < n; i++)
        {
            CategoryPlot sub = (CategoryPlot)subplots.get(i);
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
            CategoryPlot plot = (CategoryPlot)subplots.get(i);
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
        area.setRect(area.getX() + insets.getLeft(), area.getY() + insets.getTop(), area.getWidth() - insets.getLeft() - insets.getRight(), area.getHeight() - insets.getTop() - insets.getBottom());
        setFixedRangeAxisSpaceForSubplots(null);
        AxisSpace space = calculateAxisSpace(g2, area);
        Rectangle2D dataArea = space.shrink(area, null);
        setFixedRangeAxisSpaceForSubplots(space);
        CategoryAxis axis = getDomainAxis();
        RectangleEdge domainEdge = getDomainAxisEdge();
        double cursor = RectangleEdge.coordinate(dataArea, domainEdge);
        org.jfree.chart.axis.AxisState axisState = axis.draw(g2, cursor, area, dataArea, domainEdge, info);
        if(parentState == null)
            parentState = new PlotState();
        parentState.getSharedAxisStates().put(axis, axisState);
        for(int i = 0; i < subplots.size(); i++)
        {
            CategoryPlot plot = (CategoryPlot)subplots.get(i);
            PlotRenderingInfo subplotInfo = null;
            if(info != null)
            {
                subplotInfo = new PlotRenderingInfo(info.getOwner());
                info.addSubplotInfo(subplotInfo);
            }
            Point2D subAnchor = null;
            if(anchor != null && subplotAreas[i].contains(anchor))
                subAnchor = anchor;
            plot.draw(g2, subplotAreas[i], subAnchor, parentState, subplotInfo);
        }

        if(info != null)
            info.setDataArea(dataArea);
    }

    protected void setFixedRangeAxisSpaceForSubplots(AxisSpace space)
    {
        CategoryPlot plot;
        for(Iterator iterator = subplots.iterator(); iterator.hasNext(); plot.setFixedRangeAxisSpace(space, false))
            plot = (CategoryPlot)iterator.next();

    }

    public void setOrientation(PlotOrientation orientation)
    {
        super.setOrientation(orientation);
        CategoryPlot plot;
        for(Iterator iterator = subplots.iterator(); iterator.hasNext(); plot.setOrientation(orientation))
            plot = (CategoryPlot)iterator.next();

    }

    public Range getDataRange(ValueAxis axis)
    {
        return super.getDataRange(axis);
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
                    CategoryPlot plot = (CategoryPlot)iterator.next();
                    more = plot.getLegendItems();
                }

            }
        }
        return result;
    }

    public java.util.List getCategories()
    {
        java.util.List result = new ArrayList();
        if(subplots != null)
        {
            for(Iterator iterator = subplots.iterator(); iterator.hasNext();)
            {
                CategoryPlot plot = (CategoryPlot)iterator.next();
                java.util.List more = plot.getCategories();
                Iterator moreIterator = more.iterator();
                while(moreIterator.hasNext()) 
                {
                    Comparable category = (Comparable)moreIterator.next();
                    if(!result.contains(category))
                        result.add(category);
                }
            }

        }
        return Collections.unmodifiableList(result);
    }

    public java.util.List getCategoriesForAxis(CategoryAxis axis)
    {
        return getCategories();
    }

    public void handleClick(int x, int y, PlotRenderingInfo info)
    {
        Rectangle2D dataArea = info.getDataArea();
        if(dataArea.contains(x, y))
        {
            for(int i = 0; i < subplots.size(); i++)
            {
                CategoryPlot subplot = (CategoryPlot)subplots.get(i);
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
        if(!(obj instanceof CombinedDomainCategoryPlot))
            return false;
        CombinedDomainCategoryPlot that = (CombinedDomainCategoryPlot)obj;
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
        CombinedDomainCategoryPlot result = (CombinedDomainCategoryPlot)super.clone();
        result.subplots = (java.util.List)ObjectUtilities.deepClone(subplots);
        Plot child;
        for(Iterator it = result.subplots.iterator(); it.hasNext(); child.setParent(result))
            child = (Plot)it.next();

        return result;
    }

    private static final long serialVersionUID = 0x71e5cfef4d4e35c4L;
    private java.util.List subplots;
    private double gap;
    private transient Rectangle2D subplotAreas[];
}
