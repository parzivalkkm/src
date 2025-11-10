// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BarPainter.java

package org.jfree.chart.renderer.category;

import java.awt.Graphics2D;
import java.awt.geom.RectangularShape;
import org.jfree.ui.RectangleEdge;

// Referenced classes of package org.jfree.chart.renderer.category:
//            BarRenderer

public interface BarPainter
{

    public abstract void paintBar(Graphics2D graphics2d, BarRenderer barrenderer, int i, int j, RectangularShape rectangularshape, RectangleEdge rectangleedge);

    public abstract void paintBarShadow(Graphics2D graphics2d, BarRenderer barrenderer, int i, int j, RectangularShape rectangularshape, RectangleEdge rectangleedge, boolean flag);
}
