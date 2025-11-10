// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryAnnotation.java

package org.jfree.chart.annotations;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.plot.CategoryPlot;

// Referenced classes of package org.jfree.chart.annotations:
//            Annotation

public interface CategoryAnnotation
    extends Annotation
{

    public abstract void draw(Graphics2D graphics2d, CategoryPlot categoryplot, Rectangle2D rectangle2d, CategoryAxis categoryaxis, ValueAxis valueaxis);
}
