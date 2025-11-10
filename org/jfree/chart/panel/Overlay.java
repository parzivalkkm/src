// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Overlay.java

package org.jfree.chart.panel;

import java.awt.Graphics2D;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.event.OverlayChangeListener;

public interface Overlay
{

    public abstract void paintOverlay(Graphics2D graphics2d, ChartPanel chartpanel);

    public abstract void addChangeListener(OverlayChangeListener overlaychangelistener);

    public abstract void removeChangeListener(OverlayChangeListener overlaychangelistener);
}
