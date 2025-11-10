// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PointerNeedle.java

package org.jfree.chart.needle;

import java.awt.Graphics2D;
import java.awt.geom.*;
import java.io.Serializable;

// Referenced classes of package org.jfree.chart.needle:
//            MeterNeedle

public class PointerNeedle extends MeterNeedle
    implements Cloneable, Serializable
{

    public PointerNeedle()
    {
    }

    protected void drawNeedle(Graphics2D g2, Rectangle2D plotArea, Point2D rotate, double angle)
    {
        GeneralPath shape1 = new GeneralPath();
        GeneralPath shape2 = new GeneralPath();
        float minX = (float)plotArea.getMinX();
        float minY = (float)plotArea.getMinY();
        float maxX = (float)plotArea.getMaxX();
        float maxY = (float)plotArea.getMaxY();
        float midX = (float)((double)minX + plotArea.getWidth() / 2D);
        float midY = (float)((double)minY + plotArea.getHeight() / 2D);
        shape1.moveTo(minX, midY);
        shape1.lineTo(midX, minY);
        shape1.lineTo(maxX, midY);
        shape1.closePath();
        shape2.moveTo(minX, midY);
        shape2.lineTo(midX, maxY);
        shape2.lineTo(maxX, midY);
        shape2.closePath();
        if(rotate != null && angle != 0.0D)
        {
            getTransform().setToRotation(angle, rotate.getX(), rotate.getY());
            shape1.transform(getTransform());
            shape2.transform(getTransform());
        }
        if(getFillPaint() != null)
        {
            g2.setPaint(getFillPaint());
            g2.fill(shape1);
        }
        if(getHighlightPaint() != null)
        {
            g2.setPaint(getHighlightPaint());
            g2.fill(shape2);
        }
        if(getOutlinePaint() != null)
        {
            g2.setStroke(getOutlineStroke());
            g2.setPaint(getOutlinePaint());
            g2.draw(shape1);
            g2.draw(shape2);
        }
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof PointerNeedle))
            return false;
        return super.equals(obj);
    }

    public int hashCode()
    {
        return super.hashCode();
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0xbe278517c17ae47aL;
}
