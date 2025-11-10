// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WindNeedle.java

package org.jfree.chart.needle;

import java.awt.Graphics2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.io.Serializable;

// Referenced classes of package org.jfree.chart.needle:
//            ArrowNeedle

public class WindNeedle extends ArrowNeedle
    implements Cloneable, Serializable
{

    public WindNeedle()
    {
        super(false);
    }

    protected void drawNeedle(Graphics2D g2, Rectangle2D plotArea, Point2D rotate, double angle)
    {
        super.drawNeedle(g2, plotArea, rotate, angle);
        if(rotate != null && plotArea != null)
        {
            int spacing = getSize() * 3;
            Rectangle2D newArea = new java.awt.geom.Rectangle2D.Double();
            Point2D newRotate = rotate;
            newArea.setRect(plotArea.getMinX() - (double)spacing, plotArea.getMinY(), plotArea.getWidth(), plotArea.getHeight());
            super.drawNeedle(g2, newArea, newRotate, angle);
            newArea.setRect(plotArea.getMinX() + (double)spacing, plotArea.getMinY(), plotArea.getWidth(), plotArea.getHeight());
            super.drawNeedle(g2, newArea, newRotate, angle);
        }
    }

    public boolean equals(Object object)
    {
        if(object == null)
            return false;
        if(object == this)
            return true;
        return super.equals(object) && (object instanceof WindNeedle);
    }

    public int hashCode()
    {
        return super.hashCode();
    }

    private static final long serialVersionUID = 0xd84b77d7f1b207a6L;
}
