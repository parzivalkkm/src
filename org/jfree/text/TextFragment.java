// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextFragment.java

package org.jfree.text;

import java.awt.*;
import java.awt.font.LineMetrics;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.Size2D;
import org.jfree.ui.TextAnchor;
import org.jfree.util.Log;
import org.jfree.util.LogContext;

// Referenced classes of package org.jfree.text:
//            TextUtilities

public class TextFragment
    implements Serializable
{

    public TextFragment(String text)
    {
        this(text, DEFAULT_FONT, DEFAULT_PAINT);
    }

    public TextFragment(String text, Font font)
    {
        this(text, font, DEFAULT_PAINT);
    }

    public TextFragment(String text, Font font, Paint paint)
    {
        this(text, font, paint, 0.0F);
    }

    public TextFragment(String text, Font font, Paint paint, float baselineOffset)
    {
        if(text == null)
            throw new IllegalArgumentException("Null 'text' argument.");
        if(font == null)
            throw new IllegalArgumentException("Null 'font' argument.");
        if(paint == null)
        {
            throw new IllegalArgumentException("Null 'paint' argument.");
        } else
        {
            this.text = text;
            this.font = font;
            this.paint = paint;
            this.baselineOffset = baselineOffset;
            return;
        }
    }

    public String getText()
    {
        return text;
    }

    public Font getFont()
    {
        return font;
    }

    public Paint getPaint()
    {
        return paint;
    }

    public float getBaselineOffset()
    {
        return baselineOffset;
    }

    public void draw(Graphics2D g2, float anchorX, float anchorY, TextAnchor anchor, float rotateX, float rotateY, double angle)
    {
        g2.setFont(font);
        g2.setPaint(paint);
        TextUtilities.drawRotatedString(text, g2, anchorX, anchorY + baselineOffset, anchor, angle, rotateX, rotateY);
    }

    public Size2D calculateDimensions(Graphics2D g2)
    {
        FontMetrics fm = g2.getFontMetrics(font);
        Rectangle2D bounds = TextUtilities.getTextBounds(text, g2, fm);
        Size2D result = new Size2D(bounds.getWidth(), bounds.getHeight());
        return result;
    }

    public float calculateBaselineOffset(Graphics2D g2, TextAnchor anchor)
    {
        float result = 0.0F;
        FontMetrics fm = g2.getFontMetrics(font);
        LineMetrics lm = fm.getLineMetrics("ABCxyz", g2);
        if(anchor == TextAnchor.TOP_LEFT || anchor == TextAnchor.TOP_CENTER || anchor == TextAnchor.TOP_RIGHT)
            result = lm.getAscent();
        else
        if(anchor == TextAnchor.BOTTOM_LEFT || anchor == TextAnchor.BOTTOM_CENTER || anchor == TextAnchor.BOTTOM_RIGHT)
            result = -lm.getDescent() - lm.getLeading();
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == null)
            return false;
        if(obj == this)
            return true;
        if(obj instanceof TextFragment)
        {
            TextFragment tf = (TextFragment)obj;
            if(!text.equals(tf.text))
                return false;
            if(!font.equals(tf.font))
                return false;
            return paint.equals(tf.paint);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        int result = text == null ? 0 : text.hashCode();
        result = 29 * result + (font == null ? 0 : font.hashCode());
        result = 29 * result + (paint == null ? 0 : paint.hashCode());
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

    static Class _mthclass$(String x0)
    {
        return Class.forName(x0);
        ClassNotFoundException x1;
        x1;
        throw new NoClassDefFoundError(x1.getMessage());
    }

    private static final long serialVersionUID = 0x3dfa3a2ebce29f5eL;
    public static final Font DEFAULT_FONT = new Font("Serif", 0, 12);
    public static final Paint DEFAULT_PAINT;
    private String text;
    private Font font;
    private transient Paint paint;
    private float baselineOffset;
    protected static final LogContext logger;

    static 
    {
        DEFAULT_PAINT = Color.black;
        logger = Log.createContext(org.jfree.text.TextFragment.class);
    }
}
