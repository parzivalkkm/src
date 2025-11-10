// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextBlock.java

package org.jfree.text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jfree.ui.HorizontalAlignment;
import org.jfree.ui.Size2D;
import org.jfree.ui.TextAnchor;
import org.jfree.util.ShapeUtilities;

// Referenced classes of package org.jfree.text:
//            TextLine, TextBlockAnchor

public class TextBlock
    implements Serializable
{

    public TextBlock()
    {
        lines = new ArrayList();
        lineAlignment = HorizontalAlignment.CENTER;
    }

    public HorizontalAlignment getLineAlignment()
    {
        return lineAlignment;
    }

    public void setLineAlignment(HorizontalAlignment alignment)
    {
        if(alignment == null)
        {
            throw new IllegalArgumentException("Null 'alignment' argument.");
        } else
        {
            lineAlignment = alignment;
            return;
        }
    }

    public void addLine(String text, java.awt.Font font, java.awt.Paint paint)
    {
        addLine(new TextLine(text, font, paint));
    }

    public void addLine(TextLine line)
    {
        lines.add(line);
    }

    public TextLine getLastLine()
    {
        TextLine last = null;
        int index = lines.size() - 1;
        if(index >= 0)
            last = (TextLine)lines.get(index);
        return last;
    }

    public List getLines()
    {
        return Collections.unmodifiableList(lines);
    }

    public Size2D calculateDimensions(java.awt.Graphics2D g2)
    {
        double width = 0.0D;
        double height = 0.0D;
        for(Iterator iterator = lines.iterator(); iterator.hasNext();)
        {
            TextLine line = (TextLine)iterator.next();
            Size2D dimension = line.calculateDimensions(g2);
            width = Math.max(width, dimension.getWidth());
            height += dimension.getHeight();
        }

        return new Size2D(width, height);
    }

    public java.awt.Shape calculateBounds(java.awt.Graphics2D g2, float anchorX, float anchorY, TextBlockAnchor anchor, float rotateX, float rotateY, double angle)
    {
        Size2D d = calculateDimensions(g2);
        float offsets[] = calculateOffsets(anchor, d.getWidth(), d.getHeight());
        java.awt.geom.Rectangle2D bounds = new java.awt.geom.Rectangle2D.Double(anchorX + offsets[0], anchorY + offsets[1], d.getWidth(), d.getHeight());
        java.awt.Shape rotatedBounds = ShapeUtilities.rotateShape(bounds, angle, rotateX, rotateY);
        return rotatedBounds;
    }

    public void draw(java.awt.Graphics2D g2, float x, float y, TextBlockAnchor anchor)
    {
        draw(g2, x, y, anchor, 0.0F, 0.0F, 0.0D);
    }

    public void draw(java.awt.Graphics2D g2, float anchorX, float anchorY, TextBlockAnchor anchor, float rotateX, float rotateY, double angle)
    {
        Size2D d = calculateDimensions(g2);
        float offsets[] = calculateOffsets(anchor, d.getWidth(), d.getHeight());
        Iterator iterator = lines.iterator();
        Size2D dimension;
        for(float yCursor = 0.0F; iterator.hasNext(); yCursor += (float)dimension.getHeight())
        {
            TextLine line = (TextLine)iterator.next();
            dimension = line.calculateDimensions(g2);
            float lineOffset = 0.0F;
            if(lineAlignment == HorizontalAlignment.CENTER)
                lineOffset = (float)(d.getWidth() - dimension.getWidth()) / 2.0F;
            else
            if(lineAlignment == HorizontalAlignment.RIGHT)
                lineOffset = (float)(d.getWidth() - dimension.getWidth());
            line.draw(g2, anchorX + offsets[0] + lineOffset, anchorY + offsets[1] + yCursor, TextAnchor.TOP_LEFT, rotateX, rotateY, angle);
        }

    }

    private float[] calculateOffsets(TextBlockAnchor anchor, double width, double height)
    {
        float result[] = new float[2];
        float xAdj = 0.0F;
        float yAdj = 0.0F;
        if(anchor == TextBlockAnchor.TOP_CENTER || anchor == TextBlockAnchor.CENTER || anchor == TextBlockAnchor.BOTTOM_CENTER)
            xAdj = (float)(-width) / 2.0F;
        else
        if(anchor == TextBlockAnchor.TOP_RIGHT || anchor == TextBlockAnchor.CENTER_RIGHT || anchor == TextBlockAnchor.BOTTOM_RIGHT)
            xAdj = (float)(-width);
        if(anchor == TextBlockAnchor.TOP_LEFT || anchor == TextBlockAnchor.TOP_CENTER || anchor == TextBlockAnchor.TOP_RIGHT)
            yAdj = 0.0F;
        else
        if(anchor == TextBlockAnchor.CENTER_LEFT || anchor == TextBlockAnchor.CENTER || anchor == TextBlockAnchor.CENTER_RIGHT)
            yAdj = (float)(-height) / 2.0F;
        else
        if(anchor == TextBlockAnchor.BOTTOM_LEFT || anchor == TextBlockAnchor.BOTTOM_CENTER || anchor == TextBlockAnchor.BOTTOM_RIGHT)
            yAdj = (float)(-height);
        result[0] = xAdj;
        result[1] = yAdj;
        return result;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(obj instanceof TextBlock)
        {
            TextBlock block = (TextBlock)obj;
            return lines.equals(block.lines);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return lines == null ? 0 : lines.hashCode();
    }

    private static final long serialVersionUID = 0xc3dd77a42e5c9e0aL;
    private List lines;
    private HorizontalAlignment lineAlignment;
}
