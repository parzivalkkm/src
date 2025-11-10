// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineNeedle.java

package org.jfree.chart.needle;

import java.awt.Graphics2D;
import java.awt.geom.*;
import java.io.Serializable;

// Referenced classes of package org.jfree.chart.needle:
//            MeterNeedle

public class LineNeedle extends MeterNeedle
    implements Cloneable, Serializable
{

    public LineNeedle()
    {
    }

    protected void drawNeedle(Graphics2D g2, Rectangle2D plotArea, Point2D rotate, double angle)
    {
        Line2D shape = new java.awt.geom.Line2D.Double();
        double x = plotArea.getMinX() + plotArea.getWidth() / 2D;
        shape.setLine(x, plotArea.getMinY(), x, plotArea.getMaxY());
        java.awt.Shape s = shape;
        if(rotate != null && angle != 0.0D)
        {
            getTransform().setToRotation(angle, rotate.getX(), rotate.getY());
            s = getTransform().createTransformedShape(s);
        }
        defaultDisplay(g2, s);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof LineNeedle))
            return false;
        else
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

    private static final long serialVersionUID = 0x564141df42793b91L;
}
