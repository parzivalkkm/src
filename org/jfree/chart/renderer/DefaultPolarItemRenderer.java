// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultPolarItemRenderer.java

package org.jfree.chart.renderer;

import java.awt.AlphaComposite;
import java.awt.Composite;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.awt.geom.PathIterator;
import java.awt.geom.Rectangle2D;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import org.jfree.chart.ChartRenderingInfo;
import org.jfree.chart.LegendItem;
import org.jfree.chart.axis.NumberTick;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.entity.EntityCollection;
import org.jfree.chart.entity.XYItemEntity;
import org.jfree.chart.labels.XYSeriesLabelGenerator;
import org.jfree.chart.labels.XYToolTipGenerator;
import org.jfree.chart.plot.DrawingSupplier;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.PlotRenderingInfo;
import org.jfree.chart.plot.PolarPlot;
import org.jfree.chart.renderer.xy.AbstractXYItemRenderer;
import org.jfree.chart.urls.XYURLGenerator;
import org.jfree.data.xy.XYDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.text.TextUtilities;
import org.jfree.util.BooleanList;
import org.jfree.util.BooleanUtilities;
import org.jfree.util.ObjectList;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PublicCloneable;
import org.jfree.util.ShapeUtilities;

// Referenced classes of package org.jfree.chart.renderer:
//            AbstractRenderer, PolarItemRenderer

