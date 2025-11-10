// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrowNeedle.java

package org.jfree.chart.needle;

import java.awt.Graphics2D;
import java.awt.geom.*;
import java.io.Serializable;
import org.jfree.chart.HashUtilities;

// Referenced classes of package org.jfree.chart.needle:
//            MeterNeedle

public class ArrowNeedle extends MeterNeedle
    implements Cloneable, Serializable
{

    public ArrowNeedle(boolean isArrowAtTop)
    {
        this.isArrowAtTop = true;
        this.isArrowAtTop = isArrowAtTop;
    }

    protected void drawNeedle(Graphics2D g2, Rectangle2D plotArea, Point2D rotate, double angle)
    {
        Line2D shape = new java.awt.geom.Line2D.Float();
        java.awt.Shape d = null;
        float x = (float)(plotArea.getMinX() + plotArea.getWidth() / 2D);
        float minY = (float)plotArea.getMinY();
        float maxY = (float)plotArea.getMaxY();
        shape.setLine(x, minY, x, maxY);
        GeneralPath shape1 = new GeneralPath();
        if(isArrowAtTop)
        {
            shape1.moveTo(x, minY);
            minY += 4 * getSize();
        } else
        {
            shape1.moveTo(x, maxY);
            minY = maxY - (float)(4 * getSize());
        }
        shape1.lineTo(x + (float)getSize(), minY);
        shape1.lineTo(x - (float)getSize(), minY);
        shape1.closePath();
        if(rotate != null && angle != 0.0D)
        {
            getTransform().setToRotation(angle, rotate.getX(), rotate.getY());
            d = getTransform().createTransformedShape(shape);
        } else
        {
            d = shape;
        }
        defaultDisplay(g2, d);
        if(rotate != null && angle != 0.0D)
            d = getTransform().createTransformedShape(shape1);
        else
            d = shape1;
        defaultDisplay(g2, d);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ArrowNeedle))
            return false;
        if(!super.equals(obj))
            return false;
        ArrowNeedle that = (ArrowNeedle)obj;
        return isArrowAtTop == that.isArrowAtTop;
    }

    public int hashCode()
    {
        int result = super.hashCode();
        result = HashUtilities.hashCode(result, isArrowAtTop);
        return result;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    private static final long serialVersionUID = 0xb5f99fdd353e3aabL;
    private boolean isArrowAtTop;
}
