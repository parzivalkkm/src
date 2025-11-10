// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYTextAnnotation.java

package org.jfree.chart.annotations;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.*;
import org.jfree.io.SerialUtilities;
import org.jfree.text.TextUtilities;
import org.jfree.ui.TextAnchor;
import org.jfree.util.PaintUtilities;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.annotations:
//            AbstractXYAnnotation

public class XYTextAnnotation extends AbstractXYAnnotation
    implements Cloneable, PublicCloneable, Serializable
{

    public XYTextAnnotation(String text, double x, double y)
    {
        if(text == null)
        {
            throw new IllegalArgumentException("Null 'text' argument.");
        } else
        {
            this.text = text;
            font = DEFAULT_FONT;
            paint = DEFAULT_PAINT;
            this.x = x;
            this.y = y;
            textAnchor = DEFAULT_TEXT_ANCHOR;
            rotationAnchor = DEFAULT_ROTATION_ANCHOR;
            rotationAngle = 0.0D;
            backgroundPaint = null;
            outlineVisible = false;
            outlinePaint = Color.black;
            outlineStroke = new BasicStroke(0.5F);
            return;
        }
    }

    public String getText()
    {
        return text;
    }

    public void setText(String text)
    {
        if(text == null)
        {
            throw new IllegalArgumentException("Null 'text' argument.");
        } else
        {
            this.text = text;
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
            fireAnnotationChanged();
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
            fireAnnotationChanged();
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
            fireAnnotationChanged();
            return;
        }
    }

    public TextAnchor getRotationAnchor()
    {
        return rotationAnchor;
    }

    public void setRotationAnchor(TextAnchor anchor)
    {
        if(anchor == null)
        {
            throw new IllegalArgumentException("Null 'anchor' argument.");
        } else
        {
            rotationAnchor = anchor;
            fireAnnotationChanged();
            return;
        }
    }

    public double getRotationAngle()
    {
        return rotationAngle;
    }

    public void setRotationAngle(double angle)
    {
        rotationAngle = angle;
        fireAnnotationChanged();
    }

    public double getX()
    {
        return x;
    }

    public void setX(double x)
    {
        this.x = x;
        fireAnnotationChanged();
    }

    public double getY()
    {
        return y;
    }

    public void setY(double y)
    {
        this.y = y;
        fireAnnotationChanged();
    }

    public Paint getBackgroundPaint()
    {
        return backgroundPaint;
    }

    public void setBackgroundPaint(Paint paint)
    {
        backgroundPaint = paint;
        fireAnnotationChanged();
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
            fireAnnotationChanged();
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
            fireAnnotationChanged();
            return;
        }
    }

    public boolean isOutlineVisible()
    {
        return outlineVisible;
    }

    public void setOutlineVisible(boolean visible)
    {
        outlineVisible = visible;
        fireAnnotationChanged();
    }

    public void draw(Graphics2D g2, XYPlot plot, Rectangle2D dataArea, ValueAxis domainAxis, ValueAxis rangeAxis, int rendererIndex, PlotRenderingInfo info)
    {
        PlotOrientation orientation = plot.getOrientation();
        org.jfree.ui.RectangleEdge domainEdge = Plot.resolveDomainAxisLocation(plot.getDomainAxisLocation(), orientation);
        org.jfree.ui.RectangleEdge rangeEdge = Plot.resolveRangeAxisLocation(plot.getRangeAxisLocation(), orientation);
        float anchorX = (float)domainAxis.valueToJava2D(x, dataArea, domainEdge);
        float anchorY = (float)rangeAxis.valueToJava2D(y, dataArea, rangeEdge);
        if(orientation == PlotOrientation.HORIZONTAL)
        {
            float tempAnchor = anchorX;
            anchorX = anchorY;
            anchorY = tempAnchor;
        }
        g2.setFont(getFont());
        java.awt.Shape hotspot = TextUtilities.calculateRotatedStringBounds(getText(), g2, anchorX, anchorY, getTextAnchor(), getRotationAngle(), getRotationAnchor());
        if(backgroundPaint != null)
        {
            g2.setPaint(backgroundPaint);
            g2.fill(hotspot);
        }
        g2.setPaint(getPaint());
        TextUtilities.drawRotatedString(getText(), g2, anchorX, anchorY, getTextAnchor(), getRotationAngle(), getRotationAnchor());
        if(outlineVisible)
        {
            g2.setStroke(outlineStroke);
            g2.setPaint(outlinePaint);
            g2.draw(hotspot);
        }
        String toolTip = getToolTipText();
        String url = getURL();
        if(toolTip != null || url != null)
            addEntity(info, hotspot, rendererIndex, toolTip, url);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof XYTextAnnotation))
            return false;
        XYTextAnnotation that = (XYTextAnnotation)obj;
        if(!text.equals(that.text))
            return false;
        if(x != that.x)
            return false;
        if(y != that.y)
            return false;
        if(!font.equals(that.font))
            return false;
        if(!PaintUtilities.equal(paint, that.paint))
            return false;
        if(!rotationAnchor.equals(that.rotationAnchor))
            return false;
        if(rotationAngle != that.rotationAngle)
            return false;
        if(!textAnchor.equals(that.textAnchor))
            return false;
        if(outlineVisible != that.outlineVisible)
            return false;
        if(!PaintUtilities.equal(backgroundPaint, that.backgroundPaint))
            return false;
        if(!PaintUtilities.equal(outlinePaint, that.outlinePaint))
            return false;
        if(!outlineStroke.equals(that.outlineStroke))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        int result = 193;
        result = 37 * text.hashCode();
        result = 37 * font.hashCode();
        result = 37 * result + HashUtilities.hashCodeForPaint(paint);
        long temp = Double.doubleToLongBits(x);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        temp = Double.doubleToLongBits(y);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        result = 37 * result + textAnchor.hashCode();
        result = 37 * result + rotationAnchor.hashCode();
        temp = Double.doubleToLongBits(rotationAngle);
        result = 37 * result + (int)(temp ^ temp >>> 32);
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

    private static final long serialVersionUID = 0xd71d7affa7a61aa8L;
    public static final Font DEFAULT_FONT = new Font("SansSerif", 0, 10);
    public static final Paint DEFAULT_PAINT;
    public static final TextAnchor DEFAULT_TEXT_ANCHOR;
    public static final TextAnchor DEFAULT_ROTATION_ANCHOR;
    public static final double DEFAULT_ROTATION_ANGLE = 0D;
    private String text;
    private Font font;
    private transient Paint paint;
    private double x;
    private double y;
    private TextAnchor textAnchor;
    private TextAnchor rotationAnchor;
    private double rotationAngle;
    private transient Paint backgroundPaint;
    private boolean outlineVisible;
    private transient Paint outlinePaint;
    private transient Stroke outlineStroke;

    static 
    {
        DEFAULT_PAINT = Color.black;
        DEFAULT_TEXT_ANCHOR = TextAnchor.CENTER;
        DEFAULT_ROTATION_ANCHOR = TextAnchor.CENTER;
    }
}
