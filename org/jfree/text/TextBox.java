// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextBox.java

package org.jfree.text;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.io.*;
import org.jfree.io.SerialUtilities;
import org.jfree.ui.*;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.text:
//            TextBlock, TextBlockAnchor

public class TextBox
    implements Serializable
{

    public TextBox()
    {
        this((TextBlock)null);
    }

    public TextBox(String text)
    {
        this((TextBlock)null);
        if(text != null)
        {
            textBlock = new TextBlock();
            textBlock.addLine(text, new Font("SansSerif", 0, 10), Color.black);
        }
    }

    public TextBox(TextBlock block)
    {
        shadowXOffset = 2D;
        shadowYOffset = 2D;
        outlinePaint = Color.black;
        outlineStroke = new BasicStroke(1.0F);
        interiorGap = new RectangleInsets(1.0D, 3D, 1.0D, 3D);
        backgroundPaint = new Color(255, 255, 192);
        shadowPaint = Color.gray;
        shadowXOffset = 2D;
        shadowYOffset = 2D;
        textBlock = block;
    }

    public Paint getOutlinePaint()
    {
        return outlinePaint;
    }

    public void setOutlinePaint(Paint paint)
    {
        outlinePaint = paint;
    }

    public Stroke getOutlineStroke()
    {
        return outlineStroke;
    }

    public void setOutlineStroke(Stroke stroke)
    {
        outlineStroke = stroke;
    }

    public RectangleInsets getInteriorGap()
    {
        return interiorGap;
    }

    public void setInteriorGap(RectangleInsets gap)
    {
        interiorGap = gap;
    }

    public Paint getBackgroundPaint()
    {
        return backgroundPaint;
    }

    public void setBackgroundPaint(Paint paint)
    {
        backgroundPaint = paint;
    }

    public Paint getShadowPaint()
    {
        return shadowPaint;
    }

    public void setShadowPaint(Paint paint)
    {
        shadowPaint = paint;
    }

    public double getShadowXOffset()
    {
        return shadowXOffset;
    }

    public void setShadowXOffset(double offset)
    {
        shadowXOffset = offset;
    }

    public double getShadowYOffset()
    {
        return shadowYOffset;
    }

    public void setShadowYOffset(double offset)
    {
        shadowYOffset = offset;
    }

    public TextBlock getTextBlock()
    {
        return textBlock;
    }

    public void setTextBlock(TextBlock block)
    {
        textBlock = block;
    }

    public void draw(Graphics2D g2, float x, float y, RectangleAnchor anchor)
    {
        Size2D d1 = textBlock.calculateDimensions(g2);
        double w = interiorGap.extendWidth(d1.getWidth());
        double h = interiorGap.extendHeight(d1.getHeight());
        Size2D d2 = new Size2D(w, h);
        Rectangle2D bounds = RectangleAnchor.createRectangle(d2, x, y, anchor);
        double xx = bounds.getX();
        double yy = bounds.getY();
        if(shadowPaint != null)
        {
            Rectangle2D shadow = new java.awt.geom.Rectangle2D.Double(xx + shadowXOffset, yy + shadowYOffset, bounds.getWidth(), bounds.getHeight());
            g2.setPaint(shadowPaint);
            g2.fill(shadow);
        }
        if(backgroundPaint != null)
        {
            g2.setPaint(backgroundPaint);
            g2.fill(bounds);
        }
        if(outlinePaint != null && outlineStroke != null)
        {
            g2.setPaint(outlinePaint);
            g2.setStroke(outlineStroke);
            g2.draw(bounds);
        }
        textBlock.draw(g2, (float)(xx + interiorGap.calculateLeftInset(w)), (float)(yy + interiorGap.calculateTopInset(h)), TextBlockAnchor.TOP_LEFT);
    }

    public double getHeight(Graphics2D g2)
    {
        Size2D d = textBlock.calculateDimensions(g2);
        return interiorGap.extendHeight(d.getHeight());
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TextBox))
            return false;
        TextBox that = (TextBox)obj;
        if(!ObjectUtilities.equal(outlinePaint, that.outlinePaint))
            return false;
        if(!ObjectUtilities.equal(outlineStroke, that.outlineStroke))
            return false;
        if(!ObjectUtilities.equal(interiorGap, that.interiorGap))
            return false;
        if(!ObjectUtilities.equal(backgroundPaint, that.backgroundPaint))
            return false;
        if(!ObjectUtilities.equal(shadowPaint, that.shadowPaint))
            return false;
        if(shadowXOffset != that.shadowXOffset)
            return false;
        if(shadowYOffset != that.shadowYOffset)
            return false;
        return ObjectUtilities.equal(textBlock, that.textBlock);
    }

    public int hashCode()
    {
        int result = outlinePaint == null ? 0 : outlinePaint.hashCode();
        result = 29 * result + (outlineStroke == null ? 0 : outlineStroke.hashCode());
        result = 29 * result + (interiorGap == null ? 0 : interiorGap.hashCode());
        result = 29 * result + (backgroundPaint == null ? 0 : backgroundPaint.hashCode());
        result = 29 * result + (shadowPaint == null ? 0 : shadowPaint.hashCode());
        long temp = shadowXOffset == 0.0D ? 0L : java.lang.Double.doubleToLongBits(shadowXOffset);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        temp = shadowYOffset == 0.0D ? 0L : java.lang.Double.doubleToLongBits(shadowYOffset);
        result = 29 * result + (int)(temp ^ temp >>> 32);
        result = 29 * result + (textBlock == null ? 0 : textBlock.hashCode());
        return result;
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        SerialUtilities.writePaint(outlinePaint, stream);
        SerialUtilities.writeStroke(outlineStroke, stream);
        SerialUtilities.writePaint(backgroundPaint, stream);
        SerialUtilities.writePaint(shadowPaint, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        outlinePaint = SerialUtilities.readPaint(stream);
        outlineStroke = SerialUtilities.readStroke(stream);
        backgroundPaint = SerialUtilities.readPaint(stream);
        shadowPaint = SerialUtilities.readPaint(stream);
    }

    private static final long serialVersionUID = 0x2ea1e67b0db182baL;
    private transient Paint outlinePaint;
    private transient Stroke outlineStroke;
    private RectangleInsets interiorGap;
    private transient Paint backgroundPaint;
    private transient Paint shadowPaint;
    private double shadowXOffset;
    private double shadowYOffset;
    private TextBlock textBlock;
}
