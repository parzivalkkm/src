// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PinNeedle.java

package org.jfree.chart.needle;

import java.awt.Graphics2D;
import java.awt.geom.*;
import java.io.Serializable;

// Referenced classes of package org.jfree.chart.needle:
//            MeterNeedle

public class PinNeedle extends MeterNeedle
    implements Cloneable, Serializable
{

    public PinNeedle()
    {
    }

    protected void drawNeedle(Graphics2D g2, Rectangle2D plotArea, Point2D rotate, double angle)
    {
        GeneralPath pointer = new GeneralPath();
        int minY = (int)plotArea.getMinY();
        int maxY = (int)plotArea.getMaxY();
        int midX = (int)(plotArea.getMinX() + plotArea.getWidth() / 2D);
        int lenX = (int)(plotArea.getWidth() / 10D);
        if(lenX < 2)
            lenX = 2;
        pointer.moveTo(midX - lenX, maxY - lenX);
        pointer.lineTo(midX + lenX, maxY - lenX);
        pointer.lineTo(midX, minY + lenX);
        pointer.closePath();
        lenX = 4 * lenX;
        Ellipse2D circle = new java.awt.geom.Ellipse2D.Double(midX - lenX / 2, plotArea.getMaxY() - (double)lenX, lenX, lenX);
        Area shape = new Area(circle);
        shape.add(new Area(pointer));
        if(rotate != null && angle != 0.0D)
        {
            getTransform().setToRotation(angle, rotate.getX(), rotate.getY());
            shape.transform(getTransform());
        }
        defaultDisplay(g2, shape);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof PinNeedle))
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

    private static final long serialVersionUID = 0xcb718dc0a63957b3L;
}
