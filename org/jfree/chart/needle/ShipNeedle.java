// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShipNeedle.java

package org.jfree.chart.needle;

import java.awt.Graphics2D;
import java.awt.geom.*;
import java.io.Serializable;

// Referenced classes of package org.jfree.chart.needle:
//            MeterNeedle

public class ShipNeedle extends MeterNeedle
    implements Cloneable, Serializable
{

    public ShipNeedle()
    {
    }

    protected void drawNeedle(Graphics2D g2, Rectangle2D plotArea, Point2D rotate, double angle)
    {
        GeneralPath shape = new GeneralPath();
        shape.append(new java.awt.geom.Arc2D.Double(-9D, -7D, 10D, 14D, 0.0D, 25.5D, 0), true);
        shape.append(new java.awt.geom.Arc2D.Double(0.0D, -7D, 10D, 14D, 154.5D, 25.5D, 0), true);
        shape.closePath();
        getTransform().setToTranslation(plotArea.getMinX(), plotArea.getMaxY());
        getTransform().scale(plotArea.getWidth(), plotArea.getHeight() / 3D);
        shape.transform(getTransform());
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
        return super.equals(object) && (object instanceof ShipNeedle);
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

    private static final long serialVersionUID = 0x213535c37ab69dcL;
}
