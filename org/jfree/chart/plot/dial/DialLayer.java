// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DialLayer.java

package org.jfree.chart.plot.dial;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.util.EventListener;

// Referenced classes of package org.jfree.chart.plot.dial:
//            DialLayerChangeListener, DialPlot

public interface DialLayer
{

    public abstract boolean isVisible();

    public abstract void addChangeListener(DialLayerChangeListener diallayerchangelistener);

    public abstract void removeChangeListener(DialLayerChangeListener diallayerchangelistener);

    public abstract boolean hasListener(EventListener eventlistener);

    public abstract boolean isClippedToWindow();

    public abstract void draw(Graphics2D graphics2d, DialPlot dialplot, Rectangle2D rectangle2d, Rectangle2D rectangle2d1);
}
