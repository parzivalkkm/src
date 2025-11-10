// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextAnnotation.java

package org.jfree.chart.annotations;

import java.awt.*;
import java.io.*;
import org.jfree.chart.HashUtilities;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.TextAnchor;
import org.jfree.util.ObjectUtilities;
import org.jfree.util.PaintUtilities;

// Referenced classes of package org.jfree.chart.annotations:
//            AbstractAnnotation

public class TextAnnotation extends AbstractAnnotation
    implements Serializable
{

    protected TextAnnotation(String text)
    {
        if(text == null)
        {
            throw new IllegalArgumentException("Null 'text' argument.");
        } else
        {
            this.text = text;
            font = DEFAULT_FONT;
            paint = DEFAULT_PAINT;
            textAnchor = DEFAULT_TEXT_ANCHOR;
            rotationAnchor = DEFAULT_ROTATION_ANCHOR;
            rotationAngle = 0.0D;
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

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TextAnnotation))
            return false;
        TextAnnotation that = (TextAnnotation)obj;
        if(!ObjectUtilities.equal(text, that.getText()))
            return false;
        if(!ObjectUtilities.equal(font, that.getFont()))
            return false;
        if(!PaintUtilities.equal(paint, that.getPaint()))
            return false;
        if(!ObjectUtilities.equal(textAnchor, that.getTextAnchor()))
            return false;
        if(!ObjectUtilities.equal(rotationAnchor, that.getRotationAnchor()))
            return false;
        return rotationAngle == that.getRotationAngle();
    }

    public int hashCode()
    {
        int result = 193;
        result = 37 * result + font.hashCode();
        result = 37 * result + HashUtilities.hashCodeForPaint(paint);
        result = 37 * result + rotationAnchor.hashCode();
        long temp = Double.doubleToLongBits(rotationAngle);
        result = 37 * result + (int)(temp ^ temp >>> 32);
        result = 37 * result + text.hashCode();
        result = 37 * result + textAnchor.hashCode();
        return result;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(paint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        paint = SerialUtilities.readPaint(stream);
    }

    private static final long serialVersionUID = 0x6144a89738485708L;
    public static final Font DEFAULT_FONT = new Font("SansSerif", 0, 10);
    public static final Paint DEFAULT_PAINT;
    public static final TextAnchor DEFAULT_TEXT_ANCHOR;
    public static final TextAnchor DEFAULT_ROTATION_ANCHOR;
    public static final double DEFAULT_ROTATION_ANGLE = 0D;
    private String text;
    private Font font;
    private transient Paint paint;
    private TextAnchor textAnchor;
    private TextAnchor rotationAnchor;
    private double rotationAngle;

    static 
    {
        DEFAULT_PAINT = Color.black;
        DEFAULT_TEXT_ANCHOR = TextAnchor.CENTER;
        DEFAULT_ROTATION_ANCHOR = TextAnchor.CENTER;
    }
}
