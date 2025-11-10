// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlumNeedle.java

package org.jfree.chart.needle;

import java.awt.Graphics2D;
import java.awt.geom.*;
import java.io.Serializable;

// Referenced classes of package org.jfree.chart.needle:
//            MeterNeedle

public class PlumNeedle extends MeterNeedle
    implements Cloneable, Serializable
{

    public PlumNeedle()
    {
    }

    protected void drawNeedle(Graphics2D g2, Rectangle2D plotArea, Point2D rotate, double angle)
    {
        Arc2D shape = new java.awt.geom.Arc2D.Double(2);
        double radius = plotArea.getHeight();
        double halfX = plotArea.getWidth() / 2D;
        double diameter = 2D * radius;
        shape.setFrame((plotArea.getMinX() + halfX) - radius, plotArea.getMinY() - radius, diameter, diameter);
        radius = Math.toDegrees(Math.asin(halfX / radius));
        shape.setAngleStart(270D - radius);
        shape.setAngleExtent(2D * radius);
        Area s = new Area(shape);
        if(rotate != null && angle != 0.0D)
        {
            getTransform().setToRotation(angle, rotate.getX(), rotate.getY());
            s.transform(getTransform());
        }
        defaultDisplay(g2, s);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof PlumNeedle))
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

    private static final long serialVersionUID = 0xd538309e4240b872L;
}
