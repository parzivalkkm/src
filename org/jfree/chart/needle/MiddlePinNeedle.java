// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MiddlePinNeedle.java

package org.jfree.chart.needle;

import java.awt.Graphics2D;
import java.awt.geom.*;
import java.io.Serializable;

// Referenced classes of package org.jfree.chart.needle:
//            MeterNeedle

public class MiddlePinNeedle extends MeterNeedle
    implements Cloneable, Serializable
{

    public MiddlePinNeedle()
    {
    }

    protected void drawNeedle(Graphics2D g2, Rectangle2D plotArea, Point2D rotate, double angle)
    {
        GeneralPath pointer = new GeneralPath();
        int minY = (int)plotArea.getMinY();
        int maxY = (int)plotArea.getMaxY();
        int midY = (maxY - minY) / 2 + minY;
        int midX = (int)(plotArea.getMinX() + plotArea.getWidth() / 2D);
        int lenX = (int)(plotArea.getWidth() / 10D);
        if(lenX < 2)
            lenX = 2;
        pointer.moveTo(midX - lenX, midY - lenX);
        pointer.lineTo(midX + lenX, midY - lenX);
        pointer.lineTo(midX, minY);
        pointer.closePath();
        lenX = 4 * lenX;
        Ellipse2D circle = new java.awt.geom.Ellipse2D.Double(midX - lenX / 2, midY - lenX, lenX, lenX);
        Area shape = new Area(circle);
        shape.add(new Area(pointer));
        if(rotate != null && angle != 0.0D)
        {
            getTransform().setToRotation(angle, rotate.getX(), rotate.getY());
            shape.transform(getTransform());
        }
        defaultDisplay(g2, shape);
    }

    public boolean equals(Object object)
    {
        if(object == null)
            return false;
        if(object == this)
            return true;
        return super.equals(object) && (object instanceof MiddlePinNeedle);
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

    private static final long serialVersionUID = 0x568e89c1196f2c3eL;
}
