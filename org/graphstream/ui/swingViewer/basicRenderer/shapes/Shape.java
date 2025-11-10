// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Shape.java

package org.graphstream.ui.swingViewer.basicRenderer.shapes;

import java.awt.Graphics2D;
import org.graphstream.ui.swingViewer.util.GraphMetrics;

public abstract class Shape
{

    public Shape()
    {
    }

    public void render(Graphics2D g, GraphMetrics metrics)
    {
        renderStroke(g, metrics);
        renderFill(g, metrics);
    }

    public abstract void renderStroke(Graphics2D graphics2d, GraphMetrics graphmetrics);

    public abstract void renderFill(Graphics2D graphics2d, GraphMetrics graphmetrics);
}
