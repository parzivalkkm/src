// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialValueIndicator.java

package org.jfree.chart.plot.dial;

import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import org.jfree.chart.HashUtilities;
import org.jfree.io.SerialUtilities;
import org.jfree.text.TextUtilities;
import org.jfree.ui.*;
import org.jfree.util.*;

// Referenced classes of package org.jfree.chart.plot.dial:
//            AbstractDialLayer, DialLayerChangeEvent, DialLayer, DialPlot

public class DialValueIndicator extends AbstractDialLayer
    implements DialLayer, Cloneable, PublicCloneable, Serializable
{

    public DialValueIndicator()
    {
        this(0);
    }

    public DialValueIndicator(int datasetIndex)
    {
        this.datasetIndex = datasetIndex;
        angle = -90D;
        radius = 0.29999999999999999D;
        frameAnchor = RectangleAnchor.CENTER;
        templateValue = new Double(100D);
        maxTemplateValue = null;
        formatter = new DecimalFormat("0.0");
        font = new Font("Dialog", 1, 14);
        paint = Color.black;
        backgroundPaint = Color.white;
        outlineStroke = new BasicStroke(1.0F);
        outlinePaint = Color.blue;
        insets = new RectangleInsets(4D, 4D, 4D, 4D);
        valueAnchor = RectangleAnchor.RIGHT;
        textAnchor = TextAnchor.CENTER_RIGHT;
    }

    public int getDatasetIndex()
    {
        return datasetIndex;
    }

    public void setDatasetIndex(int index)
    {
        datasetIndex = index;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public double getAngle()
    {
        return angle;
    }

    public void setAngle(double angle)
    {
        this.angle = angle;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public double getRadius()
    {
        return radius;
    }

    public void setRadius(double radius)
    {
        this.radius = radius;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public RectangleAnchor getFrameAnchor()
    {
        return frameAnchor;
    }

    public void setFrameAnchor(RectangleAnchor anchor)
    {
        if(anchor == null)
        {
            throw new IllegalArgumentException("Null 'anchor' argument.");
        } else
        {
            frameAnchor = anchor;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Number getTemplateValue()
    {
        return templateValue;
    }

    public void setTemplateValue(Number value)
    {
        if(value == null)
        {
            throw new IllegalArgumentException("Null 'value' argument.");
        } else
        {
            templateValue = value;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Number getMaxTemplateValue()
    {
        return maxTemplateValue;
    }

    public void setMaxTemplateValue(Number value)
    {
        maxTemplateValue = value;
        notifyListeners(new DialLayerChangeEvent(this));
    }

    public NumberFormat getNumberFormat()
    {
        return formatter;
    }

    public void setNumberFormat(NumberFormat formatter)
    {
        if(formatter == null)
        {
            throw new IllegalArgumentException("Null 'formatter' argument.");
        } else
        {
            this.formatter = formatter;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Font getFont()
    {
        return font;
    }

    public void setFont(Font font)
    {
        if(font == null)
        {
            throw new IllegalArgumentException("Null 'font' argument.");
        } else
        {
            this.font = font;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Paint getPaint()
    {
        return paint;
    }

    public void setPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            this.paint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Paint getBackgroundPaint()
    {
        return backgroundPaint;
    }

    public void setBackgroundPaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            backgroundPaint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Stroke getOutlineStroke()
    {
        return outlineStroke;
    }

    public void setOutlineStroke(Stroke stroke)
    {
        if(stroke == null)
        {
            throw new IllegalArgumentException("Null 'stroke' argument.");
        } else
        {
            outlineStroke = stroke;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public Paint getOutlinePaint()
    {
        return outlinePaint;
    }

    public void setOutlinePaint(Paint paint)
    {
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            outlinePaint = paint;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public RectangleInsets getInsets()
    {
        return insets;
    }

    public void setInsets(RectangleInsets insets)
    {
        if(insets == null)
        {
            throw new IllegalArgumentException("Null 'insets' argument.");
        } else
        {
            this.insets = insets;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public RectangleAnchor getValueAnchor()
    {
        return valueAnchor;
    }

    public void setValueAnchor(RectangleAnchor anchor)
    {
        if(anchor == null)
        {
            throw new IllegalArgumentException("Null 'anchor' argument.");
        } else
        {
            valueAnchor = anchor;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public TextAnchor getTextAnchor()
    {
        return textAnchor;
    }

    public void setTextAnchor(TextAnchor anchor)
    {
        if(anchor == null)
        {
            throw new IllegalArgumentException("Null 'anchor' argument.");
        } else
        {
            textAnchor = anchor;
            notifyListeners(new DialLayerChangeEvent(this));
            return;
        }
    }

    public boolean isClippedToWindow()
    {
        return true;
    }

    public void draw(Graphics2D g2, DialPlot plot, Rectangle2D frame, Rectangle2D view)
    {
        Rectangle2D f = DialPlot.rectangleByRadius(frame, radius, radius);
        Arc2D arc = new java.awt.geom.Arc2D.Double(f, angle, 0.0D, 0);
        Point2D pt = arc.getStartPoint();
        java.awt.FontMetrics fm = g2.getFontMetrics(font);
        double value = plot.getValue(datasetIndex);
        String valueStr = formatter.format(value);
        Rectangle2D valueBounds = TextUtilities.getTextBounds(valueStr, g2, fm);
        String s = formatter.format(templateValue);
        Rectangle2D tb = TextUtilities.getTextBounds(s, g2, fm);
        double minW = tb.getWidth();
        double minH = tb.getHeight();
        double maxW = 1.7976931348623157E+308D;
        double maxH = 1.7976931348623157E+308D;
        if(maxTemplateValue != null)
        {
            s = formatter.format(maxTemplateValue);
            tb = TextUtilities.getTextBounds(s, g2, fm);
            maxW = Math.max(tb.getWidth(), minW);
            maxH = Math.max(tb.getHeight(), minH);
        }
        double w = fixToRange(valueBounds.getWidth(), minW, maxW);
        double h = fixToRange(valueBounds.getHeight(), minH, maxH);
        Rectangle2D bounds = RectangleAnchor.createRectangle(new Size2D(w, h), pt.getX(), pt.getY(), frameAnchor);
        Rectangle2D fb = insets.createOutsetRectangle(bounds);
        g2.setPaint(backgroundPaint);
        g2.fill(fb);
        g2.setStroke(outlineStroke);
        g2.setPaint(outlinePaint);
        g2.draw(fb);
        java.awt.Shape savedClip = g2.getClip();
        g2.clip(fb);
        Point2D pt2 = RectangleAnchor.coordinates(bounds, valueAnchor);
        g2.setPaint(paint);
        g2.setFont(font);
        TextUtilities.drawAlignedString(valueStr, g2, (float)pt2.getX(), (float)pt2.getY(), textAnchor);
        g2.setClip(savedClip);
    }

    private double fixToRange(double x, double minX, double maxX)
    {
        if(minX > maxX)
            throw new IllegalArgumentException("Requires 'minX' <= 'maxX'.");
        if(x < minX)
            return minX;
        if(x > maxX)
            return maxX;
        else
            return x;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DialValueIndicator))
            return false;
        DialValueIndicator that = (DialValueIndicator)obj;
        if(datasetIndex != that.datasetIndex)
            return false;
        if(angle != that.angle)
            return false;
        if(radius != that.radius)
            return false;
        if(!frameAnchor.equals(that.frameAnchor))
            return false;
        if(!templateValue.equals(that.templateValue))
            return false;
        if(!ObjectUtilities.equal(maxTemplateValue, that.maxTemplateValue))
            return false;
        if(!font.equals(that.font))
            return false;
        if(!PaintUtilities.equal(paint, that.paint))
            return false;
        if(!PaintUtilities.equal(backgroundPaint, that.backgroundPaint))
            return false;
        if(!outlineStroke.equals(that.outlineStroke))
            return false;
        if(!PaintUtilities.equal(outlinePaint, that.outlinePaint))
            return false;
        if(!insets.equals(that.insets))
            return false;
        if(!valueAnchor.equals(that.valueAnchor))
            return false;
        if(!textAnchor.equals(that.textAnchor))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = 193;
        result = 37 * result + HashUtilities.hashCodeForPaint(paint);
        result = 37 * result + HashUtilities.hashCodeForPaint(backgroundPaint);
        result = 37 * result + HashUtilities.hashCodeForPaint(outlinePaint);
        result = 37 * result + outlineStroke.hashCode();
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(paint, stream);
        SerialUtilities.writePaint(backgroundPaint, stream);
        SerialUtilities.writePaint(outlinePaint, stream);
        SerialUtilities.writeStroke(outlineStroke, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        paint = SerialUtilities.readPaint(stream);
        backgroundPaint = SerialUtilities.readPaint(stream);
        outlinePaint = SerialUtilities.readPaint(stream);
        outlineStroke = SerialUtilities.readStroke(stream);
    }

    static final long serialVersionUID = 0xb252a0f6318ba79L;
    private int datasetIndex;
    private double angle;
    private double radius;
    private RectangleAnchor frameAnchor;
    private Number templateValue;
    private Number maxTemplateValue;
    private NumberFormat formatter;
    private Font font;
    private transient Paint paint;
    private transient Paint backgroundPaint;
    private transient Stroke outlineStroke;
    private transient Paint outlinePaint;
    private RectangleInsets insets;
    private RectangleAnchor valueAnchor;
    private TextAnchor textAnchor;
}