public class DefaultPolarItemRenderer extends AbstractRenderer
    implements PolarItemRenderer
{

    public DefaultPolarItemRenderer()
    {
        seriesFilled = new BooleanList();
        drawOutlineWhenFilled = true;
        fillComposite = AlphaComposite.getInstance(3, 0.3F);
        useFillPaint = false;
        legendLine = new java.awt.geom.Line2D.Double(-7D, 0.0D, 7D, 0.0D);
        shapesVisible = true;
        connectFirstAndLastPoint = true;
        toolTipGeneratorList = new ObjectList();
        urlGenerator = null;
        legendItemToolTipGenerator = null;
        legendItemURLGenerator = null;
    }

    public void setPlot(PolarPlot plot)
    {
        this.plot = plot;
    }

    public PolarPlot getPlot()
    {
        return plot;
    }

    public boolean getDrawOutlineWhenFilled()
    {
        return drawOutlineWhenFilled;
    }

    public void setDrawOutlineWhenFilled(boolean drawOutlineWhenFilled)
    {
        this.drawOutlineWhenFilled = drawOutlineWhenFilled;
        fireChangeEvent();
    }

    public Composite getFillComposite()
    {
        return fillComposite;
    }

    public void setFillComposite(Composite composite)
    {
        if(composite == null)
        {
            throw new IllegalArgumentException("Null 'composite' argument.");
        } else
        {
            fillComposite = composite;
            fireChangeEvent();
            return;
        }
    }

    public boolean getShapesVisible()
    {
        return shapesVisible;
    }

    public void setShapesVisible(boolean visible)
    {
        shapesVisible = visible;
        fireChangeEvent();
    }

    public boolean getConnectFirstAndLastPoint()
    {
        return connectFirstAndLastPoint;
    }

    public void setConnectFirstAndLastPoint(boolean connect)
    {
        connectFirstAndLastPoint = connect;
        fireChangeEvent();
    }

    public DrawingSupplier getDrawingSupplier()
    {
        DrawingSupplier result = null;
        PolarPlot p = getPlot();
        if(p != null)
            result = p.getDrawingSupplier();
        return result;
    }

    public boolean isSeriesFilled(int series)
    {
        boolean result = false;
        Boolean b = seriesFilled.getBoolean(series);
        if(b != null)
            result = b.booleanValue();
        return result;
    }

    public void setSeriesFilled(int series, boolean filled)
    {
        seriesFilled.setBoolean(series, BooleanUtilities.valueOf(filled));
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

    public Shape getLegendLine()
    {
        return legendLine;
    }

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

    protected void addEntity(EntityCollection entities, Shape area, XYDataset dataset, int series, int item, double entityX, 
            double entityY)
    {
        if(!getItemCreateEntity(series, item))
            return;
        Shape hotspot = area;
        if(hotspot == null)
        {
            double r = getDefaultEntityRadius();
            double w = r * 2D;
            if(getPlot().getOrientation() == PlotOrientation.VERTICAL)
                hotspot = new java.awt.geom.Ellipse2D.Double(entityX - r, entityY - r, w, w);
            else
                hotspot = new java.awt.geom.Ellipse2D.Double(entityY - r, entityX - r, w, w);
        }
        String tip = null;
        XYToolTipGenerator generator = getToolTipGenerator(series, item);
        if(generator != null)
            tip = generator.generateToolTip(dataset, series, item);
        String url = null;
        if(getURLGenerator() != null)
            url = getURLGenerator().generateURL(dataset, series, item);
        XYItemEntity entity = new XYItemEntity(hotspot, dataset, series, item, tip, url);
        entities.add(entity);
    }

    public void drawSeries(Graphics2D g2, Rectangle2D dataArea, PlotRenderingInfo info, PolarPlot plot, XYDataset dataset, int seriesIndex)
    {
        GeneralPath poly = null;
        ValueAxis axis = plot.getAxisForDataset(plot.indexOf(dataset));
        int numPoints = dataset.getItemCount(seriesIndex);
        for(int i = 0; i < numPoints; i++)
        {
            double theta = dataset.getXValue(seriesIndex, i);
            double radius = dataset.getYValue(seriesIndex, i);
            Point p = plot.translateToJava2D(theta, radius, axis, dataArea);
            if(poly == null)
            {
                poly = new GeneralPath();
                poly.moveTo(p.x, p.y);
            } else
            {
                poly.lineTo(p.x, p.y);
            }
        }

        if(getConnectFirstAndLastPoint())
            poly.closePath();
        g2.setPaint(lookupSeriesPaint(seriesIndex));
        g2.setStroke(lookupSeriesStroke(seriesIndex));
        if(isSeriesFilled(seriesIndex))
        {
            Composite savedComposite = g2.getComposite();
            g2.setComposite(fillComposite);
            g2.fill(poly);
            g2.setComposite(savedComposite);
            if(drawOutlineWhenFilled)
            {
                g2.setPaint(lookupSeriesOutlinePaint(seriesIndex));
                g2.draw(poly);
            }
        } else
        {
            g2.draw(poly);
        }
        if(shapesVisible)
        {
            EntityCollection entities = null;
            if(info != null)
                entities = info.getOwner().getEntityCollection();
            PathIterator pi = poly.getPathIterator(null);
            int i = 0;
            do
            {
                if(pi.isDone())
                    break;
                float coords[] = new float[6];
                int segType = pi.currentSegment(coords);
                pi.next();
                if(segType == 1 || segType == 0)
                {
                    int x = Math.round(coords[0]);
                    int y = Math.round(coords[1]);
                    Shape shape = ShapeUtilities.createTranslatedShape(getItemShape(seriesIndex, i++), x, y);
                    java.awt.Paint paint;
                    if(useFillPaint)
                        paint = lookupSeriesFillPaint(seriesIndex);
                    else
                        paint = lookupSeriesPaint(seriesIndex);
                    g2.setPaint(paint);
                    g2.fill(shape);
                    if(isSeriesFilled(seriesIndex) && drawOutlineWhenFilled)
                    {
                        g2.setPaint(lookupSeriesOutlinePaint(seriesIndex));
                        g2.setStroke(lookupSeriesOutlineStroke(seriesIndex));
                        g2.draw(shape);
                    }
                    if(entities != null && AbstractXYItemRenderer.isPointInRect(dataArea, x, y))
                        addEntity(entities, shape, dataset, seriesIndex, i - 1, x, y);
                }
            } while(true);
        }
    }

    public void drawAngularGridLines(Graphics2D g2, PolarPlot plot, java.util.List ticks, Rectangle2D dataArea)
    {
        g2.setFont(plot.getAngleLabelFont());
        g2.setStroke(plot.getAngleGridlineStroke());
        g2.setPaint(plot.getAngleGridlinePaint());
        double axisMin = plot.getAxis().getLowerBound();
        double maxRadius = plot.getAxis().getUpperBound();
        Point center = plot.translateValueThetaRadiusToJava2D(axisMin, axisMin, dataArea);
        Iterator iterator = ticks.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            NumberTick tick = (NumberTick)iterator.next();
            double tickVal = tick.getNumber().doubleValue();
            Point p = plot.translateValueThetaRadiusToJava2D(tickVal, maxRadius, dataArea);
            g2.setPaint(plot.getAngleGridlinePaint());
            g2.drawLine(center.x, center.y, p.x, p.y);
            if(plot.isAngleLabelsVisible())
            {
                int x = p.x;
                int y = p.y;
                g2.setPaint(plot.getAngleLabelPaint());
                TextUtilities.drawAlignedString(tick.getText(), g2, x, y, tick.getTextAnchor());
            }
        } while(true);
    }

    public void drawRadialGridLines(Graphics2D g2, PolarPlot plot, ValueAxis radialAxis, java.util.List ticks, Rectangle2D dataArea)
    {
        g2.setFont(radialAxis.getTickLabelFont());
        g2.setPaint(plot.getRadiusGridlinePaint());
        g2.setStroke(plot.getRadiusGridlineStroke());
        double axisMin = radialAxis.getLowerBound();
        Point center = plot.translateValueThetaRadiusToJava2D(axisMin, axisMin, dataArea);
        Ellipse2D ring;
        for(Iterator iterator = ticks.iterator(); iterator.hasNext(); g2.draw(ring))
        {
            NumberTick tick = (NumberTick)iterator.next();
            double angleDegrees = plot.isCounterClockwise() ? plot.getAngleOffset() : -plot.getAngleOffset();
            Point p = plot.translateValueThetaRadiusToJava2D(angleDegrees, tick.getNumber().doubleValue(), dataArea);
            int r = p.x - center.x;
            int upperLeftX = center.x - r;
            int upperLeftY = center.y - r;
            int d = 2 * r;
            ring = new java.awt.geom.Ellipse2D.Double(upperLeftX, upperLeftY, d, d);
            g2.setPaint(plot.getRadiusGridlinePaint());
        }

    }

    public LegendItem getLegendItem(int series)
    {
        LegendItem result = null;
        PolarPlot plot = getPlot();
        if(plot == null)
            return null;
        XYDataset dataset = plot.getDataset(plot.getIndexOf(this));
        if(dataset == null)
            return null;
        String toolTipText = null;
        if(getLegendItemToolTipGenerator() != null)
            toolTipText = getLegendItemToolTipGenerator().generateLabel(dataset, series);
        String urlText = null;
        if(getLegendItemURLGenerator() != null)
            urlText = getLegendItemURLGenerator().generateLabel(dataset, series);
        String label = dataset.getSeriesKey(series).toString();
        String description = label;
        Shape shape = lookupSeriesShape(series);
        java.awt.Paint paint;
        if(useFillPaint)
            paint = lookupSeriesFillPaint(series);
        else
            paint = lookupSeriesPaint(series);
        java.awt.Stroke stroke = lookupSeriesStroke(series);
        java.awt.Paint outlinePaint = lookupSeriesOutlinePaint(series);
        java.awt.Stroke outlineStroke = lookupSeriesOutlineStroke(series);
        boolean shapeOutlined = isSeriesFilled(series) && drawOutlineWhenFilled;
        result = new LegendItem(label, description, toolTipText, urlText, getShapesVisible(), shape, true, paint, shapeOutlined, outlinePaint, outlineStroke, true, legendLine, stroke, paint);
        result.setToolTipText(toolTipText);
        result.setURLText(urlText);
        result.setDataset(dataset);
        return result;
    }

    public XYToolTipGenerator getToolTipGenerator(int series, int item)
    {
        XYToolTipGenerator generator = (XYToolTipGenerator)toolTipGeneratorList.get(series);
        if(generator == null)
            generator = baseToolTipGenerator;
        return generator;
    }

    public XYToolTipGenerator getSeriesToolTipGenerator(int series)
    {
        return (XYToolTipGenerator)toolTipGeneratorList.get(series);
    }

    public void setSeriesToolTipGenerator(int series, XYToolTipGenerator generator)
    {
        toolTipGeneratorList.set(series, generator);
        fireChangeEvent();
    }

    public XYToolTipGenerator getBaseToolTipGenerator()
    {
        return baseToolTipGenerator;
    }

    public void setBaseToolTipGenerator(XYToolTipGenerator generator)
    {
        baseToolTipGenerator = generator;
        fireChangeEvent();
    }

    public XYURLGenerator getURLGenerator()
    {
        return urlGenerator;
    }

    public void setURLGenerator(XYURLGenerator urlGenerator)
    {
        this.urlGenerator = urlGenerator;
        fireChangeEvent();
    }

    public XYSeriesLabelGenerator getLegendItemToolTipGenerator()
    {
        return legendItemToolTipGenerator;
    }

    public void setLegendItemToolTipGenerator(XYSeriesLabelGenerator generator)
    {
        legendItemToolTipGenerator = generator;
        fireChangeEvent();
    }

    public XYSeriesLabelGenerator getLegendItemURLGenerator()
    {
        return legendItemURLGenerator;
    }

    public void setLegendItemURLGenerator(XYSeriesLabelGenerator generator)
    {
        legendItemURLGenerator = generator;
        fireChangeEvent();
    }

    public boolean equals(Object obj)
    {
        if(obj == null)
            return false;
        if(!(obj instanceof DefaultPolarItemRenderer))
            return false;
        DefaultPolarItemRenderer that = (DefaultPolarItemRenderer)obj;
        if(!seriesFilled.equals(that.seriesFilled))
            return false;
        if(drawOutlineWhenFilled != that.drawOutlineWhenFilled)
            return false;
        if(!ObjectUtilities.equal(fillComposite, that.fillComposite))
            return false;
        if(useFillPaint != that.useFillPaint)
            return false;
        if(!ShapeUtilities.equal(legendLine, that.legendLine))
            return false;
        if(shapesVisible != that.shapesVisible)
            return false;
        if(connectFirstAndLastPoint != that.connectFirstAndLastPoint)
            return false;
        if(!toolTipGeneratorList.equals(that.toolTipGeneratorList))
            return false;
        if(!ObjectUtilities.equal(baseToolTipGenerator, that.baseToolTipGenerator))
            return false;
        if(!ObjectUtilities.equal(urlGenerator, that.urlGenerator))
            return false;
        if(!ObjectUtilities.equal(legendItemToolTipGenerator, that.legendItemToolTipGenerator))
            return false;
        if(!ObjectUtilities.equal(legendItemURLGenerator, that.legendItemURLGenerator))
            return false;
        else
            return super.equals(obj);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        DefaultPolarItemRenderer clone = (DefaultPolarItemRenderer)super.clone();
        if(legendLine != null)
            clone.legendLine = ShapeUtilities.clone(legendLine);
        clone.seriesFilled = (BooleanList)seriesFilled.clone();
        clone.toolTipGeneratorList = (ObjectList)toolTipGeneratorList.clone();
        if(clone.baseToolTipGenerator instanceof PublicCloneable)
            clone.baseToolTipGenerator = (XYToolTipGenerator)ObjectUtilities.clone(baseToolTipGenerator);
        if(clone.urlGenerator instanceof PublicCloneable)
            clone.urlGenerator = (XYURLGenerator)ObjectUtilities.clone(urlGenerator);
        if(clone.legendItemToolTipGenerator instanceof PublicCloneable)
            clone.legendItemToolTipGenerator = (XYSeriesLabelGenerator)ObjectUtilities.clone(legendItemToolTipGenerator);
        if(clone.legendItemURLGenerator instanceof PublicCloneable)
            clone.legendItemURLGenerator = (XYSeriesLabelGenerator)ObjectUtilities.clone(legendItemURLGenerator);
        return clone;
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        legendLine = SerialUtilities.readShape(stream);
        fillComposite = SerialUtilities.readComposite(stream);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writeShape(legendLine, stream);
        SerialUtilities.writeComposite(fillComposite, stream);
    }

    private PolarPlot plot;
    private BooleanList seriesFilled;
    private boolean drawOutlineWhenFilled;
    private transient Composite fillComposite;
    private boolean useFillPaint;
    private transient Shape legendLine;
    private boolean shapesVisible;
    private boolean connectFirstAndLastPoint;
    private ObjectList toolTipGeneratorList;
    private XYToolTipGenerator baseToolTipGenerator;
    private XYURLGenerator urlGenerator;
    private XYSeriesLabelGenerator legendItemToolTipGenerator;
    private XYSeriesLabelGenerator legendItemURLGenerator;
}
