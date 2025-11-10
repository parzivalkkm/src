// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolarPlot.java

package org.jfree.chart.plot;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Point;
import java.awt.Stroke;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.TreeMap;
import org.jfree.chart.LegendItemCollection;
import org.jfree.chart.axis.Axis;
import org.jfree.chart.axis.AxisState;
import org.jfree.chart.axis.NumberTick;
import org.jfree.chart.axis.NumberTickUnit;
import org.jfree.chart.axis.TickUnit;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.event.RendererChangeEvent;
import org.jfree.chart.event.RendererChangeListener;
import org.jfree.chart.renderer.PolarItemRenderer;
import org.jfree.chart.util.ResourceBundleWrapper;
import org.jfree.data.Range;
import org.jfree.data.general.Dataset;
import org.jfree.data.general.DatasetChangeEvent;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.data.xy.XYDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.text.TextUtilities;
import org.jfree.ui.RectangleEdge;
import org.jfree.ui.RectangleInsets;
import org.jfree.ui.TextAnchor;
import org.jfree.util.ObjectList;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.plot:
//            Plot, PolarAxisLocation, ValueAxisPlot, Zoomable, 
//            PlotRenderingInfo, PlotOrientation, PlotState

public class PolarPlot extends Plot
    implements ValueAxisPlot, Zoomable, RendererChangeListener, Cloneable, Serializable
{

    public PolarPlot()
    {
        this(null, null, null);
    }

    public PolarPlot(XYDataset dataset, ValueAxis radiusAxis, PolarItemRenderer renderer)
    {
        angleLabelsVisible = true;
        angleLabelFont = new Font("SansSerif", 0, 12);
        angleLabelPaint = Color.black;
        cornerTextItems = new ArrayList();
        datasets = new ObjectList();
        datasets.set(0, dataset);
        if(dataset != null)
            dataset.addChangeListener(this);
        angleTickUnit = new NumberTickUnit(45D);
        axes = new ObjectList();
        datasetToAxesMap = new TreeMap();
        axes.set(0, radiusAxis);
        if(radiusAxis != null)
        {
            radiusAxis.setPlot(this);
            radiusAxis.addChangeListener(this);
        }
        axisLocations = new ObjectList();
        axisLocations.set(0, PolarAxisLocation.EAST_ABOVE);
        axisLocations.set(1, PolarAxisLocation.NORTH_LEFT);
        axisLocations.set(2, PolarAxisLocation.WEST_BELOW);
        axisLocations.set(3, PolarAxisLocation.SOUTH_RIGHT);
        axisLocations.set(4, PolarAxisLocation.EAST_BELOW);
        axisLocations.set(5, PolarAxisLocation.NORTH_RIGHT);
        axisLocations.set(6, PolarAxisLocation.WEST_ABOVE);
        axisLocations.set(7, PolarAxisLocation.SOUTH_LEFT);
        renderers = new ObjectList();
        renderers.set(0, renderer);
        if(renderer != null)
        {
            renderer.setPlot(this);
            renderer.addChangeListener(this);
        }
        angleOffset = -90D;
        counterClockwise = false;
        angleGridlinesVisible = true;
        angleGridlineStroke = DEFAULT_GRIDLINE_STROKE;
        angleGridlinePaint = DEFAULT_GRIDLINE_PAINT;
        radiusGridlinesVisible = true;
        radiusGridlineStroke = DEFAULT_GRIDLINE_STROKE;
        radiusGridlinePaint = DEFAULT_GRIDLINE_PAINT;
        margin = 20;
    }

    public String getPlotType()
    {
        return localizationResources.getString("Polar_Plot");
    }

    public ValueAxis getAxis()
    {
        return getAxis(0);
    }

    public ValueAxis getAxis(int index)
    {
        ValueAxis result = null;
        if(index < axes.size())
            result = (ValueAxis)axes.get(index);
        return result;
    }

    public void setAxis(ValueAxis axis)
    {
        setAxis(0, axis);
    }

    public void setAxis(int index, ValueAxis axis)
    {
        setAxis(index, axis, true);
    }

    public void setAxis(int index, ValueAxis axis, boolean notify)
    {
        ValueAxis existing = getAxis(index);
        if(existing != null)
            existing.removeChangeListener(this);
        if(axis != null)
            axis.setPlot(this);
        axes.set(index, axis);
        if(axis != null)
        {
            axis.configure();
            axis.addChangeListener(this);
        }
        if(notify)
            fireChangeEvent();
    }

    public PolarAxisLocation getAxisLocation()
    {
        return getAxisLocation(0);
    }

    public PolarAxisLocation getAxisLocation(int index)
    {
        PolarAxisLocation result = null;
        if(index < axisLocations.size())
            result = (PolarAxisLocation)axisLocations.get(index);
        return result;
    }

    public void setAxisLocation(PolarAxisLocation location)
    {
        setAxisLocation(0, location, true);
    }

    public void setAxisLocation(PolarAxisLocation location, boolean notify)
    {
        setAxisLocation(0, location, notify);
    }

    public void setAxisLocation(int index, PolarAxisLocation location)
    {
        setAxisLocation(index, location, true);
    }

    public void setAxisLocation(int index, PolarAxisLocation location, boolean notify)
    {
        if(location == null)
            throw new IllegalArgumentException("Null 'location' argument.");
        axisLocations.set(index, location);
        if(notify)
            fireChangeEvent();
    }

    public int getAxisCount()
    {
        return axes.size();
    }

    public XYDataset getDataset()
    {
        return getDataset(0);
    }

    public XYDataset getDataset(int index)
    {
        XYDataset result = null;
        if(index < datasets.size())
            result = (XYDataset)datasets.get(index);
        return result;
    }

    public void setDataset(XYDataset dataset)
    {
        setDataset(0, dataset);
    }

    public void setDataset(int index, XYDataset dataset)
    {
        XYDataset existing = getDataset(index);
        if(existing != null)
            existing.removeChangeListener(this);
        datasets.set(index, dataset);
        if(dataset != null)
            dataset.addChangeListener(this);
        DatasetChangeEvent event = new DatasetChangeEvent(this, dataset);
        datasetChanged(event);
    }

    public int getDatasetCount()
    {
        return datasets.size();
    }

    public int indexOf(XYDataset dataset)
    {
        int result = -1;
        int i = 0;
        do
        {
            if(i >= datasets.size())
                break;
            if(dataset == datasets.get(i))
            {
                result = i;
                break;
            }
            i++;
        } while(true);
        return result;
    }

    public PolarItemRenderer getRenderer()
    {
        return getRenderer(0);
    }

    public PolarItemRenderer getRenderer(int index)
    {
        PolarItemRenderer result = null;
        if(index < renderers.size())
            result = (PolarItemRenderer)renderers.get(index);
        return result;
    }

    public void setRenderer(PolarItemRenderer renderer)
    {
        setRenderer(0, renderer);
    }

    public void setRenderer(int index, PolarItemRenderer renderer)
    {
        setRenderer(index, renderer, true);
    }

    public void setRenderer(int index, PolarItemRenderer renderer, boolean notify)
    {
        PolarItemRenderer existing = getRenderer(index);
        if(existing != null)
            existing.removeChangeListener(this);
        renderers.set(index, renderer);
        if(renderer != null)
        {
            renderer.setPlot(this);
            renderer.addChangeListener(this);
        }
        if(notify)
            fireChangeEvent();
    }

    public TickUnit getAngleTickUnit()
    {
        return angleTickUnit;
    }

    public void setAngleTickUnit(TickUnit unit)
    {
        if(unit == null)
        {
            throw new IllegalArgumentException("Null 'unit' argument.");
        } else
        {
            angleTickUnit = unit;
            fireChangeEvent();
            return;
        }
    }

    public double getAngleOffset()
    {
        return angleOffset;
    }

    public void setAngleOffset(double offset)
    {
        angleOffset = offset;
        fireChangeEvent();
    }

    public boolean isCounterClockwise()
    {
        return counterClockwise;
    }

    public void setCounterClockwise(boolean counterClockwise)
    {
        this.counterClockwise = counterClockwise;
    }

    public boolean isAngleLabelsVisible()
    {
        return angleLabelsVisible;
    }

    public void setAngleLabelsVisible(boolean visible)
    {
        if(angleLabelsVisible != visible)
        {
            angleLabelsVisible = visible;
            fireChangeEvent();
        }
    }

    public Font getAngleLabelFont()
    {
        return angleLabelFont;
    }

    public void setAngleLabelFont(Font font)
    {
        if(font == null)
        {
            throw new IllegalArgumentException("Null 'font' argument.");
        } else
        {
            angleLabelFont = font;
            fireChangeEvent();
            return;
        }
    }

    public Paint getAngleLabelPaint()
    {
        return angleLabelPaint;
    }

    public void setAngleLabelPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            angleLabelPaint = paint;
            fireChangeEvent();
            return;
        }
    }

    public boolean isAngleGridlinesVisible()
    {
        return angleGridlinesVisible;
    }

    public void setAngleGridlinesVisible(boolean visible)
    {
        if(angleGridlinesVisible != visible)
        {
            angleGridlinesVisible = visible;
            fireChangeEvent();
        }
    }

    public Stroke getAngleGridlineStroke()
    {
        return angleGridlineStroke;
    }

    public void setAngleGridlineStroke(Stroke stroke)
    {
        angleGridlineStroke = stroke;
        fireChangeEvent();
    }

    public Paint getAngleGridlinePaint()
    {
        return angleGridlinePaint;
    }

    public void setAngleGridlinePaint(Paint paint)
    {
        angleGridlinePaint = paint;
        fireChangeEvent();
    }

    public boolean isRadiusGridlinesVisible()
    {
        return radiusGridlinesVisible;
    }

    public void setRadiusGridlinesVisible(boolean visible)
    {
        if(radiusGridlinesVisible != visible)
        {
            radiusGridlinesVisible = visible;
            fireChangeEvent();
        }
    }

    public Stroke getRadiusGridlineStroke()
    {
        return radiusGridlineStroke;
    }

    public void setRadiusGridlineStroke(Stroke stroke)
    {
        radiusGridlineStroke = stroke;
        fireChangeEvent();
    }

    public Paint getRadiusGridlinePaint()
    {
        return radiusGridlinePaint;
    }

    public void setRadiusGridlinePaint(Paint paint)
    {
        radiusGridlinePaint = paint;
        fireChangeEvent();
    }

    public int getMargin()
    {
        return margin;
    }

    public void setMargin(int margin)
    {
        this.margin = margin;
        fireChangeEvent();
    }

    public LegendItemCollection getFixedLegendItems()
    {
        return fixedLegendItems;
    }

    public void setFixedLegendItems(LegendItemCollection items)
    {
        fixedLegendItems = items;
        fireChangeEvent();
    }

    public void addCornerTextItem(String text)
    {
        if(text == null)
        {
            throw new IllegalArgumentException("Null 'text' argument.");
        } else
        {
            cornerTextItems.add(text);
            fireChangeEvent();
            return;
        }
    }

    public void removeCornerTextItem(String text)
    {
        boolean removed = cornerTextItems.remove(text);
        if(removed)
            fireChangeEvent();
    }

    public void clearCornerTextItems()
    {
        if(cornerTextItems.size() > 0)
        {
            cornerTextItems.clear();
            fireChangeEvent();
        }
    }

    protected java.util.List refreshAngleTicks()
    {
        java.util.List ticks = new ArrayList();
        for(double currentTickVal = 0.0D; currentTickVal < 360D; currentTickVal += angleTickUnit.getSize())
        {
            TextAnchor ta = calculateTextAnchor(currentTickVal);
            NumberTick tick = new NumberTick(new Double(currentTickVal), angleTickUnit.valueToString(currentTickVal), ta, TextAnchor.CENTER, 0.0D);
            ticks.add(tick);
        }

        return ticks;
    }

    protected TextAnchor calculateTextAnchor(double angleDegrees)
    {
        TextAnchor ta = TextAnchor.CENTER;
        double offset;
        for(offset = angleOffset; offset < 0.0D; offset += 360D);
        double normalizedAngle;
        for(normalizedAngle = ((double)(counterClockwise ? -1 : 1) * angleDegrees + offset) % 360D; counterClockwise && normalizedAngle < 0.0D; normalizedAngle += 360D);
        if(normalizedAngle == 0.0D)
            ta = TextAnchor.CENTER_LEFT;
        else
        if(normalizedAngle > 0.0D && normalizedAngle < 90D)
            ta = TextAnchor.TOP_LEFT;
        else
        if(normalizedAngle == 90D)
            ta = TextAnchor.TOP_CENTER;
        else
        if(normalizedAngle > 90D && normalizedAngle < 180D)
            ta = TextAnchor.TOP_RIGHT;
        else
        if(normalizedAngle == 180D)
            ta = TextAnchor.CENTER_RIGHT;
        else
        if(normalizedAngle > 180D && normalizedAngle < 270D)
            ta = TextAnchor.BOTTOM_RIGHT;
        else
        if(normalizedAngle == 270D)
            ta = TextAnchor.BOTTOM_CENTER;
        else
        if(normalizedAngle > 270D && normalizedAngle < 360D)
            ta = TextAnchor.BOTTOM_LEFT;
        return ta;
    }

    public void mapDatasetToAxis(int index, int axisIndex)
    {
        java.util.List axisIndices = new ArrayList(1);
        axisIndices.add(new Integer(axisIndex));
        mapDatasetToAxes(index, axisIndices);
    }

    public void mapDatasetToAxes(int index, java.util.List axisIndices)
    {
        if(index < 0)
        {
            throw new IllegalArgumentException("Requires 'index' >= 0.");
        } else
        {
            checkAxisIndices(axisIndices);
            Integer key = new Integer(index);
            datasetToAxesMap.put(key, new ArrayList(axisIndices));
            datasetChanged(new DatasetChangeEvent(this, getDataset(index)));
            return;
        }
    }

    private void checkAxisIndices(java.util.List indices)
    {
        if(indices == null)
            return;
        int count = indices.size();
        if(count == 0)
            throw new IllegalArgumentException("Empty list not permitted.");
        HashSet set = new HashSet();
        for(int i = 0; i < count; i++)
        {
            Object item = indices.get(i);
            if(!(item instanceof Integer))
                throw new IllegalArgumentException("Indices must be Integer instances.");
            if(set.contains(item))
                throw new IllegalArgumentException("Indices must be unique.");
            set.add(item);
        }

    }

    public ValueAxis getAxisForDataset(int index)
    {
        ValueAxis valueAxis = null;
        java.util.List axisIndices = (java.util.List)datasetToAxesMap.get(new Integer(index));
        if(axisIndices != null)
        {
            Integer axisIndex = (Integer)axisIndices.get(0);
            valueAxis = getAxis(axisIndex.intValue());
        } else
        {
            valueAxis = getAxis(0);
        }
        return valueAxis;
    }

    public int getAxisIndex(ValueAxis axis)
    {
        int result = axes.indexOf(axis);
        if(result < 0)
        {
            Plot parent = getParent();
            if(parent instanceof PolarPlot)
            {
                PolarPlot p = (PolarPlot)parent;
                result = p.getAxisIndex(axis);
            }
        }
        return result;
    }

    public int getIndexOf(PolarItemRenderer renderer)
    {
        return renderers.indexOf(renderer);
    }

    public void draw(Graphics2D g2, Rectangle2D area, Point2D anchor, PlotState parentState, PlotRenderingInfo info)
    {
        boolean b1 = area.getWidth() <= 10D;
        boolean b2 = area.getHeight() <= 10D;
        if(b1 || b2)
            return;
        if(info != null)
            info.setPlotArea(area);
        RectangleInsets insets = getInsets();
        insets.trim(area);
        Rectangle2D dataArea = area;
        if(info != null)
            info.setDataArea(dataArea);
        drawBackground(g2, dataArea);
        int axisCount = axes.size();
        AxisState state = null;
        for(int i = 0; i < axisCount; i++)
        {
            ValueAxis axis = getAxis(i);
            if(axis == null)
                continue;
            PolarAxisLocation location = (PolarAxisLocation)axisLocations.get(i);
            AxisState s = drawAxis(axis, location, g2, dataArea);
            if(i == 0)
                state = s;
        }

        java.awt.Shape originalClip = g2.getClip();
        java.awt.Composite originalComposite = g2.getComposite();
        g2.clip(dataArea);
        g2.setComposite(AlphaComposite.getInstance(3, getForegroundAlpha()));
        angleTicks = refreshAngleTicks();
        drawGridlines(g2, dataArea, angleTicks, state.getTicks());
        render(g2, dataArea, info);
        g2.setClip(originalClip);
        g2.setComposite(originalComposite);
        drawOutline(g2, dataArea);
        drawCornerTextItems(g2, dataArea);
    }

    protected void drawCornerTextItems(Graphics2D g2, Rectangle2D area)
    {
        if(cornerTextItems.isEmpty())
            return;
        g2.setColor(Color.black);
        double width = 0.0D;
        double height = 0.0D;
        for(Iterator it = cornerTextItems.iterator(); it.hasNext();)
        {
            String msg = (String)it.next();
            java.awt.FontMetrics fm = g2.getFontMetrics();
            Rectangle2D bounds = TextUtilities.getTextBounds(msg, g2, fm);
            width = Math.max(width, bounds.getWidth());
            height += bounds.getHeight();
        }

        double xadj = 14D;
        double yadj = 7D;
        width += xadj;
        height += yadj;
        double x = area.getMaxX() - width;
        double y = area.getMaxY() - height;
        g2.drawRect((int)x, (int)y, (int)width, (int)height);
        x += 7D;
        String msg;
        for(Iterator it = cornerTextItems.iterator(); it.hasNext(); g2.drawString(msg, (int)x, (int)y))
        {
            msg = (String)it.next();
            Rectangle2D bounds = TextUtilities.getTextBounds(msg, g2, g2.getFontMetrics());
            y += bounds.getHeight();
        }

    }

    protected AxisState drawAxis(ValueAxis axis, PolarAxisLocation location, Graphics2D g2, Rectangle2D plotArea)
    {
        double centerX = plotArea.getCenterX();
        double centerY = plotArea.getCenterY();
        double r = Math.min(plotArea.getWidth() / 2D, plotArea.getHeight() / 2D) - (double)margin;
        double x = centerX - r;
        double y = centerY - r;
        Rectangle2D dataArea = null;
        AxisState result = null;
        if(location == PolarAxisLocation.NORTH_RIGHT)
        {
            dataArea = new java.awt.geom.Rectangle2D.Double(x, y, r, r);
            result = axis.draw(g2, centerX, plotArea, dataArea, RectangleEdge.RIGHT, null);
        } else
        if(location == PolarAxisLocation.NORTH_LEFT)
        {
            dataArea = new java.awt.geom.Rectangle2D.Double(centerX, y, r, r);
            result = axis.draw(g2, centerX, plotArea, dataArea, RectangleEdge.LEFT, null);
        } else
        if(location == PolarAxisLocation.SOUTH_LEFT)
        {
            dataArea = new java.awt.geom.Rectangle2D.Double(centerX, centerY, r, r);
            result = axis.draw(g2, centerX, plotArea, dataArea, RectangleEdge.LEFT, null);
        } else
        if(location == PolarAxisLocation.SOUTH_RIGHT)
        {
            dataArea = new java.awt.geom.Rectangle2D.Double(x, centerY, r, r);
            result = axis.draw(g2, centerX, plotArea, dataArea, RectangleEdge.RIGHT, null);
        } else
        if(location == PolarAxisLocation.EAST_ABOVE)
        {
            dataArea = new java.awt.geom.Rectangle2D.Double(centerX, centerY, r, r);
            result = axis.draw(g2, centerY, plotArea, dataArea, RectangleEdge.TOP, null);
        } else
        if(location == PolarAxisLocation.EAST_BELOW)
        {
            dataArea = new java.awt.geom.Rectangle2D.Double(centerX, y, r, r);
            result = axis.draw(g2, centerY, plotArea, dataArea, RectangleEdge.BOTTOM, null);
        } else
        if(location == PolarAxisLocation.WEST_ABOVE)
        {
            dataArea = new java.awt.geom.Rectangle2D.Double(x, centerY, r, r);
            result = axis.draw(g2, centerY, plotArea, dataArea, RectangleEdge.TOP, null);
        } else
        if(location == PolarAxisLocation.WEST_BELOW)
        {
            dataArea = new java.awt.geom.Rectangle2D.Double(x, y, r, r);
            result = axis.draw(g2, centerY, plotArea, dataArea, RectangleEdge.BOTTOM, null);
        }
        return result;
    }

    protected void render(Graphics2D g2, Rectangle2D dataArea, PlotRenderingInfo info)
    {
        boolean hasData = false;
        int datasetCount = datasets.size();
        for(int i = datasetCount - 1; i >= 0; i--)
        {
            XYDataset dataset = getDataset(i);
            if(dataset == null)
                continue;
            PolarItemRenderer renderer = getRenderer(i);
            if(renderer == null || DatasetUtilities.isEmptyOrNull(dataset))
                continue;
            hasData = true;
            int seriesCount = dataset.getSeriesCount();
            for(int series = 0; series < seriesCount; series++)
                renderer.drawSeries(g2, dataArea, info, this, dataset, series);

        }

        if(!hasData)
            drawNoDataMessage(g2, dataArea);
    }

    protected void drawGridlines(Graphics2D g2, Rectangle2D dataArea, java.util.List angularTicks, java.util.List radialTicks)
    {
        PolarItemRenderer renderer = getRenderer();
        if(renderer == null)
            return;
        if(isAngleGridlinesVisible())
        {
            Stroke gridStroke = getAngleGridlineStroke();
            Paint gridPaint = getAngleGridlinePaint();
            if(gridStroke != null && gridPaint != null)
                renderer.drawAngularGridLines(g2, this, angularTicks, dataArea);
        }
        if(isRadiusGridlinesVisible())
        {
            Stroke gridStroke = getRadiusGridlineStroke();
            Paint gridPaint = getRadiusGridlinePaint();
            if(gridStroke != null && gridPaint != null)
                renderer.drawRadialGridLines(g2, this, getAxis(), radialTicks, dataArea);
        }
    }

    public void zoom(double percent)
    {
        for(int axisIdx = 0; axisIdx < getAxisCount(); axisIdx++)
        {
            ValueAxis axis = getAxis(axisIdx);
            if(axis == null)
                continue;
            if(percent > 0.0D)
            {
                double radius = axis.getUpperBound();
                double scaledRadius = radius * percent;
                axis.setUpperBound(scaledRadius);
                axis.setAutoRange(false);
            } else
            {
                axis.setAutoRange(true);
            }
        }

    }

    private java.util.List getDatasetsMappedToAxis(Integer axisIndex)
    {
        if(axisIndex == null)
            throw new IllegalArgumentException("Null 'axisIndex' argument.");
        java.util.List result = new ArrayList();
        for(int i = 0; i < datasets.size(); i++)
        {
            java.util.List mappedAxes = (java.util.List)datasetToAxesMap.get(new Integer(i));
            if(mappedAxes == null)
            {
                if(axisIndex.equals(ZERO))
                    result.add(datasets.get(i));
                continue;
            }
            if(mappedAxes.contains(axisIndex))
                result.add(datasets.get(i));
        }

        return result;
    }

    public Range getDataRange(ValueAxis axis)
    {
        Range result = null;
        int axisIdx = getAxisIndex(axis);
        java.util.List mappedDatasets = new ArrayList();
        if(axisIdx >= 0)
            mappedDatasets = getDatasetsMappedToAxis(new Integer(axisIdx));
        Iterator iterator = mappedDatasets.iterator();
        int datasetIdx = -1;
        do
        {
            if(!iterator.hasNext())
                break;
            datasetIdx++;
            XYDataset d = (XYDataset)iterator.next();
            if(d != null)
                result = Range.combine(result, DatasetUtilities.findRangeBounds(d));
        } while(true);
        return result;
    }

    public void datasetChanged(DatasetChangeEvent event)
    {
        for(int i = 0; i < axes.size(); i++)
        {
            ValueAxis axis = (ValueAxis)axes.get(i);
            if(axis != null)
                axis.configure();
        }

        if(getParent() != null)
            getParent().datasetChanged(event);
        else
            super.datasetChanged(event);
    }

    public void rendererChanged(RendererChangeEvent event)
    {
        fireChangeEvent();
    }

    public LegendItemCollection getLegendItems()
    {
        if(fixedLegendItems != null)
            return fixedLegendItems;
        LegendItemCollection result = new LegendItemCollection();
        int count = datasets.size();
        for(int datasetIndex = 0; datasetIndex < count; datasetIndex++)
        {
            XYDataset dataset = getDataset(datasetIndex);
            PolarItemRenderer renderer = getRenderer(datasetIndex);
            if(dataset == null || renderer == null)
                continue;
            int seriesCount = dataset.getSeriesCount();
            for(int i = 0; i < seriesCount; i++)
            {
                org.jfree.chart.LegendItem item = renderer.getLegendItem(i);
                result.add(item);
            }

        }

        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof PolarPlot))
            return false;
        PolarPlot that = (PolarPlot)obj;
        if(!axes.equals(that.axes))
            return false;
        if(!axisLocations.equals(that.axisLocations))
            return false;
        if(!renderers.equals(that.renderers))
            return false;
        if(!angleTickUnit.equals(that.angleTickUnit))
            return false;
        if(angleGridlinesVisible != that.angleGridlinesVisible)
            return false;
        if(angleOffset != that.angleOffset)
            return false;
        if(counterClockwise != that.counterClockwise)
            return false;
        if(angleLabelsVisible != that.angleLabelsVisible)
            return false;
        if(!angleLabelFont.equals(that.angleLabelFont))
            return false;
        if(!PaintUtilities.equal(angleLabelPaint, that.angleLabelPaint))
            return false;
        if(!ObjectUtilities.equal(angleGridlineStroke, that.angleGridlineStroke))
            return false;
        if(!PaintUtilities.equal(angleGridlinePaint, that.angleGridlinePaint))
            return false;
        if(radiusGridlinesVisible != that.radiusGridlinesVisible)
            return false;
        if(!ObjectUtilities.equal(radiusGridlineStroke, that.radiusGridlineStroke))
            return false;
        if(!PaintUtilities.equal(radiusGridlinePaint, that.radiusGridlinePaint))
            return false;
        if(!cornerTextItems.equals(that.cornerTextItems))
            return false;
        if(margin != that.margin)
            return false;
        if(!ObjectUtilities.equal(fixedLegendItems, that.fixedLegendItems))
            return false;
        else
            return super.equals(obj);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        PolarPlot clone = (PolarPlot)super.clone();
        clone.axes = (ObjectList)ObjectUtilities.clone(axes);
        for(int i = 0; i < axes.size(); i++)
        {
            ValueAxis axis = (ValueAxis)axes.get(i);
            if(axis != null)
            {
                ValueAxis clonedAxis = (ValueAxis)axis.clone();
                clone.axes.set(i, clonedAxis);
                clonedAxis.setPlot(clone);
                clonedAxis.addChangeListener(clone);
            }
        }

        clone.datasets = (ObjectList)ObjectUtilities.clone(datasets);
        for(int i = 0; i < clone.datasets.size(); i++)
        {
            XYDataset d = getDataset(i);
            if(d != null)
                d.addChangeListener(clone);
        }

        clone.renderers = (ObjectList)ObjectUtilities.clone(renderers);
        for(int i = 0; i < renderers.size(); i++)
        {
            PolarItemRenderer renderer2 = (PolarItemRenderer)renderers.get(i);
            if(renderer2 instanceof PublicCloneable)
            {
                PublicCloneable pc = (PublicCloneable)renderer2;
                PolarItemRenderer rc = (PolarItemRenderer)pc.clone();
                clone.renderers.set(i, rc);
                rc.setPlot(clone);
                rc.addChangeListener(clone);
            }
        }

        clone.cornerTextItems = new ArrayList(cornerTextItems);
        return clone;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writeStroke(angleGridlineStroke, stream);
        SerialUtilities.writePaint(angleGridlinePaint, stream);
        SerialUtilities.writeStroke(radiusGridlineStroke, stream);
        SerialUtilities.writePaint(radiusGridlinePaint, stream);
        SerialUtilities.writePaint(angleLabelPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        angleGridlineStroke = SerialUtilities.readStroke(stream);
        angleGridlinePaint = SerialUtilities.readPaint(stream);
        radiusGridlineStroke = SerialUtilities.readStroke(stream);
        radiusGridlinePaint = SerialUtilities.readPaint(stream);
        angleLabelPaint = SerialUtilities.readPaint(stream);
        int rangeAxisCount = axes.size();
        for(int i = 0; i < rangeAxisCount; i++)
        {
            Axis axis = (Axis)axes.get(i);
            if(axis != null)
            {
                axis.setPlot(this);
                axis.addChangeListener(this);
            }
        }

        int datasetCount = datasets.size();
        for(int i = 0; i < datasetCount; i++)
        {
            Dataset dataset = (Dataset)datasets.get(i);
            if(dataset != null)
                dataset.addChangeListener(this);
        }

        int rendererCount = renderers.size();
        for(int i = 0; i < rendererCount; i++)
        {
            PolarItemRenderer renderer = (PolarItemRenderer)renderers.get(i);
            if(renderer != null)
                renderer.addChangeListener(this);
        }

    }

    public void zoomDomainAxes(double d, PlotRenderingInfo plotrenderinginfo, Point2D point2d)
    {
    }

    public void zoomDomainAxes(double d, PlotRenderingInfo plotrenderinginfo, Point2D point2d, boolean flag)
    {
    }

    public void zoomDomainAxes(double d, double d1, PlotRenderingInfo plotrenderinginfo, Point2D point2d)
    {
    }

    public void zoomRangeAxes(double factor, PlotRenderingInfo state, Point2D source)
    {
        zoom(factor);
    }

    public void zoomRangeAxes(double factor, PlotRenderingInfo info, Point2D source, boolean useAnchor)
    {
        double sourceX = source.getX();
        for(int axisIdx = 0; axisIdx < getAxisCount(); axisIdx++)
        {
            ValueAxis axis = getAxis(axisIdx);
            if(axis == null)
                continue;
            if(useAnchor)
            {
                double anchorX = axis.java2DToValue(sourceX, info.getDataArea(), RectangleEdge.BOTTOM);
                axis.resizeRange(factor, anchorX);
            } else
            {
                axis.resizeRange(factor);
            }
        }

    }

    public void zoomRangeAxes(double lowerPercent, double upperPercent, PlotRenderingInfo state, Point2D source)
    {
        zoom((upperPercent + lowerPercent) / 2D);
    }

    public boolean isDomainZoomable()
    {
        return false;
    }

    public boolean isRangeZoomable()
    {
        return true;
    }

    public PlotOrientation getOrientation()
    {
        return PlotOrientation.HORIZONTAL;
    }

    public Point translateToJava2D(double angleDegrees, double radius, ValueAxis axis, Rectangle2D dataArea)
    {
        if(counterClockwise)
            angleDegrees = -angleDegrees;
        double radians = Math.toRadians(angleDegrees + angleOffset);
        double minx = dataArea.getMinX() + (double)margin;
        double maxx = dataArea.getMaxX() - (double)margin;
        double miny = dataArea.getMinY() + (double)margin;
        double maxy = dataArea.getMaxY() - (double)margin;
        double halfWidth = (maxx - minx) / 2D;
        double halfHeight = (maxy - miny) / 2D;
        double midX = minx + halfWidth;
        double midY = miny + halfHeight;
        double l = Math.min(halfWidth, halfHeight);
        Rectangle2D quadrant = new java.awt.geom.Rectangle2D.Double(midX, midY, l, l);
        double axisMin = axis.getLowerBound();
        double adjustedRadius = Math.max(radius, axisMin);
        double length = axis.valueToJava2D(adjustedRadius, quadrant, RectangleEdge.BOTTOM) - midX;
        float x = (float)(midX + Math.cos(radians) * length);
        float y = (float)(midY + Math.sin(radians) * length);
        int ix = Math.round(x);
        int iy = Math.round(y);
        Point p = new Point(ix, iy);
        return p;
    }

    /**
     * @deprecated Method translateValueThetaRadiusToJava2D is deprecated
     */

    public Point translateValueThetaRadiusToJava2D(double angleDegrees, double radius, Rectangle2D dataArea)
    {
        return translateToJava2D(angleDegrees, radius, getAxis(), dataArea);
    }

    /**
     * @deprecated Method getMaxRadius is deprecated
     */

    public double getMaxRadius()
    {
        return getAxis().getUpperBound();
    }

    /**
     * @deprecated Method getSeriesCount is deprecated
     */

    public int getSeriesCount()
    {
        int result = 0;
        XYDataset dataset = getDataset(0);
        if(dataset != null)
            result = dataset.getSeriesCount();
        return result;
    }

    /**
     * @deprecated Method drawAxis is deprecated
     */

    protected AxisState drawAxis(Graphics2D g2, Rectangle2D plotArea, Rectangle2D dataArea)
    {
        return getAxis().draw(g2, dataArea.getMinY(), plotArea, dataArea, RectangleEdge.TOP, null);
    }

    private static final long serialVersionUID = 0x34a85b6772b9c645L;
    private static final int DEFAULT_MARGIN = 20;
    private static final double ANNOTATION_MARGIN = 7D;
    public static final double DEFAULT_ANGLE_TICK_UNIT_SIZE = 45D;
    public static final double DEFAULT_ANGLE_OFFSET = -90D;
    public static final Stroke DEFAULT_GRIDLINE_STROKE = new BasicStroke(0.5F, 0, 2, 0.0F, new float[] {
        2.0F, 2.0F
    }, 0.0F);
    public static final Paint DEFAULT_GRIDLINE_PAINT;
    protected static ResourceBundle localizationResources = ResourceBundleWrapper.getBundle("org.jfree.chart.plot.LocalizationBundle");
    private java.util.List angleTicks;
    private ObjectList axes;
    private ObjectList axisLocations;
    private ObjectList datasets;
    private ObjectList renderers;
    private TickUnit angleTickUnit;
    private double angleOffset;
    private boolean counterClockwise;
    private boolean angleLabelsVisible;
    private Font angleLabelFont;
    private transient Paint angleLabelPaint;
    private boolean angleGridlinesVisible;
    private transient Stroke angleGridlineStroke;
    private transient Paint angleGridlinePaint;
    private boolean radiusGridlinesVisible;
    private transient Stroke radiusGridlineStroke;
    private transient Paint radiusGridlinePaint;
    private java.util.List cornerTextItems;
    private int margin;
    private LegendItemCollection fixedLegendItems;
    private Map datasetToAxesMap;

    static 
    {
        DEFAULT_GRIDLINE_PAINT = Color.gray;
    }
}
