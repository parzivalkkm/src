// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompassPlot.java

package org.jfree.chart.plot;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import java.util.Arrays;
import java.util.ResourceBundle;
import org.jfree.chart.LegendItemCollection;
import org.jfree.chart.needle.*;
import org.jfree.chart.util.ResourceBundleWrapper;
import org.jfree.data.general.DefaultValueDataset;
import org.jfree.data.general.ValueDataset;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.RectangleInsets;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PaintUtilities;

// Referenced classes of package org.jfree.chart.plot:
//            Plot, PlotRenderingInfo, PlotState

public class CompassPlot extends Plot
    implements Cloneable, Serializable
{

    public CompassPlot()
    {
        this(((ValueDataset) (new DefaultValueDataset())));
    }

    public CompassPlot(ValueDataset dataset)
    {
        drawBorder = false;
        roseHighlightPaint = Color.black;
        rosePaint = Color.yellow;
        roseCenterPaint = Color.white;
        compassFont = new Font("Arial", 0, 10);
        datasets = new ValueDataset[1];
        seriesNeedle = new MeterNeedle[1];
        revolutionDistance = 360D;
        if(dataset != null)
        {
            datasets[0] = dataset;
            dataset.addChangeListener(this);
        }
        circle1 = new java.awt.geom.Ellipse2D.Double();
        circle2 = new java.awt.geom.Ellipse2D.Double();
        rect1 = new java.awt.geom.Rectangle2D.Double();
        setSeriesNeedle(0);
    }

    public int getLabelType()
    {
        return labelType;
    }

    public void setLabelType(int type)
    {
        if(type != 0 && type != 1)
            throw new IllegalArgumentException("MeterPlot.setLabelType(int): unrecognised type.");
        if(labelType != type)
        {
            labelType = type;
            fireChangeEvent();
        }
    }

    public Font getLabelFont()
    {
        return labelFont;
    }

    public void setLabelFont(Font font)
    {
        if(font == null)
        {
            throw new IllegalArgumentException("Null 'font' not allowed.");
        } else
        {
            labelFont = font;
            fireChangeEvent();
            return;
        }
    }

    public Paint getRosePaint()
    {
        return rosePaint;
    }

    public void setRosePaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            rosePaint = paint;
            fireChangeEvent();
            return;
        }
    }

    public Paint getRoseCenterPaint()
    {
        return roseCenterPaint;
    }

    public void setRoseCenterPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            roseCenterPaint = paint;
            fireChangeEvent();
            return;
        }
    }

    public Paint getRoseHighlightPaint()
    {
        return roseHighlightPaint;
    }

    public void setRoseHighlightPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            roseHighlightPaint = paint;
            fireChangeEvent();
            return;
        }
    }

    public boolean getDrawBorder()
    {
        return drawBorder;
    }

    public void setDrawBorder(boolean status)
    {
        drawBorder = status;
        fireChangeEvent();
    }

    public void setSeriesPaint(int series, Paint paint)
    {
        if(series >= 0 && series < seriesNeedle.length)
            seriesNeedle[series].setFillPaint(paint);
    }

    public void setSeriesOutlinePaint(int series, Paint p)
    {
        if(series >= 0 && series < seriesNeedle.length)
            seriesNeedle[series].setOutlinePaint(p);
    }

    public void setSeriesOutlineStroke(int series, Stroke stroke)
    {
        if(series >= 0 && series < seriesNeedle.length)
            seriesNeedle[series].setOutlineStroke(stroke);
    }

    public void setSeriesNeedle(int type)
    {
        setSeriesNeedle(0, type);
    }

    public void setSeriesNeedle(int index, int type)
    {
        switch(type)
        {
        case 0: // '\0'
            setSeriesNeedle(index, ((MeterNeedle) (new ArrowNeedle(true))));
            setSeriesPaint(index, Color.red);
            seriesNeedle[index].setHighlightPaint(Color.white);
            break;

        case 1: // '\001'
            setSeriesNeedle(index, ((MeterNeedle) (new LineNeedle())));
            break;

        case 2: // '\002'
            MeterNeedle longNeedle = new LongNeedle();
            longNeedle.setRotateY(0.5D);
            setSeriesNeedle(index, longNeedle);
            break;

        case 3: // '\003'
            setSeriesNeedle(index, ((MeterNeedle) (new PinNeedle())));
            break;

        case 4: // '\004'
            setSeriesNeedle(index, ((MeterNeedle) (new PlumNeedle())));
            break;

        case 5: // '\005'
            setSeriesNeedle(index, ((MeterNeedle) (new PointerNeedle())));
            break;

        case 6: // '\006'
            setSeriesPaint(index, null);
            setSeriesOutlineStroke(index, new BasicStroke(3F));
            setSeriesNeedle(index, ((MeterNeedle) (new ShipNeedle())));
            break;

        case 7: // '\007'
            setSeriesPaint(index, Color.blue);
            setSeriesNeedle(index, ((MeterNeedle) (new WindNeedle())));
            break;

        case 8: // '\b'
            setSeriesNeedle(index, ((MeterNeedle) (new ArrowNeedle(true))));
            break;

        case 9: // '\t'
            setSeriesNeedle(index, ((MeterNeedle) (new MiddlePinNeedle())));
            break;

        default:
            throw new IllegalArgumentException("Unrecognised type.");
        }
    }

    public void setSeriesNeedle(int index, MeterNeedle needle)
    {
        if(needle != null && index < seriesNeedle.length)
            seriesNeedle[index] = needle;
        fireChangeEvent();
    }

    public ValueDataset[] getDatasets()
    {
        return datasets;
    }

    public void addDataset(ValueDataset dataset)
    {
        addDataset(dataset, null);
    }

    public void addDataset(ValueDataset dataset, MeterNeedle needle)
    {
        if(dataset != null)
        {
            int i = datasets.length + 1;
            ValueDataset t[] = new ValueDataset[i];
            MeterNeedle p[] = new MeterNeedle[i];
            for(i -= 2; i >= 0; i--)
            {
                t[i] = datasets[i];
                p[i] = seriesNeedle[i];
            }

            i = datasets.length;
            t[i] = dataset;
            p[i] = needle == null ? p[i - 1] : needle;
            ValueDataset a[] = datasets;
            MeterNeedle b[] = seriesNeedle;
            datasets = t;
            seriesNeedle = p;
            for(i--; i >= 0; i--)
            {
                a[i] = null;
                b[i] = null;
            }

            dataset.addChangeListener(this);
        }
    }

    public void draw(Graphics2D g2, Rectangle2D area, Point2D anchor, PlotState parentState, PlotRenderingInfo info)
    {
        int outerRadius = 0;
        int innerRadius = 0;
        if(info != null)
            info.setPlotArea(area);
        RectangleInsets insets = getInsets();
        insets.trim(area);
        if(drawBorder)
            drawBackground(g2, area);
        int midX = (int)(area.getWidth() / 2D);
        int midY = (int)(area.getHeight() / 2D);
        int radius = midX;
        if(midY < midX)
            radius = midY;
        radius--;
        int diameter = 2 * radius;
        midX += (int)area.getMinX();
        midY += (int)area.getMinY();
        circle1.setFrame(midX - radius, midY - radius, diameter, diameter);
        circle2.setFrame((midX - radius) + 15, (midY - radius) + 15, diameter - 30, diameter - 30);
        g2.setPaint(rosePaint);
        a1 = new Area(circle1);
        a2 = new Area(circle2);
        a1.subtract(a2);
        g2.fill(a1);
        g2.setPaint(roseCenterPaint);
        int x1 = diameter - 30;
        g2.fillOval((midX - radius) + 15, (midY - radius) + 15, x1, x1);
        g2.setPaint(roseHighlightPaint);
        g2.drawOval(midX - radius, midY - radius, diameter, diameter);
        x1 = diameter - 20;
        g2.drawOval((midX - radius) + 10, (midY - radius) + 10, x1, x1);
        x1 = diameter - 30;
        g2.drawOval((midX - radius) + 15, (midY - radius) + 15, x1, x1);
        x1 = diameter - 80;
        g2.drawOval((midX - radius) + 40, (midY - radius) + 40, x1, x1);
        outerRadius = radius - 20;
        innerRadius = radius - 32;
        int y1;
        for(int w = 0; w < 360; w += 15)
        {
            double a = Math.toRadians(w);
            x1 = midX - (int)(Math.sin(a) * (double)innerRadius);
            int x2 = midX - (int)(Math.sin(a) * (double)outerRadius);
            y1 = midY - (int)(Math.cos(a) * (double)innerRadius);
            int y2 = midY - (int)(Math.cos(a) * (double)outerRadius);
            g2.drawLine(x1, y1, x2, y2);
        }

        g2.setPaint(roseHighlightPaint);
        innerRadius = radius - 26;
        outerRadius = 7;
        for(int w = 45; w < 360; w += 90)
        {
            double a = Math.toRadians(w);
            x1 = midX - (int)(Math.sin(a) * (double)innerRadius);
            y1 = midY - (int)(Math.cos(a) * (double)innerRadius);
            g2.fillOval(x1 - outerRadius, y1 - outerRadius, 2 * outerRadius, 2 * outerRadius);
        }

        for(int w = 0; w < 360; w += 90)
        {
            double a = Math.toRadians(w);
            x1 = midX - (int)(Math.sin(a) * (double)innerRadius);
            y1 = midY - (int)(Math.cos(a) * (double)innerRadius);
            Polygon p = new Polygon();
            p.addPoint(x1 - outerRadius, y1);
            p.addPoint(x1, y1 + outerRadius);
            p.addPoint(x1 + outerRadius, y1);
            p.addPoint(x1, y1 - outerRadius);
            g2.fillPolygon(p);
        }

        innerRadius = radius - 42;
        Font f = getCompassFont(radius);
        g2.setFont(f);
        g2.drawString(localizationResources.getString("N"), midX - 5, (midY - innerRadius) + f.getSize());
        g2.drawString(localizationResources.getString("S"), midX - 5, (midY + innerRadius) - 5);
        g2.drawString(localizationResources.getString("W"), (midX - innerRadius) + 5, midY + 5);
        g2.drawString(localizationResources.getString("E"), (midX + innerRadius) - f.getSize(), midY + 5);
        y1 = radius / 2;
        x1 = radius / 6;
        Rectangle2D needleArea = new java.awt.geom.Rectangle2D.Double(midX - x1, midY - y1, 2 * x1, 2 * y1);
        int x = seriesNeedle.length;
        int current = 0;
        double value = 0.0D;
        for(int i = datasets.length - 1; i >= 0; i--)
        {
            ValueDataset data = datasets[i];
            if(data != null && data.getValue() != null)
            {
                value = data.getValue().doubleValue() % revolutionDistance;
                value = (value / revolutionDistance) * 360D;
                current = i % x;
                seriesNeedle[current].draw(g2, needleArea, value);
            }
        }

        if(drawBorder)
            drawOutline(g2, area);
    }

    public String getPlotType()
    {
        return localizationResources.getString("Compass_Plot");
    }

    public LegendItemCollection getLegendItems()
    {
        return null;
    }

    public void zoom(double d)
    {
    }

    protected Font getCompassFont(int radius)
    {
        float fontSize = (float)radius / 10F;
        if(fontSize < 8F)
            fontSize = 8F;
        Font newFont = compassFont.deriveFont(fontSize);
        return newFont;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof CompassPlot))
            return false;
        if(!super.equals(obj))
            return false;
        CompassPlot that = (CompassPlot)obj;
        if(labelType != that.labelType)
            return false;
        if(!ObjectUtilities.equal(labelFont, that.labelFont))
            return false;
        if(drawBorder != that.drawBorder)
            return false;
        if(!PaintUtilities.equal(roseHighlightPaint, that.roseHighlightPaint))
            return false;
        if(!PaintUtilities.equal(rosePaint, that.rosePaint))
            return false;
        if(!PaintUtilities.equal(roseCenterPaint, that.roseCenterPaint))
            return false;
        if(!ObjectUtilities.equal(compassFont, that.compassFont))
            return false;
        if(!Arrays.equals(seriesNeedle, that.seriesNeedle))
            return false;
        return getRevolutionDistance() == that.getRevolutionDistance();
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        CompassPlot clone = (CompassPlot)super.clone();
        if(circle1 != null)
            clone.circle1 = (Ellipse2D)circle1.clone();
        if(circle2 != null)
            clone.circle2 = (Ellipse2D)circle2.clone();
        if(a1 != null)
            clone.a1 = (Area)a1.clone();
        if(a2 != null)
            clone.a2 = (Area)a2.clone();
        if(rect1 != null)
            clone.rect1 = (Rectangle2D)rect1.clone();
        clone.datasets = (ValueDataset[])(ValueDataset[])datasets.clone();
        clone.seriesNeedle = (MeterNeedle[])(MeterNeedle[])seriesNeedle.clone();
        for(int i = 0; i < datasets.length; i++)
            if(clone.datasets[i] != null)
                clone.datasets[i].addChangeListener(clone);

        return clone;
    }

    public void setRevolutionDistance(double size)
    {
        if(size > 0.0D)
            revolutionDistance = size;
    }

    public double getRevolutionDistance()
    {
        return revolutionDistance;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(rosePaint, stream);
        SerialUtilities.writePaint(roseCenterPaint, stream);
        SerialUtilities.writePaint(roseHighlightPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        rosePaint = SerialUtilities.readPaint(stream);
        roseCenterPaint = SerialUtilities.readPaint(stream);
        roseHighlightPaint = SerialUtilities.readPaint(stream);
    }

    private static final long serialVersionUID = 0x60185978b9841963L;
    public static final Font DEFAULT_LABEL_FONT = new Font("SansSerif", 1, 10);
    public static final int NO_LABELS = 0;
    public static final int VALUE_LABELS = 1;
    private int labelType;
    private Font labelFont;
    private boolean drawBorder;
    private transient Paint roseHighlightPaint;
    private transient Paint rosePaint;
    private transient Paint roseCenterPaint;
    private Font compassFont;
    private transient Ellipse2D circle1;
    private transient Ellipse2D circle2;
    private transient Area a1;
    private transient Area a2;
    private transient Rectangle2D rect1;
    private ValueDataset datasets[];
    private MeterNeedle seriesNeedle[];
    protected static ResourceBundle localizationResources = ResourceBundleWrapper.getBundle("org.jfree.chart.plot.LocalizationBundle");
    protected double revolutionDistance;

}
